package be.unamur.info.b314.compiler.main;

import org.junit.Test;
import org.junit.Rule;
import org.junit.rules.TemporaryFolder;
import org.junit.rules.TestRule;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class B314declareSyntaxTest {

    private static final Logger LOG = LoggerFactory.getLogger(B314declareSyntaxTest.class);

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

    //
    // Serie declare OK
    //
    @Test
    public void testdeclare_declare_array_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/declare/ok/declare_array.b314", testFolder.newFile(), true, "declare: declare_array");
    }

    @Test
    public void testdeclare_declare_all_types_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/declare/ok/declare_all_types.b314", testFolder.newFile(), true, "declare: declare_all_types");
    }


    @Test
    public void testdeclare_declare_function_basic_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/declare/ok/declare_function_basic.b314", testFolder.newFile(), true, "declare: declare_function_basic");
    }
    @Test
    public void testdeclare_declare_function_parameters_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/declare/ok/declare_function_parameters.b314", testFolder.newFile(), true, "declare: declare_function_parameters");
    }
    //
    // Serie declare KO
    //
    @Test
    public void testdeclare_declare_array_without_size_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/declare/ko/declare_array_without_size.b314", testFolder.newFile(), false, "declare: declare_array_without_size");
    }

    @Test
    public void testdeclare_declare_arena_from_strategy_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/declare/ko/declare_arena_from_strategy.b314", testFolder.newFile(), false, "declare: declare_arena_from_strategy");
    }

    @Test
    public void testdeclare_declare_surcharge_arena_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/declare/ko/declare_bad_surcharge_arena.b314", testFolder.newFile(), false, "declare: declare_bad_surcharge_arena");
    }

    @Test
    public void testdeclare_declare_surcharge_global_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/declare/ko/declare_bad_surcharge_global.b314", testFolder.newFile(), false, "declare: declare_bad_surcharge_global");
    }

    @Test
    public void testdeclare_declare_surcharge_local_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/declare/ko/declare_bad_surcharge_local.b314", testFolder.newFile(), false, "declare: declare_bad_surcharge_local");
    }


}