package parser;

import scanner.*;
import token.*;

public class Parser {

    private Scanner scanner;

    public Parser(Scanner scanner) {
        this.scanner = scanner;
    }

    private Token match(TokenType type) throws LexicalException, SyntacticException {
        try {
            Token tk = scanner.peekToken();
            if (type.equals(tk.getTokenType())) {
                return scanner.nextToken();
            } else {
                throw new SyntacticException("aspettato token " + type + "alla riga " + tk.getRiga());
            }
        } catch (LexicalException e) {
            throw new LexicalException("Errore lessicale");
        }
    }

    public void parse() throws LexicalException, SyntacticException {
        this.parsePrg();
    }

    private void parsePrg() throws LexicalException, SyntacticException {
        Token tk = scanner.peekToken();
        switch (tk.getTokenType()) {
            case TYINT, TYFLOAT, ID, PRINT, EOF -> {
                parseDSs();
                match(TokenType.EOF);
                return;
            }
        }
    }

    private void parseDSs() throws LexicalException, SyntacticException {
        Token tk = scanner.peekToken();
        switch (tk.getTokenType()) {
            case TYFLOAT, TYINT -> {
                parseDcl();
                parseDSs();
                return;
            }
            case ID, PRINT -> {
                parseStm();
                parseDSs();
                return;
            }
            case EOF -> {
                return;
            }
            default ->
                throw new SyntacticException("aspettato token " + tk.getTokenType() + "alla riga " + tk.getRiga());
        }
    }

    private void parseDcl() throws LexicalException, SyntacticException {
        Token tk = scanner.peekToken();
        switch (tk.getTokenType()) {
            case TYFLOAT, TYINT -> {
                parseTy();
                match(TokenType.ID);
                parseDclP();
                return;
            }
            default ->
                throw new SyntacticException("aspettato token " + tk.getTokenType() + "alla riga " + tk.getRiga());
        }
    }

    private void parseStm() {

    }

    private void parseTy() {

    }

    private void parseDclP() {

    }
}
