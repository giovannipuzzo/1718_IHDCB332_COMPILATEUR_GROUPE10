package be.unamur.info.b314.compiler.main;

import org.junit.Test;
import org.junit.Rule;
import org.junit.rules.TemporaryFolder;
import org.junit.rules.TestRule;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class B314globalvariabledeclSemanticsTest {

    private static final Logger LOG = LoggerFactory.getLogger(B314globalvariabledeclSemanticsTest.class);
    private static final String suffix= "globalvariabledecl: ";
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
    public void testglobalvariabledecl_nul_size_array() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder, "/semantics/globalvariabledecl/nul_size_array.b314",suffix+"nul_size_array", true, "0");
    }

    @Test
    public void testGlobalVarDeclEachType() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder, "/semantics/globalvariabledecl/global_each_type.b314", suffix+"global_each_type", true, "0");
    }

    @Test
    public void testGlobalLocalVarDeclEachType() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder, "/semantics/globalvariabledecl/global_local_each_type.b314", suffix+"global_local_each_type", true, "0");
    }

}