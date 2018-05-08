package be.unamur.info.b314.compiler.main;

import be.unamur.info.b314.compiler.utilities.PCodePrinter;
import be.unamur.info.b314.compiler.B314Lexer;
import be.unamur.info.b314.compiler.B314Parser;
import be.unamur.info.b314.compiler.models.Global;
import org.antlr.v4.runtime.ANTLRInputStream;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.misc.ParseCancellationException;
import org.antlr.v4.runtime.tree.ParseTree;
import org.apache.commons.cli.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;

import static com.google.common.base.Preconditions.checkArgument;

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
                    LOG.error(pcE.getMessage());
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
        if(!outputFile.exists() && !outputFile.createNewFile()){
            throw new ParseCancellationException("Impossible to create new output file...");
        }
        checkArgument(outputFile.exists() && outputFile.isFile(), "File %s not created!", outputFile.getName());
        LOG.debug("Output file set to {}", outputFile.getPath());

        LOG.debug("Initialisation: done");
    }

    /**
     * Compiler Methods, this is where the MAGIC happens !!! \o/
     * @throws IOException in case of error while reading input file
     * @throws ParseCancellationException if file is null
     */
    private void compile() throws IOException, ParseCancellationException {
       // Put your code here !
        this.parseTree(Parse(Lexer()));
    }


    private CommonTokenStream Lexer() throws IOException, ParseCancellationException {
        // Get Lexer from input
        LOG.debug("Parsing lexer...");
        if(this.inputFile == null){throw new ParseCancellationException("inputFile null");}
        InputStream inputS = new FileInputStream (this.inputFile);
        ANTLRInputStream antInputS = new ANTLRInputStream (inputS);
        B314Lexer b314Lexer = new B314Lexer (antInputS);
        b314Lexer.addErrorListener(MyConsoleErrorListener.getInstance());
        LOG.debug("Parsing input...");
        CommonTokenStream comTokenS = new CommonTokenStream (b314Lexer);
        LOG.debug("Parsing lexer done");
        return comTokenS;
    }

    private ParseTree Parse(CommonTokenStream comTokenS) {
        if(comTokenS == null) {throw new ParseCancellationException("CommonTokenStream null");}
        // Get abstract syntax tree
        LOG.debug("Parsing tree...");
        B314Parser b314Parser = new B314Parser (comTokenS);
        b314Parser.addErrorListener(MyConsoleErrorListener.getInstance());
        ParseTree tree = b314Parser.b314();
        LOG.debug("Parsing tree input: done");
        LOG.trace ("Print tree as text");
        LOG.trace(tree.toStringTree(b314Parser));
        return tree;
    }

    /**
     * AST and Tables of Symbole
     * @param tree the tree to analyze
     * @throws FileNotFoundException if the output file for the pcode does not exist.
     */
    private void parseTree(ParseTree tree) throws FileNotFoundException {
        PCodePrinter printer;
        if(tree == null) {throw new ParseCancellationException("tree null");}
        if(this.outputFile != null) printer = new PCodePrinter(outputFile);
        else{throw new ParseCancellationException("OutputFile null");}
        Global scope = new Global();
        this.parseVisit(tree, scope);
        this.parsePCode(tree,printer, scope);
        printer.flush();
        printer.close();
    }

    /**
     * Check Type syntax
     * @param tree the tree to analyse at syntax level
     */
    private void parseVisit(ParseTree tree, Global scope){
        TypeVisitor typeVisitor;
        if(tree == null){ throw new ParseCancellationException("Tree null");}
        if(scope != null) typeVisitor = new TypeVisitor(scope);
        else {throw new ParseCancellationException("scope null");}
        typeVisitor.visit(tree);
    }

    /**
     * PCODE
     * @param tree the tree to analyse at pcode level
     * @param print the PCodePrinter used to print the pcode
     */
    private void parsePCode(ParseTree tree, PCodePrinter print, Global scope){
        if(tree != null && print != null) {
            PCodeVisitor visitor = new PCodeVisitor(print, scope);
            visitor.visit(tree);
        }else new ParseCancellationException("Tree or print null");
    }

    /**
     * Get all tokens from input
     * @param b314Lexer
     * @return All tokens of the lexer
     */
    private Object[] findAllTokensFromLexer(B314Lexer b314Lexer){
            if(b314Lexer != null)  return b314Lexer.getAllTokens().toArray();
            else throw new NullPointerException("Null object B314Lexer");
    }

}
