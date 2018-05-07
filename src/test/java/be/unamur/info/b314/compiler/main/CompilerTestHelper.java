package be.unamur.info.b314.compiler.main;

import org.apache.commons.io.FileUtils;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.net.URISyntaxException;

import static org.hamcrest.Matchers.*;
import static org.junit.Assert.assertThat;

/**
 *
 * @author Xavier Devroey - xavier.devroey@unamur.be
 */
class CompilerTestHelper {

    private static final Logger LOG = LoggerFactory.getLogger(CompilerTestHelper.class);

    /**
     * Launch compilation and check OK/KO output according to the given parameters.
     *
     * @param input The name of the input B314 file (in src/test/resources).
     * @param ok True if the compiler should print 'OK' on stderr for the given
     * files.
     * @param message Message to print if the test failes.
     * @param outputFile Output file where PCode is written
     * @throws URISyntaxException If the given file does not exist in
     * src/test/resources.
     * @throws IOException If the method fails to create ta temporary output file in testFolder.
     */
    public static void launchCompilation(String input, File outputFile, boolean ok, String message) throws URISyntaxException {
        File inputFile = new File(CompilerTestHelper.class.getResource(input).toURI());
        ByteArrayOutputStream errContent = new ByteArrayOutputStream();
        System.setErr(new PrintStream(errContent));
        // Launch main method
        Main.main(new String[]{"-i", inputFile.getAbsolutePath(), "-o", outputFile.getAbsolutePath()});
        String expected;
        if (ok) {
            expected = String.format("OK%n"); // Using format to prevent EOL compatibility issues
        } else {
            expected = String.format("KO%n");
        }
        LOG.trace("Error string: "+ errContent.toString());
        assertThat(message, errContent.toString(), endsWith(expected)); // Check that the output ends with OK/KO
    }

    public static void testSemanticsAllSameOutput(TemporaryFolder testFolder, String path, String message, boolean success, String sameOutput) throws Exception{
        File pcodeFile = testFolder.newFile();
        CompilerTestHelper.launchCompilation(path, pcodeFile, success, message);
        LOG.debug("PCode is: {{}", FileUtils.readFileToString(pcodeFile));
        InterpreterResult result;
        // Turns: 1
        LOG.debug("Starting interpretation with 1 turn");
        result = PCodeInterpreter.getInterpreter().execute(pcodeFile, 1);
        assertThat("Interpreter exist status was not 0", result.getExitStatus(), equalTo(0));
        assertThat("Wrong number of outputs, there was 1 turn", result.getOutLines(), hasSize(1));
        assertThat(result.getOutLines(), contains(sameOutput));
        // Turns: 3
        LOG.debug("Starting interpretation with 3 turn");
        result = PCodeInterpreter.getInterpreter().execute(pcodeFile, 3);
        assertThat("Interpreter exist status was not 0", result.getExitStatus(), equalTo(0));
        assertThat("Wrong number of outputs, there was 1 turn", result.getOutLines(), hasSize(3));
        assertThat(result.getOutLines(), contains(sameOutput, sameOutput, sameOutput));
        // Turns 5
        LOG.debug("Starting interpretation with 5 turn");
        result = PCodeInterpreter.getInterpreter().execute(pcodeFile, 5);
        assertThat("Interpreter exist status was not 0", result.getExitStatus(), equalTo(0));
        assertThat("Wrong number of outputs, there was 1 turn", result.getOutLines(), hasSize(5));
        assertThat(result.getOutLines(), contains(sameOutput, sameOutput, sameOutput, sameOutput,sameOutput));
    }



}
