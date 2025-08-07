package compile;

import ast.AST;
import ast.Program;
import parse.LPLresitParser;

import java.io.IOException;
import java.nio.file.Paths;

/** Compile an LPL program to SSM assembly code.  */
public class LPLresitCompiler {

    public static void main(String[] args) throws IOException {
        if (args.length != 2) {
            System.err.println("Usage: compile.LPLresitCompiler <source-file> <SSM-assembly-file>");
            System.exit(1);
        }
        System.out.println("Lexing with token defs from file " + LPLresitParser.LPL_SBNF_FILE);
        LPLresitParser parser = new LPLresitParser();
        System.out.println("Parsing source file " + args[0]);
        Program teenyProg = parser.parse(args[0]);
        System.out.println("Syntax is OK");
        teenyProg.compile();
        AST.write(Paths.get(args[1]));
        System.out.println("Assembly code written to " + args[1]);
    }
}