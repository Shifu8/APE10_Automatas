package ec.edu.unl.automatas.lexer;

import ec.edu.unl.automatas.model.ErrorAnalisis;
import ec.edu.unl.automatas.model.TokenAnalizado;
import ec.edu.unl.automatas.parser.sym;
import java.util.ArrayList;
import java.util.List;
import java_cup.runtime.Symbol;

%%

%public
%class Lexer
%unicode
%cup
%line
%column

%{
    private final List<TokenAnalizado> tokens = new ArrayList<>();
    private final List<ErrorAnalisis> erroresLexicos = new ArrayList<>();

    public List<TokenAnalizado> getTokens() {
        return tokens;
    }

    public List<ErrorAnalisis> getErroresLexicos() {
        return erroresLexicos;
    }

    private Symbol token(int tipo, String nombre) {
        TokenAnalizado token = new TokenAnalizado(yytext(), nombre, yyline + 1, yycolumn + 1);
        tokens.add(token);
        return new Symbol(tipo, yyline + 1, yycolumn + 1, token);
    }
%}

ESPACIO = [ \t\r\n\f]+
LETRA = [A-Za-z_\u00C1\u00C9\u00CD\u00D3\u00DA\u00DC\u00D1\u00E1\u00E9\u00ED\u00F3\u00FA\u00FC\u00F1]
DIGITO = [0-9]
NUMERO = {DIGITO}+
IDENTIFICADOR = {LETRA}({LETRA}|{DIGITO})*

%%

{ESPACIO}       { /* ignorar espacios */ }
"INGREDIENT"    { return token(sym.INGREDIENT, "INGREDIENT"); }
"STEP"          { return token(sym.STEP, "STEP"); }
"GRAMS"         { return token(sym.GRAMS, "GRAMS"); }
"ML"            { return token(sym.ML, "ML"); }
"OF"            { return token(sym.OF, "OF"); }
"BOIL"          { return token(sym.BOIL, "BOIL"); }
"ADD"           { return token(sym.ADD, "ADD"); }
"FOR"           { return token(sym.FOR, "FOR"); }
"MINUTES"       { return token(sym.MINUTES, "MINUTES"); }
":"             { return token(sym.DOS_PUNTOS, ":"); }
";"             { return token(sym.PUNTO_Y_COMA, ";"); }
{NUMERO}        { return token(sym.NUMERO, "NUMERO"); }
{IDENTIFICADOR} { return token(sym.IDENTIFICADOR, "IDENTIFICADOR"); }
[^]             {
                    erroresLexicos.add(new ErrorAnalisis(
                        "LEXICO",
                        "Caracter no reconocido: '" + yytext() + "'.",
                        yyline + 1,
                        yycolumn + 1,
                        yytext()
                    ));
                    return new Symbol(sym.EOF, yyline + 1, yycolumn + 1, null);
                }
