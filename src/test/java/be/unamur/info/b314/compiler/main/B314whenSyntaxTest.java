package be.unamur.info.b314.compiler.main;

import org.junit.Test;
import org.junit.Rule;
import org.junit.rules.TemporaryFolder;
import org.junit.rules.TestRule;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class B314whenSyntaxTest {

    private static final Logger LOG = LoggerFactory.getLogger(B314whenSyntaxTest.class);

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
    // Serie when OK
    //
    @Test
    public void testwhen_multiple_when_constant_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/when/ok/multiple_when_constant.b314", testFolder.newFile(), true, "when: multiple_when_constant");
    }

    //
    // Serie when KO
    //
    @Test
    public void testwhen_multiple_by_default_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/when/ko/multiple_by_default.b314", testFolder.newFile(), false, "when: multiple_by_default");
    }

    @Test
    public void testwhen_multiple_when_constant_with_same_condition_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/when/ko/multiple_when_constant_with_same_condition.b314", testFolder.newFile(), false, "when: multiple_when_constant_with_same_condition");
    }

}