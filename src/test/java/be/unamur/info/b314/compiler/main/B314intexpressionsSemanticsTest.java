package be.unamur.info.b314.compiler.main;

import org.junit.Test;
import org.junit.Rule;
import org.junit.rules.TemporaryFolder;
import org.junit.rules.TestRule;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class B314intexpressionsSemanticsTest {

    private static final Logger LOG = LoggerFactory.getLogger(B314intexpressionsSemanticsTest.class);
    private static final String suffix="intexpressions: ";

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
    public void testintexpressions_check_global_var_initialized() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/intexpressions/check_global_var_initialized.b314",suffix+"check_global_var_initialized", true, "0"  );
    }

}