import com.intellij.testFramework.ParsingTestCase;
import org.intellij.sdk.language.parser.CobolParserDefinition;

public class ParsedSuccessfullyCobol3Test extends ParsingTestCase {


    public ParsedSuccessfullyCobol3Test() {
        super("", "cobol", new CobolParserDefinition());
    }
    public void testParsingTestData() {
        doTest(true);
    }
    @Override
    protected String getTestDataPath() {
        return "src/test/resources/Testfiles/cobolTestCase3";
    }
    @Override
    protected boolean includeRanges() {
        return true;
    }


}
