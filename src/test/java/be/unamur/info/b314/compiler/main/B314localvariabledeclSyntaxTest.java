package be.unamur.info.b314.compiler.main;

import org.junit.Test;
import org.junit.Rule;
import org.junit.rules.TemporaryFolder;
import org.junit.rules.TestRule;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class B314localvariabledeclSyntaxTest {

    private static final Logger LOG = LoggerFactory.getLogger(B314localvariabledeclSyntaxTest.class);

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
    // Serie localvariabledecl OK
    //
    @Test
    public void testlocalvariabledecl_when_local_variable_same_name_global_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/localvariabledecl/ok/when_local_variable_same_name_global.b314", testFolder.newFile(), true, "localvariabledecl: when_local_variable_same_name_global");
    }

    //
    // Serie localvariabledecl KO
    //
    @Test
    public void testlocalvariabledecl_when_local_variable_same_names_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/localvariabledecl/ko/when_local_variable_same_names.b314", testFolder.newFile(), false, "localvariabledecl: when_local_variable_same_names");
    }

}