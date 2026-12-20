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
            default ->
                throw new SyntacticException("aspettato token " + tk.getTokenType() + "alla riga " + tk.getRiga());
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
                throw new SyntacticException("aspettato token " + tk.getTokenType() + " alla riga " + tk.getRiga());
        }
    }

    private void parseStm() throws LexicalException, SyntacticException {
        Token tk = scanner.peekToken();
        switch (tk.getTokenType()) {
            case ID -> {
                match(TokenType.ID);
                parseOp();
                parseExp();
                match(TokenType.SEMI);
                return;
            }
            
            case PRINT -> { 
                match (TokenType.PRINT);
                match (TokenType.ID);
                match(TokenType.SEMI);
                return;
            }
             
            default ->
                throw new SyntacticException("aspettato token " + tk.getTokenType() + " alla riga " + tk.getRiga());
        }
    }

    private void parseTy() throws LexicalException, SyntacticException {
        Token tk = scanner.peekToken();
        switch (tk.getTokenType()) {
            case TYFLOAT -> {
                match(TokenType.TYFLOAT);
                return;
            }
            case TYINT -> {
                match(TokenType.TYINT);
                return;
            }
            default ->
                throw new SyntacticException("aspettato token " + tk.getTokenType() + " alla riga " + tk.getRiga());
        }
    }

    private void parseDclP() throws LexicalException, SyntacticException {
        Token tk = scanner.peekToken();
        switch (tk.getTokenType()) {
            case SEMI -> { 
                match(TokenType.SEMI);
                return;
            }
            case ASS -> {
                match(TokenType.ASS);
                parseExp();
                match(TokenType.SEMI);
                return;
            }
            default ->
                throw new SyntacticException("aspettato token " + tk.getTokenType() + " alla riga " + tk.getRiga());
        }
    }

    private void parseOp() throws LexicalException, SyntacticException {
        Token tk = scanner.peekToken();
        switch (tk.getTokenType()) {
            case ASS -> {
                match(TokenType.ASS);
                return;
            }
            case OP_ASS -> {
                match(TokenType.OP_ASS);
                return;
            }
            default ->
                throw new SyntacticException("aspettato token " + tk.getTokenType() + " alla riga " + tk.getRiga());
        }
    }

    private void parseExp() throws LexicalException, SyntacticException {
        Token tk = scanner.peekToken();
        switch (tk.getTokenType()) {
            case ID, FLOAT, INT -> {
                parseTr();
                parseExpP();
                return;
            }
            default -> 
                throw new SyntacticException("aspettato token " + tk.getTokenType() + " alla riga " + tk.getRiga()); 
        }
    }

    private void parseExpP() throws LexicalException, SyntacticException {
        Token tk = scanner.peekToken();
        switch (tk.getTokenType()) {
            case SUB -> { 
                match(TokenType.SUB);
                parseTr();parseExpP();
                return;
            }
            case SUM -> {
                match(TokenType.SUM);
                parseTr();parseExpP();
                return;
            }
            case SEMI -> {
                return; 
            }
            default ->
                throw new SyntacticException("aspettato token " + tk.getTokenType() + "alla riga " + tk.getRiga());
        }
    }

    private void parseTr() throws LexicalException, SyntacticException {
        Token tk = scanner.peekToken();
        switch (tk.getTokenType()) {
            case ID, FLOAT, INT -> {
                parseVal();
                parseTrP();
                return;
            }
            default -> 
                throw new SyntacticException("aspettato token " + tk.getTokenType() + " alla riga " + tk.getRiga());
        }
    }

    private void parseVal() throws LexicalException,SyntacticException {
        Token tk = scanner.peekToken();
        switch (tk.getTokenType()) {
            case INT -> { 
                match(TokenType.INT);  
                return;
            }
            case FLOAT -> {
                match(TokenType.FLOAT);
                return; 
            }
            case ID -> {
                match(TokenType.ID);
                return;
            }
            default -> 
                throw new SyntacticException("aspettato token " + tk.getTokenType() + " alla riga " + tk.getRiga());
        }
    }

    private void parseTrP() throws LexicalException, SyntacticException {
        Token tk = scanner.peekToken();
        switch (tk.getTokenType()) {
            case TIMES -> { 
                match(TokenType.TIMES);
                parseVal();
                parseTrP();
                return;
            }
            case DIV -> {
                match(TokenType.DIV);
                parseVal();
                parseTrP();
                return;
            }
            case SUB, SUM, SEMI -> {
                return;
            }
            default -> 
                throw new SyntacticException("aspettato token " + tk.getTokenType() + " alla riga " + tk.getRiga());
        }
    }

}
