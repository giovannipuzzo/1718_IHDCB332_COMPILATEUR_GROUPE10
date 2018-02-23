package be.unamur.info.b314.compiler.main;

import static com.google.common.base.Preconditions.checkArgument;

import java.io.*;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

import org.antlr.v4.runtime.ANTLRInputStream;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.misc.ParseCancellationException;
import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.CommandLineParser;
import org.apache.commons.cli.DefaultParser;
import org.apache.commons.cli.HelpFormatter;
import org.apache.commons.cli.Option;
import org.apache.commons.cli.Options;
import org.apache.commons.cli.ParseException;
import org.apache.logging.log4j.core.util.Booleans;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import be.unamur.info.b314.compiler.B314Lexer;
import be.unamur.info.b314.compiler.B314Parser;
import org.antlr.v4.runtime.tree.ParseTree;
import Utilities.PCodePrinter;

/**
 *
 * @author Xavier Devroey - xavier.devroey@unamur.be
 */
public class Main {

    private static final Logger LOG = LoggerFactory.getLogger(Main.class);

    private static final String NAME = "b314-compiler";
    private static final String HELP = "h";
    private static final String INPUT = "i";
    private static final String OUTPUT = "o";

    /**
     * Main method launched when starting compiler jar file.
     *
     * @param args Command line arguments.
     */
    public static void main(String[] args) {
        Main main = new Main();
        CommandLineParser parser = new DefaultParser();
        CommandLine line = null;
        try {
            line = parser.parse(main.options, args);
        } catch (ParseException ex) {
            LOG.error("Error while parsing command line!", ex);
            main.printHelpMessage();
        }
        // If help is requested, print help message and exit.
        if (line != null) {
            if (line.hasOption(HELP)) {
                main.printHelpMessage();
            } else {
                // Else start compilation
                try {
                    main.initialise(line);
                    main.compile(); // Call compile method (to be completed)
                    System.err.println("OK"); // Print OK on stderr
                }catch (ParseCancellationException pcE) {
                    System.err.println("KO"); // Print KO on stderr if a problem occured
                }
                catch (Exception e) {
                    LOG.error("Exception occured during compilation!", e);
                    System.err.println("KO"); // Print KO on stderr if a problem occured
                }
            }
        }
    }

    /**
     * The command line options.
     */
    private final Options options;

    /**
     * The input B314 file.
     */
    private File inputFile;

    /**
     * The output PCode file.
     */
    private File outputFile;
    
    private Main() {
        // Create command line options
        options = new Options();
        options.addOption(Option.builder(HELP)
                .desc("Prints this help message.")
                .build());

        options.addOption(Option.builder(INPUT)
                .desc("The B314 input file.")
                .hasArg()
                .build());

        options.addOption(Option.builder(OUTPUT)
                .desc("The PCOde output file.")
                .hasArg()
                .build());
    }

    /**
     * Prints help message with this options.
     */
    private void printHelpMessage() {
        HelpFormatter formatter = new HelpFormatter();
        formatter.setWidth(128);
        formatter.printHelp(String.format("java -jar %s.jar -%s | %s %s",
                NAME, HELP, INPUT, OUTPUT), options);
    }

    /**
     * Initialise the input compiler using the given input line.
     *
     * @throws Exception If one of the three required arguments is not provided.
     */
    private void initialise(CommandLine line) throws Exception {
        LOG.debug("Initialisation");
        // Check that the arguments are there
        if (!line.hasOption(INPUT)) {
            throw new ParseException(String.format("Option %s is mandatory!", INPUT));
        } else if (!line.hasOption(OUTPUT)) {
            throw new ParseException(String.format("Option %s is mandatory!", OUTPUT));
        }
        // Get given files and check they exist
        inputFile = new File(line.getOptionValue(INPUT));
        checkArgument(inputFile.exists() && inputFile.isFile(), "File %s not found!", inputFile.getName());
        LOG.debug("Input file set to {}", inputFile.getPath());

        outputFile = new File(line.getOptionValue(OUTPUT));
        if(!outputFile.exists()){
            outputFile.createNewFile();
        }
        checkArgument(outputFile.exists() && outputFile.isFile(), "File %s not created!", outputFile.getName());
        LOG.debug("Output file set to {}", outputFile.getPath());

        LOG.debug("Initialisation: done");
    }

    
    /**
     * Compiler Methods, this is where the MAGIC happens !!! \o/
     */
    private void compile() throws IOException, ParseCancellationException {
       // Put your code here !
        InputStream inputS = new FileInputStream (this.inputFile);
        ANTLRInputStream antInputS = new ANTLRInputStream (inputS);

        B314Lexer b314Lexer = new B314Lexer (antInputS);
        b314Lexer.addErrorListener(MyConsoleErrorListener.getInstance());

        // Get abstract syntax tree
        LOG.debug("Parsing input");
        CommonTokenStream comTokenS = new CommonTokenStream (b314Lexer);

        B314Parser b314Parser = new B314Parser (comTokenS);
        b314Parser.addErrorListener(MyConsoleErrorListener.getInstance());

        ParseTree tree = b314Parser.b314();

        LOG.debug("Parsing input: done");
        LOG.debug("Print tree as text");
        LOG.debug(tree.toStringTree(b314Parser));

        this.parseTree(tree);
    }

    /**
     * Print PCode from AST.
     */
    private void parseTree(ParseTree tree) throws FileNotFoundException {
        PCodePrinter printer = new PCodePrinter(outputFile);
        PCodeVisitor visitor = new PCodeVisitor(printer);
        tree.accept(visitor);
//      visitor.visit(tree);
        printer.flush();
        printer.close();
    }

    private boolean ChooseB314(B314Lexer b314Lexer){
        Object[] st1 = b314Lexer.getAllTokens().toArray();
        Boolean[] bool= new Boolean[]{false,false,false};
        for (Object o : st1) {
            if(o.toString().indexOf("when") > -1) bool[0] = true;
            if(o.toString().indexOf("your") > -1) bool[1] = true;
            if(o.toString().indexOf("turn") > -1) bool[2] = true;
        }
        return Arrays.asList(bool).contains(true);
    }


}
