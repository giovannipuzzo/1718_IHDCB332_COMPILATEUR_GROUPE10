package be.unamur.info.b314.compiler.main;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;
import org.junit.rules.TestRule;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class B314nextActionSemanticsTest {

        private static final Logger LOG = LoggerFactory.getLogger(B314nextActionSemanticsTest.class);
        private static final String suffix= "nextaction: ";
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
    public void testnextaction_next_do_nothing() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder, "/semantics/nextaction/next_do_nothing.b314",suffix+"next_do_nothing", true, "0");
    }
    @Test
    public void testnextaction_next_move_north() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder, "/semantics/nextaction/next_move_north.b314",suffix+"next_move_north", true, "1");
    }
    @Test
    public void testnextaction_next_move_south() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder, "/semantics/nextaction/next_move_south.b314",suffix+"next_move_south", true, "3");
    }
    @Test
    public void testnextaction_next_move_west() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder, "/semantics/nextaction/next_move_west.b314",suffix+"next_move_west", true, "4");
    }
        @Test
        public void testnextaction_next_move_east() throws Exception{
            CompilerTestHelper.testSemanticsAllSameOutput(testFolder, "/semantics/nextaction/next_move_east.b314",suffix+"next_move_east", true, "2");
        }
    @Test
    public void testnextaction_next_shoot_north() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder, "/semantics/nextaction/next_shoot_north.b314",suffix+"next_shoot_north", true, "5");
    }
    @Test
    public void testnextaction_next_shoot_south() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder, "/semantics/nextaction/next_shoot_south.b314",suffix+"next_shoot_south", true, "7");
    }
    @Test
    public void testnextaction_next_shoot_west() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder, "/semantics/nextaction/next_shoot_west.b314",suffix+"next_shoot_west", true, "8");
    }
    @Test
    public void testnextaction_next_shoot_east() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder, "/semantics/nextaction/next_shoot_east.b314",suffix+"next_shoot_east", true, "6");
    }
    @Test
    public void testnextaction_next_use_map() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder, "/semantics/nextaction/next_use_map.b314",suffix+"next_use_map", true, "9");
    }
    @Test
    public void testnextaction_next_use_radio() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder, "/semantics/nextaction/next_use_radio.b314",suffix+"next_use_radio", true, "10");
    }
    @Test
    public void testnextaction_next_use_fruits() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder, "/semantics/nextaction/next_use_fruits.b314",suffix+"next_use_fruits", true, "11");
    }
    @Test
    public void testnextaction_next_use_soda() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder, "/semantics/nextaction/next_use_soda.b314",suffix+"next_use_soda", true, "12");
    }
}
