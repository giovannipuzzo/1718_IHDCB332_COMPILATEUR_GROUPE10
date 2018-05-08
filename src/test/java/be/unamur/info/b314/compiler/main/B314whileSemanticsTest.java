package be.unamur.info.b314.compiler.main;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;
import org.junit.rules.TestRule;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class B314whileSemanticsTest {
    private static final Logger LOG = LoggerFactory.getLogger(B314whileSemanticsTest.class);
    private static final String suffix="while; ";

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
    public void test_whileilt3() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/while/whileilt3.b314",suffix+"whileilt3", true, "0"  );
    }
    @Test
    public void test_while_false() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/while/while_false.b314",suffix+"while_false", true, "0"  );
    }
    @Test
    public void test_while_true() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/while/while_true.b314",suffix+"while_true", true, "0"  );
    }
}
