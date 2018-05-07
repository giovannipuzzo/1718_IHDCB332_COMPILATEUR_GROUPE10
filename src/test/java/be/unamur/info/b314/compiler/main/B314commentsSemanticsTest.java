package be.unamur.info.b314.compiler.main;

import org.junit.Test;
import org.junit.Rule;
import org.junit.rules.TemporaryFolder;
import org.junit.rules.TestRule;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class B314commentsSemanticsTest {

    private static final Logger LOG = LoggerFactory.getLogger(B314commentsSemanticsTest.class);
    private static final String suffix="comments; ";

    @Rule
    public TemporaryFolder testFolder = new TemporaryFolder(); // Create a temporary folder for outputs deleted after tests

    @Rule
    public TestRule watcher = new TestWatcher() { // Prints message on logger before each test
        @Override
        protected void starting(Description description) {
            LOG.info(String.format("Starting test: %s()...",
                    description.getMethodName()));
        }
    
    };

    @Test
    public void testcomments_empty() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/comments/empty.b314",suffix+"empty", true, "0"  );
    }

}