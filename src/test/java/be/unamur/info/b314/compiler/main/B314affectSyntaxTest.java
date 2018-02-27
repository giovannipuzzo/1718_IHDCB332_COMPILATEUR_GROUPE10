package be.unamur.info.b314.compiler.main;

import org.junit.Test;
import org.junit.Rule;
import org.junit.rules.TemporaryFolder;
import org.junit.rules.TestRule;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class B314affectSyntaxTest {

    private static final Logger LOG = LoggerFactory.getLogger(B314affectSyntaxTest.class);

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
    // Serie affect OK
    //
    @Test
    public void testaffect_affect_compute_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/affect/ok/affect_compute.b314", testFolder.newFile(), true, "affect: affect_compute");
    }

    @Test
    public void testaffect_simple_affect_global_local_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/affect/ok/simple_affect_global_local.b314", testFolder.newFile(), true, "affect: simple_affect_global_local");
    }

    @Test
    public void testaffect_affect_arena_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/affect/ok/affect_arena.b314", testFolder.newFile(), true, "affect: affect_arena");
    }

    @Test
    public void testaffect_simple_affect_int_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/affect/ok/simple_affect_int.b314", testFolder.newFile(), true, "affect: simple_affect_int");
    }

    @Test
    public void testaffect_simple_affect_int_global_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/affect/ok/simple_affect_int_global.b314", testFolder.newFile(), true, "affect: simple_affect_int_global");
    }

    @Test
    public void testaffect_affect_boolean_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/affect/ok/affect_boolean.b314", testFolder.newFile(), true, "affect: affect_boolean");
    }

    //
    // Serie affect KO
    //
    @Test
    public void testaffect_affect_array_negative_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/affect/ko/affect_array_negative.b314", testFolder.newFile(), false, "affect: affect_array_negative");
    }

    @Test
    public void testaffect_affect_square_negative_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/affect/ko/affect_square_negative.b314", testFolder.newFile(), false, "affect: affect_square_negative");
    }

    @Test
    public void testaffect_affect_arena_from_strategy_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/affect/ko/affect_arena_from_strategy.b314", testFolder.newFile(), false, "affect: affect_arena_from_strategy");
    }

}