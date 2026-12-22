package parser;

import java.util.ArrayList;

import ast.*;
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

    public NodeProgram parse() throws LexicalException, SyntacticException {
        return parsePrg();
    }

    private NodeProgram parsePrg() throws LexicalException, SyntacticException {
        Token tk = scanner.peekToken();
        switch (tk.getTokenType()) {
            case TYINT, TYFLOAT, ID, PRINT, EOF -> {
                ArrayList<NodeDecSt> DSs = parseDSs();
                match(TokenType.EOF);
                return new NodeProgram(DSs);
            }
            default ->
                throw new SyntacticException("aspettato token " + tk.getTokenType() + "alla riga " + tk.getRiga());
        }
    }

    private ArrayList<NodeDecSt> parseDSs() throws LexicalException, SyntacticException {
        Token tk = scanner.peekToken();
        switch (tk.getTokenType()) {
            case TYFLOAT, TYINT -> {
                NodeDecl dcl = parseDcl();
                ArrayList<NodeDecSt> nodeDss = parseDSs();
                nodeDss.add(dcl);
                return nodeDss;
            }
            case ID, PRINT -> {
                NodeStm stm = parseStm();
                ArrayList<NodeDecSt> dss = parseDSs();
                dss.add(stm);
                return dss;
            }
            case EOF -> {
                return new ArrayList<NodeDecSt>();
            }
            default ->
                throw new SyntacticException("aspettato token " + tk.getTokenType() + "alla riga " + tk.getRiga());
        }
    }

    private NodeDecl parseDcl() throws LexicalException, SyntacticException {
        Token tk = scanner.peekToken();
        switch (tk.getTokenType()) {
            case TYFLOAT, TYINT -> {
                LangType ty = parseTy();
                Token tkid = match(TokenType.ID);
                NodeId id = new NodeId(tkid.getVal());
                NodeExpr dclp = parseDclP();
                return new NodeDecl(id, ty, dclp);
            }
            default ->
                throw new SyntacticException("aspettato token " + tk.getTokenType() + " alla riga " + tk.getRiga());
        }
    }

    private NodeStm parseStm() throws LexicalException, SyntacticException {
        Token tk = scanner.peekToken();
        switch (tk.getTokenType()) {
            case ID -> {
                match(TokenType.ID);
                parseOp();
                parseExp();
                match(TokenType.SEMI);
                return null;
            }

            case PRINT -> {
                match(TokenType.PRINT);
                Token tkid = match(TokenType.ID);
                NodeId id = new NodeId(tkid.getVal());
                match(TokenType.SEMI);
                return new NodePrint(id);
            }

            default ->
                throw new SyntacticException("aspettato token " + tk.getTokenType() + " alla riga " + tk.getRiga());
        }
    }

    private LangType parseTy() throws LexicalException, SyntacticException {
        Token tk = scanner.peekToken();
        switch (tk.getTokenType()) {
            case TYFLOAT -> {
                match(TokenType.TYFLOAT);
                return LangType.FLOAT;
            }
            case TYINT -> {
                match(TokenType.TYINT);
                return LangType.INT;
            }
            default ->
                throw new SyntacticException("aspettato token " + tk.getTokenType() + " alla riga " + tk.getRiga());
        }
    }

    private NodeExpr parseDclP() throws LexicalException, SyntacticException {
        Token tk = scanner.peekToken();
        switch (tk.getTokenType()) {
            case SEMI -> {
                match(TokenType.SEMI);
                return null;
            }
            case ASS -> {
                match(TokenType.ASS);
                NodeExpr exp = parseExp();
                match(TokenType.SEMI);
                return exp;
            }
            default ->
                throw new SyntacticException("aspettato token " + tk.getTokenType() + " alla riga " + tk.getRiga());
        }
    }

    private LangOper parseOp() throws LexicalException, SyntacticException {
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

    private NodeExpr parseExp() throws LexicalException, SyntacticException {
        Token tk = scanner.peekToken();
        switch (tk.getTokenType()) {
            case ID, FLOAT, INT -> {
                NodeExpr tr = parseTr();
                NodeExpr expP = parseExpP();
                return;
            }
            default ->
                throw new SyntacticException("aspettato token " + tk.getTokenType() + " alla riga " + tk.getRiga());
        }
    }

    private NodeExpr parseExpP() throws LexicalException, SyntacticException {
        Token tk = scanner.peekToken();
        switch (tk.getTokenType()) {
            case SUB -> {
                match(TokenType.SUB);
                parseTr();
                parseExpP();
                return;
            }
            case SUM -> {
                match(TokenType.SUM);
                parseTr();
                parseExpP();
                return;
            }
            case SEMI -> {
                return;
            }
            default ->
                throw new SyntacticException("aspettato token " + tk.getTokenType() + "alla riga " + tk.getRiga());
        }
    }

    private NodeExpr parseTr() throws LexicalException, SyntacticException {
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

    private NodeExpr parseVal() throws LexicalException, SyntacticException {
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

    private NodeExpr parseTrP() throws LexicalException, SyntacticException {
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
