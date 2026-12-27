package com.dgop92.ledger_v1.lint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import net.sourceforge.pmd.PMDConfiguration;
import net.sourceforge.pmd.PmdAnalysis;
import net.sourceforge.pmd.lang.LanguageRegistry;
import net.sourceforge.pmd.lang.document.FileId;
import net.sourceforge.pmd.lang.rule.RuleSet;
import org.junit.jupiter.api.Test;

class NoCommentsRuleTest {

  @Test
  void rejectsLineBlockAndJavadocComments() {
    String source =
        """
        /** Javadoc. */
        class A {
          /* block */
          int x; // trailing
        }
        """;

    assertEquals(List.of(1, 3, 4), violationLines(source));
  }

  @Test
  void allowsWhyCommentsIncludingContinuationLines() {
    String source =
        """
        // WHY: first line
        // second line
        class A {
          /* WHY: block */
          int x; // WHY: trailing
        }
        """;

    assertEquals(List.of(), violationLines(source));
  }

  @Test
  void allowsToolDirectives() {
    String source =
        """
        class A {
          // spotless:off
          int x; // NOPMD
          // spotless:on
        }
        """;

    assertEquals(List.of(), violationLines(source));
  }

  @Test
  void rejectsCommentsThatOnlyFollowAWhyComment() {
    String source =
        """
        class A {
          // WHY: reason

          // after a blank line
          int x;
          // WHY: reason
          int y; // trailing on the next line
        }
        """;

    assertEquals(List.of(4, 7), violationLines(source));
  }

  private static List<Integer> violationLines(String source) {
    PMDConfiguration configuration = new PMDConfiguration();
    configuration.setDefaultLanguageVersion(
        LanguageRegistry.PMD.getLanguageById("java").getDefaultVersion());
    NoCommentsRule rule = new NoCommentsRule();
    rule.setLanguage(LanguageRegistry.PMD.getLanguageById("java"));
    rule.setName("NoComments");
    rule.setMessage("comment");
    try (PmdAnalysis analysis = PmdAnalysis.create(configuration)) {
      analysis.addRuleSet(RuleSet.forSingleRule(rule));
      analysis.files().addSourceFile(FileId.fromPathLikeString("A.java"), source);
      return analysis.performAnalysisAndCollectReport().getViolations().stream()
          .map(violation -> violation.getBeginLine())
          .toList();
    }
  }
}
