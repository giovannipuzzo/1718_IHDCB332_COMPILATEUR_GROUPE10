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
		DECLARE=1, AND=2, RETAIN=3, SEMICOLON=4, BY=5, DEFAULT=6, DO=7, DONE=8, 
		ARENA=9, AS=10, SQUARE=11, LBRACKET=12, POSITIVE=13, COMMA=14, RBRACKET=15, 
		SKIP=16, IF=17, THEN=18, ELSE=19, WHILE=20, NOINSTR=21, NEXT=22, COMPUTE=23, 
		SET=24, TO=25, WHEN=26, YOUR=27, TURN=28, LOCAL=29, BOOLEAN=30, INTEGER=31, 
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
		null, "DECLARE", "AND", "RETAIN", "SEMICOLON", "BY", "DEFAULT", "DO", 
		"DONE", "ARENA", "AS", "SQUARE", "LBRACKET", "POSITIVE", "COMMA", "RBRACKET", 
		"SKIP", "IF", "THEN", "ELSE", "WHILE", "NOINSTR", "NEXT", "COMPUTE", "SET", 
		"TO", "WHEN", "YOUR", "TURN", "LOCAL", "BOOLEAN", "INTEGER", "ID", "LPAREN", 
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
		public List<ClauseWhenContext> clauseWhen() {
			return getRuleContexts(ClauseWhenContext.class);
		}
		public ClauseWhenContext clauseWhen(int i) {
			return getRuleContext(ClauseWhenContext.class,i);
		}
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
			setState(105);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==WHEN || _la==ID) {
				{
				setState(103);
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
				case 3:
					{
					setState(102);
					clauseWhen();
					}
					break;
				}
				}
				setState(107);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(108);
			match(BY);
			setState(109);
			match(DEFAULT);
			setState(110);
			match(DO);
			setState(112); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(111);
				worldInstruction();
				}
				}
				setState(114); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << SKIP) | (1L << IF) | (1L << WHILE) | (1L << SET))) != 0) );
			setState(116);
			match(DONE);
			setState(117);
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
			setState(119);
			match(ARENA);
			setState(120);
			match(AS);
			setState(121);
			match(SQUARE);
			setState(122);
			match(LBRACKET);
			setState(123);
			match(POSITIVE);
			setState(124);
			match(COMMA);
			setState(125);
			match(POSITIVE);
			setState(126);
			match(RBRACKET);
			setState(127);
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
			setState(129);
			match(DECLARE);
			setState(130);
			match(AND);
			setState(131);
			match(RETAIN);
			setState(136); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				setState(136);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,6,_ctx) ) {
				case 1:
					{
					setState(132);
					varDecl();
					setState(133);
					match(SEMICOLON);
					}
					break;
				case 2:
					{
					setState(135);
					fctDecl();
					}
					break;
				}
				}
				setState(138); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==ID );
			setState(140);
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
			setState(147);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,8,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(142);
				ifInstrWorld();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(143);
				whileInstrWorld();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(144);
				popWorld();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(145);
				setVariable();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(146);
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
			setState(149);
			match(IF);
			setState(150);
			exprD();
			setState(151);
			match(THEN);
			setState(153); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(152);
				instruction();
				}
				}
				setState(155); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << IF) | (1L << WHILE) | (1L << NOINSTR) | (1L << NEXT) | (1L << COMPUTE) | (1L << SET))) != 0) );
			setState(163);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ELSE) {
				{
				setState(157);
				match(ELSE);
				setState(159); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(158);
					instruction();
					}
					}
					setState(161); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << IF) | (1L << WHILE) | (1L << NOINSTR) | (1L << NEXT) | (1L << COMPUTE) | (1L << SET))) != 0) );
				}
			}

			setState(165);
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
			setState(167);
			match(WHILE);
			setState(168);
			exprD();
			setState(169);
			match(DO);
			setState(171); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(170);
				instruction();
				}
				}
				setState(173); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << IF) | (1L << WHILE) | (1L << NOINSTR) | (1L << NEXT) | (1L << COMPUTE) | (1L << SET))) != 0) );
			setState(175);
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
			setState(177);
			match(IF);
			setState(178);
			exprD();
			setState(179);
			match(THEN);
			setState(181); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(180);
				worldInstruction();
				}
				}
				setState(183); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << SKIP) | (1L << IF) | (1L << WHILE) | (1L << SET))) != 0) );
			setState(191);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ELSE) {
				{
				setState(185);
				match(ELSE);
				setState(187); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(186);
					worldInstruction();
					}
					}
					setState(189); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << SKIP) | (1L << IF) | (1L << WHILE) | (1L << SET))) != 0) );
				}
			}

			setState(193);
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
			setState(195);
			match(WHILE);
			setState(196);
			exprD();
			setState(197);
			match(DO);
			setState(199); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(198);
				worldInstruction();
				}
				}
				setState(201); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << SKIP) | (1L << IF) | (1L << WHILE) | (1L << SET))) != 0) );
			setState(203);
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
			setState(212);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NOINSTR:
				enterOuterAlt(_localctx, 1);
				{
				setState(205);
				match(NOINSTR);
				}
				break;
			case IF:
				enterOuterAlt(_localctx, 2);
				{
				setState(206);
				ifInstr();
				}
				break;
			case WHILE:
				enterOuterAlt(_localctx, 3);
				{
				setState(207);
				whileInstr();
				}
				break;
			case SET:
				enterOuterAlt(_localctx, 4);
				{
				setState(208);
				setVariable();
				}
				break;
			case NEXT:
				enterOuterAlt(_localctx, 5);
				{
				setState(209);
				match(NEXT);
				setState(210);
				action();
				}
				break;
			case COMPUTE:
				enterOuterAlt(_localctx, 6);
				{
				setState(211);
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
			setState(214);
			match(COMPUTE);
			setState(215);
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
			setState(217);
			match(SET);
			setState(218);
			match(ARENA);
			setState(219);
			match(LBRACKET);
			setState(220);
			exprD();
			setState(221);
			match(COMMA);
			setState(222);
			exprD();
			setState(223);
			match(RBRACKET);
			setState(224);
			match(TO);
			setState(225);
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
			setState(227);
			match(SET);
			setState(228);
			exprG();
			setState(229);
			match(TO);
			setState(230);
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
			setState(232);
			match(DECLARE);
			setState(233);
			match(AND);
			setState(234);
			match(RETAIN);
			setState(242);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==ID || _la==IMPORT) {
				{
				setState(240);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,18,_ctx) ) {
				case 1:
					{
					setState(235);
					varDecl();
					setState(236);
					match(SEMICOLON);
					}
					break;
				case 2:
					{
					setState(238);
					fctDecl();
					}
					break;
				case 3:
					{
					setState(239);
					impDecl();
					}
					break;
				}
				}
				setState(244);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(245);
			match(WHEN);
			setState(246);
			match(YOUR);
			setState(247);
			match(TURN);
			setState(251);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==WHEN) {
				{
				{
				setState(248);
				clauseWhen();
				}
				}
				setState(253);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(254);
			clauseDefault();
			setState(255);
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
			setState(257);
			match(BY);
			setState(258);
			match(DEFAULT);
			setState(259);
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
			setState(261);
			match(WHEN);
			setState(262);
			exprD();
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
			setState(274);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DECLARE) {
				{
				setState(265);
				match(DECLARE);
				setState(266);
				match(LOCAL);
				setState(270); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(267);
					varDecl();
					setState(268);
					match(SEMICOLON);
					}
					}
					setState(272); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==ID );
				}
			}

			setState(276);
			match(DO);
			setState(278); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(277);
				instruction();
				}
				}
				setState(280); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << IF) | (1L << WHILE) | (1L << NOINSTR) | (1L << NEXT) | (1L << COMPUTE) | (1L << SET))) != 0) );
			setState(282);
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
			setState(286);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,24,_ctx) ) {
			case 1:
				_localctx = new NameOfScalarContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(284);
				scalar();
				}
				break;
			case 2:
				_localctx = new NameOfArrayContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(285);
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
			setState(288);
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
			setState(293);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case BOOLEAN:
				_localctx = new BoolContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(290);
				match(BOOLEAN);
				}
				break;
			case INTEGER:
				_localctx = new IntContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(291);
				match(INTEGER);
				}
				break;
			case SQUARE:
				_localctx = new NameOfSquareContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(292);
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
			setState(295);
			scalar();
			setState(296);
			match(LBRACKET);
			setState(297);
			match(POSITIVE);
			setState(300);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(298);
				match(COMMA);
				setState(299);
				match(POSITIVE);
				}
			}

			setState(302);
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
			setState(304);
			match(ID);
			setState(305);
			match(AS);
			setState(306);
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
			setState(308);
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
			setState(332);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,29,_ctx) ) {
			case 1:
				{
				setState(310);
				exprEnt();
				}
				break;
			case 2:
				{
				setState(311);
				exprCase();
				}
				break;
			case 3:
				{
				setState(312);
				exprG();
				}
				break;
			case 4:
				{
				setState(313);
				match(ID);
				setState(314);
				match(LPAREN);
				setState(323);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (((((_la - 11)) & ~0x3f) == 0 && ((1L << (_la - 11)) & ((1L << (SQUARE - 11)) | (1L << (POSITIVE - 11)) | (1L << (BOOLEAN - 11)) | (1L << (INTEGER - 11)) | (1L << (ID - 11)) | (1L << (LPAREN - 11)) | (1L << (MINUS - 11)) | (1L << (LATITUDE - 11)) | (1L << (LONGITUDE - 11)) | (1L << (GRID - 11)) | (1L << (AMMO - 11)) | (1L << (LIFE - 11)) | (1L << (TRUE - 11)) | (1L << (FALSE - 11)) | (1L << (ENNEMI - 11)) | (1L << (GRAAL - 11)) | (1L << (NOT - 11)) | (1L << (NEARBY - 11)) | (1L << (ZOMBIE - 11)) | (1L << (PLAYER - 11)) | (1L << (DIRT - 11)) | (1L << (ROCK - 11)) | (1L << (VINES - 11)) | (1L << (MAP - 11)) | (1L << (RADIO - 11)) | (1L << (FRUITS - 11)) | (1L << (SODA - 11)))) != 0)) {
					{
					setState(315);
					exprDFuncVar();
					setState(320);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==COMMA) {
						{
						{
						setState(316);
						match(COMMA);
						setState(317);
						exprDFuncVar();
						}
						}
						setState(322);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
				}

				setState(325);
				match(RPAREN);
				}
				break;
			case 5:
				{
				setState(326);
				match(LPAREN);
				setState(327);
				exprD();
				setState(328);
				match(RPAREN);
				}
				break;
			case 6:
				{
				setState(330);
				exprBool();
				}
				break;
			case 7:
				{
				setState(331);
				primitive();
				}
				break;
			}
			setState(340);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,31,_ctx) ) {
			case 1:
				{
				setState(336);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case MINUS:
				case PLUS:
				case MULTI:
				case DIVISION:
				case MODULO:
					{
					setState(334);
					operation();
					}
					break;
				case AND:
				case OR:
				case LESSTHAN:
				case GREATERTHAN:
				case EQUALS:
					{
					setState(335);
					operator();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(338);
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
			setState(356);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case POSITIVE:
			case MINUS:
				_localctx = new NumContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(343);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==MINUS) {
					{
					setState(342);
					match(MINUS);
					}
				}

				setState(345);
				match(POSITIVE);
				}
				break;
			case LATITUDE:
				_localctx = new NameOfLatitudeContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(346);
				match(LATITUDE);
				}
				break;
			case LONGITUDE:
				_localctx = new NameOfLongitudeContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(347);
				match(LONGITUDE);
				}
				break;
			case GRID:
				_localctx = new NameOfGridSizeContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(348);
				match(GRID);
				setState(349);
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
				setState(352);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case MAP:
				case RADIO:
				case FRUITS:
				case SODA:
					{
					setState(350);
					usable();
					}
					break;
				case AMMO:
					{
					setState(351);
					match(AMMO);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(354);
				match(COUNT);
				}
				break;
			case LIFE:
				_localctx = new NameOfLifeContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(355);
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
			setState(363);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case PLUS:
				_localctx = new NameOfPlusContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(358);
				match(PLUS);
				}
				break;
			case MINUS:
				_localctx = new NameOfMinusContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(359);
				match(MINUS);
				}
				break;
			case MULTI:
				_localctx = new NameOfMultiContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(360);
				match(MULTI);
				}
				break;
			case DIVISION:
				_localctx = new NameOfDivionContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(361);
				match(DIVISION);
				}
				break;
			case MODULO:
				_localctx = new NameOfModuloContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(362);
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
			setState(370);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case AND:
				_localctx = new NameOfAndContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(365);
				match(AND);
				}
				break;
			case OR:
				_localctx = new NameOfOrContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(366);
				match(OR);
				}
				break;
			case LESSTHAN:
				_localctx = new NameOfLessthanContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(367);
				match(LESSTHAN);
				}
				break;
			case GREATERTHAN:
				_localctx = new NameOfgreaterthanContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(368);
				match(GREATERTHAN);
				}
				break;
			case EQUALS:
				_localctx = new NameOfEqualsContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(369);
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
			setState(382);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TRUE:
				_localctx = new NameOfTrueContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(372);
				match(TRUE);
				}
				break;
			case FALSE:
				_localctx = new NameOfFalseContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(373);
				match(FALSE);
				}
				break;
			case ENNEMI:
				_localctx = new NameOfEnnemiIsDirectionContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(374);
				match(ENNEMI);
				setState(375);
				match(IS);
				{
				setState(376);
				direction();
				}
				}
				break;
			case GRAAL:
				_localctx = new NameOfGraalIsDirectionContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(377);
				match(GRAAL);
				setState(378);
				match(IS);
				{
				setState(379);
				direction();
				}
				}
				break;
			case NOT:
				_localctx = new NameOfNotExprDContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(380);
				match(NOT);
				setState(381);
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
			setState(392);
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
				setState(384);
				content();
				}
				break;
			case NEARBY:
				_localctx = new NameOfExprCaseContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(385);
				match(NEARBY);
				setState(386);
				match(LBRACKET);
				setState(387);
				exprD();
				setState(388);
				match(COMMA);
				setState(389);
				exprD();
				setState(390);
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
			setState(401);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DIRT:
			case ROCK:
			case VINES:
				_localctx = new NameOfCaseContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(394);
				rcase();
				}
				break;
			case ZOMBIE:
				_localctx = new NameOfZombieContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(395);
				match(ZOMBIE);
				}
				break;
			case PLAYER:
				_localctx = new NameOfPlayerContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(396);
				match(PLAYER);
				}
				break;
			case ENNEMI:
				_localctx = new NameOfEnnemiContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(397);
				match(ENNEMI);
				}
				break;
			case AMMO:
				_localctx = new NameOfAmmoContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(398);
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
				setState(399);
				usable();
				}
				break;
			case GRAAL:
				_localctx = new NameOfGraalContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(400);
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
			setState(406);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DIRT:
				_localctx = new NameOfDirtContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(403);
				match(DIRT);
				}
				break;
			case ROCK:
				_localctx = new NameOfRockContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(404);
				match(ROCK);
				}
				break;
			case VINES:
				_localctx = new NameOfVinesContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(405);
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
			setState(418);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,42,_ctx) ) {
			case 1:
				_localctx = new NameOfIDContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(408);
				match(ID);
				}
				break;
			case 2:
				_localctx = new NameOfExprGContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(409);
				match(ID);
				setState(410);
				match(LBRACKET);
				setState(411);
				exprD();
				setState(414);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(412);
					match(COMMA);
					setState(413);
					exprD();
					}
				}

				setState(416);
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
			setState(428);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case MOVE:
				_localctx = new NameOfMoveDirectionContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(420);
				match(MOVE);
				{
				setState(421);
				direction();
				}
				}
				break;
			case SHOOT:
				_localctx = new NameOfShootDirectionContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(422);
				match(SHOOT);
				{
				setState(423);
				direction();
				}
				}
				break;
			case USE:
				_localctx = new NameOfUseUsableContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(424);
				match(USE);
				{
				setState(425);
				usable();
				}
				}
				break;
			case DO:
				_localctx = new NameOfDoNothingContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(426);
				match(DO);
				setState(427);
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
			setState(434);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case MAP:
				_localctx = new NameOfMapContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(430);
				match(MAP);
				}
				break;
			case RADIO:
				_localctx = new NameOfRadioContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(431);
				match(RADIO);
				}
				break;
			case FRUITS:
				_localctx = new NameOfFruitsContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(432);
				match(FRUITS);
				}
				break;
			case SODA:
				_localctx = new NameOfSodaContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(433);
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
			setState(440);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NORTH:
				_localctx = new NameOfNorthContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(436);
				match(NORTH);
				}
				break;
			case SOUTH:
				_localctx = new NameOfSouthContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(437);
				match(SOUTH);
				}
				break;
			case EAST:
				_localctx = new NameOfEastContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(438);
				match(EAST);
				}
				break;
			case WEST:
				_localctx = new NameOfWestContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(439);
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
			setState(442);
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
			setState(444);
			match(ID);
			setState(445);
			match(AS);
			setState(446);
			match(FUNCTION);
			setState(447);
			match(LPAREN);
			setState(456);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ID) {
				{
				setState(448);
				varFuncDecl();
				setState(453);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(449);
					match(COMMA);
					setState(450);
					varFuncDecl();
					}
					}
					setState(455);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(458);
			match(RPAREN);
			setState(459);
			match(COLON);
			setState(462);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case SQUARE:
			case BOOLEAN:
			case INTEGER:
				{
				setState(460);
				scalar();
				}
				break;
			case VOID:
				{
				setState(461);
				match(VOID);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(473);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DECLARE) {
				{
				setState(464);
				match(DECLARE);
				setState(465);
				match(LOCAL);
				setState(469); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(466);
					varDecl();
					setState(467);
					match(SEMICOLON);
					}
					}
					setState(471); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==ID );
				}
			}

			setState(475);
			match(DO);
			setState(477); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(476);
				instruction();
				}
				}
				setState(479); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << IF) | (1L << WHILE) | (1L << NOINSTR) | (1L << NEXT) | (1L << COMPUTE) | (1L << SET))) != 0) );
			setState(481);
			match(RETURN);
			setState(484);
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
				setState(482);
				exprD();
				}
				break;
			case VOID:
				{
				setState(483);
				match(VOID);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(486);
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
			setState(488);
			match(IMPORT);
			setState(489);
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
			setState(491);
			fileName();
			setState(492);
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
			setState(494);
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
		"\3\u608b\ua72a\u8133\ub9ed\u417c\u3be7\u7786\u5964\3R\u01f3\4\2\t\2\4"+
		"\3\t\3\4\4\t\4\4\5\t\5\4\6\t\6\4\7\t\7\4\b\t\b\4\t\t\t\4\n\t\n\4\13\t"+
		"\13\4\f\t\f\4\r\t\r\4\16\t\16\4\17\t\17\4\20\t\20\4\21\t\21\4\22\t\22"+
		"\4\23\t\23\4\24\t\24\4\25\t\25\4\26\t\26\4\27\t\27\4\30\t\30\4\31\t\31"+
		"\4\32\t\32\4\33\t\33\4\34\t\34\4\35\t\35\4\36\t\36\4\37\t\37\4 \t \4!"+
		"\t!\4\"\t\"\4#\t#\4$\t$\4%\t%\4&\t&\4\'\t\'\4(\t(\4)\t)\3\2\3\2\3\2\5"+
		"\2V\n\2\3\3\3\3\3\3\3\3\3\3\3\3\3\3\7\3_\n\3\f\3\16\3b\13\3\3\3\3\3\3"+
		"\3\3\3\3\3\3\3\7\3j\n\3\f\3\16\3m\13\3\3\3\3\3\3\3\3\3\6\3s\n\3\r\3\16"+
		"\3t\3\3\3\3\3\3\3\4\3\4\3\4\3\4\3\4\3\4\3\4\3\4\3\4\3\4\3\5\3\5\3\5\3"+
		"\5\3\5\3\5\3\5\6\5\u008b\n\5\r\5\16\5\u008c\3\5\3\5\3\6\3\6\3\6\3\6\3"+
		"\6\5\6\u0096\n\6\3\7\3\7\3\7\3\7\6\7\u009c\n\7\r\7\16\7\u009d\3\7\3\7"+
		"\6\7\u00a2\n\7\r\7\16\7\u00a3\5\7\u00a6\n\7\3\7\3\7\3\b\3\b\3\b\3\b\6"+
		"\b\u00ae\n\b\r\b\16\b\u00af\3\b\3\b\3\t\3\t\3\t\3\t\6\t\u00b8\n\t\r\t"+
		"\16\t\u00b9\3\t\3\t\6\t\u00be\n\t\r\t\16\t\u00bf\5\t\u00c2\n\t\3\t\3\t"+
		"\3\n\3\n\3\n\3\n\6\n\u00ca\n\n\r\n\16\n\u00cb\3\n\3\n\3\13\3\13\3\13\3"+
		"\13\3\13\3\13\3\13\5\13\u00d7\n\13\3\f\3\f\3\f\3\r\3\r\3\r\3\r\3\r\3\r"+
		"\3\r\3\r\3\r\3\r\3\16\3\16\3\16\3\16\3\16\3\17\3\17\3\17\3\17\3\17\3\17"+
		"\3\17\3\17\7\17\u00f3\n\17\f\17\16\17\u00f6\13\17\3\17\3\17\3\17\3\17"+
		"\7\17\u00fc\n\17\f\17\16\17\u00ff\13\17\3\17\3\17\3\17\3\20\3\20\3\20"+
		"\3\20\3\21\3\21\3\21\3\21\3\22\3\22\3\22\3\22\3\22\6\22\u0111\n\22\r\22"+
		"\16\22\u0112\5\22\u0115\n\22\3\22\3\22\6\22\u0119\n\22\r\22\16\22\u011a"+
		"\3\22\3\22\3\23\3\23\5\23\u0121\n\23\3\24\3\24\3\25\3\25\3\25\5\25\u0128"+
		"\n\25\3\26\3\26\3\26\3\26\3\26\5\26\u012f\n\26\3\26\3\26\3\27\3\27\3\27"+
		"\3\27\3\30\3\30\3\31\3\31\3\31\3\31\3\31\3\31\3\31\3\31\7\31\u0141\n\31"+
		"\f\31\16\31\u0144\13\31\5\31\u0146\n\31\3\31\3\31\3\31\3\31\3\31\3\31"+
		"\3\31\5\31\u014f\n\31\3\31\3\31\5\31\u0153\n\31\3\31\3\31\5\31\u0157\n"+
		"\31\3\32\5\32\u015a\n\32\3\32\3\32\3\32\3\32\3\32\3\32\3\32\5\32\u0163"+
		"\n\32\3\32\3\32\5\32\u0167\n\32\3\33\3\33\3\33\3\33\3\33\5\33\u016e\n"+
		"\33\3\34\3\34\3\34\3\34\3\34\5\34\u0175\n\34\3\35\3\35\3\35\3\35\3\35"+
		"\3\35\3\35\3\35\3\35\3\35\5\35\u0181\n\35\3\36\3\36\3\36\3\36\3\36\3\36"+
		"\3\36\3\36\5\36\u018b\n\36\3\37\3\37\3\37\3\37\3\37\3\37\3\37\5\37\u0194"+
		"\n\37\3 \3 \3 \5 \u0199\n \3!\3!\3!\3!\3!\3!\5!\u01a1\n!\3!\3!\5!\u01a5"+
		"\n!\3\"\3\"\3\"\3\"\3\"\3\"\3\"\3\"\5\"\u01af\n\"\3#\3#\3#\3#\5#\u01b5"+
		"\n#\3$\3$\3$\3$\5$\u01bb\n$\3%\3%\3&\3&\3&\3&\3&\3&\3&\7&\u01c6\n&\f&"+
		"\16&\u01c9\13&\5&\u01cb\n&\3&\3&\3&\3&\5&\u01d1\n&\3&\3&\3&\3&\3&\6&\u01d8"+
		"\n&\r&\16&\u01d9\5&\u01dc\n&\3&\3&\6&\u01e0\n&\r&\16&\u01e1\3&\3&\3&\5"+
		"&\u01e7\n&\3&\3&\3\'\3\'\3\'\3(\3(\3(\3)\3)\3)\2\2*\2\4\6\b\n\f\16\20"+
		"\22\24\26\30\32\34\36 \"$&(*,.\60\62\64\668:<>@BDFHJLNP\2\2\2\u0228\2"+
		"U\3\2\2\2\4W\3\2\2\2\6y\3\2\2\2\b\u0083\3\2\2\2\n\u0095\3\2\2\2\f\u0097"+
		"\3\2\2\2\16\u00a9\3\2\2\2\20\u00b3\3\2\2\2\22\u00c5\3\2\2\2\24\u00d6\3"+
		"\2\2\2\26\u00d8\3\2\2\2\30\u00db\3\2\2\2\32\u00e5\3\2\2\2\34\u00ea\3\2"+
		"\2\2\36\u0103\3\2\2\2 \u0107\3\2\2\2\"\u0114\3\2\2\2$\u0120\3\2\2\2&\u0122"+
		"\3\2\2\2(\u0127\3\2\2\2*\u0129\3\2\2\2,\u0132\3\2\2\2.\u0136\3\2\2\2\60"+
		"\u014e\3\2\2\2\62\u0166\3\2\2\2\64\u016d\3\2\2\2\66\u0174\3\2\2\28\u0180"+
		"\3\2\2\2:\u018a\3\2\2\2<\u0193\3\2\2\2>\u0198\3\2\2\2@\u01a4\3\2\2\2B"+
		"\u01ae\3\2\2\2D\u01b4\3\2\2\2F\u01ba\3\2\2\2H\u01bc\3\2\2\2J\u01be\3\2"+
		"\2\2L\u01ea\3\2\2\2N\u01ed\3\2\2\2P\u01f0\3\2\2\2RV\5\34\17\2SV\5\4\3"+
		"\2TV\5\b\5\2UR\3\2\2\2US\3\2\2\2UT\3\2\2\2V\3\3\2\2\2WX\7\3\2\2XY\7\4"+
		"\2\2Y`\7\5\2\2Z[\5,\27\2[\\\7\6\2\2\\_\3\2\2\2]_\5J&\2^Z\3\2\2\2^]\3\2"+
		"\2\2_b\3\2\2\2`^\3\2\2\2`a\3\2\2\2ac\3\2\2\2b`\3\2\2\2ck\5\6\4\2de\5,"+
		"\27\2ef\7\6\2\2fj\3\2\2\2gj\5J&\2hj\5 \21\2id\3\2\2\2ig\3\2\2\2ih\3\2"+
		"\2\2jm\3\2\2\2ki\3\2\2\2kl\3\2\2\2ln\3\2\2\2mk\3\2\2\2no\7\7\2\2op\7\b"+
		"\2\2pr\7\t\2\2qs\5\n\6\2rq\3\2\2\2st\3\2\2\2tr\3\2\2\2tu\3\2\2\2uv\3\2"+
		"\2\2vw\7\n\2\2wx\7\2\2\3x\5\3\2\2\2yz\7\13\2\2z{\7\f\2\2{|\7\r\2\2|}\7"+
		"\16\2\2}~\7\17\2\2~\177\7\20\2\2\177\u0080\7\17\2\2\u0080\u0081\7\21\2"+
		"\2\u0081\u0082\7\6\2\2\u0082\7\3\2\2\2\u0083\u0084\7\3\2\2\u0084\u0085"+
		"\7\4\2\2\u0085\u008a\7\5\2\2\u0086\u0087\5,\27\2\u0087\u0088\7\6\2\2\u0088"+
		"\u008b\3\2\2\2\u0089\u008b\5J&\2\u008a\u0086\3\2\2\2\u008a\u0089\3\2\2"+
		"\2\u008b\u008c\3\2\2\2\u008c\u008a\3\2\2\2\u008c\u008d\3\2\2\2\u008d\u008e"+
		"\3\2\2\2\u008e\u008f\7\2\2\3\u008f\t\3\2\2\2\u0090\u0096\5\20\t\2\u0091"+
		"\u0096\5\22\n\2\u0092\u0096\5\30\r\2\u0093\u0096\5\32\16\2\u0094\u0096"+
		"\7\22\2\2\u0095\u0090\3\2\2\2\u0095\u0091\3\2\2\2\u0095\u0092\3\2\2\2"+
		"\u0095\u0093\3\2\2\2\u0095\u0094\3\2\2\2\u0096\13\3\2\2\2\u0097\u0098"+
		"\7\23\2\2\u0098\u0099\5\60\31\2\u0099\u009b\7\24\2\2\u009a\u009c\5\24"+
		"\13\2\u009b\u009a\3\2\2\2\u009c\u009d\3\2\2\2\u009d\u009b\3\2\2\2\u009d"+
		"\u009e\3\2\2\2\u009e\u00a5\3\2\2\2\u009f\u00a1\7\25\2\2\u00a0\u00a2\5"+
		"\24\13\2\u00a1\u00a0\3\2\2\2\u00a2\u00a3\3\2\2\2\u00a3\u00a1\3\2\2\2\u00a3"+
		"\u00a4\3\2\2\2\u00a4\u00a6\3\2\2\2\u00a5\u009f\3\2\2\2\u00a5\u00a6\3\2"+
		"\2\2\u00a6\u00a7\3\2\2\2\u00a7\u00a8\7\n\2\2\u00a8\r\3\2\2\2\u00a9\u00aa"+
		"\7\26\2\2\u00aa\u00ab\5\60\31\2\u00ab\u00ad\7\t\2\2\u00ac\u00ae\5\24\13"+
		"\2\u00ad\u00ac\3\2\2\2\u00ae\u00af\3\2\2\2\u00af\u00ad\3\2\2\2\u00af\u00b0"+
		"\3\2\2\2\u00b0\u00b1\3\2\2\2\u00b1\u00b2\7\n\2\2\u00b2\17\3\2\2\2\u00b3"+
		"\u00b4\7\23\2\2\u00b4\u00b5\5\60\31\2\u00b5\u00b7\7\24\2\2\u00b6\u00b8"+
		"\5\n\6\2\u00b7\u00b6\3\2\2\2\u00b8\u00b9\3\2\2\2\u00b9\u00b7\3\2\2\2\u00b9"+
		"\u00ba\3\2\2\2\u00ba\u00c1\3\2\2\2\u00bb\u00bd\7\25\2\2\u00bc\u00be\5"+
		"\n\6\2\u00bd\u00bc\3\2\2\2\u00be\u00bf\3\2\2\2\u00bf\u00bd\3\2\2\2\u00bf"+
		"\u00c0\3\2\2\2\u00c0\u00c2\3\2\2\2\u00c1\u00bb\3\2\2\2\u00c1\u00c2\3\2"+
		"\2\2\u00c2\u00c3\3\2\2\2\u00c3\u00c4\7\n\2\2\u00c4\21\3\2\2\2\u00c5\u00c6"+
		"\7\26\2\2\u00c6\u00c7\5\60\31\2\u00c7\u00c9\7\t\2\2\u00c8\u00ca\5\n\6"+
		"\2\u00c9\u00c8\3\2\2\2\u00ca\u00cb\3\2\2\2\u00cb\u00c9\3\2\2\2\u00cb\u00cc"+
		"\3\2\2\2\u00cc\u00cd\3\2\2\2\u00cd\u00ce\7\n\2\2\u00ce\23\3\2\2\2\u00cf"+
		"\u00d7\7\27\2\2\u00d0\u00d7\5\f\7\2\u00d1\u00d7\5\16\b\2\u00d2\u00d7\5"+
		"\32\16\2\u00d3\u00d4\7\30\2\2\u00d4\u00d7\5B\"\2\u00d5\u00d7\5\26\f\2"+
		"\u00d6\u00cf\3\2\2\2\u00d6\u00d0\3\2\2\2\u00d6\u00d1\3\2\2\2\u00d6\u00d2"+
		"\3\2\2\2\u00d6\u00d3\3\2\2\2\u00d6\u00d5\3\2\2\2\u00d7\25\3\2\2\2\u00d8"+
		"\u00d9\7\31\2\2\u00d9\u00da\5\60\31\2\u00da\27\3\2\2\2\u00db\u00dc\7\32"+
		"\2\2\u00dc\u00dd\7\13\2\2\u00dd\u00de\7\16\2\2\u00de\u00df\5\60\31\2\u00df"+
		"\u00e0\7\20\2\2\u00e0\u00e1\5\60\31\2\u00e1\u00e2\7\21\2\2\u00e2\u00e3"+
		"\7\33\2\2\u00e3\u00e4\5<\37\2\u00e4\31\3\2\2\2\u00e5\u00e6\7\32\2\2\u00e6"+
		"\u00e7\5@!\2\u00e7\u00e8\7\33\2\2\u00e8\u00e9\5\60\31\2\u00e9\33\3\2\2"+
		"\2\u00ea\u00eb\7\3\2\2\u00eb\u00ec\7\4\2\2\u00ec\u00f4\7\5\2\2\u00ed\u00ee"+
		"\5,\27\2\u00ee\u00ef\7\6\2\2\u00ef\u00f3\3\2\2\2\u00f0\u00f3\5J&\2\u00f1"+
		"\u00f3\5L\'\2\u00f2\u00ed\3\2\2\2\u00f2\u00f0\3\2\2\2\u00f2\u00f1\3\2"+
		"\2\2\u00f3\u00f6\3\2\2\2\u00f4\u00f2\3\2\2\2\u00f4\u00f5\3\2\2\2\u00f5"+
		"\u00f7\3\2\2\2\u00f6\u00f4\3\2\2\2\u00f7\u00f8\7\34\2\2\u00f8\u00f9\7"+
		"\35\2\2\u00f9\u00fd\7\36\2\2\u00fa\u00fc\5 \21\2\u00fb\u00fa\3\2\2\2\u00fc"+
		"\u00ff\3\2\2\2\u00fd\u00fb\3\2\2\2\u00fd\u00fe\3\2\2\2\u00fe\u0100\3\2"+
		"\2\2\u00ff\u00fd\3\2\2\2\u0100\u0101\5\36\20\2\u0101\u0102\7\2\2\3\u0102"+
		"\35\3\2\2\2\u0103\u0104\7\7\2\2\u0104\u0105\7\b\2\2\u0105\u0106\5\"\22"+
		"\2\u0106\37\3\2\2\2\u0107\u0108\7\34\2\2\u0108\u0109\5\60\31\2\u0109\u010a"+
		"\5\"\22\2\u010a!\3\2\2\2\u010b\u010c\7\3\2\2\u010c\u0110\7\37\2\2\u010d"+
		"\u010e\5,\27\2\u010e\u010f\7\6\2\2\u010f\u0111\3\2\2\2\u0110\u010d\3\2"+
		"\2\2\u0111\u0112\3\2\2\2\u0112\u0110\3\2\2\2\u0112\u0113\3\2\2\2\u0113"+
		"\u0115\3\2\2\2\u0114\u010b\3\2\2\2\u0114\u0115\3\2\2\2\u0115\u0116\3\2"+
		"\2\2\u0116\u0118\7\t\2\2\u0117\u0119\5\24\13\2\u0118\u0117\3\2\2\2\u0119"+
		"\u011a\3\2\2\2\u011a\u0118\3\2\2\2\u011a\u011b\3\2\2\2\u011b\u011c\3\2"+
		"\2\2\u011c\u011d\7\n\2\2\u011d#\3\2\2\2\u011e\u0121\5&\24\2\u011f\u0121"+
		"\5*\26\2\u0120\u011e\3\2\2\2\u0120\u011f\3\2\2\2\u0121%\3\2\2\2\u0122"+
		"\u0123\5(\25\2\u0123\'\3\2\2\2\u0124\u0128\7 \2\2\u0125\u0128\7!\2\2\u0126"+
		"\u0128\7\r\2\2\u0127\u0124\3\2\2\2\u0127\u0125\3\2\2\2\u0127\u0126\3\2"+
		"\2\2\u0128)\3\2\2\2\u0129\u012a\5&\24\2\u012a\u012b\7\16\2\2\u012b\u012e"+
		"\7\17\2\2\u012c\u012d\7\20\2\2\u012d\u012f\7\17\2\2\u012e\u012c\3\2\2"+
		"\2\u012e\u012f\3\2\2\2\u012f\u0130\3\2\2\2\u0130\u0131\7\21\2\2\u0131"+
		"+\3\2\2\2\u0132\u0133\7\"\2\2\u0133\u0134\7\f\2\2\u0134\u0135\5$\23\2"+
		"\u0135-\3\2\2\2\u0136\u0137\5\60\31\2\u0137/\3\2\2\2\u0138\u014f\5\62"+
		"\32\2\u0139\u014f\5:\36\2\u013a\u014f\5@!\2\u013b\u013c\7\"\2\2\u013c"+
		"\u0145\7#\2\2\u013d\u0142\5.\30\2\u013e\u013f\7\20\2\2\u013f\u0141\5."+
		"\30\2\u0140\u013e\3\2\2\2\u0141\u0144\3\2\2\2\u0142\u0140\3\2\2\2\u0142"+
		"\u0143\3\2\2\2\u0143\u0146\3\2\2\2\u0144\u0142\3\2\2\2\u0145\u013d\3\2"+
		"\2\2\u0145\u0146\3\2\2\2\u0146\u0147\3\2\2\2\u0147\u014f\7$\2\2\u0148"+
		"\u0149\7#\2\2\u0149\u014a\5\60\31\2\u014a\u014b\7$\2\2\u014b\u014f\3\2"+
		"\2\2\u014c\u014f\58\35\2\u014d\u014f\5(\25\2\u014e\u0138\3\2\2\2\u014e"+
		"\u0139\3\2\2\2\u014e\u013a\3\2\2\2\u014e\u013b\3\2\2\2\u014e\u0148\3\2"+
		"\2\2\u014e\u014c\3\2\2\2\u014e\u014d\3\2\2\2\u014f\u0156\3\2\2\2\u0150"+
		"\u0153\5\64\33\2\u0151\u0153\5\66\34\2\u0152\u0150\3\2\2\2\u0152\u0151"+
		"\3\2\2\2\u0153\u0154\3\2\2\2\u0154\u0155\5\60\31\2\u0155\u0157\3\2\2\2"+
		"\u0156\u0152\3\2\2\2\u0156\u0157\3\2\2\2\u0157\61\3\2\2\2\u0158\u015a"+
		"\7%\2\2\u0159\u0158\3\2\2\2\u0159\u015a\3\2\2\2\u015a\u015b\3\2\2\2\u015b"+
		"\u0167\7\17\2\2\u015c\u0167\7&\2\2\u015d\u0167\7\'\2\2\u015e\u015f\7("+
		"\2\2\u015f\u0167\7)\2\2\u0160\u0163\5D#\2\u0161\u0163\7*\2\2\u0162\u0160"+
		"\3\2\2\2\u0162\u0161\3\2\2\2\u0163\u0164\3\2\2\2\u0164\u0167\7+\2\2\u0165"+
		"\u0167\7,\2\2\u0166\u0159\3\2\2\2\u0166\u015c\3\2\2\2\u0166\u015d\3\2"+
		"\2\2\u0166\u015e\3\2\2\2\u0166\u0162\3\2\2\2\u0166\u0165\3\2\2\2\u0167"+
		"\63\3\2\2\2\u0168\u016e\7-\2\2\u0169\u016e\7%\2\2\u016a\u016e\7.\2\2\u016b"+
		"\u016e\7/\2\2\u016c\u016e\7\60\2\2\u016d\u0168\3\2\2\2\u016d\u0169\3\2"+
		"\2\2\u016d\u016a\3\2\2\2\u016d\u016b\3\2\2\2\u016d\u016c\3\2\2\2\u016e"+
		"\65\3\2\2\2\u016f\u0175\7\4\2\2\u0170\u0175\7\61\2\2\u0171\u0175\7\62"+
		"\2\2\u0172\u0175\7\63\2\2\u0173\u0175\7\64\2\2\u0174\u016f\3\2\2\2\u0174"+
		"\u0170\3\2\2\2\u0174\u0171\3\2\2\2\u0174\u0172\3\2\2\2\u0174\u0173\3\2"+
		"\2\2\u0175\67\3\2\2\2\u0176\u0181\7\65\2\2\u0177\u0181\7\66\2\2\u0178"+
		"\u0179\7\67\2\2\u0179\u017a\78\2\2\u017a\u0181\5F$\2\u017b\u017c\79\2"+
		"\2\u017c\u017d\78\2\2\u017d\u0181\5F$\2\u017e\u017f\7:\2\2\u017f\u0181"+
		"\5\60\31\2\u0180\u0176\3\2\2\2\u0180\u0177\3\2\2\2\u0180\u0178\3\2\2\2"+
		"\u0180\u017b\3\2\2\2\u0180\u017e\3\2\2\2\u01819\3\2\2\2\u0182\u018b\5"+
		"<\37\2\u0183\u0184\7;\2\2\u0184\u0185\7\16\2\2\u0185\u0186\5\60\31\2\u0186"+
		"\u0187\7\20\2\2\u0187\u0188\5\60\31\2\u0188\u0189\7\21\2\2\u0189\u018b"+
		"\3\2\2\2\u018a\u0182\3\2\2\2\u018a\u0183\3\2\2\2\u018b;\3\2\2\2\u018c"+
		"\u0194\5> \2\u018d\u0194\7<\2\2\u018e\u0194\7=\2\2\u018f\u0194\7\67\2"+
		"\2\u0190\u0194\7*\2\2\u0191\u0194\5D#\2\u0192\u0194\79\2\2\u0193\u018c"+
		"\3\2\2\2\u0193\u018d\3\2\2\2\u0193\u018e\3\2\2\2\u0193\u018f\3\2\2\2\u0193"+
		"\u0190\3\2\2\2\u0193\u0191\3\2\2\2\u0193\u0192\3\2\2\2\u0194=\3\2\2\2"+
		"\u0195\u0199\7>\2\2\u0196\u0199\7?\2\2\u0197\u0199\7@\2\2\u0198\u0195"+
		"\3\2\2\2\u0198\u0196\3\2\2\2\u0198\u0197\3\2\2\2\u0199?\3\2\2\2\u019a"+
		"\u01a5\7\"\2\2\u019b\u019c\7\"\2\2\u019c\u019d\7\16\2\2\u019d\u01a0\5"+
		"\60\31\2\u019e\u019f\7\20\2\2\u019f\u01a1\5\60\31\2\u01a0\u019e\3\2\2"+
		"\2\u01a0\u01a1\3\2\2\2\u01a1\u01a2\3\2\2\2\u01a2\u01a3\7\21\2\2\u01a3"+
		"\u01a5\3\2\2\2\u01a4\u019a\3\2\2\2\u01a4\u019b\3\2\2\2\u01a5A\3\2\2\2"+
		"\u01a6\u01a7\7A\2\2\u01a7\u01af\5F$\2\u01a8\u01a9\7B\2\2\u01a9\u01af\5"+
		"F$\2\u01aa\u01ab\7C\2\2\u01ab\u01af\5D#\2\u01ac\u01ad\7\t\2\2\u01ad\u01af"+
		"\7D\2\2\u01ae\u01a6\3\2\2\2\u01ae\u01a8\3\2\2\2\u01ae\u01aa\3\2\2\2\u01ae"+
		"\u01ac\3\2\2\2\u01afC\3\2\2\2\u01b0\u01b5\7E\2\2\u01b1\u01b5\7F\2\2\u01b2"+
		"\u01b5\7G\2\2\u01b3\u01b5\7H\2\2\u01b4\u01b0\3\2\2\2\u01b4\u01b1\3\2\2"+
		"\2\u01b4\u01b2\3\2\2\2\u01b4\u01b3\3\2\2\2\u01b5E\3\2\2\2\u01b6\u01bb"+
		"\7I\2\2\u01b7\u01bb\7J\2\2\u01b8\u01bb\7K\2\2\u01b9\u01bb\7L\2\2\u01ba"+
		"\u01b6\3\2\2\2\u01ba\u01b7\3\2\2\2\u01ba\u01b8\3\2\2\2\u01ba\u01b9\3\2"+
		"\2\2\u01bbG\3\2\2\2\u01bc\u01bd\5,\27\2\u01bdI\3\2\2\2\u01be\u01bf\7\""+
		"\2\2\u01bf\u01c0\7\f\2\2\u01c0\u01c1\7M\2\2\u01c1\u01ca\7#\2\2\u01c2\u01c7"+
		"\5H%\2\u01c3\u01c4\7\20\2\2\u01c4\u01c6\5H%\2\u01c5\u01c3\3\2\2\2\u01c6"+
		"\u01c9\3\2\2\2\u01c7\u01c5\3\2\2\2\u01c7\u01c8\3\2\2\2\u01c8\u01cb\3\2"+
		"\2\2\u01c9\u01c7\3\2\2\2\u01ca\u01c2\3\2\2\2\u01ca\u01cb\3\2\2\2\u01cb"+
		"\u01cc\3\2\2\2\u01cc\u01cd\7$\2\2\u01cd\u01d0\7N\2\2\u01ce\u01d1\5&\24"+
		"\2\u01cf\u01d1\7O\2\2\u01d0\u01ce\3\2\2\2\u01d0\u01cf\3\2\2\2\u01d1\u01db"+
		"\3\2\2\2\u01d2\u01d3\7\3\2\2\u01d3\u01d7\7\37\2\2\u01d4\u01d5\5,\27\2"+
		"\u01d5\u01d6\7\6\2\2\u01d6\u01d8\3\2\2\2\u01d7\u01d4\3\2\2\2\u01d8\u01d9"+
		"\3\2\2\2\u01d9\u01d7\3\2\2\2\u01d9\u01da\3\2\2\2\u01da\u01dc\3\2\2\2\u01db"+
		"\u01d2\3\2\2\2\u01db\u01dc\3\2\2\2\u01dc\u01dd\3\2\2\2\u01dd\u01df\7\t"+
		"\2\2\u01de\u01e0\5\24\13\2\u01df\u01de\3\2\2\2\u01e0\u01e1\3\2\2\2\u01e1"+
		"\u01df\3\2\2\2\u01e1\u01e2\3\2\2\2\u01e2\u01e3\3\2\2\2\u01e3\u01e6\7P"+
		"\2\2\u01e4\u01e7\5\60\31\2\u01e5\u01e7\7O\2\2\u01e6\u01e4\3\2\2\2\u01e6"+
		"\u01e5\3\2\2\2\u01e7\u01e8\3\2\2\2\u01e8\u01e9\7\n\2\2\u01e9K\3\2\2\2"+
		"\u01ea\u01eb\7Q\2\2\u01eb\u01ec\5N(\2\u01ecM\3\2\2\2\u01ed\u01ee\5P)\2"+
		"\u01ee\u01ef\7R\2\2\u01efO\3\2\2\2\u01f0\u01f1\7\"\2\2\u01f1Q\3\2\2\2"+
		"\67U^`ikt\u008a\u008c\u0095\u009d\u00a3\u00a5\u00af\u00b9\u00bf\u00c1"+
		"\u00cb\u00d6\u00f2\u00f4\u00fd\u0112\u0114\u011a\u0120\u0127\u012e\u0142"+
		"\u0145\u014e\u0152\u0156\u0159\u0162\u0166\u016d\u0174\u0180\u018a\u0193"+
		"\u0198\u01a0\u01a4\u01ae\u01b4\u01ba\u01c7\u01ca\u01d0\u01d9\u01db\u01e1"+
		"\u01e6";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}