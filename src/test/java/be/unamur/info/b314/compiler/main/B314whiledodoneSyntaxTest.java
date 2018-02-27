package be.unamur.info.b314.compiler.main;

import org.junit.Test;
import org.junit.Rule;
import org.junit.rules.TemporaryFolder;
import org.junit.rules.TestRule;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class B314whiledodoneSyntaxTest {

    private static final Logger LOG = LoggerFactory.getLogger(B314whiledodoneSyntaxTest.class);

    @Rule
    public TemporaryFolder testFolder = new TemporaryFolder(); // Create a temporary folder for outputs deleted after tests

    @Rule
    public TestRule watcher = new TestWatcher() { // Prints message on logger before each test
        @Override
        protected void starting(Description description) {
            LOG.info(String.format("Starting test: %s()...",
                    description.getMethodName()));
        }
    ;
    };

    //
    // Serie whiledodone OK
    //
    @Test
    public void testwhiledodone_simple_while_and_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/whiledodone/ok/simple_while_and.b314", testFolder.newFile(), true, "whiledodone: simple_while_and");
    }

    @Test
    public void testwhiledodone_simple_while_init_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/whiledodone/ok/simple_while_init.b314", testFolder.newFile(), true, "whiledodone: simple_while_init");
    }

    @Test
    public void testwhiledodone_simple_while_true_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/whiledodone/ok/simple_while_true.b314", testFolder.newFile(), true, "whiledodone: simple_while_true");
    }

    //
    // Serie whiledodone KO
    //
    @Test
    public void testwhiledodone_simple_while_number_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/whiledodone/ko/simple_while_number.b314", testFolder.newFile(), false, "whiledodone: simple_while_number");
    }

}