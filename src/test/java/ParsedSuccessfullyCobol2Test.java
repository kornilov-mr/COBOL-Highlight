import com.intellij.testFramework.ParsingTestCase;
import org.intellij.sdk.language.parser.CobolParserDefinition;

public class ParsedSuccessfullyCobol2Test extends ParsingTestCase {


    public ParsedSuccessfullyCobol2Test() {
        super("", "cobol", new CobolParserDefinition());
    }
    public void testParsingTestData() {
        doTest(true);
    }
    @Override
    protected String getTestDataPath() {
        return "src/test/resources/Testfiles/cobolTestCase2";
    }
    @Override
    protected boolean includeRanges() {
        return true;
    }


}
