package be.unamur.info.b314.compiler.main;

import org.junit.Test;
import org.junit.Rule;
import org.junit.rules.TemporaryFolder;
import org.junit.rules.TestRule;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class B314functionsSemanticsTest {

    private static final Logger LOG = LoggerFactory.getLogger(B314functionsSemanticsTest.class);
    private static final String suffix="functions: ";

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
    public void testfunctions_boolean_function_without_local_var() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/functions/boolean_function_without_local_var.b314",suffix+"boolean_function_without_local_var", true, "1"  );
    }

    @Test
    public void testfunctions_square_function_without_local_var() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/functions/square_function_without_local_var.b314",suffix+"square_function_without_local_var", true, "0"  );
    }

    @Test
    public void testfunctions_factorial_recursive() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/functions/factorial_recursive.b314",suffix+"factorial_recursive", true, "0"  );
    }

    @Test
    public void testfunctions_void_function_with_no_local_var() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/functions/void_function_with_no_local_var.b314",suffix+"void_function_with_no_local_var", true, "0"  );
    }

    @Test
    public void testfunctions_integer_function_without_local_var() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/functions/integer_function_without_local_var.b314",suffix+"integer_function_without_local_var", true, "0"  );
    }
    @Test
    public void testfunctions_integer_function_local_var() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/functions/integer_function_local.b314",suffix+"integer_function_local", true, "0"  );
    }
    @Test
    public void testfunctions_factorial() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/functions/factorial.b314",suffix+"factorial", true, "0"  );
    }
    @Test
    public void testfunctions_procedure() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/functions/procedure.b314",suffix+"procedure", true, "1"  );
    }
    @Test
    public void testfunctions_math() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/functions/math.b314",suffix+"math", true, "1"  );
    }
    @Test
    public void testfunctions_return_global() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/functions/return_global.b314",suffix+"return_global", true, "1"  );
    }@Test
    public void testfunctions_global_array() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/functions/global_array.b314",suffix+"global_array", true, "1"  );
    }
}