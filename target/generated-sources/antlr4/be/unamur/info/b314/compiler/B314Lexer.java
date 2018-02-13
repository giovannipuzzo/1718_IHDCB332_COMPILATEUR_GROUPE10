// Generated from be/unamur/info/b314/compiler/B314.g4 by ANTLR 4.6
package be.unamur.info.b314.compiler;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast"})
public class B314Lexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.6", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		Case=1, Direction=2, FileName=3, AS=4, PLUS=5, IS=6, MINUS=7, DIVISION=8, 
		MULTI=9, MODULO=10, ASSIGN=11, GREATERTHAN=12, LESSTHAN=13, LPAREN=14, 
		RPAREN=15, COMMA=16, SEMICOLON=17, COLON=18, LBRACKET=19, RBRACKET=20, 
		AND=21, OR=22, NOT=23, DECLARE=24, RETAIN=25, LOCAL=26, WHEN=27, YOUR=28, 
		TURN=29, BY=30, DEFAULT=31, DO=32, DONE=33, IF=34, THEN=35, ELSE=36, FUNCTION=37, 
		IMPORT=38, MOVE=39, SHOOT=40, USE=41, COMPUTE=42, NEXT=43, WHILE=44, SET=45, 
		NOTHING=46, TRUE=47, FALSE=48, NOINSTR=49, COUNT=50, LATITUDE=51, LONGITUDE=52, 
		GRID=53, SIZE=54, LIFE=55, NEARBY=56, TO=57, INTEGER=58, BOOLEAN=59, SQUARE=60, 
		VOID=61, MAP=62, RADIO=63, FRUITS=64, SODA=65, NORTH=66, SOUTH=67, EAST=68, 
		WEST=69, ZOMBIE=70, PLAYER=71, ENNEMI=72, AMMO=73, GRAAL=74, DIRT=75, 
		ROCK=76, VINES=77, ID=78, NUMBER=79, COMMENT=80, NEWLINE=81, WS=82, EXTENSION=83;
	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	public static final String[] ruleNames = {
		"Case", "Direction", "FileName", "AS", "PLUS", "IS", "MINUS", "DIVISION", 
		"MULTI", "MODULO", "ASSIGN", "GREATERTHAN", "LESSTHAN", "LPAREN", "RPAREN", 
		"COMMA", "SEMICOLON", "COLON", "LBRACKET", "RBRACKET", "AND", "OR", "NOT", 
		"DECLARE", "RETAIN", "LOCAL", "WHEN", "YOUR", "TURN", "BY", "DEFAULT", 
		"DO", "DONE", "IF", "THEN", "ELSE", "FUNCTION", "IMPORT", "MOVE", "SHOOT", 
		"USE", "COMPUTE", "NEXT", "WHILE", "SET", "NOTHING", "TRUE", "FALSE", 
		"NOINSTR", "COUNT", "LATITUDE", "LONGITUDE", "GRID", "SIZE", "LIFE", "NEARBY", 
		"TO", "INTEGER", "BOOLEAN", "SQUARE", "VOID", "MAP", "RADIO", "FRUITS", 
		"SODA", "NORTH", "SOUTH", "EAST", "WEST", "ZOMBIE", "PLAYER", "ENNEMI", 
		"AMMO", "GRAAL", "DIRT", "ROCK", "VINES", "ID", "NUMBER", "LETTER", "DIGIT", 
		"COMMENT", "NEWLINE", "WS", "EXTENSION"
	};

	private static final String[] _LITERAL_NAMES = {
		null, null, null, null, "'as'", "'+'", "'is'", "'-'", "'/'", "'*'", "'%'", 
		"'='", "'>'", "'<'", "'('", "')'", "','", "';'", "':'", "'['", "']'", 
		"'and'", "'or'", "'not'", "'declare'", "'retain'", "'local'", "'when'", 
		"'your'", "'turn'", "'by'", "'default'", "'do'", "'done'", "'if'", "'then'", 
		"'else'", "'function'", "'import'", "'move'", "'shoot'", "'use'", "'compute'", 
		"'next'", "'while'", "'set'", "'nothing'", "'true'", "'false'", "'skip'", 
		"'count'", "'latitude'", "'longitude'", "'grid'", "'size'", "'life'", 
		"'nearby'", "'to'", "'integer'", "'boolean'", "'square'", "'void'", "'map'", 
		"'radio'", "'fruits'", "'soda'", "'north'", "'south'", "'east'", "'west'", 
		"'zombie'", "'player'", "'ennemi'", "'ammo'", "'graal'", "'dirt'", "'rock'", 
		"'vines'", null, null, null, null, null, "'.wld'"
	};
	private static final String[] _SYMBOLIC_NAMES = {
		null, "Case", "Direction", "FileName", "AS", "PLUS", "IS", "MINUS", "DIVISION", 
		"MULTI", "MODULO", "ASSIGN", "GREATERTHAN", "LESSTHAN", "LPAREN", "RPAREN", 
		"COMMA", "SEMICOLON", "COLON", "LBRACKET", "RBRACKET", "AND", "OR", "NOT", 
		"DECLARE", "RETAIN", "LOCAL", "WHEN", "YOUR", "TURN", "BY", "DEFAULT", 
		"DO", "DONE", "IF", "THEN", "ELSE", "FUNCTION", "IMPORT", "MOVE", "SHOOT", 
		"USE", "COMPUTE", "NEXT", "WHILE", "SET", "NOTHING", "TRUE", "FALSE", 
		"NOINSTR", "COUNT", "LATITUDE", "LONGITUDE", "GRID", "SIZE", "LIFE", "NEARBY", 
		"TO", "INTEGER", "BOOLEAN", "SQUARE", "VOID", "MAP", "RADIO", "FRUITS", 
		"SODA", "NORTH", "SOUTH", "EAST", "WEST", "ZOMBIE", "PLAYER", "ENNEMI", 
		"AMMO", "GRAAL", "DIRT", "ROCK", "VINES", "ID", "NUMBER", "COMMENT", "NEWLINE", 
		"WS", "EXTENSION"
	};
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}


	public B314Lexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "B314.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\3\u0430\ud6d1\u8206\uad2d\u4417\uaef1\u8d80\uaadd\2U\u025d\b\1\4\2\t"+
		"\2\4\3\t\3\4\4\t\4\4\5\t\5\4\6\t\6\4\7\t\7\4\b\t\b\4\t\t\t\4\n\t\n\4\13"+
		"\t\13\4\f\t\f\4\r\t\r\4\16\t\16\4\17\t\17\4\20\t\20\4\21\t\21\4\22\t\22"+
		"\4\23\t\23\4\24\t\24\4\25\t\25\4\26\t\26\4\27\t\27\4\30\t\30\4\31\t\31"+
		"\4\32\t\32\4\33\t\33\4\34\t\34\4\35\t\35\4\36\t\36\4\37\t\37\4 \t \4!"+
		"\t!\4\"\t\"\4#\t#\4$\t$\4%\t%\4&\t&\4\'\t\'\4(\t(\4)\t)\4*\t*\4+\t+\4"+
		",\t,\4-\t-\4.\t.\4/\t/\4\60\t\60\4\61\t\61\4\62\t\62\4\63\t\63\4\64\t"+
		"\64\4\65\t\65\4\66\t\66\4\67\t\67\48\t8\49\t9\4:\t:\4;\t;\4<\t<\4=\t="+
		"\4>\t>\4?\t?\4@\t@\4A\tA\4B\tB\4C\tC\4D\tD\4E\tE\4F\tF\4G\tG\4H\tH\4I"+
		"\tI\4J\tJ\4K\tK\4L\tL\4M\tM\4N\tN\4O\tO\4P\tP\4Q\tQ\4R\tR\4S\tS\4T\tT"+
		"\4U\tU\4V\tV\3\2\3\2\3\2\5\2\u00b1\n\2\3\3\3\3\3\3\3\3\5\3\u00b7\n\3\3"+
		"\4\3\4\3\4\7\4\u00bc\n\4\f\4\16\4\u00bf\13\4\3\5\3\5\3\5\3\6\3\6\3\7\3"+
		"\7\3\7\3\b\3\b\3\t\3\t\3\n\3\n\3\13\3\13\3\f\3\f\3\r\3\r\3\16\3\16\3\17"+
		"\3\17\3\20\3\20\3\21\3\21\3\22\3\22\3\23\3\23\3\24\3\24\3\25\3\25\3\26"+
		"\3\26\3\26\3\26\3\27\3\27\3\27\3\30\3\30\3\30\3\30\3\31\3\31\3\31\3\31"+
		"\3\31\3\31\3\31\3\31\3\32\3\32\3\32\3\32\3\32\3\32\3\32\3\33\3\33\3\33"+
		"\3\33\3\33\3\33\3\34\3\34\3\34\3\34\3\34\3\35\3\35\3\35\3\35\3\35\3\36"+
		"\3\36\3\36\3\36\3\36\3\37\3\37\3\37\3 \3 \3 \3 \3 \3 \3 \3 \3!\3!\3!\3"+
		"\"\3\"\3\"\3\"\3\"\3#\3#\3#\3$\3$\3$\3$\3$\3%\3%\3%\3%\3%\3&\3&\3&\3&"+
		"\3&\3&\3&\3&\3&\3\'\3\'\3\'\3\'\3\'\3\'\3\'\3(\3(\3(\3(\3(\3)\3)\3)\3"+
		")\3)\3)\3*\3*\3*\3*\3+\3+\3+\3+\3+\3+\3+\3+\3,\3,\3,\3,\3,\3-\3-\3-\3"+
		"-\3-\3-\3.\3.\3.\3.\3/\3/\3/\3/\3/\3/\3/\3/\3\60\3\60\3\60\3\60\3\60\3"+
		"\61\3\61\3\61\3\61\3\61\3\61\3\62\3\62\3\62\3\62\3\62\3\63\3\63\3\63\3"+
		"\63\3\63\3\63\3\64\3\64\3\64\3\64\3\64\3\64\3\64\3\64\3\64\3\65\3\65\3"+
		"\65\3\65\3\65\3\65\3\65\3\65\3\65\3\65\3\66\3\66\3\66\3\66\3\66\3\67\3"+
		"\67\3\67\3\67\3\67\38\38\38\38\38\39\39\39\39\39\39\39\3:\3:\3:\3;\3;"+
		"\3;\3;\3;\3;\3;\3;\3<\3<\3<\3<\3<\3<\3<\3<\3=\3=\3=\3=\3=\3=\3=\3>\3>"+
		"\3>\3>\3>\3?\3?\3?\3?\3@\3@\3@\3@\3@\3@\3A\3A\3A\3A\3A\3A\3A\3B\3B\3B"+
		"\3B\3B\3C\3C\3C\3C\3C\3C\3D\3D\3D\3D\3D\3D\3E\3E\3E\3E\3E\3F\3F\3F\3F"+
		"\3F\3G\3G\3G\3G\3G\3G\3G\3H\3H\3H\3H\3H\3H\3H\3I\3I\3I\3I\3I\3I\3I\3J"+
		"\3J\3J\3J\3J\3K\3K\3K\3K\3K\3K\3L\3L\3L\3L\3L\3M\3M\3M\3M\3M\3N\3N\3N"+
		"\3N\3N\3N\3O\3O\3O\7O\u022f\nO\fO\16O\u0232\13O\3P\6P\u0235\nP\rP\16P"+
		"\u0236\3Q\3Q\3R\3R\3S\3S\3S\3S\7S\u0241\nS\fS\16S\u0244\13S\3S\3S\3S\3"+
		"S\3S\3T\5T\u024c\nT\3T\3T\3T\3T\3U\6U\u0253\nU\rU\16U\u0254\3U\3U\3V\3"+
		"V\3V\3V\3V\3\u0242\2W\3\3\5\4\7\5\t\6\13\7\r\b\17\t\21\n\23\13\25\f\27"+
		"\r\31\16\33\17\35\20\37\21!\22#\23%\24\'\25)\26+\27-\30/\31\61\32\63\33"+
		"\65\34\67\359\36;\37= ?!A\"C#E$G%I&K\'M(O)Q*S+U,W-Y.[/]\60_\61a\62c\63"+
		"e\64g\65i\66k\67m8o9q:s;u<w=y>{?}@\177A\u0081B\u0083C\u0085D\u0087E\u0089"+
		"F\u008bG\u008dH\u008fI\u0091J\u0093K\u0095L\u0097M\u0099N\u009bO\u009d"+
		"P\u009fQ\u00a1\2\u00a3\2\u00a5R\u00a7S\u00a9T\u00abU\3\2\4\4\2C\\c|\4"+
		"\2\13\13\"\"\u0267\2\3\3\2\2\2\2\5\3\2\2\2\2\7\3\2\2\2\2\t\3\2\2\2\2\13"+
		"\3\2\2\2\2\r\3\2\2\2\2\17\3\2\2\2\2\21\3\2\2\2\2\23\3\2\2\2\2\25\3\2\2"+
		"\2\2\27\3\2\2\2\2\31\3\2\2\2\2\33\3\2\2\2\2\35\3\2\2\2\2\37\3\2\2\2\2"+
		"!\3\2\2\2\2#\3\2\2\2\2%\3\2\2\2\2\'\3\2\2\2\2)\3\2\2\2\2+\3\2\2\2\2-\3"+
		"\2\2\2\2/\3\2\2\2\2\61\3\2\2\2\2\63\3\2\2\2\2\65\3\2\2\2\2\67\3\2\2\2"+
		"\29\3\2\2\2\2;\3\2\2\2\2=\3\2\2\2\2?\3\2\2\2\2A\3\2\2\2\2C\3\2\2\2\2E"+
		"\3\2\2\2\2G\3\2\2\2\2I\3\2\2\2\2K\3\2\2\2\2M\3\2\2\2\2O\3\2\2\2\2Q\3\2"+
		"\2\2\2S\3\2\2\2\2U\3\2\2\2\2W\3\2\2\2\2Y\3\2\2\2\2[\3\2\2\2\2]\3\2\2\2"+
		"\2_\3\2\2\2\2a\3\2\2\2\2c\3\2\2\2\2e\3\2\2\2\2g\3\2\2\2\2i\3\2\2\2\2k"+
		"\3\2\2\2\2m\3\2\2\2\2o\3\2\2\2\2q\3\2\2\2\2s\3\2\2\2\2u\3\2\2\2\2w\3\2"+
		"\2\2\2y\3\2\2\2\2{\3\2\2\2\2}\3\2\2\2\2\177\3\2\2\2\2\u0081\3\2\2\2\2"+
		"\u0083\3\2\2\2\2\u0085\3\2\2\2\2\u0087\3\2\2\2\2\u0089\3\2\2\2\2\u008b"+
		"\3\2\2\2\2\u008d\3\2\2\2\2\u008f\3\2\2\2\2\u0091\3\2\2\2\2\u0093\3\2\2"+
		"\2\2\u0095\3\2\2\2\2\u0097\3\2\2\2\2\u0099\3\2\2\2\2\u009b\3\2\2\2\2\u009d"+
		"\3\2\2\2\2\u009f\3\2\2\2\2\u00a5\3\2\2\2\2\u00a7\3\2\2\2\2\u00a9\3\2\2"+
		"\2\2\u00ab\3\2\2\2\3\u00b0\3\2\2\2\5\u00b6\3\2\2\2\7\u00b8\3\2\2\2\t\u00c0"+
		"\3\2\2\2\13\u00c3\3\2\2\2\r\u00c5\3\2\2\2\17\u00c8\3\2\2\2\21\u00ca\3"+
		"\2\2\2\23\u00cc\3\2\2\2\25\u00ce\3\2\2\2\27\u00d0\3\2\2\2\31\u00d2\3\2"+
		"\2\2\33\u00d4\3\2\2\2\35\u00d6\3\2\2\2\37\u00d8\3\2\2\2!\u00da\3\2\2\2"+
		"#\u00dc\3\2\2\2%\u00de\3\2\2\2\'\u00e0\3\2\2\2)\u00e2\3\2\2\2+\u00e4\3"+
		"\2\2\2-\u00e8\3\2\2\2/\u00eb\3\2\2\2\61\u00ef\3\2\2\2\63\u00f7\3\2\2\2"+
		"\65\u00fe\3\2\2\2\67\u0104\3\2\2\29\u0109\3\2\2\2;\u010e\3\2\2\2=\u0113"+
		"\3\2\2\2?\u0116\3\2\2\2A\u011e\3\2\2\2C\u0121\3\2\2\2E\u0126\3\2\2\2G"+
		"\u0129\3\2\2\2I\u012e\3\2\2\2K\u0133\3\2\2\2M\u013c\3\2\2\2O\u0143\3\2"+
		"\2\2Q\u0148\3\2\2\2S\u014e\3\2\2\2U\u0152\3\2\2\2W\u015a\3\2\2\2Y\u015f"+
		"\3\2\2\2[\u0165\3\2\2\2]\u0169\3\2\2\2_\u0171\3\2\2\2a\u0176\3\2\2\2c"+
		"\u017c\3\2\2\2e\u0181\3\2\2\2g\u0187\3\2\2\2i\u0190\3\2\2\2k\u019a\3\2"+
		"\2\2m\u019f\3\2\2\2o\u01a4\3\2\2\2q\u01a9\3\2\2\2s\u01b0\3\2\2\2u\u01b3"+
		"\3\2\2\2w\u01bb\3\2\2\2y\u01c3\3\2\2\2{\u01ca\3\2\2\2}\u01cf\3\2\2\2\177"+
		"\u01d3\3\2\2\2\u0081\u01d9\3\2\2\2\u0083\u01e0\3\2\2\2\u0085\u01e5\3\2"+
		"\2\2\u0087\u01eb\3\2\2\2\u0089\u01f1\3\2\2\2\u008b\u01f6\3\2\2\2\u008d"+
		"\u01fb\3\2\2\2\u008f\u0202\3\2\2\2\u0091\u0209\3\2\2\2\u0093\u0210\3\2"+
		"\2\2\u0095\u0215\3\2\2\2\u0097\u021b\3\2\2\2\u0099\u0220\3\2\2\2\u009b"+
		"\u0225\3\2\2\2\u009d\u022b\3\2\2\2\u009f\u0234\3\2\2\2\u00a1\u0238\3\2"+
		"\2\2\u00a3\u023a\3\2\2\2\u00a5\u023c\3\2\2\2\u00a7\u024b\3\2\2\2\u00a9"+
		"\u0252\3\2\2\2\u00ab\u0258\3\2\2\2\u00ad\u00b1\5\u0097L\2\u00ae\u00b1"+
		"\5\u0099M\2\u00af\u00b1\5\u009bN\2\u00b0\u00ad\3\2\2\2\u00b0\u00ae\3\2"+
		"\2\2\u00b0\u00af\3\2\2\2\u00b1\4\3\2\2\2\u00b2\u00b7\5\u0085C\2\u00b3"+
		"\u00b7\5\u0087D\2\u00b4\u00b7\5\u0089E\2\u00b5\u00b7\5\u008bF\2\u00b6"+
		"\u00b2\3\2\2\2\u00b6\u00b3\3\2\2\2\u00b6\u00b4\3\2\2\2\u00b6\u00b5\3\2"+
		"\2\2\u00b7\6\3\2\2\2\u00b8\u00bd\5\u00a1Q\2\u00b9\u00bc\5\u00a3R\2\u00ba"+
		"\u00bc\5\u00a1Q\2\u00bb\u00b9\3\2\2\2\u00bb\u00ba\3\2\2\2\u00bc\u00bf"+
		"\3\2\2\2\u00bd\u00bb\3\2\2\2\u00bd\u00be\3\2\2\2\u00be\b\3\2\2\2\u00bf"+
		"\u00bd\3\2\2\2\u00c0\u00c1\7c\2\2\u00c1\u00c2\7u\2\2\u00c2\n\3\2\2\2\u00c3"+
		"\u00c4\7-\2\2\u00c4\f\3\2\2\2\u00c5\u00c6\7k\2\2\u00c6\u00c7\7u\2\2\u00c7"+
		"\16\3\2\2\2\u00c8\u00c9\7/\2\2\u00c9\20\3\2\2\2\u00ca\u00cb\7\61\2\2\u00cb"+
		"\22\3\2\2\2\u00cc\u00cd\7,\2\2\u00cd\24\3\2\2\2\u00ce\u00cf\7\'\2\2\u00cf"+
		"\26\3\2\2\2\u00d0\u00d1\7?\2\2\u00d1\30\3\2\2\2\u00d2\u00d3\7@\2\2\u00d3"+
		"\32\3\2\2\2\u00d4\u00d5\7>\2\2\u00d5\34\3\2\2\2\u00d6\u00d7\7*\2\2\u00d7"+
		"\36\3\2\2\2\u00d8\u00d9\7+\2\2\u00d9 \3\2\2\2\u00da\u00db\7.\2\2\u00db"+
		"\"\3\2\2\2\u00dc\u00dd\7=\2\2\u00dd$\3\2\2\2\u00de\u00df\7<\2\2\u00df"+
		"&\3\2\2\2\u00e0\u00e1\7]\2\2\u00e1(\3\2\2\2\u00e2\u00e3\7_\2\2\u00e3*"+
		"\3\2\2\2\u00e4\u00e5\7c\2\2\u00e5\u00e6\7p\2\2\u00e6\u00e7\7f\2\2\u00e7"+
		",\3\2\2\2\u00e8\u00e9\7q\2\2\u00e9\u00ea\7t\2\2\u00ea.\3\2\2\2\u00eb\u00ec"+
		"\7p\2\2\u00ec\u00ed\7q\2\2\u00ed\u00ee\7v\2\2\u00ee\60\3\2\2\2\u00ef\u00f0"+
		"\7f\2\2\u00f0\u00f1\7g\2\2\u00f1\u00f2\7e\2\2\u00f2\u00f3\7n\2\2\u00f3"+
		"\u00f4\7c\2\2\u00f4\u00f5\7t\2\2\u00f5\u00f6\7g\2\2\u00f6\62\3\2\2\2\u00f7"+
		"\u00f8\7t\2\2\u00f8\u00f9\7g\2\2\u00f9\u00fa\7v\2\2\u00fa\u00fb\7c\2\2"+
		"\u00fb\u00fc\7k\2\2\u00fc\u00fd\7p\2\2\u00fd\64\3\2\2\2\u00fe\u00ff\7"+
		"n\2\2\u00ff\u0100\7q\2\2\u0100\u0101\7e\2\2\u0101\u0102\7c\2\2\u0102\u0103"+
		"\7n\2\2\u0103\66\3\2\2\2\u0104\u0105\7y\2\2\u0105\u0106\7j\2\2\u0106\u0107"+
		"\7g\2\2\u0107\u0108\7p\2\2\u01088\3\2\2\2\u0109\u010a\7{\2\2\u010a\u010b"+
		"\7q\2\2\u010b\u010c\7w\2\2\u010c\u010d\7t\2\2\u010d:\3\2\2\2\u010e\u010f"+
		"\7v\2\2\u010f\u0110\7w\2\2\u0110\u0111\7t\2\2\u0111\u0112\7p\2\2\u0112"+
		"<\3\2\2\2\u0113\u0114\7d\2\2\u0114\u0115\7{\2\2\u0115>\3\2\2\2\u0116\u0117"+
		"\7f\2\2\u0117\u0118\7g\2\2\u0118\u0119\7h\2\2\u0119\u011a\7c\2\2\u011a"+
		"\u011b\7w\2\2\u011b\u011c\7n\2\2\u011c\u011d\7v\2\2\u011d@\3\2\2\2\u011e"+
		"\u011f\7f\2\2\u011f\u0120\7q\2\2\u0120B\3\2\2\2\u0121\u0122\7f\2\2\u0122"+
		"\u0123\7q\2\2\u0123\u0124\7p\2\2\u0124\u0125\7g\2\2\u0125D\3\2\2\2\u0126"+
		"\u0127\7k\2\2\u0127\u0128\7h\2\2\u0128F\3\2\2\2\u0129\u012a\7v\2\2\u012a"+
		"\u012b\7j\2\2\u012b\u012c\7g\2\2\u012c\u012d\7p\2\2\u012dH\3\2\2\2\u012e"+
		"\u012f\7g\2\2\u012f\u0130\7n\2\2\u0130\u0131\7u\2\2\u0131\u0132\7g\2\2"+
		"\u0132J\3\2\2\2\u0133\u0134\7h\2\2\u0134\u0135\7w\2\2\u0135\u0136\7p\2"+
		"\2\u0136\u0137\7e\2\2\u0137\u0138\7v\2\2\u0138\u0139\7k\2\2\u0139\u013a"+
		"\7q\2\2\u013a\u013b\7p\2\2\u013bL\3\2\2\2\u013c\u013d\7k\2\2\u013d\u013e"+
		"\7o\2\2\u013e\u013f\7r\2\2\u013f\u0140\7q\2\2\u0140\u0141\7t\2\2\u0141"+
		"\u0142\7v\2\2\u0142N\3\2\2\2\u0143\u0144\7o\2\2\u0144\u0145\7q\2\2\u0145"+
		"\u0146\7x\2\2\u0146\u0147\7g\2\2\u0147P\3\2\2\2\u0148\u0149\7u\2\2\u0149"+
		"\u014a\7j\2\2\u014a\u014b\7q\2\2\u014b\u014c\7q\2\2\u014c\u014d\7v\2\2"+
		"\u014dR\3\2\2\2\u014e\u014f\7w\2\2\u014f\u0150\7u\2\2\u0150\u0151\7g\2"+
		"\2\u0151T\3\2\2\2\u0152\u0153\7e\2\2\u0153\u0154\7q\2\2\u0154\u0155\7"+
		"o\2\2\u0155\u0156\7r\2\2\u0156\u0157\7w\2\2\u0157\u0158\7v\2\2\u0158\u0159"+
		"\7g\2\2\u0159V\3\2\2\2\u015a\u015b\7p\2\2\u015b\u015c\7g\2\2\u015c\u015d"+
		"\7z\2\2\u015d\u015e\7v\2\2\u015eX\3\2\2\2\u015f\u0160\7y\2\2\u0160\u0161"+
		"\7j\2\2\u0161\u0162\7k\2\2\u0162\u0163\7n\2\2\u0163\u0164\7g\2\2\u0164"+
		"Z\3\2\2\2\u0165\u0166\7u\2\2\u0166\u0167\7g\2\2\u0167\u0168\7v\2\2\u0168"+
		"\\\3\2\2\2\u0169\u016a\7p\2\2\u016a\u016b\7q\2\2\u016b\u016c\7v\2\2\u016c"+
		"\u016d\7j\2\2\u016d\u016e\7k\2\2\u016e\u016f\7p\2\2\u016f\u0170\7i\2\2"+
		"\u0170^\3\2\2\2\u0171\u0172\7v\2\2\u0172\u0173\7t\2\2\u0173\u0174\7w\2"+
		"\2\u0174\u0175\7g\2\2\u0175`\3\2\2\2\u0176\u0177\7h\2\2\u0177\u0178\7"+
		"c\2\2\u0178\u0179\7n\2\2\u0179\u017a\7u\2\2\u017a\u017b\7g\2\2\u017bb"+
		"\3\2\2\2\u017c\u017d\7u\2\2\u017d\u017e\7m\2\2\u017e\u017f\7k\2\2\u017f"+
		"\u0180\7r\2\2\u0180d\3\2\2\2\u0181\u0182\7e\2\2\u0182\u0183\7q\2\2\u0183"+
		"\u0184\7w\2\2\u0184\u0185\7p\2\2\u0185\u0186\7v\2\2\u0186f\3\2\2\2\u0187"+
		"\u0188\7n\2\2\u0188\u0189\7c\2\2\u0189\u018a\7v\2\2\u018a\u018b\7k\2\2"+
		"\u018b\u018c\7v\2\2\u018c\u018d\7w\2\2\u018d\u018e\7f\2\2\u018e\u018f"+
		"\7g\2\2\u018fh\3\2\2\2\u0190\u0191\7n\2\2\u0191\u0192\7q\2\2\u0192\u0193"+
		"\7p\2\2\u0193\u0194\7i\2\2\u0194\u0195\7k\2\2\u0195\u0196\7v\2\2\u0196"+
		"\u0197\7w\2\2\u0197\u0198\7f\2\2\u0198\u0199\7g\2\2\u0199j\3\2\2\2\u019a"+
		"\u019b\7i\2\2\u019b\u019c\7t\2\2\u019c\u019d\7k\2\2\u019d\u019e\7f\2\2"+
		"\u019el\3\2\2\2\u019f\u01a0\7u\2\2\u01a0\u01a1\7k\2\2\u01a1\u01a2\7|\2"+
		"\2\u01a2\u01a3\7g\2\2\u01a3n\3\2\2\2\u01a4\u01a5\7n\2\2\u01a5\u01a6\7"+
		"k\2\2\u01a6\u01a7\7h\2\2\u01a7\u01a8\7g\2\2\u01a8p\3\2\2\2\u01a9\u01aa"+
		"\7p\2\2\u01aa\u01ab\7g\2\2\u01ab\u01ac\7c\2\2\u01ac\u01ad\7t\2\2\u01ad"+
		"\u01ae\7d\2\2\u01ae\u01af\7{\2\2\u01afr\3\2\2\2\u01b0\u01b1\7v\2\2\u01b1"+
		"\u01b2\7q\2\2\u01b2t\3\2\2\2\u01b3\u01b4\7k\2\2\u01b4\u01b5\7p\2\2\u01b5"+
		"\u01b6\7v\2\2\u01b6\u01b7\7g\2\2\u01b7\u01b8\7i\2\2\u01b8\u01b9\7g\2\2"+
		"\u01b9\u01ba\7t\2\2\u01bav\3\2\2\2\u01bb\u01bc\7d\2\2\u01bc\u01bd\7q\2"+
		"\2\u01bd\u01be\7q\2\2\u01be\u01bf\7n\2\2\u01bf\u01c0\7g\2\2\u01c0\u01c1"+
		"\7c\2\2\u01c1\u01c2\7p\2\2\u01c2x\3\2\2\2\u01c3\u01c4\7u\2\2\u01c4\u01c5"+
		"\7s\2\2\u01c5\u01c6\7w\2\2\u01c6\u01c7\7c\2\2\u01c7\u01c8\7t\2\2\u01c8"+
		"\u01c9\7g\2\2\u01c9z\3\2\2\2\u01ca\u01cb\7x\2\2\u01cb\u01cc\7q\2\2\u01cc"+
		"\u01cd\7k\2\2\u01cd\u01ce\7f\2\2\u01ce|\3\2\2\2\u01cf\u01d0\7o\2\2\u01d0"+
		"\u01d1\7c\2\2\u01d1\u01d2\7r\2\2\u01d2~\3\2\2\2\u01d3\u01d4\7t\2\2\u01d4"+
		"\u01d5\7c\2\2\u01d5\u01d6\7f\2\2\u01d6\u01d7\7k\2\2\u01d7\u01d8\7q\2\2"+
		"\u01d8\u0080\3\2\2\2\u01d9\u01da\7h\2\2\u01da\u01db\7t\2\2\u01db\u01dc"+
		"\7w\2\2\u01dc\u01dd\7k\2\2\u01dd\u01de\7v\2\2\u01de\u01df\7u\2\2\u01df"+
		"\u0082\3\2\2\2\u01e0\u01e1\7u\2\2\u01e1\u01e2\7q\2\2\u01e2\u01e3\7f\2"+
		"\2\u01e3\u01e4\7c\2\2\u01e4\u0084\3\2\2\2\u01e5\u01e6\7p\2\2\u01e6\u01e7"+
		"\7q\2\2\u01e7\u01e8\7t\2\2\u01e8\u01e9\7v\2\2\u01e9\u01ea\7j\2\2\u01ea"+
		"\u0086\3\2\2\2\u01eb\u01ec\7u\2\2\u01ec\u01ed\7q\2\2\u01ed\u01ee\7w\2"+
		"\2\u01ee\u01ef\7v\2\2\u01ef\u01f0\7j\2\2\u01f0\u0088\3\2\2\2\u01f1\u01f2"+
		"\7g\2\2\u01f2\u01f3\7c\2\2\u01f3\u01f4\7u\2\2\u01f4\u01f5\7v\2\2\u01f5"+
		"\u008a\3\2\2\2\u01f6\u01f7\7y\2\2\u01f7\u01f8\7g\2\2\u01f8\u01f9\7u\2"+
		"\2\u01f9\u01fa\7v\2\2\u01fa\u008c\3\2\2\2\u01fb\u01fc\7|\2\2\u01fc\u01fd"+
		"\7q\2\2\u01fd\u01fe\7o\2\2\u01fe\u01ff\7d\2\2\u01ff\u0200\7k\2\2\u0200"+
		"\u0201\7g\2\2\u0201\u008e\3\2\2\2\u0202\u0203\7r\2\2\u0203\u0204\7n\2"+
		"\2\u0204\u0205\7c\2\2\u0205\u0206\7{\2\2\u0206\u0207\7g\2\2\u0207\u0208"+
		"\7t\2\2\u0208\u0090\3\2\2\2\u0209\u020a\7g\2\2\u020a\u020b\7p\2\2\u020b"+
		"\u020c\7p\2\2\u020c\u020d\7g\2\2\u020d\u020e\7o\2\2\u020e\u020f\7k\2\2"+
		"\u020f\u0092\3\2\2\2\u0210\u0211\7c\2\2\u0211\u0212\7o\2\2\u0212\u0213"+
		"\7o\2\2\u0213\u0214\7q\2\2\u0214\u0094\3\2\2\2\u0215\u0216\7i\2\2\u0216"+
		"\u0217\7t\2\2\u0217\u0218\7c\2\2\u0218\u0219\7c\2\2\u0219\u021a\7n\2\2"+
		"\u021a\u0096\3\2\2\2\u021b\u021c\7f\2\2\u021c\u021d\7k\2\2\u021d\u021e"+
		"\7t\2\2\u021e\u021f\7v\2\2\u021f\u0098\3\2\2\2\u0220\u0221\7t\2\2\u0221"+
		"\u0222\7q\2\2\u0222\u0223\7e\2\2\u0223\u0224\7m\2\2\u0224\u009a\3\2\2"+
		"\2\u0225\u0226\7x\2\2\u0226\u0227\7k\2\2\u0227\u0228\7p\2\2\u0228\u0229"+
		"\7g\2\2\u0229\u022a\7u\2\2\u022a\u009c\3\2\2\2\u022b\u0230\5\u00a1Q\2"+
		"\u022c\u022f\5\u00a1Q\2\u022d\u022f\5\u00a3R\2\u022e\u022c\3\2\2\2\u022e"+
		"\u022d\3\2\2\2\u022f\u0232\3\2\2\2\u0230\u022e\3\2\2\2\u0230\u0231\3\2"+
		"\2\2\u0231\u009e\3\2\2\2\u0232\u0230\3\2\2\2\u0233\u0235\5\u00a3R\2\u0234"+
		"\u0233\3\2\2\2\u0235\u0236\3\2\2\2\u0236\u0234\3\2\2\2\u0236\u0237\3\2"+
		"\2\2\u0237\u00a0\3\2\2\2\u0238\u0239\t\2\2\2\u0239\u00a2\3\2\2\2\u023a"+
		"\u023b\4\62;\2\u023b\u00a4\3\2\2\2\u023c\u023d\7\61\2\2\u023d\u023e\7"+
		",\2\2\u023e\u0242\3\2\2\2\u023f\u0241\13\2\2\2\u0240\u023f\3\2\2\2\u0241"+
		"\u0244\3\2\2\2\u0242\u0243\3\2\2\2\u0242\u0240\3\2\2\2\u0243\u0245\3\2"+
		"\2\2\u0244\u0242\3\2\2\2\u0245\u0246\7,\2\2\u0246\u0247\7\61\2\2\u0247"+
		"\u0248\3\2\2\2\u0248\u0249\bS\2\2\u0249\u00a6\3\2\2\2\u024a\u024c\7\17"+
		"\2\2\u024b\u024a\3\2\2\2\u024b\u024c\3\2\2\2\u024c\u024d\3\2\2\2\u024d"+
		"\u024e\7\f\2\2\u024e\u024f\3\2\2\2\u024f\u0250\bT\2\2\u0250\u00a8\3\2"+
		"\2\2\u0251\u0253\t\3\2\2\u0252\u0251\3\2\2\2\u0253\u0254\3\2\2\2\u0254"+
		"\u0252\3\2\2\2\u0254\u0255\3\2\2\2\u0255\u0256\3\2\2\2\u0256\u0257\bU"+
		"\2\2\u0257\u00aa\3\2\2\2\u0258\u0259\7\60\2\2\u0259\u025a\7y\2\2\u025a"+
		"\u025b\7n\2\2\u025b\u025c\7f\2\2\u025c\u00ac\3\2\2\2\r\2\u00b0\u00b6\u00bb"+
		"\u00bd\u022e\u0230\u0236\u0242\u024b\u0254\3\b\2\2";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}