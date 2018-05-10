package be.unamur.info.b314.compiler.main;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;
import org.junit.rules.TestRule;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class B314whenSemanticsTest {
    private static final Logger LOG = LoggerFactory.getLogger(B314whenSemanticsTest.class);
    private static final String suffix="when; ";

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
    public void when_false() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/when/when_false.b314",suffix+"when_false", true, "0"  );
    }@Test
    public void when_true() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/when/when_true.b314",suffix+"when_true", true, "0"  );
    }@Test
    public void when_int_comp_false() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/when/when_int_comp_false.b314",suffix+"when_int_comp_false", true, "0"  );
    }@Test
    public void when_int_comp_true() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/when/when_int_comp_true.b314",suffix+"when_int_comp_true", true, "0"  );
    }@Test
    public void when_local_vars() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/when/when_local_vars.b314",suffix+"when_local_vars", true, "0"  );
    }@Test
    public void when_fctcall() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/when/when_fctcall.b314",suffix+"when_fctcall", true, "1"  );
    }@Test
    public void when_fctcall_lm() throws Exception {
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder, "/semantics/when/when_fctcall_lm.b314", suffix + "when_fctcall_lm", true, "1");
    }
    }