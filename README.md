# COBOL highlighter plugin

## How to run
Parser and Lexer are already generated inside *src/main/gen* folder, but if you want to regenerate them, you can file **.bnf** and **.flex** files here:
 * [cobol.bnf](src/main/java/org/intellij/sdk/language/cobol.bnf) - parser rules
 * [cobol.flex](src/main/java/org/intellij/sdk/language/cobol.flex) - Lexer rules


Run gradle task of the gradle build file *[build.gradle.kts](build.gradle.kts)*
```bash
gradle task runIde
```

## Showcase
![parser_show_case_img.png](src/main/resources/readme/parser_show_case_img.png)
## Tests
There are 4 Cobol programs I tests the highlighter on with and without numbers indent
* [test1.cobol](src/test/resources/Testfiles/cobolTestCase1/ParsingTestData.cobol)
* [test2.cobol](src/test/resources/Testfiles/cobolTestCase2/ParsingTestData.cobol)
* [test3.cobol](src/test/resources/Testfiles/cobolTestCase3/ParsingTestData.cobol)
* [test4.cobol](src/test/resources/Testfiles/cobolTestCase4/ParsingTestData.cobol)

Ensuring that the files got properly parsed 