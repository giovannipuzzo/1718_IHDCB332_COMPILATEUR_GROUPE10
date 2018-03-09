package be.unamur.info.b314.compiler.main;

import org.junit.Test;
import org.junit.Rule;
import org.junit.rules.TemporaryFolder;
import org.junit.rules.TestRule;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class B314affectInstructionSyntaxTest {

    private static final Logger LOG = LoggerFactory.getLogger(B314affectInstructionSyntaxTest.class);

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
    // Serie affectInstruction OK
    //
    @Test
    public void testaffectInstruction_array_right_expressions_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/affectInstruction/ok/array_right_expressions.b314", testFolder.newFile(), true, "affectInstruction: array_right_expressions");
    }

    @Test
    public void testaffectInstruction_bool_array_right_expressions_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/affectInstruction/ok/bool_array_right_expressions.b314", testFolder.newFile(), true, "affectInstruction: bool_array_right_expressions");
    }

    @Test
    public void testaffectInstruction_int_right_expressions_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/affectInstruction/ok/int_right_expressions.b314", testFolder.newFile(), true, "affectInstruction: int_right_expressions");
    }

    @Test
    public void testaffectInstruction_bool_array_constant_values_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/affectInstruction/ok/bool_array_constant_values.b314", testFolder.newFile(), true, "affectInstruction: bool_array_constant_values");
    }

    //
    // Serie affectInstruction KO
    //
    @Test
    public void testaffectInstruction_array_to_array_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/affectInstruction/ko/array_to_array.b314", testFolder.newFile(), false, "affectInstruction: array_to_array");
    }

    @Test
    public void testaffectInstruction_bool_constant_wrong_var_type_2_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/affectInstruction/ko/bool_constant_wrong_var_type_2.b314", testFolder.newFile(), false, "affectInstruction: bool_constant_wrong_var_type_2");
    }

    @Test
    public void testaffectInstruction_bool_constant_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/affectInstruction/ko/bool_constant.b314", testFolder.newFile(), false, "affectInstruction: bool_constant");
    }

    @Test
    public void testaffectInstruction_bool_constant_wrong_type_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/affectInstruction/ko/bool_constant_wrong_type.b314", testFolder.newFile(), false, "affectInstruction: bool_constant_wrong_type");
    }

    @Test
    public void testaffectInstruction_bool_array_right_expressions_no_index_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/affectInstruction/ko/bool_array_right_expressions_no_index.b314", testFolder.newFile(), false, "affectInstruction: bool_array_right_expressions_no_index");
    }

}