package be.unamur.info.b314.compiler.main;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;
import org.junit.rules.TestRule;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class B314constantSemanticsTest {
    private static final Logger LOG = LoggerFactory.getLogger(B314constantSemanticsTest.class);
    private static final String suffix="constant; ";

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
    public void constant_longitude() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/constant/longitude.b314",suffix+"longitude", true, "0"  );
    }
    @Test
    public void constant_latitude() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/constant/latitude.b314",suffix+"latitude", true, "0"  );
    }
    @Test
    public void constant_nearby() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/constant/nearby.b314",suffix+"nearby", true, "0"  );
    }
    @Test
    public void constant_nearby_8_3() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/constant/nearby_8_3.b314",suffix+"nearby_8_3", true, "0"  );
    }
    @Test
    public void constant_mix_nearby_latitude() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/constant/mix_nearby_latitude.b314",suffix+"mix_nearby_latitude", true, "0"  );
    }
    @Test
    public void constant_compute_constant() throws Exception{
        CompilerTestHelper.testSemanticsAllSameOutput(testFolder,"/semantics/constant/compute_constant.b314",suffix+"compute_constant", true, "0"  );
    }
}
