package be.unamur.info.b314.compiler.main;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;
import org.junit.rules.TestRule;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class B314ifThenElseSemanticsTest {
    private static final Logger LOG = LoggerFactory.getLogger(B314ifThenElseSemanticsTest.class);
    private static final String suffix= "ifthenelse: ";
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
    public void testifthenelse_if_then_else_true() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder, "/semantics/ifthenelse/if_then_else_true.b314",suffix+"if_then_else_true", true, "0");
    }
    @Test
    public void testifthenelse_if_then_else_false() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder, "/semantics/ifthenelse/if_then_else_false.b314",suffix+"if_then_else_false", true, "0");
    }@Test
    public void testifthenelse_if_false() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder, "/semantics/ifthenelse/if_false.b314",suffix+"if_false", true, "0");
    }@Test
    public void testifthenelse_if_true() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder, "/semantics/ifthenelse/if_true.b314",suffix+"if_true", true, "0");
    }@Test
    public void testifthenelse_multiple_if() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder, "/semantics/ifthenelse/multiple_if.b314",suffix+"multiple_if", true, "0");
    }
}
