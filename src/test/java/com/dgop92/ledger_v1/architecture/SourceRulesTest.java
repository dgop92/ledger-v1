package com.dgop92.ledger_v1.architecture;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;

class SourceRulesTest {

  private static final Pattern LEDGER_MUTATION =
      Pattern.compile(
          "(?i)\\b(update|delete\\s+from|truncate(\\s+table)?)\\s+"
              + "(accounts|transactions|journal_entries)\\b");

  @Test
  void ledgerTablesAreAppendOnly() throws IOException {
    assertNoMatch(
        List.of(
            Path.of("src/main/java/com/dgop92/ledger_v1/adapters/persistence"),
            Path.of("src/main/resources/db/migration")),
        LEDGER_MUTATION,
        "The ledger is append-only (see GLOSSARY.md). Do not update or delete ledger rows:"
            + " post a new compensating Transaction (a Reversal) instead.");
  }

  private static void assertNoMatch(List<Path> roots, Pattern forbidden, String fix)
      throws IOException {
    List<String> violations = new ArrayList<>();
    for (Path root : roots) {
      try (Stream<Path> paths = Files.walk(root)) {
        for (Path file : paths.filter(Files::isRegularFile).toList()) {
          String text = Files.readString(file);
          Matcher match = forbidden.matcher(text);
          while (match.find()) {
            long line = text.substring(0, match.start()).lines().count() + 1;
            violations.add(file + ":" + line + " " + match.group());
          }
        }
      }
    }
    assertTrue(violations.isEmpty(), () -> fix + "\n" + String.join("\n", violations));
  }
}
