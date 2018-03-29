package be.unamur.info.b314.compiler.main;

import org.junit.Test;
import org.junit.Rule;
import org.junit.rules.TemporaryFolder;
import org.junit.rules.TestRule;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class B314nextSyntaxTest {

    private static final Logger LOG = LoggerFactory.getLogger(B314nextSyntaxTest.class);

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
    // Serie next OK
    //
    @Test
    public void testnext_next_use_fruit_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/next/ok/next_use_fruit.b314", testFolder.newFile(), true, "next: next_use_fruit");
    }

    @Test
    public void testnext_next_use_map_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/next/ok/next_use_map.b314", testFolder.newFile(), true, "next: next_use_map");
    }

    @Test
    public void testnext_next_move_east_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/next/ok/next_move_east.b314", testFolder.newFile(), true, "next: next_move_east");
    }

    @Test
    public void testnext_next_use_soda_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/next/ok/next_use_soda.b314", testFolder.newFile(), true, "next: next_use_soda");
    }

    @Test
    public void testnext_next_use_radar_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/next/ok/next_use_radar.b314", testFolder.newFile(), true, "next: next_use_radar");
    }

    @Test
    public void testnext_next_nothing_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/next/ok/next_nothing.b314", testFolder.newFile(), true, "next: next_nothing");
    }

    @Test
    public void testnext_next_move_north_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/next/ok/next_move_north.b314", testFolder.newFile(), true, "next: next_move_north");
    }

    @Test
    public void testnext_next_move_west_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/next/ok/next_move_west.b314", testFolder.newFile(), true, "next: next_move_west");
    }

    @Test
    public void testnext_next_shoot_south_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/next/ok/next_shoot_south.b314", testFolder.newFile(), true, "next: next_shoot_south");
    }

    @Test
    public void testnext_next_move_south_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/next/ok/next_move_south.b314", testFolder.newFile(), true, "next: next_move_south");
    }

    @Test
    public void testnext_next_shoot_north_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/next/ok/next_shoot_north.b314", testFolder.newFile(), true, "next: next_shoot_north");
    }

    @Test
    public void testnext_next_shoot_west_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/next/ok/next_shoot_west.b314", testFolder.newFile(), true, "next: next_shoot_west");
    }

    @Test
    public void testnext_next_shoot_est_ok() throws Exception{
        CompilerTestHelper.launchCompilation("/syntax/next/ok/next_shoot_est.b314", testFolder.newFile(), true, "next: next_shoot_est");
    }

    //
    // Serie next KO
    //
    @Test
    public void testnext_next_move_fruit_ko_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/next/ko/next_move_fruit_ko.b314", testFolder.newFile(), false, "next: next_move_fruit_ko");
    }

    @Test
    public void testnext_next_do_fruit_ko_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/next/ko/next_do_fruit_ko.b314", testFolder.newFile(), false, "next: next_do_fruit_ko");
    }

    @Test
    public void testnext_next_do_int_ko_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/next/ko/next_do_int_ko.b314", testFolder.newFile(), false, "next: next_do_int_ko");
    }

    @Test
    public void testnext_next_move_int_ko_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/next/ko/next_move_int_ko.b314", testFolder.newFile(), false, "next: next_move_int_ko");
    }

    @Test
    public void testnext_next_do_true_ko_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/next/ko/next_do_true_ko.b314", testFolder.newFile(), false, "next: next_do_true_ko");
    }

    @Test
    public void testnext_next_shoot_fruit_ko_ko() throws Exception {
        CompilerTestHelper.launchCompilation("/syntax/next/ko/next_shoot_fruit_ko.b314", testFolder.newFile(), false, "next: next_shoot_fruit_ko");
    }

}