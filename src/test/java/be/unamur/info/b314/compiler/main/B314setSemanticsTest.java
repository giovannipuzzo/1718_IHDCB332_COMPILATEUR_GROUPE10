package be.unamur.info.b314.compiler.main;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;
import org.junit.rules.TestRule;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class B314setSemanticsTest {
    private static final Logger LOG = LoggerFactory.getLogger(B314setSemanticsTest.class);
    private static final String suffix="set; ";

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
    public void test_long_set() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/set/test_long_set.b314",suffix+"test_long_set", true, "0"  );
    }
    @Test
    public void multiple_operators() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/set/multiple_operators.b314",suffix+"multiple_operators", true, "0"  );
    }
    @Test
    public void multiple_operators_bool() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/set/multiple_operators_bool.b314",suffix+"multiple_operators_bool", true, "0"  );
    }

    @Test
    public void basic_test_add() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/set/basic_test_add.b314",suffix+"basic_test_add", true, "0"  );
    }
    @Test
    public void basic_test_add_sub() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/set/basic_test_add_sub.b314",suffix+"basic_test_add_sub", true, "0"  );
    }
    @Test
    public void set_integer() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/set/set_integer.b314",suffix+"set_integer", true, "0"  );
    }@Test
    public void set_array() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/set/set_array.b314",suffix+"set_array", true, "0"  );
    }@Test
    public void set_array_simple() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/set/set_array_simple.b314",suffix+"set_array_simple", true, "0"  );
    }@Test
    public void set_array_2d() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/set/set_array_2d.b314",suffix+"set_array_2d", true, "0"  );
    }@Test
    public void set_array_math_2() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/set/set_array_math_2.b314",suffix+"set_array_math_2", true, "0"  );
    }@Test
    public void set_array_math() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/set/set_array_math.b314",suffix+"set_array_math", true, "0"  );
    }
}
