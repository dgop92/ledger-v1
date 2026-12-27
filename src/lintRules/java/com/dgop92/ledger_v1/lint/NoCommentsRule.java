package com.dgop92.ledger_v1.lint;

import java.util.regex.Pattern;
import net.sourceforge.pmd.lang.java.ast.ASTCompilationUnit;
import net.sourceforge.pmd.lang.java.ast.JavaComment;
import net.sourceforge.pmd.lang.java.rule.AbstractJavaRule;

public final class NoCommentsRule extends AbstractJavaRule {
  private static final Pattern WHY = Pattern.compile("^[\\s/*]*WHY:");
  private static final Pattern TOOL_DIRECTIVE =
      Pattern.compile("^[\\s/*]*(NOPMD|CHECKSTYLE|spotless:|@formatter:|noinspection|\\$NON-NLS)");

  @Override
  public Object visit(ASTCompilationUnit unit, Object data) {
    // WHY: PMD reports each // line as its own comment, so a multi-line WHY: is recognised by the
    // following lines sitting directly below it in the same column.
    int continuationLine = -1;
    int continuationColumn = -1;
    for (JavaComment comment : unit.getComments()) {
      String text = comment.getText().toString();
      var location = comment.getReportLocation();
      boolean isLineComment = text.startsWith("//");
      boolean continuesWhy =
          isLineComment
              && location.getStartLine() == continuationLine
              && location.getStartColumn() == continuationColumn;
      boolean isWhy = continuesWhy || WHY.matcher(text).find();
      if (isWhy && isLineComment) {
        continuationLine = location.getStartLine() + 1;
        continuationColumn = location.getStartColumn();
      }
      if (!isWhy && !TOOL_DIRECTIVE.matcher(text).find()) {
        asCtx(data).addViolationWithPosition(unit, unit.getAstInfo(), location, getMessage());
      }
    }
    return data;
  }
}
