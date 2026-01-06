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
![img.png](src/main/resources/readme/img.png)

## Test files
There are 4 Cobol programs i tests the highlighter on with and without numbers indent
* [test1.cobol](src/main/resources/Testfiles/test1.cobol)
* [test2.cobol](src/main/resources/Testfiles/test2.cobol)
* [test3.cobol](src/main/resources/Testfiles/test3.cobol)
* [test4.cobol](src/main/resources/Testfiles/test4.cobol)
