package be.unamur.info.b314.compiler.main;

import org.junit.Test;
import org.junit.Rule;
import org.junit.rules.TemporaryFolder;
import org.junit.rules.TestRule;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class B314WorldExampleSyntaxTest {

    private static final Logger LOG = LoggerFactory.getLogger(B314WorldExampleSyntaxTest.class);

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
    // Serie WorldExample OK
    //
    @Test
    public void testWorldExample_WorldExample_import_file_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/WorldExample/ok/WorldExample_import_file.b314", testFolder.newFile(), true, "WorldExample: WorldExample_import_file");
    }

    @Test
    public void testWorldExample_simple_WorldExample_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/WorldExample/ok/simple_WorldExample.b314", testFolder.newFile(), true, "WorldExample: simple_WorldExample");
    }

    @Test
    public void testWorldExample_WorldExample_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/WorldExample/ok/WorldExample.b314", testFolder.newFile(), true, "WorldExample: WorldExample");
    }

    //
    // Serie WorldExample KO
    //
    @Test
    public void testWorldExample_simple_WorldExample_without_instructions_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/WorldExample/ko/simple_WorldExample_without_instructions.b314", testFolder.newFile(), false, "WorldExample: simple_WorldExample_without_instructions");
    }

    @Test
    public void testWorldExample_simple_WorldExample_without_arena_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/WorldExample/ko/simple_WorldExample_without_arena.b314", testFolder.newFile(), false, "WorldExample: simple_WorldExample_without_arena");
    }

    @Test
    public void testWorldExample_WorldExample_multiple_import_file_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/WorldExample/ko/WorldExample_multiple_import_file.b314", testFolder.newFile(), false, "WorldExample: WorldExample_multiple_import_file");
    }

    @Test
    public void testWorldExample_WorldExample_import_whitout_extension_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/WorldExample/ko/WorldExample_import_whitout_extension.b314", testFolder.newFile(), false, "WorldExample: WorldExample_import_whitout_extension");
    }

    @Test
    public void testWorldExample_WorldExample_import_without_import_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/WorldExample/ko/WorldExample_import_without_import.b314", testFolder.newFile(), false, "WorldExample: WorldExample_import_without_import");
    }

    @Test
    public void testWorldExample_WorldExample_import_without_filename_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/WorldExample/ko/WorldExample_import_without_filename.b314", testFolder.newFile(), false, "WorldExample: WorldExample_import_without_filename");
    }

    @Test
    public void testWorldExample_world_example_trash_after_final_done_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/WorldExample/ko/world_example_trash_after_final_done.b314", testFolder.newFile(), false, "WorldExample: world_example_trash_after_final_done");
    }

    @Test
    public void testWorldExample_WorldExample_set_without_default_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/WorldExample/ko/WorldExample_set_without_default.b314", testFolder.newFile(), false, "WorldExample: WorldExample_set_without_default");
    }

}