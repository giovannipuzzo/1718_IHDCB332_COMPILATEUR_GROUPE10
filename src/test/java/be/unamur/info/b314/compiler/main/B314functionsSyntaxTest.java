package be.unamur.info.b314.compiler.main;

import org.junit.Test;
import org.junit.Rule;
import org.junit.rules.TemporaryFolder;
import org.junit.rules.TestRule;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class B314functionsSyntaxTest {

    private static final Logger LOG = LoggerFactory.getLogger(B314functionsSyntaxTest.class);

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
    // Serie functions OK
    //
    @Test
    public void testfunctions_square_function_no_local_var_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/functions/ok/square_function_no_local_var.b314", testFolder.newFile(), true, "functions: square_function_no_local_var");
    }

    //
    // Serie functions KO
    //
    @Test
    public void testfunctions_wrong_number_of_parameters_calling_function_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/functions/ko/wrong_number_of_parameters_calling_function.b314", testFolder.newFile(), false, "functions: wrong_number_of_parameters_calling_function");
    }

    @Test
    public void testfunctions_wrong_type_parameters_calling_function_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/functions/ko/wrong_type_parameters_calling_function.b314", testFolder.newFile(), false, "functions: wrong_type_parameters_calling_function");
    }

    @Test
    public void testfunctions_wrong_condition_calling_function_in_while_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/functions/ko/wrong_condition_calling_function_in_while.b314", testFolder.newFile(), false, "functions: wrong_condition_calling_function_in_while");
    }

}