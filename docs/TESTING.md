# Testing

JUnit 5 tests are in `PasswordAnalyzerTest`. They cover empty/short and long input, all character classes, common passwords and case folding, patterns, entropy, each rating, recommendations, whitespace, Unicode, missing resources, and invalid menu input. Run `mvnw.cmd test`. The test suite covers the analysis services; Swing interaction still requires a graphical manual run.

The original 29 analyzer tests are preserved. Three Swing component tests cover show/hide and Enter/clear controls, colored criteria pass/fail/reset states, and result/entropy/recommendation replacement. The latest run passed all 32 tests. The desktop process launched and its window was confirmed visible; its bounds were verified at the 650 × 500 minimum and after resizing to 900 × 680. The capture available in this environment rendered black, so visual inspection of the drawn UI was not possible here. No performance or cryptographic certification is claimed.
