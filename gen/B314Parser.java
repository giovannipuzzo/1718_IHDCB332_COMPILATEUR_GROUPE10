// Generated from /Users/giovannipuzzo/Library/Mobile Documents/com~apple~CloudDocs/Informatique/UNIVERSITE DE NAMUR/UES/Théorie des langages ; Syntaxe et sémantique/Projet(2ème quad.)/1718_IHDCB332_COMPILATEUR_GROUPE10/src/main/antlr4/be/unamur/info/b314/compiler/B314.g4 by ANTLR 4.7
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast"})
public class B314Parser extends Parser {
	static { RuntimeMetaData.checkVersion("4.7", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		DECLARE=1, AND=2, RETAIN=3, SEMICOLON=4, WHEN=5, YOUR=6, TURN=7, BY=8, 
		DEFAULT=9, DO=10, DONE=11, ARENA=12, AS=13, SQUARE=14, LBRACKET=15, POSITIVE=16, 
		COMMA=17, RBRACKET=18, SKIP=19, IF=20, THEN=21, ELSE=22, WHILE=23, NOINSTR=24, 
		NEXT=25, COMPUTE=26, SET=27, TO=28, LOCAL=29, BOOLEAN=30, INTEGER=31, 
		ID=32, LPAREN=33, RPAREN=34, MINUS=35, LATITUDE=36, LONGITUDE=37, GRID=38, 
		SIZE=39, AMMO=40, COUNT=41, LIFE=42, PLUS=43, MULTI=44, DIVISION=45, MODULO=46, 
		OR=47, LESSTHAN=48, GREATERTHAN=49, EQUALS=50, TRUE=51, FALSE=52, ENNEMI=53, 
		IS=54, GRAAL=55, NOT=56, NEARBY=57, ZOMBIE=58, PLAYER=59, DIRT=60, ROCK=61, 
		VINES=62, MOVE=63, SHOOT=64, USE=65, NOTHING=66, MAP=67, RADIO=68, FRUITS=69, 
		SODA=70, NORTH=71, SOUTH=72, EAST=73, WEST=74, FUNCTION=75, COLON=76, 
		VOID=77, RETURN=78, IMPORT=79, EXTENSION=80;
	public static final int
		RULE_b314 = 0, RULE_b314World = 1, RULE_declareArena = 2, RULE_importFile = 3, 
		RULE_worldInstruction = 4, RULE_ifInstr = 5, RULE_whileInstr = 6, RULE_ifInstrWorld = 7, 
		RULE_whileInstrWorld = 8, RULE_instruction = 9, RULE_computeExpr = 10, 
		RULE_popWorld = 11, RULE_setVariable = 12, RULE_b314Strategy = 13, RULE_clauseDefault = 14, 
		RULE_clauseWhen = 15, RULE_instrBloc = 16, RULE_type = 17, RULE_scalar = 18, 
		RULE_primitive = 19, RULE_array = 20, RULE_varDecl = 21, RULE_exprDFuncVar = 22, 
		RULE_exprD = 23, RULE_exprEnt = 24, RULE_operation = 25, RULE_operator = 26, 
		RULE_exprBool = 27, RULE_exprCase = 28, RULE_content = 29, RULE_rcase = 30, 
		RULE_exprG = 31, RULE_action = 32, RULE_usable = 33, RULE_direction = 34, 
		RULE_varFuncDecl = 35, RULE_fctDecl = 36, RULE_impDecl = 37, RULE_fileDecl = 38, 
		RULE_fileName = 39;
	public static final String[] ruleNames = {
		"b314", "b314World", "declareArena", "importFile", "worldInstruction", 
		"ifInstr", "whileInstr", "ifInstrWorld", "whileInstrWorld", "instruction", 
		"computeExpr", "popWorld", "setVariable", "b314Strategy", "clauseDefault", 
		"clauseWhen", "instrBloc", "type", "scalar", "primitive", "array", "varDecl", 
		"exprDFuncVar", "exprD", "exprEnt", "operation", "operator", "exprBool", 
		"exprCase", "content", "rcase", "exprG", "action", "usable", "direction", 
		"varFuncDecl", "fctDecl", "impDecl", "fileDecl", "fileName"
	};

	private static final String[] _LITERAL_NAMES = {
	};
	private static final String[] _SYMBOLIC_NAMES = {
		null, "DECLARE", "AND", "RETAIN", "SEMICOLON", "WHEN", "YOUR", "TURN", 
		"BY", "DEFAULT", "DO", "DONE", "ARENA", "AS", "SQUARE", "LBRACKET", "POSITIVE", 
		"COMMA", "RBRACKET", "SKIP", "IF", "THEN", "ELSE", "WHILE", "NOINSTR", 
		"NEXT", "COMPUTE", "SET", "TO", "LOCAL", "BOOLEAN", "INTEGER", "ID", "LPAREN", 
		"RPAREN", "MINUS", "LATITUDE", "LONGITUDE", "GRID", "SIZE", "AMMO", "COUNT", 
		"LIFE", "PLUS", "MULTI", "DIVISION", "MODULO", "OR", "LESSTHAN", "GREATERTHAN", 
		"EQUALS", "TRUE", "FALSE", "ENNEMI", "IS", "GRAAL", "NOT", "NEARBY", "ZOMBIE", 
		"PLAYER", "DIRT", "ROCK", "VINES", "MOVE", "SHOOT", "USE", "NOTHING", 
		"MAP", "RADIO", "FRUITS", "SODA", "NORTH", "SOUTH", "EAST", "WEST", "FUNCTION", 
		"COLON", "VOID", "RETURN", "IMPORT", "EXTENSION"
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

	@Override
	public String getGrammarFileName() { return "B314.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public B314Parser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}
	public static class B314Context extends ParserRuleContext {
		public B314Context(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_b314; }
	 
		public B314Context() { }
		public void copyFrom(B314Context ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class ImportContext extends B314Context {
		public ImportFileContext importFile() {
			return getRuleContext(ImportFileContext.class,0);
		}
		public ImportContext(B314Context ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterImport(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitImport(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitImport(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class StrategyContext extends B314Context {
		public B314StrategyContext b314Strategy() {
			return getRuleContext(B314StrategyContext.class,0);
		}
		public StrategyContext(B314Context ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterStrategy(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitStrategy(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitStrategy(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class WorldContext extends B314Context {
		public B314WorldContext b314World() {
			return getRuleContext(B314WorldContext.class,0);
		}
		public WorldContext(B314Context ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterWorld(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitWorld(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitWorld(this);
			else return visitor.visitChildren(this);
		}
	}

	public final B314Context b314() throws RecognitionException {
		B314Context _localctx = new B314Context(_ctx, getState());
		enterRule(_localctx, 0, RULE_b314);
		try {
			setState(83);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,0,_ctx) ) {
			case 1:
				_localctx = new StrategyContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(80);
				b314Strategy();
				}
				break;
			case 2:
				_localctx = new WorldContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(81);
				b314World();
				}
				break;
			case 3:
				_localctx = new ImportContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(82);
				importFile();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class B314WorldContext extends ParserRuleContext {
		public TerminalNode DECLARE() { return getToken(B314Parser.DECLARE, 0); }
		public TerminalNode AND() { return getToken(B314Parser.AND, 0); }
		public TerminalNode RETAIN() { return getToken(B314Parser.RETAIN, 0); }
		public DeclareArenaContext declareArena() {
			return getRuleContext(DeclareArenaContext.class,0);
		}
		public TerminalNode BY() { return getToken(B314Parser.BY, 0); }
		public TerminalNode DEFAULT() { return getToken(B314Parser.DEFAULT, 0); }
		public TerminalNode DO() { return getToken(B314Parser.DO, 0); }
		public TerminalNode DONE() { return getToken(B314Parser.DONE, 0); }
		public TerminalNode EOF() { return getToken(B314Parser.EOF, 0); }
		public List<VarDeclContext> varDecl() {
			return getRuleContexts(VarDeclContext.class);
		}
		public VarDeclContext varDecl(int i) {
			return getRuleContext(VarDeclContext.class,i);
		}
		public List<TerminalNode> SEMICOLON() { return getTokens(B314Parser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(B314Parser.SEMICOLON, i);
		}
		public List<FctDeclContext> fctDecl() {
			return getRuleContexts(FctDeclContext.class);
		}
		public FctDeclContext fctDecl(int i) {
			return getRuleContext(FctDeclContext.class,i);
		}
		public TerminalNode WHEN() { return getToken(B314Parser.WHEN, 0); }
		public TerminalNode YOUR() { return getToken(B314Parser.YOUR, 0); }
		public TerminalNode TURN() { return getToken(B314Parser.TURN, 0); }
		public List<WorldInstructionContext> worldInstruction() {
			return getRuleContexts(WorldInstructionContext.class);
		}
		public WorldInstructionContext worldInstruction(int i) {
			return getRuleContext(WorldInstructionContext.class,i);
		}
		public B314WorldContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_b314World; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterB314World(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitB314World(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitB314World(this);
			else return visitor.visitChildren(this);
		}
	}

	public final B314WorldContext b314World() throws RecognitionException {
		B314WorldContext _localctx = new B314WorldContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_b314World);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(85);
			match(DECLARE);
			setState(86);
			match(AND);
			setState(87);
			match(RETAIN);
			setState(94);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==ID) {
				{
				setState(92);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,1,_ctx) ) {
				case 1:
					{
					setState(88);
					varDecl();
					setState(89);
					match(SEMICOLON);
					}
					break;
				case 2:
					{
					setState(91);
					fctDecl();
					}
					break;
				}
				}
				setState(96);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(97);
			declareArena();
			setState(104);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==ID) {
				{
				setState(102);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
				case 1:
					{
					setState(98);
					varDecl();
					setState(99);
					match(SEMICOLON);
					}
					break;
				case 2:
					{
					setState(101);
					fctDecl();
					}
					break;
				}
				}
				setState(106);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(110);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==WHEN) {
				{
				setState(107);
				match(WHEN);
				setState(108);
				match(YOUR);
				setState(109);
				match(TURN);
				}
			}

			setState(112);
			match(BY);
			setState(113);
			match(DEFAULT);
			setState(114);
			match(DO);
			setState(116); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(115);
				worldInstruction();
				}
				}
				setState(118); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << SKIP) | (1L << IF) | (1L << WHILE) | (1L << SET))) != 0) );
			setState(120);
			match(DONE);
			setState(121);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class DeclareArenaContext extends ParserRuleContext {
		public TerminalNode ARENA() { return getToken(B314Parser.ARENA, 0); }
		public TerminalNode AS() { return getToken(B314Parser.AS, 0); }
		public TerminalNode SQUARE() { return getToken(B314Parser.SQUARE, 0); }
		public TerminalNode LBRACKET() { return getToken(B314Parser.LBRACKET, 0); }
		public List<TerminalNode> POSITIVE() { return getTokens(B314Parser.POSITIVE); }
		public TerminalNode POSITIVE(int i) {
			return getToken(B314Parser.POSITIVE, i);
		}
		public TerminalNode COMMA() { return getToken(B314Parser.COMMA, 0); }
		public TerminalNode RBRACKET() { return getToken(B314Parser.RBRACKET, 0); }
		public TerminalNode SEMICOLON() { return getToken(B314Parser.SEMICOLON, 0); }
		public DeclareArenaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declareArena; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterDeclareArena(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitDeclareArena(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitDeclareArena(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclareArenaContext declareArena() throws RecognitionException {
		DeclareArenaContext _localctx = new DeclareArenaContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_declareArena);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(123);
			match(ARENA);
			setState(124);
			match(AS);
			setState(125);
			match(SQUARE);
			setState(126);
			match(LBRACKET);
			setState(127);
			match(POSITIVE);
			setState(128);
			match(COMMA);
			setState(129);
			match(POSITIVE);
			setState(130);
			match(RBRACKET);
			setState(131);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class ImportFileContext extends ParserRuleContext {
		public TerminalNode DECLARE() { return getToken(B314Parser.DECLARE, 0); }
		public TerminalNode AND() { return getToken(B314Parser.AND, 0); }
		public TerminalNode RETAIN() { return getToken(B314Parser.RETAIN, 0); }
		public TerminalNode EOF() { return getToken(B314Parser.EOF, 0); }
		public List<VarDeclContext> varDecl() {
			return getRuleContexts(VarDeclContext.class);
		}
		public VarDeclContext varDecl(int i) {
			return getRuleContext(VarDeclContext.class,i);
		}
		public List<TerminalNode> SEMICOLON() { return getTokens(B314Parser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(B314Parser.SEMICOLON, i);
		}
		public List<FctDeclContext> fctDecl() {
			return getRuleContexts(FctDeclContext.class);
		}
		public FctDeclContext fctDecl(int i) {
			return getRuleContext(FctDeclContext.class,i);
		}
		public ImportFileContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importFile; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterImportFile(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitImportFile(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitImportFile(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportFileContext importFile() throws RecognitionException {
		ImportFileContext _localctx = new ImportFileContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_importFile);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(133);
			match(DECLARE);
			setState(134);
			match(AND);
			setState(135);
			match(RETAIN);
			setState(140); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				setState(140);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,7,_ctx) ) {
				case 1:
					{
					setState(136);
					varDecl();
					setState(137);
					match(SEMICOLON);
					}
					break;
				case 2:
					{
					setState(139);
					fctDecl();
					}
					break;
				}
				}
				setState(142); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==ID );
			setState(144);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class WorldInstructionContext extends ParserRuleContext {
		public IfInstrWorldContext ifInstrWorld() {
			return getRuleContext(IfInstrWorldContext.class,0);
		}
		public WhileInstrWorldContext whileInstrWorld() {
			return getRuleContext(WhileInstrWorldContext.class,0);
		}
		public PopWorldContext popWorld() {
			return getRuleContext(PopWorldContext.class,0);
		}
		public SetVariableContext setVariable() {
			return getRuleContext(SetVariableContext.class,0);
		}
		public TerminalNode SKIP() { return getToken(B314Parser.SKIP, 0); }
		public WorldInstructionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_worldInstruction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterWorldInstruction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitWorldInstruction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitWorldInstruction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WorldInstructionContext worldInstruction() throws RecognitionException {
		WorldInstructionContext _localctx = new WorldInstructionContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_worldInstruction);
		try {
			setState(151);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,9,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(146);
				ifInstrWorld();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(147);
				whileInstrWorld();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(148);
				popWorld();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(149);
				setVariable();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(150);
				match(SKIP);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class IfInstrContext extends ParserRuleContext {
		public TerminalNode IF() { return getToken(B314Parser.IF, 0); }
		public ExprDContext exprD() {
			return getRuleContext(ExprDContext.class,0);
		}
		public TerminalNode THEN() { return getToken(B314Parser.THEN, 0); }
		public TerminalNode DONE() { return getToken(B314Parser.DONE, 0); }
		public List<InstructionContext> instruction() {
			return getRuleContexts(InstructionContext.class);
		}
		public InstructionContext instruction(int i) {
			return getRuleContext(InstructionContext.class,i);
		}
		public TerminalNode ELSE() { return getToken(B314Parser.ELSE, 0); }
		public IfInstrContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifInstr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterIfInstr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitIfInstr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitIfInstr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IfInstrContext ifInstr() throws RecognitionException {
		IfInstrContext _localctx = new IfInstrContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_ifInstr);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(153);
			match(IF);
			setState(154);
			exprD();
			setState(155);
			match(THEN);
			setState(157); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(156);
				instruction();
				}
				}
				setState(159); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << IF) | (1L << WHILE) | (1L << NOINSTR) | (1L << NEXT) | (1L << COMPUTE) | (1L << SET))) != 0) );
			setState(167);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ELSE) {
				{
				setState(161);
				match(ELSE);
				setState(163); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(162);
					instruction();
					}
					}
					setState(165); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << IF) | (1L << WHILE) | (1L << NOINSTR) | (1L << NEXT) | (1L << COMPUTE) | (1L << SET))) != 0) );
				}
			}

			setState(169);
			match(DONE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class WhileInstrContext extends ParserRuleContext {
		public TerminalNode WHILE() { return getToken(B314Parser.WHILE, 0); }
		public ExprDContext exprD() {
			return getRuleContext(ExprDContext.class,0);
		}
		public TerminalNode DO() { return getToken(B314Parser.DO, 0); }
		public TerminalNode DONE() { return getToken(B314Parser.DONE, 0); }
		public List<InstructionContext> instruction() {
			return getRuleContexts(InstructionContext.class);
		}
		public InstructionContext instruction(int i) {
			return getRuleContext(InstructionContext.class,i);
		}
		public WhileInstrContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whileInstr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterWhileInstr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitWhileInstr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitWhileInstr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WhileInstrContext whileInstr() throws RecognitionException {
		WhileInstrContext _localctx = new WhileInstrContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_whileInstr);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(171);
			match(WHILE);
			setState(172);
			exprD();
			setState(173);
			match(DO);
			setState(175); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(174);
				instruction();
				}
				}
				setState(177); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << IF) | (1L << WHILE) | (1L << NOINSTR) | (1L << NEXT) | (1L << COMPUTE) | (1L << SET))) != 0) );
			setState(179);
			match(DONE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class IfInstrWorldContext extends ParserRuleContext {
		public TerminalNode IF() { return getToken(B314Parser.IF, 0); }
		public ExprDContext exprD() {
			return getRuleContext(ExprDContext.class,0);
		}
		public TerminalNode THEN() { return getToken(B314Parser.THEN, 0); }
		public TerminalNode DONE() { return getToken(B314Parser.DONE, 0); }
		public List<WorldInstructionContext> worldInstruction() {
			return getRuleContexts(WorldInstructionContext.class);
		}
		public WorldInstructionContext worldInstruction(int i) {
			return getRuleContext(WorldInstructionContext.class,i);
		}
		public TerminalNode ELSE() { return getToken(B314Parser.ELSE, 0); }
		public IfInstrWorldContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifInstrWorld; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterIfInstrWorld(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitIfInstrWorld(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitIfInstrWorld(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IfInstrWorldContext ifInstrWorld() throws RecognitionException {
		IfInstrWorldContext _localctx = new IfInstrWorldContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_ifInstrWorld);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(181);
			match(IF);
			setState(182);
			exprD();
			setState(183);
			match(THEN);
			setState(185); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(184);
				worldInstruction();
				}
				}
				setState(187); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << SKIP) | (1L << IF) | (1L << WHILE) | (1L << SET))) != 0) );
			setState(195);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ELSE) {
				{
				setState(189);
				match(ELSE);
				setState(191); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(190);
					worldInstruction();
					}
					}
					setState(193); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << SKIP) | (1L << IF) | (1L << WHILE) | (1L << SET))) != 0) );
				}
			}

			setState(197);
			match(DONE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class WhileInstrWorldContext extends ParserRuleContext {
		public TerminalNode WHILE() { return getToken(B314Parser.WHILE, 0); }
		public ExprDContext exprD() {
			return getRuleContext(ExprDContext.class,0);
		}
		public TerminalNode DO() { return getToken(B314Parser.DO, 0); }
		public TerminalNode DONE() { return getToken(B314Parser.DONE, 0); }
		public List<WorldInstructionContext> worldInstruction() {
			return getRuleContexts(WorldInstructionContext.class);
		}
		public WorldInstructionContext worldInstruction(int i) {
			return getRuleContext(WorldInstructionContext.class,i);
		}
		public WhileInstrWorldContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whileInstrWorld; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterWhileInstrWorld(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitWhileInstrWorld(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitWhileInstrWorld(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WhileInstrWorldContext whileInstrWorld() throws RecognitionException {
		WhileInstrWorldContext _localctx = new WhileInstrWorldContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_whileInstrWorld);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(199);
			match(WHILE);
			setState(200);
			exprD();
			setState(201);
			match(DO);
			setState(203); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(202);
				worldInstruction();
				}
				}
				setState(205); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << SKIP) | (1L << IF) | (1L << WHILE) | (1L << SET))) != 0) );
			setState(207);
			match(DONE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class InstructionContext extends ParserRuleContext {
		public TerminalNode NOINSTR() { return getToken(B314Parser.NOINSTR, 0); }
		public IfInstrContext ifInstr() {
			return getRuleContext(IfInstrContext.class,0);
		}
		public WhileInstrContext whileInstr() {
			return getRuleContext(WhileInstrContext.class,0);
		}
		public SetVariableContext setVariable() {
			return getRuleContext(SetVariableContext.class,0);
		}
		public TerminalNode NEXT() { return getToken(B314Parser.NEXT, 0); }
		public ActionContext action() {
			return getRuleContext(ActionContext.class,0);
		}
		public ComputeExprContext computeExpr() {
			return getRuleContext(ComputeExprContext.class,0);
		}
		public InstructionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_instruction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterInstruction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitInstruction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitInstruction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InstructionContext instruction() throws RecognitionException {
		InstructionContext _localctx = new InstructionContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_instruction);
		try {
			setState(216);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NOINSTR:
				enterOuterAlt(_localctx, 1);
				{
				setState(209);
				match(NOINSTR);
				}
				break;
			case IF:
				enterOuterAlt(_localctx, 2);
				{
				setState(210);
				ifInstr();
				}
				break;
			case WHILE:
				enterOuterAlt(_localctx, 3);
				{
				setState(211);
				whileInstr();
				}
				break;
			case SET:
				enterOuterAlt(_localctx, 4);
				{
				setState(212);
				setVariable();
				}
				break;
			case NEXT:
				enterOuterAlt(_localctx, 5);
				{
				setState(213);
				match(NEXT);
				setState(214);
				action();
				}
				break;
			case COMPUTE:
				enterOuterAlt(_localctx, 6);
				{
				setState(215);
				computeExpr();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class ComputeExprContext extends ParserRuleContext {
		public TerminalNode COMPUTE() { return getToken(B314Parser.COMPUTE, 0); }
		public ExprDContext exprD() {
			return getRuleContext(ExprDContext.class,0);
		}
		public ComputeExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_computeExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterComputeExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitComputeExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitComputeExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComputeExprContext computeExpr() throws RecognitionException {
		ComputeExprContext _localctx = new ComputeExprContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_computeExpr);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(218);
			match(COMPUTE);
			setState(219);
			exprD();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class PopWorldContext extends ParserRuleContext {
		public PopWorldContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_popWorld; }
	 
		public PopWorldContext() { }
		public void copyFrom(PopWorldContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class NameOfPopWorldContext extends PopWorldContext {
		public TerminalNode SET() { return getToken(B314Parser.SET, 0); }
		public TerminalNode ARENA() { return getToken(B314Parser.ARENA, 0); }
		public TerminalNode LBRACKET() { return getToken(B314Parser.LBRACKET, 0); }
		public List<ExprDContext> exprD() {
			return getRuleContexts(ExprDContext.class);
		}
		public ExprDContext exprD(int i) {
			return getRuleContext(ExprDContext.class,i);
		}
		public TerminalNode COMMA() { return getToken(B314Parser.COMMA, 0); }
		public TerminalNode RBRACKET() { return getToken(B314Parser.RBRACKET, 0); }
		public TerminalNode TO() { return getToken(B314Parser.TO, 0); }
		public ContentContext content() {
			return getRuleContext(ContentContext.class,0);
		}
		public NameOfPopWorldContext(PopWorldContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfPopWorld(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfPopWorld(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfPopWorld(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PopWorldContext popWorld() throws RecognitionException {
		PopWorldContext _localctx = new PopWorldContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_popWorld);
		try {
			_localctx = new NameOfPopWorldContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(221);
			match(SET);
			setState(222);
			match(ARENA);
			setState(223);
			match(LBRACKET);
			setState(224);
			exprD();
			setState(225);
			match(COMMA);
			setState(226);
			exprD();
			setState(227);
			match(RBRACKET);
			setState(228);
			match(TO);
			setState(229);
			content();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class SetVariableContext extends ParserRuleContext {
		public SetVariableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_setVariable; }
	 
		public SetVariableContext() { }
		public void copyFrom(SetVariableContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class NameOfSetContext extends SetVariableContext {
		public TerminalNode SET() { return getToken(B314Parser.SET, 0); }
		public ExprGContext exprG() {
			return getRuleContext(ExprGContext.class,0);
		}
		public TerminalNode TO() { return getToken(B314Parser.TO, 0); }
		public ExprDContext exprD() {
			return getRuleContext(ExprDContext.class,0);
		}
		public NameOfSetContext(SetVariableContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfSet(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfSet(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfSet(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SetVariableContext setVariable() throws RecognitionException {
		SetVariableContext _localctx = new SetVariableContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_setVariable);
		try {
			_localctx = new NameOfSetContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(231);
			match(SET);
			setState(232);
			exprG();
			setState(233);
			match(TO);
			setState(234);
			exprD();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class B314StrategyContext extends ParserRuleContext {
		public TerminalNode DECLARE() { return getToken(B314Parser.DECLARE, 0); }
		public TerminalNode AND() { return getToken(B314Parser.AND, 0); }
		public TerminalNode RETAIN() { return getToken(B314Parser.RETAIN, 0); }
		public TerminalNode WHEN() { return getToken(B314Parser.WHEN, 0); }
		public TerminalNode YOUR() { return getToken(B314Parser.YOUR, 0); }
		public TerminalNode TURN() { return getToken(B314Parser.TURN, 0); }
		public ClauseDefaultContext clauseDefault() {
			return getRuleContext(ClauseDefaultContext.class,0);
		}
		public TerminalNode EOF() { return getToken(B314Parser.EOF, 0); }
		public List<VarDeclContext> varDecl() {
			return getRuleContexts(VarDeclContext.class);
		}
		public VarDeclContext varDecl(int i) {
			return getRuleContext(VarDeclContext.class,i);
		}
		public List<TerminalNode> SEMICOLON() { return getTokens(B314Parser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(B314Parser.SEMICOLON, i);
		}
		public List<FctDeclContext> fctDecl() {
			return getRuleContexts(FctDeclContext.class);
		}
		public FctDeclContext fctDecl(int i) {
			return getRuleContext(FctDeclContext.class,i);
		}
		public List<ImpDeclContext> impDecl() {
			return getRuleContexts(ImpDeclContext.class);
		}
		public ImpDeclContext impDecl(int i) {
			return getRuleContext(ImpDeclContext.class,i);
		}
		public List<ClauseWhenContext> clauseWhen() {
			return getRuleContexts(ClauseWhenContext.class);
		}
		public ClauseWhenContext clauseWhen(int i) {
			return getRuleContext(ClauseWhenContext.class,i);
		}
		public B314StrategyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_b314Strategy; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterB314Strategy(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitB314Strategy(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitB314Strategy(this);
			else return visitor.visitChildren(this);
		}
	}

	public final B314StrategyContext b314Strategy() throws RecognitionException {
		B314StrategyContext _localctx = new B314StrategyContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_b314Strategy);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(236);
			match(DECLARE);
			setState(237);
			match(AND);
			setState(238);
			match(RETAIN);
			setState(246);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==ID || _la==IMPORT) {
				{
				setState(244);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,19,_ctx) ) {
				case 1:
					{
					setState(239);
					varDecl();
					setState(240);
					match(SEMICOLON);
					}
					break;
				case 2:
					{
					setState(242);
					fctDecl();
					}
					break;
				case 3:
					{
					setState(243);
					impDecl();
					}
					break;
				}
				}
				setState(248);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(249);
			match(WHEN);
			setState(250);
			match(YOUR);
			setState(251);
			match(TURN);
			setState(255);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==WHEN) {
				{
				{
				setState(252);
				clauseWhen();
				}
				}
				setState(257);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(258);
			clauseDefault();
			setState(259);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class ClauseDefaultContext extends ParserRuleContext {
		public TerminalNode BY() { return getToken(B314Parser.BY, 0); }
		public TerminalNode DEFAULT() { return getToken(B314Parser.DEFAULT, 0); }
		public InstrBlocContext instrBloc() {
			return getRuleContext(InstrBlocContext.class,0);
		}
		public ClauseDefaultContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_clauseDefault; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterClauseDefault(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitClauseDefault(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitClauseDefault(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClauseDefaultContext clauseDefault() throws RecognitionException {
		ClauseDefaultContext _localctx = new ClauseDefaultContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_clauseDefault);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(261);
			match(BY);
			setState(262);
			match(DEFAULT);
			setState(263);
			instrBloc();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class ClauseWhenContext extends ParserRuleContext {
		public TerminalNode WHEN() { return getToken(B314Parser.WHEN, 0); }
		public ExprDContext exprD() {
			return getRuleContext(ExprDContext.class,0);
		}
		public InstrBlocContext instrBloc() {
			return getRuleContext(InstrBlocContext.class,0);
		}
		public ClauseWhenContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_clauseWhen; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterClauseWhen(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitClauseWhen(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitClauseWhen(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClauseWhenContext clauseWhen() throws RecognitionException {
		ClauseWhenContext _localctx = new ClauseWhenContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_clauseWhen);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(265);
			match(WHEN);
			setState(266);
			exprD();
			setState(267);
			instrBloc();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class InstrBlocContext extends ParserRuleContext {
		public TerminalNode DO() { return getToken(B314Parser.DO, 0); }
		public TerminalNode DONE() { return getToken(B314Parser.DONE, 0); }
		public TerminalNode DECLARE() { return getToken(B314Parser.DECLARE, 0); }
		public TerminalNode LOCAL() { return getToken(B314Parser.LOCAL, 0); }
		public List<InstructionContext> instruction() {
			return getRuleContexts(InstructionContext.class);
		}
		public InstructionContext instruction(int i) {
			return getRuleContext(InstructionContext.class,i);
		}
		public List<VarDeclContext> varDecl() {
			return getRuleContexts(VarDeclContext.class);
		}
		public VarDeclContext varDecl(int i) {
			return getRuleContext(VarDeclContext.class,i);
		}
		public List<TerminalNode> SEMICOLON() { return getTokens(B314Parser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(B314Parser.SEMICOLON, i);
		}
		public InstrBlocContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_instrBloc; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterInstrBloc(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitInstrBloc(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitInstrBloc(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InstrBlocContext instrBloc() throws RecognitionException {
		InstrBlocContext _localctx = new InstrBlocContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_instrBloc);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(278);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DECLARE) {
				{
				setState(269);
				match(DECLARE);
				setState(270);
				match(LOCAL);
				setState(274); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(271);
					varDecl();
					setState(272);
					match(SEMICOLON);
					}
					}
					setState(276); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==ID );
				}
			}

			setState(280);
			match(DO);
			setState(282); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(281);
				instruction();
				}
				}
				setState(284); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << IF) | (1L << WHILE) | (1L << NOINSTR) | (1L << NEXT) | (1L << COMPUTE) | (1L << SET))) != 0) );
			setState(286);
			match(DONE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class TypeContext extends ParserRuleContext {
		public TypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type; }
	 
		public TypeContext() { }
		public void copyFrom(TypeContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class NameOfScalarContext extends TypeContext {
		public ScalarContext scalar() {
			return getRuleContext(ScalarContext.class,0);
		}
		public NameOfScalarContext(TypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfScalar(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfScalar(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfScalar(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfArrayContext extends TypeContext {
		public ArrayContext array() {
			return getRuleContext(ArrayContext.class,0);
		}
		public NameOfArrayContext(TypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfArray(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfArray(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfArray(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeContext type() throws RecognitionException {
		TypeContext _localctx = new TypeContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_type);
		try {
			setState(290);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,25,_ctx) ) {
			case 1:
				_localctx = new NameOfScalarContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(288);
				scalar();
				}
				break;
			case 2:
				_localctx = new NameOfArrayContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(289);
				array();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class ScalarContext extends ParserRuleContext {
		public PrimitiveContext primitive() {
			return getRuleContext(PrimitiveContext.class,0);
		}
		public ScalarContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_scalar; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterScalar(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitScalar(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitScalar(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ScalarContext scalar() throws RecognitionException {
		ScalarContext _localctx = new ScalarContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_scalar);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(292);
			primitive();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class PrimitiveContext extends ParserRuleContext {
		public PrimitiveContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_primitive; }
	 
		public PrimitiveContext() { }
		public void copyFrom(PrimitiveContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class BoolContext extends PrimitiveContext {
		public TerminalNode BOOLEAN() { return getToken(B314Parser.BOOLEAN, 0); }
		public BoolContext(PrimitiveContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterBool(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitBool(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitBool(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfSquareContext extends PrimitiveContext {
		public TerminalNode SQUARE() { return getToken(B314Parser.SQUARE, 0); }
		public NameOfSquareContext(PrimitiveContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfSquare(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfSquare(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfSquare(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class IntContext extends PrimitiveContext {
		public TerminalNode INTEGER() { return getToken(B314Parser.INTEGER, 0); }
		public IntContext(PrimitiveContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterInt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitInt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitInt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PrimitiveContext primitive() throws RecognitionException {
		PrimitiveContext _localctx = new PrimitiveContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_primitive);
		try {
			setState(297);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case BOOLEAN:
				_localctx = new BoolContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(294);
				match(BOOLEAN);
				}
				break;
			case INTEGER:
				_localctx = new IntContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(295);
				match(INTEGER);
				}
				break;
			case SQUARE:
				_localctx = new NameOfSquareContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(296);
				match(SQUARE);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class ArrayContext extends ParserRuleContext {
		public ScalarContext scalar() {
			return getRuleContext(ScalarContext.class,0);
		}
		public TerminalNode LBRACKET() { return getToken(B314Parser.LBRACKET, 0); }
		public List<TerminalNode> POSITIVE() { return getTokens(B314Parser.POSITIVE); }
		public TerminalNode POSITIVE(int i) {
			return getToken(B314Parser.POSITIVE, i);
		}
		public TerminalNode RBRACKET() { return getToken(B314Parser.RBRACKET, 0); }
		public TerminalNode COMMA() { return getToken(B314Parser.COMMA, 0); }
		public ArrayContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_array; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterArray(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitArray(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitArray(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayContext array() throws RecognitionException {
		ArrayContext _localctx = new ArrayContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_array);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(299);
			scalar();
			setState(300);
			match(LBRACKET);
			setState(301);
			match(POSITIVE);
			setState(304);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(302);
				match(COMMA);
				setState(303);
				match(POSITIVE);
				}
			}

			setState(306);
			match(RBRACKET);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class VarDeclContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(B314Parser.ID, 0); }
		public TerminalNode AS() { return getToken(B314Parser.AS, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public VarDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_varDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterVarDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitVarDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitVarDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VarDeclContext varDecl() throws RecognitionException {
		VarDeclContext _localctx = new VarDeclContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_varDecl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(308);
			match(ID);
			setState(309);
			match(AS);
			setState(310);
			type();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class ExprDFuncVarContext extends ParserRuleContext {
		public ExprDContext exprD() {
			return getRuleContext(ExprDContext.class,0);
		}
		public ExprDFuncVarContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exprDFuncVar; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterExprDFuncVar(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitExprDFuncVar(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitExprDFuncVar(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExprDFuncVarContext exprDFuncVar() throws RecognitionException {
		ExprDFuncVarContext _localctx = new ExprDFuncVarContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_exprDFuncVar);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(312);
			exprD();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class ExprDContext extends ParserRuleContext {
		public ExprEntContext exprEnt() {
			return getRuleContext(ExprEntContext.class,0);
		}
		public ExprCaseContext exprCase() {
			return getRuleContext(ExprCaseContext.class,0);
		}
		public ExprGContext exprG() {
			return getRuleContext(ExprGContext.class,0);
		}
		public TerminalNode ID() { return getToken(B314Parser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(B314Parser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(B314Parser.RPAREN, 0); }
		public List<ExprDContext> exprD() {
			return getRuleContexts(ExprDContext.class);
		}
		public ExprDContext exprD(int i) {
			return getRuleContext(ExprDContext.class,i);
		}
		public ExprBoolContext exprBool() {
			return getRuleContext(ExprBoolContext.class,0);
		}
		public PrimitiveContext primitive() {
			return getRuleContext(PrimitiveContext.class,0);
		}
		public List<ExprDFuncVarContext> exprDFuncVar() {
			return getRuleContexts(ExprDFuncVarContext.class);
		}
		public ExprDFuncVarContext exprDFuncVar(int i) {
			return getRuleContext(ExprDFuncVarContext.class,i);
		}
		public OperationContext operation() {
			return getRuleContext(OperationContext.class,0);
		}
		public OperatorContext operator() {
			return getRuleContext(OperatorContext.class,0);
		}
		public List<TerminalNode> COMMA() { return getTokens(B314Parser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(B314Parser.COMMA, i);
		}
		public ExprDContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exprD; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterExprD(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitExprD(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitExprD(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExprDContext exprD() throws RecognitionException {
		ExprDContext _localctx = new ExprDContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_exprD);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(336);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,30,_ctx) ) {
			case 1:
				{
				setState(314);
				exprEnt();
				}
				break;
			case 2:
				{
				setState(315);
				exprCase();
				}
				break;
			case 3:
				{
				setState(316);
				exprG();
				}
				break;
			case 4:
				{
				setState(317);
				match(ID);
				setState(318);
				match(LPAREN);
				setState(327);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (((((_la - 14)) & ~0x3f) == 0 && ((1L << (_la - 14)) & ((1L << (SQUARE - 14)) | (1L << (POSITIVE - 14)) | (1L << (BOOLEAN - 14)) | (1L << (INTEGER - 14)) | (1L << (ID - 14)) | (1L << (LPAREN - 14)) | (1L << (MINUS - 14)) | (1L << (LATITUDE - 14)) | (1L << (LONGITUDE - 14)) | (1L << (GRID - 14)) | (1L << (AMMO - 14)) | (1L << (LIFE - 14)) | (1L << (TRUE - 14)) | (1L << (FALSE - 14)) | (1L << (ENNEMI - 14)) | (1L << (GRAAL - 14)) | (1L << (NOT - 14)) | (1L << (NEARBY - 14)) | (1L << (ZOMBIE - 14)) | (1L << (PLAYER - 14)) | (1L << (DIRT - 14)) | (1L << (ROCK - 14)) | (1L << (VINES - 14)) | (1L << (MAP - 14)) | (1L << (RADIO - 14)) | (1L << (FRUITS - 14)) | (1L << (SODA - 14)))) != 0)) {
					{
					setState(319);
					exprDFuncVar();
					setState(324);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==COMMA) {
						{
						{
						setState(320);
						match(COMMA);
						setState(321);
						exprDFuncVar();
						}
						}
						setState(326);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
				}

				setState(329);
				match(RPAREN);
				}
				break;
			case 5:
				{
				setState(330);
				match(LPAREN);
				setState(331);
				exprD();
				setState(332);
				match(RPAREN);
				}
				break;
			case 6:
				{
				setState(334);
				exprBool();
				}
				break;
			case 7:
				{
				setState(335);
				primitive();
				}
				break;
			}
			setState(344);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,32,_ctx) ) {
			case 1:
				{
				setState(340);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case MINUS:
				case PLUS:
				case MULTI:
				case DIVISION:
				case MODULO:
					{
					setState(338);
					operation();
					}
					break;
				case AND:
				case OR:
				case LESSTHAN:
				case GREATERTHAN:
				case EQUALS:
					{
					setState(339);
					operator();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(342);
				exprD();
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class ExprEntContext extends ParserRuleContext {
		public ExprEntContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exprEnt; }
	 
		public ExprEntContext() { }
		public void copyFrom(ExprEntContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class NameOfLongitudeContext extends ExprEntContext {
		public TerminalNode LONGITUDE() { return getToken(B314Parser.LONGITUDE, 0); }
		public NameOfLongitudeContext(ExprEntContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfLongitude(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfLongitude(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfLongitude(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfLatitudeContext extends ExprEntContext {
		public TerminalNode LATITUDE() { return getToken(B314Parser.LATITUDE, 0); }
		public NameOfLatitudeContext(ExprEntContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfLatitude(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfLatitude(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfLatitude(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfAmmoOrUsableCountContext extends ExprEntContext {
		public TerminalNode COUNT() { return getToken(B314Parser.COUNT, 0); }
		public UsableContext usable() {
			return getRuleContext(UsableContext.class,0);
		}
		public TerminalNode AMMO() { return getToken(B314Parser.AMMO, 0); }
		public NameOfAmmoOrUsableCountContext(ExprEntContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfAmmoOrUsableCount(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfAmmoOrUsableCount(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfAmmoOrUsableCount(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NumContext extends ExprEntContext {
		public TerminalNode POSITIVE() { return getToken(B314Parser.POSITIVE, 0); }
		public TerminalNode MINUS() { return getToken(B314Parser.MINUS, 0); }
		public NumContext(ExprEntContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNum(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNum(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNum(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfLifeContext extends ExprEntContext {
		public TerminalNode LIFE() { return getToken(B314Parser.LIFE, 0); }
		public NameOfLifeContext(ExprEntContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfLife(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfLife(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfLife(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfGridSizeContext extends ExprEntContext {
		public TerminalNode GRID() { return getToken(B314Parser.GRID, 0); }
		public TerminalNode SIZE() { return getToken(B314Parser.SIZE, 0); }
		public NameOfGridSizeContext(ExprEntContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfGridSize(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfGridSize(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfGridSize(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExprEntContext exprEnt() throws RecognitionException {
		ExprEntContext _localctx = new ExprEntContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_exprEnt);
		int _la;
		try {
			setState(360);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case POSITIVE:
			case MINUS:
				_localctx = new NumContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(347);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==MINUS) {
					{
					setState(346);
					match(MINUS);
					}
				}

				setState(349);
				match(POSITIVE);
				}
				break;
			case LATITUDE:
				_localctx = new NameOfLatitudeContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(350);
				match(LATITUDE);
				}
				break;
			case LONGITUDE:
				_localctx = new NameOfLongitudeContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(351);
				match(LONGITUDE);
				}
				break;
			case GRID:
				_localctx = new NameOfGridSizeContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(352);
				match(GRID);
				setState(353);
				match(SIZE);
				}
				break;
			case AMMO:
			case MAP:
			case RADIO:
			case FRUITS:
			case SODA:
				_localctx = new NameOfAmmoOrUsableCountContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(356);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case MAP:
				case RADIO:
				case FRUITS:
				case SODA:
					{
					setState(354);
					usable();
					}
					break;
				case AMMO:
					{
					setState(355);
					match(AMMO);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(358);
				match(COUNT);
				}
				break;
			case LIFE:
				_localctx = new NameOfLifeContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(359);
				match(LIFE);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class OperationContext extends ParserRuleContext {
		public OperationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_operation; }
	 
		public OperationContext() { }
		public void copyFrom(OperationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class NameOfDivionContext extends OperationContext {
		public TerminalNode DIVISION() { return getToken(B314Parser.DIVISION, 0); }
		public NameOfDivionContext(OperationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfDivion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfDivion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfDivion(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfPlusContext extends OperationContext {
		public TerminalNode PLUS() { return getToken(B314Parser.PLUS, 0); }
		public NameOfPlusContext(OperationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfPlus(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfPlus(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfPlus(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfMinusContext extends OperationContext {
		public TerminalNode MINUS() { return getToken(B314Parser.MINUS, 0); }
		public NameOfMinusContext(OperationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfMinus(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfMinus(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfMinus(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfMultiContext extends OperationContext {
		public TerminalNode MULTI() { return getToken(B314Parser.MULTI, 0); }
		public NameOfMultiContext(OperationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfMulti(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfMulti(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfMulti(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfModuloContext extends OperationContext {
		public TerminalNode MODULO() { return getToken(B314Parser.MODULO, 0); }
		public NameOfModuloContext(OperationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfModulo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfModulo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfModulo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OperationContext operation() throws RecognitionException {
		OperationContext _localctx = new OperationContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_operation);
		try {
			setState(367);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case PLUS:
				_localctx = new NameOfPlusContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(362);
				match(PLUS);
				}
				break;
			case MINUS:
				_localctx = new NameOfMinusContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(363);
				match(MINUS);
				}
				break;
			case MULTI:
				_localctx = new NameOfMultiContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(364);
				match(MULTI);
				}
				break;
			case DIVISION:
				_localctx = new NameOfDivionContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(365);
				match(DIVISION);
				}
				break;
			case MODULO:
				_localctx = new NameOfModuloContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(366);
				match(MODULO);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class OperatorContext extends ParserRuleContext {
		public OperatorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_operator; }
	 
		public OperatorContext() { }
		public void copyFrom(OperatorContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class NameOfAndContext extends OperatorContext {
		public TerminalNode AND() { return getToken(B314Parser.AND, 0); }
		public NameOfAndContext(OperatorContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfAnd(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfAnd(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfAnd(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfEqualsContext extends OperatorContext {
		public TerminalNode EQUALS() { return getToken(B314Parser.EQUALS, 0); }
		public NameOfEqualsContext(OperatorContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfEquals(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfEquals(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfEquals(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfgreaterthanContext extends OperatorContext {
		public TerminalNode GREATERTHAN() { return getToken(B314Parser.GREATERTHAN, 0); }
		public NameOfgreaterthanContext(OperatorContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfgreaterthan(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfgreaterthan(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfgreaterthan(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfLessthanContext extends OperatorContext {
		public TerminalNode LESSTHAN() { return getToken(B314Parser.LESSTHAN, 0); }
		public NameOfLessthanContext(OperatorContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfLessthan(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfLessthan(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfLessthan(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfOrContext extends OperatorContext {
		public TerminalNode OR() { return getToken(B314Parser.OR, 0); }
		public NameOfOrContext(OperatorContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfOr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfOr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfOr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OperatorContext operator() throws RecognitionException {
		OperatorContext _localctx = new OperatorContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_operator);
		try {
			setState(374);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case AND:
				_localctx = new NameOfAndContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(369);
				match(AND);
				}
				break;
			case OR:
				_localctx = new NameOfOrContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(370);
				match(OR);
				}
				break;
			case LESSTHAN:
				_localctx = new NameOfLessthanContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(371);
				match(LESSTHAN);
				}
				break;
			case GREATERTHAN:
				_localctx = new NameOfgreaterthanContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(372);
				match(GREATERTHAN);
				}
				break;
			case EQUALS:
				_localctx = new NameOfEqualsContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(373);
				match(EQUALS);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class ExprBoolContext extends ParserRuleContext {
		public ExprBoolContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exprBool; }
	 
		public ExprBoolContext() { }
		public void copyFrom(ExprBoolContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class NameOfEnnemiIsDirectionContext extends ExprBoolContext {
		public TerminalNode ENNEMI() { return getToken(B314Parser.ENNEMI, 0); }
		public TerminalNode IS() { return getToken(B314Parser.IS, 0); }
		public DirectionContext direction() {
			return getRuleContext(DirectionContext.class,0);
		}
		public NameOfEnnemiIsDirectionContext(ExprBoolContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfEnnemiIsDirection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfEnnemiIsDirection(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfEnnemiIsDirection(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfNotExprDContext extends ExprBoolContext {
		public TerminalNode NOT() { return getToken(B314Parser.NOT, 0); }
		public ExprDContext exprD() {
			return getRuleContext(ExprDContext.class,0);
		}
		public NameOfNotExprDContext(ExprBoolContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfNotExprD(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfNotExprD(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfNotExprD(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfTrueContext extends ExprBoolContext {
		public TerminalNode TRUE() { return getToken(B314Parser.TRUE, 0); }
		public NameOfTrueContext(ExprBoolContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfTrue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfTrue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfTrue(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfFalseContext extends ExprBoolContext {
		public TerminalNode FALSE() { return getToken(B314Parser.FALSE, 0); }
		public NameOfFalseContext(ExprBoolContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfFalse(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfFalse(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfFalse(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfGraalIsDirectionContext extends ExprBoolContext {
		public TerminalNode GRAAL() { return getToken(B314Parser.GRAAL, 0); }
		public TerminalNode IS() { return getToken(B314Parser.IS, 0); }
		public DirectionContext direction() {
			return getRuleContext(DirectionContext.class,0);
		}
		public NameOfGraalIsDirectionContext(ExprBoolContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfGraalIsDirection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfGraalIsDirection(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfGraalIsDirection(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExprBoolContext exprBool() throws RecognitionException {
		ExprBoolContext _localctx = new ExprBoolContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_exprBool);
		try {
			setState(386);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TRUE:
				_localctx = new NameOfTrueContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(376);
				match(TRUE);
				}
				break;
			case FALSE:
				_localctx = new NameOfFalseContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(377);
				match(FALSE);
				}
				break;
			case ENNEMI:
				_localctx = new NameOfEnnemiIsDirectionContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(378);
				match(ENNEMI);
				setState(379);
				match(IS);
				{
				setState(380);
				direction();
				}
				}
				break;
			case GRAAL:
				_localctx = new NameOfGraalIsDirectionContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(381);
				match(GRAAL);
				setState(382);
				match(IS);
				{
				setState(383);
				direction();
				}
				}
				break;
			case NOT:
				_localctx = new NameOfNotExprDContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(384);
				match(NOT);
				setState(385);
				exprD();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class ExprCaseContext extends ParserRuleContext {
		public ExprCaseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exprCase; }
	 
		public ExprCaseContext() { }
		public void copyFrom(ExprCaseContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class NameOfExprCaseContext extends ExprCaseContext {
		public TerminalNode NEARBY() { return getToken(B314Parser.NEARBY, 0); }
		public TerminalNode LBRACKET() { return getToken(B314Parser.LBRACKET, 0); }
		public List<ExprDContext> exprD() {
			return getRuleContexts(ExprDContext.class);
		}
		public ExprDContext exprD(int i) {
			return getRuleContext(ExprDContext.class,i);
		}
		public TerminalNode COMMA() { return getToken(B314Parser.COMMA, 0); }
		public TerminalNode RBRACKET() { return getToken(B314Parser.RBRACKET, 0); }
		public NameOfExprCaseContext(ExprCaseContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfExprCase(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfExprCase(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfExprCase(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfContentContext extends ExprCaseContext {
		public ContentContext content() {
			return getRuleContext(ContentContext.class,0);
		}
		public NameOfContentContext(ExprCaseContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfContent(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExprCaseContext exprCase() throws RecognitionException {
		ExprCaseContext _localctx = new ExprCaseContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_exprCase);
		try {
			setState(396);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case AMMO:
			case ENNEMI:
			case GRAAL:
			case ZOMBIE:
			case PLAYER:
			case DIRT:
			case ROCK:
			case VINES:
			case MAP:
			case RADIO:
			case FRUITS:
			case SODA:
				_localctx = new NameOfContentContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(388);
				content();
				}
				break;
			case NEARBY:
				_localctx = new NameOfExprCaseContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(389);
				match(NEARBY);
				setState(390);
				match(LBRACKET);
				setState(391);
				exprD();
				setState(392);
				match(COMMA);
				setState(393);
				exprD();
				setState(394);
				match(RBRACKET);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class ContentContext extends ParserRuleContext {
		public ContentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_content; }
	 
		public ContentContext() { }
		public void copyFrom(ContentContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class NameOfZombieContext extends ContentContext {
		public TerminalNode ZOMBIE() { return getToken(B314Parser.ZOMBIE, 0); }
		public NameOfZombieContext(ContentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfZombie(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfZombie(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfZombie(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfCaseContext extends ContentContext {
		public RcaseContext rcase() {
			return getRuleContext(RcaseContext.class,0);
		}
		public NameOfCaseContext(ContentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfCase(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfCase(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfCase(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfUsableContext extends ContentContext {
		public UsableContext usable() {
			return getRuleContext(UsableContext.class,0);
		}
		public NameOfUsableContext(ContentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfUsable(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfUsable(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfUsable(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfPlayerContext extends ContentContext {
		public TerminalNode PLAYER() { return getToken(B314Parser.PLAYER, 0); }
		public NameOfPlayerContext(ContentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfPlayer(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfPlayer(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfPlayer(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfEnnemiContext extends ContentContext {
		public TerminalNode ENNEMI() { return getToken(B314Parser.ENNEMI, 0); }
		public NameOfEnnemiContext(ContentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfEnnemi(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfEnnemi(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfEnnemi(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfGraalContext extends ContentContext {
		public TerminalNode GRAAL() { return getToken(B314Parser.GRAAL, 0); }
		public NameOfGraalContext(ContentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfGraal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfGraal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfGraal(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfAmmoContext extends ContentContext {
		public TerminalNode AMMO() { return getToken(B314Parser.AMMO, 0); }
		public NameOfAmmoContext(ContentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfAmmo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfAmmo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfAmmo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ContentContext content() throws RecognitionException {
		ContentContext _localctx = new ContentContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_content);
		try {
			setState(405);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DIRT:
			case ROCK:
			case VINES:
				_localctx = new NameOfCaseContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(398);
				rcase();
				}
				break;
			case ZOMBIE:
				_localctx = new NameOfZombieContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(399);
				match(ZOMBIE);
				}
				break;
			case PLAYER:
				_localctx = new NameOfPlayerContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(400);
				match(PLAYER);
				}
				break;
			case ENNEMI:
				_localctx = new NameOfEnnemiContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(401);
				match(ENNEMI);
				}
				break;
			case AMMO:
				_localctx = new NameOfAmmoContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(402);
				match(AMMO);
				}
				break;
			case MAP:
			case RADIO:
			case FRUITS:
			case SODA:
				_localctx = new NameOfUsableContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(403);
				usable();
				}
				break;
			case GRAAL:
				_localctx = new NameOfGraalContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(404);
				match(GRAAL);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class RcaseContext extends ParserRuleContext {
		public RcaseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_rcase; }
	 
		public RcaseContext() { }
		public void copyFrom(RcaseContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class NameOfRockContext extends RcaseContext {
		public TerminalNode ROCK() { return getToken(B314Parser.ROCK, 0); }
		public NameOfRockContext(RcaseContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfRock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfRock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfRock(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfVinesContext extends RcaseContext {
		public TerminalNode VINES() { return getToken(B314Parser.VINES, 0); }
		public NameOfVinesContext(RcaseContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfVines(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfVines(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfVines(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfDirtContext extends RcaseContext {
		public TerminalNode DIRT() { return getToken(B314Parser.DIRT, 0); }
		public NameOfDirtContext(RcaseContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfDirt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfDirt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfDirt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RcaseContext rcase() throws RecognitionException {
		RcaseContext _localctx = new RcaseContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_rcase);
		try {
			setState(410);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DIRT:
				_localctx = new NameOfDirtContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(407);
				match(DIRT);
				}
				break;
			case ROCK:
				_localctx = new NameOfRockContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(408);
				match(ROCK);
				}
				break;
			case VINES:
				_localctx = new NameOfVinesContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(409);
				match(VINES);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class ExprGContext extends ParserRuleContext {
		public ExprGContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exprG; }
	 
		public ExprGContext() { }
		public void copyFrom(ExprGContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class NameOfIDContext extends ExprGContext {
		public TerminalNode ID() { return getToken(B314Parser.ID, 0); }
		public NameOfIDContext(ExprGContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfID(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfID(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfID(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfExprGContext extends ExprGContext {
		public TerminalNode ID() { return getToken(B314Parser.ID, 0); }
		public TerminalNode LBRACKET() { return getToken(B314Parser.LBRACKET, 0); }
		public List<ExprDContext> exprD() {
			return getRuleContexts(ExprDContext.class);
		}
		public ExprDContext exprD(int i) {
			return getRuleContext(ExprDContext.class,i);
		}
		public TerminalNode RBRACKET() { return getToken(B314Parser.RBRACKET, 0); }
		public TerminalNode COMMA() { return getToken(B314Parser.COMMA, 0); }
		public NameOfExprGContext(ExprGContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfExprG(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfExprG(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfExprG(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExprGContext exprG() throws RecognitionException {
		ExprGContext _localctx = new ExprGContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_exprG);
		int _la;
		try {
			setState(422);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,43,_ctx) ) {
			case 1:
				_localctx = new NameOfIDContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(412);
				match(ID);
				}
				break;
			case 2:
				_localctx = new NameOfExprGContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(413);
				match(ID);
				setState(414);
				match(LBRACKET);
				setState(415);
				exprD();
				setState(418);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(416);
					match(COMMA);
					setState(417);
					exprD();
					}
				}

				setState(420);
				match(RBRACKET);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class ActionContext extends ParserRuleContext {
		public ActionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_action; }
	 
		public ActionContext() { }
		public void copyFrom(ActionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class NameOfUseUsableContext extends ActionContext {
		public TerminalNode USE() { return getToken(B314Parser.USE, 0); }
		public UsableContext usable() {
			return getRuleContext(UsableContext.class,0);
		}
		public NameOfUseUsableContext(ActionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfUseUsable(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfUseUsable(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfUseUsable(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfMoveDirectionContext extends ActionContext {
		public TerminalNode MOVE() { return getToken(B314Parser.MOVE, 0); }
		public DirectionContext direction() {
			return getRuleContext(DirectionContext.class,0);
		}
		public NameOfMoveDirectionContext(ActionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfMoveDirection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfMoveDirection(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfMoveDirection(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfDoNothingContext extends ActionContext {
		public TerminalNode DO() { return getToken(B314Parser.DO, 0); }
		public TerminalNode NOTHING() { return getToken(B314Parser.NOTHING, 0); }
		public NameOfDoNothingContext(ActionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfDoNothing(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfDoNothing(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfDoNothing(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfShootDirectionContext extends ActionContext {
		public TerminalNode SHOOT() { return getToken(B314Parser.SHOOT, 0); }
		public DirectionContext direction() {
			return getRuleContext(DirectionContext.class,0);
		}
		public NameOfShootDirectionContext(ActionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfShootDirection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfShootDirection(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfShootDirection(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ActionContext action() throws RecognitionException {
		ActionContext _localctx = new ActionContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_action);
		try {
			setState(432);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case MOVE:
				_localctx = new NameOfMoveDirectionContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(424);
				match(MOVE);
				{
				setState(425);
				direction();
				}
				}
				break;
			case SHOOT:
				_localctx = new NameOfShootDirectionContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(426);
				match(SHOOT);
				{
				setState(427);
				direction();
				}
				}
				break;
			case USE:
				_localctx = new NameOfUseUsableContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(428);
				match(USE);
				{
				setState(429);
				usable();
				}
				}
				break;
			case DO:
				_localctx = new NameOfDoNothingContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(430);
				match(DO);
				setState(431);
				match(NOTHING);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class UsableContext extends ParserRuleContext {
		public UsableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_usable; }
	 
		public UsableContext() { }
		public void copyFrom(UsableContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class NameOfRadioContext extends UsableContext {
		public TerminalNode RADIO() { return getToken(B314Parser.RADIO, 0); }
		public NameOfRadioContext(UsableContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfRadio(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfRadio(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfRadio(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfFruitsContext extends UsableContext {
		public TerminalNode FRUITS() { return getToken(B314Parser.FRUITS, 0); }
		public NameOfFruitsContext(UsableContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfFruits(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfFruits(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfFruits(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfSodaContext extends UsableContext {
		public TerminalNode SODA() { return getToken(B314Parser.SODA, 0); }
		public NameOfSodaContext(UsableContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfSoda(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfSoda(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfSoda(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfMapContext extends UsableContext {
		public TerminalNode MAP() { return getToken(B314Parser.MAP, 0); }
		public NameOfMapContext(UsableContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfMap(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfMap(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfMap(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UsableContext usable() throws RecognitionException {
		UsableContext _localctx = new UsableContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_usable);
		try {
			setState(438);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case MAP:
				_localctx = new NameOfMapContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(434);
				match(MAP);
				}
				break;
			case RADIO:
				_localctx = new NameOfRadioContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(435);
				match(RADIO);
				}
				break;
			case FRUITS:
				_localctx = new NameOfFruitsContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(436);
				match(FRUITS);
				}
				break;
			case SODA:
				_localctx = new NameOfSodaContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(437);
				match(SODA);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class DirectionContext extends ParserRuleContext {
		public DirectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_direction; }
	 
		public DirectionContext() { }
		public void copyFrom(DirectionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class NameOfNorthContext extends DirectionContext {
		public TerminalNode NORTH() { return getToken(B314Parser.NORTH, 0); }
		public NameOfNorthContext(DirectionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfNorth(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfNorth(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfNorth(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfSouthContext extends DirectionContext {
		public TerminalNode SOUTH() { return getToken(B314Parser.SOUTH, 0); }
		public NameOfSouthContext(DirectionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfSouth(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfSouth(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfSouth(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfWestContext extends DirectionContext {
		public TerminalNode WEST() { return getToken(B314Parser.WEST, 0); }
		public NameOfWestContext(DirectionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfWest(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfWest(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfWest(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfEastContext extends DirectionContext {
		public TerminalNode EAST() { return getToken(B314Parser.EAST, 0); }
		public NameOfEastContext(DirectionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfEast(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfEast(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfEast(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DirectionContext direction() throws RecognitionException {
		DirectionContext _localctx = new DirectionContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_direction);
		try {
			setState(444);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NORTH:
				_localctx = new NameOfNorthContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(440);
				match(NORTH);
				}
				break;
			case SOUTH:
				_localctx = new NameOfSouthContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(441);
				match(SOUTH);
				}
				break;
			case EAST:
				_localctx = new NameOfEastContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(442);
				match(EAST);
				}
				break;
			case WEST:
				_localctx = new NameOfWestContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(443);
				match(WEST);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class VarFuncDeclContext extends ParserRuleContext {
		public VarDeclContext varDecl() {
			return getRuleContext(VarDeclContext.class,0);
		}
		public VarFuncDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_varFuncDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterVarFuncDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitVarFuncDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitVarFuncDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VarFuncDeclContext varFuncDecl() throws RecognitionException {
		VarFuncDeclContext _localctx = new VarFuncDeclContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_varFuncDecl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(446);
			varDecl();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class FctDeclContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(B314Parser.ID, 0); }
		public TerminalNode AS() { return getToken(B314Parser.AS, 0); }
		public TerminalNode FUNCTION() { return getToken(B314Parser.FUNCTION, 0); }
		public TerminalNode LPAREN() { return getToken(B314Parser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(B314Parser.RPAREN, 0); }
		public TerminalNode COLON() { return getToken(B314Parser.COLON, 0); }
		public TerminalNode DO() { return getToken(B314Parser.DO, 0); }
		public TerminalNode RETURN() { return getToken(B314Parser.RETURN, 0); }
		public TerminalNode DONE() { return getToken(B314Parser.DONE, 0); }
		public ScalarContext scalar() {
			return getRuleContext(ScalarContext.class,0);
		}
		public List<TerminalNode> VOID() { return getTokens(B314Parser.VOID); }
		public TerminalNode VOID(int i) {
			return getToken(B314Parser.VOID, i);
		}
		public ExprDContext exprD() {
			return getRuleContext(ExprDContext.class,0);
		}
		public List<VarFuncDeclContext> varFuncDecl() {
			return getRuleContexts(VarFuncDeclContext.class);
		}
		public VarFuncDeclContext varFuncDecl(int i) {
			return getRuleContext(VarFuncDeclContext.class,i);
		}
		public TerminalNode DECLARE() { return getToken(B314Parser.DECLARE, 0); }
		public TerminalNode LOCAL() { return getToken(B314Parser.LOCAL, 0); }
		public List<InstructionContext> instruction() {
			return getRuleContexts(InstructionContext.class);
		}
		public InstructionContext instruction(int i) {
			return getRuleContext(InstructionContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(B314Parser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(B314Parser.COMMA, i);
		}
		public List<VarDeclContext> varDecl() {
			return getRuleContexts(VarDeclContext.class);
		}
		public VarDeclContext varDecl(int i) {
			return getRuleContext(VarDeclContext.class,i);
		}
		public List<TerminalNode> SEMICOLON() { return getTokens(B314Parser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(B314Parser.SEMICOLON, i);
		}
		public FctDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fctDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterFctDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitFctDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitFctDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FctDeclContext fctDecl() throws RecognitionException {
		FctDeclContext _localctx = new FctDeclContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_fctDecl);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(448);
			match(ID);
			setState(449);
			match(AS);
			setState(450);
			match(FUNCTION);
			setState(451);
			match(LPAREN);
			setState(460);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ID) {
				{
				setState(452);
				varFuncDecl();
				setState(457);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(453);
					match(COMMA);
					setState(454);
					varFuncDecl();
					}
					}
					setState(459);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(462);
			match(RPAREN);
			setState(463);
			match(COLON);
			setState(466);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case SQUARE:
			case BOOLEAN:
			case INTEGER:
				{
				setState(464);
				scalar();
				}
				break;
			case VOID:
				{
				setState(465);
				match(VOID);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(477);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DECLARE) {
				{
				setState(468);
				match(DECLARE);
				setState(469);
				match(LOCAL);
				setState(473); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(470);
					varDecl();
					setState(471);
					match(SEMICOLON);
					}
					}
					setState(475); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==ID );
				}
			}

			setState(479);
			match(DO);
			setState(481); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(480);
				instruction();
				}
				}
				setState(483); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << IF) | (1L << WHILE) | (1L << NOINSTR) | (1L << NEXT) | (1L << COMPUTE) | (1L << SET))) != 0) );
			setState(485);
			match(RETURN);
			setState(488);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case SQUARE:
			case POSITIVE:
			case BOOLEAN:
			case INTEGER:
			case ID:
			case LPAREN:
			case MINUS:
			case LATITUDE:
			case LONGITUDE:
			case GRID:
			case AMMO:
			case LIFE:
			case TRUE:
			case FALSE:
			case ENNEMI:
			case GRAAL:
			case NOT:
			case NEARBY:
			case ZOMBIE:
			case PLAYER:
			case DIRT:
			case ROCK:
			case VINES:
			case MAP:
			case RADIO:
			case FRUITS:
			case SODA:
				{
				setState(486);
				exprD();
				}
				break;
			case VOID:
				{
				setState(487);
				match(VOID);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(490);
			match(DONE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class ImpDeclContext extends ParserRuleContext {
		public TerminalNode IMPORT() { return getToken(B314Parser.IMPORT, 0); }
		public FileDeclContext fileDecl() {
			return getRuleContext(FileDeclContext.class,0);
		}
		public ImpDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_impDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterImpDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitImpDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitImpDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImpDeclContext impDecl() throws RecognitionException {
		ImpDeclContext _localctx = new ImpDeclContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_impDecl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(492);
			match(IMPORT);
			setState(493);
			fileDecl();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class FileDeclContext extends ParserRuleContext {
		public FileNameContext fileName() {
			return getRuleContext(FileNameContext.class,0);
		}
		public TerminalNode EXTENSION() { return getToken(B314Parser.EXTENSION, 0); }
		public FileDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fileDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterFileDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitFileDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitFileDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FileDeclContext fileDecl() throws RecognitionException {
		FileDeclContext _localctx = new FileDeclContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_fileDecl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(495);
			fileName();
			setState(496);
			match(EXTENSION);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class FileNameContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(B314Parser.ID, 0); }
		public FileNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fileName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterFileName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitFileName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitFileName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FileNameContext fileName() throws RecognitionException {
		FileNameContext _localctx = new FileNameContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_fileName);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(498);
			match(ID);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\3\u608b\ua72a\u8133\ub9ed\u417c\u3be7\u7786\u5964\3R\u01f7\4\2\t\2\4"+
		"\3\t\3\4\4\t\4\4\5\t\5\4\6\t\6\4\7\t\7\4\b\t\b\4\t\t\t\4\n\t\n\4\13\t"+
		"\13\4\f\t\f\4\r\t\r\4\16\t\16\4\17\t\17\4\20\t\20\4\21\t\21\4\22\t\22"+
		"\4\23\t\23\4\24\t\24\4\25\t\25\4\26\t\26\4\27\t\27\4\30\t\30\4\31\t\31"+
		"\4\32\t\32\4\33\t\33\4\34\t\34\4\35\t\35\4\36\t\36\4\37\t\37\4 \t \4!"+
		"\t!\4\"\t\"\4#\t#\4$\t$\4%\t%\4&\t&\4\'\t\'\4(\t(\4)\t)\3\2\3\2\3\2\5"+
		"\2V\n\2\3\3\3\3\3\3\3\3\3\3\3\3\3\3\7\3_\n\3\f\3\16\3b\13\3\3\3\3\3\3"+
		"\3\3\3\3\3\7\3i\n\3\f\3\16\3l\13\3\3\3\3\3\3\3\5\3q\n\3\3\3\3\3\3\3\3"+
		"\3\6\3w\n\3\r\3\16\3x\3\3\3\3\3\3\3\4\3\4\3\4\3\4\3\4\3\4\3\4\3\4\3\4"+
		"\3\4\3\5\3\5\3\5\3\5\3\5\3\5\3\5\6\5\u008f\n\5\r\5\16\5\u0090\3\5\3\5"+
		"\3\6\3\6\3\6\3\6\3\6\5\6\u009a\n\6\3\7\3\7\3\7\3\7\6\7\u00a0\n\7\r\7\16"+
		"\7\u00a1\3\7\3\7\6\7\u00a6\n\7\r\7\16\7\u00a7\5\7\u00aa\n\7\3\7\3\7\3"+
		"\b\3\b\3\b\3\b\6\b\u00b2\n\b\r\b\16\b\u00b3\3\b\3\b\3\t\3\t\3\t\3\t\6"+
		"\t\u00bc\n\t\r\t\16\t\u00bd\3\t\3\t\6\t\u00c2\n\t\r\t\16\t\u00c3\5\t\u00c6"+
		"\n\t\3\t\3\t\3\n\3\n\3\n\3\n\6\n\u00ce\n\n\r\n\16\n\u00cf\3\n\3\n\3\13"+
		"\3\13\3\13\3\13\3\13\3\13\3\13\5\13\u00db\n\13\3\f\3\f\3\f\3\r\3\r\3\r"+
		"\3\r\3\r\3\r\3\r\3\r\3\r\3\r\3\16\3\16\3\16\3\16\3\16\3\17\3\17\3\17\3"+
		"\17\3\17\3\17\3\17\3\17\7\17\u00f7\n\17\f\17\16\17\u00fa\13\17\3\17\3"+
		"\17\3\17\3\17\7\17\u0100\n\17\f\17\16\17\u0103\13\17\3\17\3\17\3\17\3"+
		"\20\3\20\3\20\3\20\3\21\3\21\3\21\3\21\3\22\3\22\3\22\3\22\3\22\6\22\u0115"+
		"\n\22\r\22\16\22\u0116\5\22\u0119\n\22\3\22\3\22\6\22\u011d\n\22\r\22"+
		"\16\22\u011e\3\22\3\22\3\23\3\23\5\23\u0125\n\23\3\24\3\24\3\25\3\25\3"+
		"\25\5\25\u012c\n\25\3\26\3\26\3\26\3\26\3\26\5\26\u0133\n\26\3\26\3\26"+
		"\3\27\3\27\3\27\3\27\3\30\3\30\3\31\3\31\3\31\3\31\3\31\3\31\3\31\3\31"+
		"\7\31\u0145\n\31\f\31\16\31\u0148\13\31\5\31\u014a\n\31\3\31\3\31\3\31"+
		"\3\31\3\31\3\31\3\31\5\31\u0153\n\31\3\31\3\31\5\31\u0157\n\31\3\31\3"+
		"\31\5\31\u015b\n\31\3\32\5\32\u015e\n\32\3\32\3\32\3\32\3\32\3\32\3\32"+
		"\3\32\5\32\u0167\n\32\3\32\3\32\5\32\u016b\n\32\3\33\3\33\3\33\3\33\3"+
		"\33\5\33\u0172\n\33\3\34\3\34\3\34\3\34\3\34\5\34\u0179\n\34\3\35\3\35"+
		"\3\35\3\35\3\35\3\35\3\35\3\35\3\35\3\35\5\35\u0185\n\35\3\36\3\36\3\36"+
		"\3\36\3\36\3\36\3\36\3\36\5\36\u018f\n\36\3\37\3\37\3\37\3\37\3\37\3\37"+
		"\3\37\5\37\u0198\n\37\3 \3 \3 \5 \u019d\n \3!\3!\3!\3!\3!\3!\5!\u01a5"+
		"\n!\3!\3!\5!\u01a9\n!\3\"\3\"\3\"\3\"\3\"\3\"\3\"\3\"\5\"\u01b3\n\"\3"+
		"#\3#\3#\3#\5#\u01b9\n#\3$\3$\3$\3$\5$\u01bf\n$\3%\3%\3&\3&\3&\3&\3&\3"+
		"&\3&\7&\u01ca\n&\f&\16&\u01cd\13&\5&\u01cf\n&\3&\3&\3&\3&\5&\u01d5\n&"+
		"\3&\3&\3&\3&\3&\6&\u01dc\n&\r&\16&\u01dd\5&\u01e0\n&\3&\3&\6&\u01e4\n"+
		"&\r&\16&\u01e5\3&\3&\3&\5&\u01eb\n&\3&\3&\3\'\3\'\3\'\3(\3(\3(\3)\3)\3"+
		")\2\2*\2\4\6\b\n\f\16\20\22\24\26\30\32\34\36 \"$&(*,.\60\62\64\668:<"+
		">@BDFHJLNP\2\2\2\u022c\2U\3\2\2\2\4W\3\2\2\2\6}\3\2\2\2\b\u0087\3\2\2"+
		"\2\n\u0099\3\2\2\2\f\u009b\3\2\2\2\16\u00ad\3\2\2\2\20\u00b7\3\2\2\2\22"+
		"\u00c9\3\2\2\2\24\u00da\3\2\2\2\26\u00dc\3\2\2\2\30\u00df\3\2\2\2\32\u00e9"+
		"\3\2\2\2\34\u00ee\3\2\2\2\36\u0107\3\2\2\2 \u010b\3\2\2\2\"\u0118\3\2"+
		"\2\2$\u0124\3\2\2\2&\u0126\3\2\2\2(\u012b\3\2\2\2*\u012d\3\2\2\2,\u0136"+
		"\3\2\2\2.\u013a\3\2\2\2\60\u0152\3\2\2\2\62\u016a\3\2\2\2\64\u0171\3\2"+
		"\2\2\66\u0178\3\2\2\28\u0184\3\2\2\2:\u018e\3\2\2\2<\u0197\3\2\2\2>\u019c"+
		"\3\2\2\2@\u01a8\3\2\2\2B\u01b2\3\2\2\2D\u01b8\3\2\2\2F\u01be\3\2\2\2H"+
		"\u01c0\3\2\2\2J\u01c2\3\2\2\2L\u01ee\3\2\2\2N\u01f1\3\2\2\2P\u01f4\3\2"+
		"\2\2RV\5\34\17\2SV\5\4\3\2TV\5\b\5\2UR\3\2\2\2US\3\2\2\2UT\3\2\2\2V\3"+
		"\3\2\2\2WX\7\3\2\2XY\7\4\2\2Y`\7\5\2\2Z[\5,\27\2[\\\7\6\2\2\\_\3\2\2\2"+
		"]_\5J&\2^Z\3\2\2\2^]\3\2\2\2_b\3\2\2\2`^\3\2\2\2`a\3\2\2\2ac\3\2\2\2b"+
		"`\3\2\2\2cj\5\6\4\2de\5,\27\2ef\7\6\2\2fi\3\2\2\2gi\5J&\2hd\3\2\2\2hg"+
		"\3\2\2\2il\3\2\2\2jh\3\2\2\2jk\3\2\2\2kp\3\2\2\2lj\3\2\2\2mn\7\7\2\2n"+
		"o\7\b\2\2oq\7\t\2\2pm\3\2\2\2pq\3\2\2\2qr\3\2\2\2rs\7\n\2\2st\7\13\2\2"+
		"tv\7\f\2\2uw\5\n\6\2vu\3\2\2\2wx\3\2\2\2xv\3\2\2\2xy\3\2\2\2yz\3\2\2\2"+
		"z{\7\r\2\2{|\7\2\2\3|\5\3\2\2\2}~\7\16\2\2~\177\7\17\2\2\177\u0080\7\20"+
		"\2\2\u0080\u0081\7\21\2\2\u0081\u0082\7\22\2\2\u0082\u0083\7\23\2\2\u0083"+
		"\u0084\7\22\2\2\u0084\u0085\7\24\2\2\u0085\u0086\7\6\2\2\u0086\7\3\2\2"+
		"\2\u0087\u0088\7\3\2\2\u0088\u0089\7\4\2\2\u0089\u008e\7\5\2\2\u008a\u008b"+
		"\5,\27\2\u008b\u008c\7\6\2\2\u008c\u008f\3\2\2\2\u008d\u008f\5J&\2\u008e"+
		"\u008a\3\2\2\2\u008e\u008d\3\2\2\2\u008f\u0090\3\2\2\2\u0090\u008e\3\2"+
		"\2\2\u0090\u0091\3\2\2\2\u0091\u0092\3\2\2\2\u0092\u0093\7\2\2\3\u0093"+
		"\t\3\2\2\2\u0094\u009a\5\20\t\2\u0095\u009a\5\22\n\2\u0096\u009a\5\30"+
		"\r\2\u0097\u009a\5\32\16\2\u0098\u009a\7\25\2\2\u0099\u0094\3\2\2\2\u0099"+
		"\u0095\3\2\2\2\u0099\u0096\3\2\2\2\u0099\u0097\3\2\2\2\u0099\u0098\3\2"+
		"\2\2\u009a\13\3\2\2\2\u009b\u009c\7\26\2\2\u009c\u009d\5\60\31\2\u009d"+
		"\u009f\7\27\2\2\u009e\u00a0\5\24\13\2\u009f\u009e\3\2\2\2\u00a0\u00a1"+
		"\3\2\2\2\u00a1\u009f\3\2\2\2\u00a1\u00a2\3\2\2\2\u00a2\u00a9\3\2\2\2\u00a3"+
		"\u00a5\7\30\2\2\u00a4\u00a6\5\24\13\2\u00a5\u00a4\3\2\2\2\u00a6\u00a7"+
		"\3\2\2\2\u00a7\u00a5\3\2\2\2\u00a7\u00a8\3\2\2\2\u00a8\u00aa\3\2\2\2\u00a9"+
		"\u00a3\3\2\2\2\u00a9\u00aa\3\2\2\2\u00aa\u00ab\3\2\2\2\u00ab\u00ac\7\r"+
		"\2\2\u00ac\r\3\2\2\2\u00ad\u00ae\7\31\2\2\u00ae\u00af\5\60\31\2\u00af"+
		"\u00b1\7\f\2\2\u00b0\u00b2\5\24\13\2\u00b1\u00b0\3\2\2\2\u00b2\u00b3\3"+
		"\2\2\2\u00b3\u00b1\3\2\2\2\u00b3\u00b4\3\2\2\2\u00b4\u00b5\3\2\2\2\u00b5"+
		"\u00b6\7\r\2\2\u00b6\17\3\2\2\2\u00b7\u00b8\7\26\2\2\u00b8\u00b9\5\60"+
		"\31\2\u00b9\u00bb\7\27\2\2\u00ba\u00bc\5\n\6\2\u00bb\u00ba\3\2\2\2\u00bc"+
		"\u00bd\3\2\2\2\u00bd\u00bb\3\2\2\2\u00bd\u00be\3\2\2\2\u00be\u00c5\3\2"+
		"\2\2\u00bf\u00c1\7\30\2\2\u00c0\u00c2\5\n\6\2\u00c1\u00c0\3\2\2\2\u00c2"+
		"\u00c3\3\2\2\2\u00c3\u00c1\3\2\2\2\u00c3\u00c4\3\2\2\2\u00c4\u00c6\3\2"+
		"\2\2\u00c5\u00bf\3\2\2\2\u00c5\u00c6\3\2\2\2\u00c6\u00c7\3\2\2\2\u00c7"+
		"\u00c8\7\r\2\2\u00c8\21\3\2\2\2\u00c9\u00ca\7\31\2\2\u00ca\u00cb\5\60"+
		"\31\2\u00cb\u00cd\7\f\2\2\u00cc\u00ce\5\n\6\2\u00cd\u00cc\3\2\2\2\u00ce"+
		"\u00cf\3\2\2\2\u00cf\u00cd\3\2\2\2\u00cf\u00d0\3\2\2\2\u00d0\u00d1\3\2"+
		"\2\2\u00d1\u00d2\7\r\2\2\u00d2\23\3\2\2\2\u00d3\u00db\7\32\2\2\u00d4\u00db"+
		"\5\f\7\2\u00d5\u00db\5\16\b\2\u00d6\u00db\5\32\16\2\u00d7\u00d8\7\33\2"+
		"\2\u00d8\u00db\5B\"\2\u00d9\u00db\5\26\f\2\u00da\u00d3\3\2\2\2\u00da\u00d4"+
		"\3\2\2\2\u00da\u00d5\3\2\2\2\u00da\u00d6\3\2\2\2\u00da\u00d7\3\2\2\2\u00da"+
		"\u00d9\3\2\2\2\u00db\25\3\2\2\2\u00dc\u00dd\7\34\2\2\u00dd\u00de\5\60"+
		"\31\2\u00de\27\3\2\2\2\u00df\u00e0\7\35\2\2\u00e0\u00e1\7\16\2\2\u00e1"+
		"\u00e2\7\21\2\2\u00e2\u00e3\5\60\31\2\u00e3\u00e4\7\23\2\2\u00e4\u00e5"+
		"\5\60\31\2\u00e5\u00e6\7\24\2\2\u00e6\u00e7\7\36\2\2\u00e7\u00e8\5<\37"+
		"\2\u00e8\31\3\2\2\2\u00e9\u00ea\7\35\2\2\u00ea\u00eb\5@!\2\u00eb\u00ec"+
		"\7\36\2\2\u00ec\u00ed\5\60\31\2\u00ed\33\3\2\2\2\u00ee\u00ef\7\3\2\2\u00ef"+
		"\u00f0\7\4\2\2\u00f0\u00f8\7\5\2\2\u00f1\u00f2\5,\27\2\u00f2\u00f3\7\6"+
		"\2\2\u00f3\u00f7\3\2\2\2\u00f4\u00f7\5J&\2\u00f5\u00f7\5L\'\2\u00f6\u00f1"+
		"\3\2\2\2\u00f6\u00f4\3\2\2\2\u00f6\u00f5\3\2\2\2\u00f7\u00fa\3\2\2\2\u00f8"+
		"\u00f6\3\2\2\2\u00f8\u00f9\3\2\2\2\u00f9\u00fb\3\2\2\2\u00fa\u00f8\3\2"+
		"\2\2\u00fb\u00fc\7\7\2\2\u00fc\u00fd\7\b\2\2\u00fd\u0101\7\t\2\2\u00fe"+
		"\u0100\5 \21\2\u00ff\u00fe\3\2\2\2\u0100\u0103\3\2\2\2\u0101\u00ff\3\2"+
		"\2\2\u0101\u0102\3\2\2\2\u0102\u0104\3\2\2\2\u0103\u0101\3\2\2\2\u0104"+
		"\u0105\5\36\20\2\u0105\u0106\7\2\2\3\u0106\35\3\2\2\2\u0107\u0108\7\n"+
		"\2\2\u0108\u0109\7\13\2\2\u0109\u010a\5\"\22\2\u010a\37\3\2\2\2\u010b"+
		"\u010c\7\7\2\2\u010c\u010d\5\60\31\2\u010d\u010e\5\"\22\2\u010e!\3\2\2"+
		"\2\u010f\u0110\7\3\2\2\u0110\u0114\7\37\2\2\u0111\u0112\5,\27\2\u0112"+
		"\u0113\7\6\2\2\u0113\u0115\3\2\2\2\u0114\u0111\3\2\2\2\u0115\u0116\3\2"+
		"\2\2\u0116\u0114\3\2\2\2\u0116\u0117\3\2\2\2\u0117\u0119\3\2\2\2\u0118"+
		"\u010f\3\2\2\2\u0118\u0119\3\2\2\2\u0119\u011a\3\2\2\2\u011a\u011c\7\f"+
		"\2\2\u011b\u011d\5\24\13\2\u011c\u011b\3\2\2\2\u011d\u011e\3\2\2\2\u011e"+
		"\u011c\3\2\2\2\u011e\u011f\3\2\2\2\u011f\u0120\3\2\2\2\u0120\u0121\7\r"+
		"\2\2\u0121#\3\2\2\2\u0122\u0125\5&\24\2\u0123\u0125\5*\26\2\u0124\u0122"+
		"\3\2\2\2\u0124\u0123\3\2\2\2\u0125%\3\2\2\2\u0126\u0127\5(\25\2\u0127"+
		"\'\3\2\2\2\u0128\u012c\7 \2\2\u0129\u012c\7!\2\2\u012a\u012c\7\20\2\2"+
		"\u012b\u0128\3\2\2\2\u012b\u0129\3\2\2\2\u012b\u012a\3\2\2\2\u012c)\3"+
		"\2\2\2\u012d\u012e\5&\24\2\u012e\u012f\7\21\2\2\u012f\u0132\7\22\2\2\u0130"+
		"\u0131\7\23\2\2\u0131\u0133\7\22\2\2\u0132\u0130\3\2\2\2\u0132\u0133\3"+
		"\2\2\2\u0133\u0134\3\2\2\2\u0134\u0135\7\24\2\2\u0135+\3\2\2\2\u0136\u0137"+
		"\7\"\2\2\u0137\u0138\7\17\2\2\u0138\u0139\5$\23\2\u0139-\3\2\2\2\u013a"+
		"\u013b\5\60\31\2\u013b/\3\2\2\2\u013c\u0153\5\62\32\2\u013d\u0153\5:\36"+
		"\2\u013e\u0153\5@!\2\u013f\u0140\7\"\2\2\u0140\u0149\7#\2\2\u0141\u0146"+
		"\5.\30\2\u0142\u0143\7\23\2\2\u0143\u0145\5.\30\2\u0144\u0142\3\2\2\2"+
		"\u0145\u0148\3\2\2\2\u0146\u0144\3\2\2\2\u0146\u0147\3\2\2\2\u0147\u014a"+
		"\3\2\2\2\u0148\u0146\3\2\2\2\u0149\u0141\3\2\2\2\u0149\u014a\3\2\2\2\u014a"+
		"\u014b\3\2\2\2\u014b\u0153\7$\2\2\u014c\u014d\7#\2\2\u014d\u014e\5\60"+
		"\31\2\u014e\u014f\7$\2\2\u014f\u0153\3\2\2\2\u0150\u0153\58\35\2\u0151"+
		"\u0153\5(\25\2\u0152\u013c\3\2\2\2\u0152\u013d\3\2\2\2\u0152\u013e\3\2"+
		"\2\2\u0152\u013f\3\2\2\2\u0152\u014c\3\2\2\2\u0152\u0150\3\2\2\2\u0152"+
		"\u0151\3\2\2\2\u0153\u015a\3\2\2\2\u0154\u0157\5\64\33\2\u0155\u0157\5"+
		"\66\34\2\u0156\u0154\3\2\2\2\u0156\u0155\3\2\2\2\u0157\u0158\3\2\2\2\u0158"+
		"\u0159\5\60\31\2\u0159\u015b\3\2\2\2\u015a\u0156\3\2\2\2\u015a\u015b\3"+
		"\2\2\2\u015b\61\3\2\2\2\u015c\u015e\7%\2\2\u015d\u015c\3\2\2\2\u015d\u015e"+
		"\3\2\2\2\u015e\u015f\3\2\2\2\u015f\u016b\7\22\2\2\u0160\u016b\7&\2\2\u0161"+
		"\u016b\7\'\2\2\u0162\u0163\7(\2\2\u0163\u016b\7)\2\2\u0164\u0167\5D#\2"+
		"\u0165\u0167\7*\2\2\u0166\u0164\3\2\2\2\u0166\u0165\3\2\2\2\u0167\u0168"+
		"\3\2\2\2\u0168\u016b\7+\2\2\u0169\u016b\7,\2\2\u016a\u015d\3\2\2\2\u016a"+
		"\u0160\3\2\2\2\u016a\u0161\3\2\2\2\u016a\u0162\3\2\2\2\u016a\u0166\3\2"+
		"\2\2\u016a\u0169\3\2\2\2\u016b\63\3\2\2\2\u016c\u0172\7-\2\2\u016d\u0172"+
		"\7%\2\2\u016e\u0172\7.\2\2\u016f\u0172\7/\2\2\u0170\u0172\7\60\2\2\u0171"+
		"\u016c\3\2\2\2\u0171\u016d\3\2\2\2\u0171\u016e\3\2\2\2\u0171\u016f\3\2"+
		"\2\2\u0171\u0170\3\2\2\2\u0172\65\3\2\2\2\u0173\u0179\7\4\2\2\u0174\u0179"+
		"\7\61\2\2\u0175\u0179\7\62\2\2\u0176\u0179\7\63\2\2\u0177\u0179\7\64\2"+
		"\2\u0178\u0173\3\2\2\2\u0178\u0174\3\2\2\2\u0178\u0175\3\2\2\2\u0178\u0176"+
		"\3\2\2\2\u0178\u0177\3\2\2\2\u0179\67\3\2\2\2\u017a\u0185\7\65\2\2\u017b"+
		"\u0185\7\66\2\2\u017c\u017d\7\67\2\2\u017d\u017e\78\2\2\u017e\u0185\5"+
		"F$\2\u017f\u0180\79\2\2\u0180\u0181\78\2\2\u0181\u0185\5F$\2\u0182\u0183"+
		"\7:\2\2\u0183\u0185\5\60\31\2\u0184\u017a\3\2\2\2\u0184\u017b\3\2\2\2"+
		"\u0184\u017c\3\2\2\2\u0184\u017f\3\2\2\2\u0184\u0182\3\2\2\2\u01859\3"+
		"\2\2\2\u0186\u018f\5<\37\2\u0187\u0188\7;\2\2\u0188\u0189\7\21\2\2\u0189"+
		"\u018a\5\60\31\2\u018a\u018b\7\23\2\2\u018b\u018c\5\60\31\2\u018c\u018d"+
		"\7\24\2\2\u018d\u018f\3\2\2\2\u018e\u0186\3\2\2\2\u018e\u0187\3\2\2\2"+
		"\u018f;\3\2\2\2\u0190\u0198\5> \2\u0191\u0198\7<\2\2\u0192\u0198\7=\2"+
		"\2\u0193\u0198\7\67\2\2\u0194\u0198\7*\2\2\u0195\u0198\5D#\2\u0196\u0198"+
		"\79\2\2\u0197\u0190\3\2\2\2\u0197\u0191\3\2\2\2\u0197\u0192\3\2\2\2\u0197"+
		"\u0193\3\2\2\2\u0197\u0194\3\2\2\2\u0197\u0195\3\2\2\2\u0197\u0196\3\2"+
		"\2\2\u0198=\3\2\2\2\u0199\u019d\7>\2\2\u019a\u019d\7?\2\2\u019b\u019d"+
		"\7@\2\2\u019c\u0199\3\2\2\2\u019c\u019a\3\2\2\2\u019c\u019b\3\2\2\2\u019d"+
		"?\3\2\2\2\u019e\u01a9\7\"\2\2\u019f\u01a0\7\"\2\2\u01a0\u01a1\7\21\2\2"+
		"\u01a1\u01a4\5\60\31\2\u01a2\u01a3\7\23\2\2\u01a3\u01a5\5\60\31\2\u01a4"+
		"\u01a2\3\2\2\2\u01a4\u01a5\3\2\2\2\u01a5\u01a6\3\2\2\2\u01a6\u01a7\7\24"+
		"\2\2\u01a7\u01a9\3\2\2\2\u01a8\u019e\3\2\2\2\u01a8\u019f\3\2\2\2\u01a9"+
		"A\3\2\2\2\u01aa\u01ab\7A\2\2\u01ab\u01b3\5F$\2\u01ac\u01ad\7B\2\2\u01ad"+
		"\u01b3\5F$\2\u01ae\u01af\7C\2\2\u01af\u01b3\5D#\2\u01b0\u01b1\7\f\2\2"+
		"\u01b1\u01b3\7D\2\2\u01b2\u01aa\3\2\2\2\u01b2\u01ac\3\2\2\2\u01b2\u01ae"+
		"\3\2\2\2\u01b2\u01b0\3\2\2\2\u01b3C\3\2\2\2\u01b4\u01b9\7E\2\2\u01b5\u01b9"+
		"\7F\2\2\u01b6\u01b9\7G\2\2\u01b7\u01b9\7H\2\2\u01b8\u01b4\3\2\2\2\u01b8"+
		"\u01b5\3\2\2\2\u01b8\u01b6\3\2\2\2\u01b8\u01b7\3\2\2\2\u01b9E\3\2\2\2"+
		"\u01ba\u01bf\7I\2\2\u01bb\u01bf\7J\2\2\u01bc\u01bf\7K\2\2\u01bd\u01bf"+
		"\7L\2\2\u01be\u01ba\3\2\2\2\u01be\u01bb\3\2\2\2\u01be\u01bc\3\2\2\2\u01be"+
		"\u01bd\3\2\2\2\u01bfG\3\2\2\2\u01c0\u01c1\5,\27\2\u01c1I\3\2\2\2\u01c2"+
		"\u01c3\7\"\2\2\u01c3\u01c4\7\17\2\2\u01c4\u01c5\7M\2\2\u01c5\u01ce\7#"+
		"\2\2\u01c6\u01cb\5H%\2\u01c7\u01c8\7\23\2\2\u01c8\u01ca\5H%\2\u01c9\u01c7"+
		"\3\2\2\2\u01ca\u01cd\3\2\2\2\u01cb\u01c9\3\2\2\2\u01cb\u01cc\3\2\2\2\u01cc"+
		"\u01cf\3\2\2\2\u01cd\u01cb\3\2\2\2\u01ce\u01c6\3\2\2\2\u01ce\u01cf\3\2"+
		"\2\2\u01cf\u01d0\3\2\2\2\u01d0\u01d1\7$\2\2\u01d1\u01d4\7N\2\2\u01d2\u01d5"+
		"\5&\24\2\u01d3\u01d5\7O\2\2\u01d4\u01d2\3\2\2\2\u01d4\u01d3\3\2\2\2\u01d5"+
		"\u01df\3\2\2\2\u01d6\u01d7\7\3\2\2\u01d7\u01db\7\37\2\2\u01d8\u01d9\5"+
		",\27\2\u01d9\u01da\7\6\2\2\u01da\u01dc\3\2\2\2\u01db\u01d8\3\2\2\2\u01dc"+
		"\u01dd\3\2\2\2\u01dd\u01db\3\2\2\2\u01dd\u01de\3\2\2\2\u01de\u01e0\3\2"+
		"\2\2\u01df\u01d6\3\2\2\2\u01df\u01e0\3\2\2\2\u01e0\u01e1\3\2\2\2\u01e1"+
		"\u01e3\7\f\2\2\u01e2\u01e4\5\24\13\2\u01e3\u01e2\3\2\2\2\u01e4\u01e5\3"+
		"\2\2\2\u01e5\u01e3\3\2\2\2\u01e5\u01e6\3\2\2\2\u01e6\u01e7\3\2\2\2\u01e7"+
		"\u01ea\7P\2\2\u01e8\u01eb\5\60\31\2\u01e9\u01eb\7O\2\2\u01ea\u01e8\3\2"+
		"\2\2\u01ea\u01e9\3\2\2\2\u01eb\u01ec\3\2\2\2\u01ec\u01ed\7\r\2\2\u01ed"+
		"K\3\2\2\2\u01ee\u01ef\7Q\2\2\u01ef\u01f0\5N(\2\u01f0M\3\2\2\2\u01f1\u01f2"+
		"\5P)\2\u01f2\u01f3\7R\2\2\u01f3O\3\2\2\2\u01f4\u01f5\7\"\2\2\u01f5Q\3"+
		"\2\2\28U^`hjpx\u008e\u0090\u0099\u00a1\u00a7\u00a9\u00b3\u00bd\u00c3\u00c5"+
		"\u00cf\u00da\u00f6\u00f8\u0101\u0116\u0118\u011e\u0124\u012b\u0132\u0146"+
		"\u0149\u0152\u0156\u015a\u015d\u0166\u016a\u0171\u0178\u0184\u018e\u0197"+
		"\u019c\u01a4\u01a8\u01b2\u01b8\u01be\u01cb\u01ce\u01d4\u01dd\u01df\u01e5"+
		"\u01ea";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}