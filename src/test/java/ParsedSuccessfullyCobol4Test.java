import com.intellij.testFramework.ParsingTestCase;
import org.intellij.sdk.language.parser.CobolParserDefinition;

public class ParsedSuccessfullyCobol4Test extends ParsingTestCase {


    public ParsedSuccessfullyCobol4Test() {
        super("", "cobol", new CobolParserDefinition());
    }
    public void testParsingTestData() {
        doTest(true);
    }
    @Override
    protected String getTestDataPath() {
        return "src/test/resources/Testfiles/cobolTestCase4";
    }
    @Override
    protected boolean includeRanges() {
        return true;
    }


}
