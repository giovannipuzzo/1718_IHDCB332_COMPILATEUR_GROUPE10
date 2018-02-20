// Generated from be/unamur/info/b314/compiler/B314.g4 by ANTLR 4.6
package be.unamur.info.b314.compiler;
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
	static { RuntimeMetaData.checkVersion("4.6", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		AS=1, PLUS=2, IS=3, MINUS=4, DIVISION=5, MULTI=6, MODULO=7, ASSIGN=8, 
		GREATERTHAN=9, LESSTHAN=10, LPAREN=11, RPAREN=12, COMMA=13, SEMICOLON=14, 
		COLON=15, LBRACKET=16, RBRACKET=17, AND=18, OR=19, NOT=20, DECLARE=21, 
		RETAIN=22, LOCAL=23, WHEN=24, YOUR=25, TURN=26, BY=27, DEFAULT=28, DO=29, 
		DONE=30, IF=31, THEN=32, ELSE=33, FUNCTION=34, IMPORT=35, MOVE=36, SHOOT=37, 
		USE=38, COMPUTE=39, NEXT=40, WHILE=41, SET=42, NOTHING=43, TRUE=44, FALSE=45, 
		NOINSTR=46, COUNT=47, LATITUDE=48, LONGITUDE=49, GRID=50, SIZE=51, LIFE=52, 
		NEARBY=53, TO=54, INTEGER=55, BOOLEAN=56, SQUARE=57, VOID=58, MAP=59, 
		RADIO=60, FRUITS=61, SODA=62, NORTH=63, SOUTH=64, EAST=65, WEST=66, ZOMBIE=67, 
		PLAYER=68, ENNEMI=69, AMMO=70, GRAAL=71, DIRT=72, ROCK=73, VINES=74, ID=75, 
		NUMBER=76, COMMENT=77, NEWLINE=78, WS=79, EXTENSION=80;
	public static final int
		RULE_b314 = 0, RULE_b314World = 1, RULE_b314Strategy = 2, RULE_clauseDefault = 3, 
		RULE_clauseWhen = 4, RULE_instrBloc = 5, RULE_type = 6, RULE_scalar = 7, 
		RULE_primitive = 8, RULE_array = 9, RULE_varDecl = 10, RULE_exprD = 11, 
		RULE_exprEnt = 12, RULE_operation = 13, RULE_operator = 14, RULE_exprBool = 15, 
		RULE_exprCase = 16, RULE_content = 17, RULE_rcase = 18, RULE_exprG = 19, 
		RULE_instruction = 20, RULE_end_if = 21, RULE_action = 22, RULE_usable = 23, 
		RULE_direction = 24, RULE_fctDecl = 25, RULE_impDecl = 26, RULE_fileDecl = 27, 
		RULE_fileName = 28;
	public static final String[] ruleNames = {
		"b314", "b314World", "b314Strategy", "clauseDefault", "clauseWhen", "instrBloc", 
		"type", "scalar", "primitive", "array", "varDecl", "exprD", "exprEnt", 
		"operation", "operator", "exprBool", "exprCase", "content", "rcase", "exprG", 
		"instruction", "end_if", "action", "usable", "direction", "fctDecl", "impDecl", 
		"fileDecl", "fileName"
	};

	private static final String[] _LITERAL_NAMES = {
		null, "'as'", "'+'", "'is'", "'-'", "'/'", "'*'", "'%'", "'='", "'>'", 
		"'<'", "'('", "')'", "','", "';'", "':'", "'['", "']'", "'and'", "'or'", 
		"'not'", "'declare'", "'retain'", "'local'", "'when'", "'your'", "'turn'", 
		"'by'", "'default'", "'do'", "'done'", "'if'", "'then'", "'else'", "'function'", 
		"'import'", "'move'", "'shoot'", "'use'", "'compute'", "'next'", "'while'", 
		"'set'", "'nothing'", "'true'", "'false'", "'skip'", "'count'", "'latitude'", 
		"'longitude'", "'grid'", "'size'", "'life'", "'nearby'", "'to'", "'integer'", 
		"'boolean'", "'square'", "'void'", "'map'", "'radio'", "'fruits'", "'soda'", 
		"'north'", "'south'", "'east'", "'west'", "'zombie'", "'player'", "'ennemi'", 
		"'ammo'", "'graal'", "'dirt'", "'rock'", "'vines'", null, null, null, 
		null, null, "'.wld'"
	};
	private static final String[] _SYMBOLIC_NAMES = {
		null, "AS", "PLUS", "IS", "MINUS", "DIVISION", "MULTI", "MODULO", "ASSIGN", 
		"GREATERTHAN", "LESSTHAN", "LPAREN", "RPAREN", "COMMA", "SEMICOLON", "COLON", 
		"LBRACKET", "RBRACKET", "AND", "OR", "NOT", "DECLARE", "RETAIN", "LOCAL", 
		"WHEN", "YOUR", "TURN", "BY", "DEFAULT", "DO", "DONE", "IF", "THEN", "ELSE", 
		"FUNCTION", "IMPORT", "MOVE", "SHOOT", "USE", "COMPUTE", "NEXT", "WHILE", 
		"SET", "NOTHING", "TRUE", "FALSE", "NOINSTR", "COUNT", "LATITUDE", "LONGITUDE", 
		"GRID", "SIZE", "LIFE", "NEARBY", "TO", "INTEGER", "BOOLEAN", "SQUARE", 
		"VOID", "MAP", "RADIO", "FRUITS", "SODA", "NORTH", "SOUTH", "EAST", "WEST", 
		"ZOMBIE", "PLAYER", "ENNEMI", "AMMO", "GRAAL", "DIRT", "ROCK", "VINES", 
		"ID", "NUMBER", "COMMENT", "NEWLINE", "WS", "EXTENSION"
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
			setState(60);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,0,_ctx) ) {
			case 1:
				_localctx = new StrategyContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(58);
				b314Strategy();
				}
				break;
			case 2:
				_localctx = new WorldContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(59);
				b314World();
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
		public ClauseDefaultContext clauseDefault() {
			return getRuleContext(ClauseDefaultContext.class,0);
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
		public List<FctDeclContext> fctDecl() {
			return getRuleContexts(FctDeclContext.class);
		}
		public FctDeclContext fctDecl(int i) {
			return getRuleContext(FctDeclContext.class,i);
		}
		public List<InstructionContext> instruction() {
			return getRuleContexts(InstructionContext.class);
		}
		public InstructionContext instruction(int i) {
			return getRuleContext(InstructionContext.class,i);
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
			setState(62);
			match(DECLARE);
			setState(63);
			match(AND);
			setState(64);
			match(RETAIN);
			setState(71);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==ID) {
				{
				setState(69);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,1,_ctx) ) {
				case 1:
					{
					setState(65);
					varDecl();
					setState(66);
					match(SEMICOLON);
					}
					break;
				case 2:
					{
					setState(68);
					fctDecl();
					}
					break;
				}
				}
				setState(73);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(77);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << IF) | (1L << COMPUTE) | (1L << NEXT) | (1L << WHILE) | (1L << SET) | (1L << NOINSTR))) != 0)) {
				{
				{
				setState(74);
				instruction();
				}
				}
				setState(79);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(80);
			clauseDefault();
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
		enterRule(_localctx, 4, RULE_b314Strategy);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(82);
			match(DECLARE);
			setState(83);
			match(AND);
			setState(84);
			match(RETAIN);
			setState(92);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==IMPORT || _la==ID) {
				{
				setState(90);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,4,_ctx) ) {
				case 1:
					{
					setState(85);
					varDecl();
					setState(86);
					match(SEMICOLON);
					}
					break;
				case 2:
					{
					setState(88);
					fctDecl();
					}
					break;
				case 3:
					{
					setState(89);
					impDecl();
					}
					break;
				}
				}
				setState(94);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(95);
			match(WHEN);
			setState(96);
			match(YOUR);
			setState(97);
			match(TURN);
			setState(101);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==WHEN) {
				{
				{
				setState(98);
				clauseWhen();
				}
				}
				setState(103);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(104);
			clauseDefault();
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
		enterRule(_localctx, 6, RULE_clauseDefault);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(106);
			match(BY);
			setState(107);
			match(DEFAULT);
			setState(108);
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
		enterRule(_localctx, 8, RULE_clauseWhen);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(110);
			match(WHEN);
			setState(111);
			exprD();
			setState(112);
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
		enterRule(_localctx, 10, RULE_instrBloc);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(123);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DECLARE) {
				{
				setState(114);
				match(DECLARE);
				setState(115);
				match(LOCAL);
				setState(119); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(116);
					varDecl();
					setState(117);
					match(SEMICOLON);
					}
					}
					setState(121); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==ID );
				}
			}

			setState(125);
			match(DO);
			setState(127); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(126);
				instruction();
				}
				}
				setState(129); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << IF) | (1L << COMPUTE) | (1L << NEXT) | (1L << WHILE) | (1L << SET) | (1L << NOINSTR))) != 0) );
			setState(131);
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
		enterRule(_localctx, 12, RULE_type);
		try {
			setState(135);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,10,_ctx) ) {
			case 1:
				_localctx = new NameOfScalarContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(133);
				scalar();
				}
				break;
			case 2:
				_localctx = new NameOfArrayContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(134);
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
		enterRule(_localctx, 14, RULE_scalar);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(137);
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
		enterRule(_localctx, 16, RULE_primitive);
		try {
			setState(142);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case BOOLEAN:
				_localctx = new BoolContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(139);
				match(BOOLEAN);
				}
				break;
			case INTEGER:
				_localctx = new IntContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(140);
				match(INTEGER);
				}
				break;
			case SQUARE:
				_localctx = new NameOfSquareContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(141);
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
		public List<TerminalNode> NUMBER() { return getTokens(B314Parser.NUMBER); }
		public TerminalNode NUMBER(int i) {
			return getToken(B314Parser.NUMBER, i);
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
		enterRule(_localctx, 18, RULE_array);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(144);
			scalar();
			setState(145);
			match(LBRACKET);
			setState(146);
			match(NUMBER);
			setState(149);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(147);
				match(COMMA);
				setState(148);
				match(NUMBER);
				}
			}

			setState(151);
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
		enterRule(_localctx, 20, RULE_varDecl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(153);
			match(ID);
			setState(154);
			match(AS);
			setState(155);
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
		public TerminalNode RBRACKET() { return getToken(B314Parser.RBRACKET, 0); }
		public TerminalNode LPAREN() { return getToken(B314Parser.LPAREN, 0); }
		public List<ExprDContext> exprD() {
			return getRuleContexts(ExprDContext.class);
		}
		public ExprDContext exprD(int i) {
			return getRuleContext(ExprDContext.class,i);
		}
		public TerminalNode RPAREN() { return getToken(B314Parser.RPAREN, 0); }
		public ExprBoolContext exprBool() {
			return getRuleContext(ExprBoolContext.class,0);
		}
		public TerminalNode LBRACKET() { return getToken(B314Parser.LBRACKET, 0); }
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
		enterRule(_localctx, 22, RULE_exprD);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(178);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,15,_ctx) ) {
			case 1:
				{
				setState(157);
				exprEnt();
				}
				break;
			case 2:
				{
				setState(158);
				exprCase();
				}
				break;
			case 3:
				{
				setState(159);
				exprG();
				}
				break;
			case 4:
				{
				setState(160);
				match(ID);
				setState(170);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==LBRACKET) {
					{
					setState(161);
					match(LBRACKET);
					setState(162);
					exprD();
					setState(167);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==COMMA) {
						{
						{
						setState(163);
						match(COMMA);
						setState(164);
						exprD();
						}
						}
						setState(169);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
				}

				setState(172);
				match(RBRACKET);
				}
				break;
			case 5:
				{
				setState(173);
				match(LPAREN);
				setState(174);
				exprD();
				setState(175);
				match(RPAREN);
				}
				break;
			case 6:
				{
				setState(177);
				exprBool();
				}
				break;
			}
			setState(186);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,17,_ctx) ) {
			case 1:
				{
				setState(182);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case PLUS:
				case MINUS:
				case DIVISION:
				case MULTI:
				case MODULO:
					{
					setState(180);
					operation();
					}
					break;
				case ASSIGN:
				case GREATERTHAN:
				case LESSTHAN:
				case AND:
				case OR:
					{
					setState(181);
					operator();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(184);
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
		public TerminalNode NUMBER() { return getToken(B314Parser.NUMBER, 0); }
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
		enterRule(_localctx, 24, RULE_exprEnt);
		try {
			setState(199);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NUMBER:
				_localctx = new NumContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(188);
				match(NUMBER);
				}
				break;
			case LATITUDE:
				_localctx = new NameOfLatitudeContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(189);
				match(LATITUDE);
				}
				break;
			case LONGITUDE:
				_localctx = new NameOfLongitudeContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(190);
				match(LONGITUDE);
				}
				break;
			case GRID:
				_localctx = new NameOfGridSizeContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(191);
				match(GRID);
				setState(192);
				match(SIZE);
				}
				break;
			case MAP:
			case RADIO:
			case FRUITS:
			case SODA:
			case AMMO:
				_localctx = new NameOfAmmoOrUsableCountContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(195);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case MAP:
				case RADIO:
				case FRUITS:
				case SODA:
					{
					setState(193);
					usable();
					}
					break;
				case AMMO:
					{
					setState(194);
					match(AMMO);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(197);
				match(COUNT);
				}
				break;
			case LIFE:
				_localctx = new NameOfLifeContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(198);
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
		enterRule(_localctx, 26, RULE_operation);
		try {
			setState(206);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case PLUS:
				_localctx = new NameOfPlusContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(201);
				match(PLUS);
				}
				break;
			case MINUS:
				_localctx = new NameOfMinusContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(202);
				match(MINUS);
				}
				break;
			case MULTI:
				_localctx = new NameOfMultiContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(203);
				match(MULTI);
				}
				break;
			case DIVISION:
				_localctx = new NameOfDivionContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(204);
				match(DIVISION);
				}
				break;
			case MODULO:
				_localctx = new NameOfModuloContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(205);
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
	public static class NameOfAssignContext extends OperatorContext {
		public TerminalNode ASSIGN() { return getToken(B314Parser.ASSIGN, 0); }
		public NameOfAssignContext(OperatorContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfAssign(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfAssign(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfAssign(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OperatorContext operator() throws RecognitionException {
		OperatorContext _localctx = new OperatorContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_operator);
		try {
			setState(213);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case AND:
				_localctx = new NameOfAndContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(208);
				match(AND);
				}
				break;
			case OR:
				_localctx = new NameOfOrContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(209);
				match(OR);
				}
				break;
			case LESSTHAN:
				_localctx = new NameOfLessthanContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(210);
				match(LESSTHAN);
				}
				break;
			case GREATERTHAN:
				_localctx = new NameOfgreaterthanContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(211);
				match(GREATERTHAN);
				}
				break;
			case ASSIGN:
				_localctx = new NameOfAssignContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(212);
				match(ASSIGN);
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
		enterRule(_localctx, 30, RULE_exprBool);
		try {
			setState(225);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TRUE:
				_localctx = new NameOfTrueContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(215);
				match(TRUE);
				}
				break;
			case FALSE:
				_localctx = new NameOfFalseContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(216);
				match(FALSE);
				}
				break;
			case ENNEMI:
				_localctx = new NameOfEnnemiIsDirectionContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(217);
				match(ENNEMI);
				setState(218);
				match(IS);
				{
				setState(219);
				direction();
				}
				}
				break;
			case GRAAL:
				_localctx = new NameOfGraalIsDirectionContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(220);
				match(GRAAL);
				setState(221);
				match(IS);
				{
				setState(222);
				direction();
				}
				}
				break;
			case NOT:
				_localctx = new NameOfNotExprDContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(223);
				match(NOT);
				setState(224);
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
		enterRule(_localctx, 32, RULE_exprCase);
		try {
			setState(235);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case MAP:
			case RADIO:
			case FRUITS:
			case SODA:
			case ZOMBIE:
			case PLAYER:
			case ENNEMI:
			case AMMO:
			case DIRT:
			case ROCK:
			case VINES:
				_localctx = new NameOfContentContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(227);
				content();
				}
				break;
			case NEARBY:
				_localctx = new NameOfExprCaseContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(228);
				match(NEARBY);
				setState(229);
				match(LBRACKET);
				setState(230);
				exprD();
				setState(231);
				match(COMMA);
				setState(232);
				exprD();
				setState(233);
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
		enterRule(_localctx, 34, RULE_content);
		try {
			setState(243);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DIRT:
			case ROCK:
			case VINES:
				_localctx = new NameOfCaseContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(237);
				rcase();
				}
				break;
			case ZOMBIE:
				_localctx = new NameOfZombieContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(238);
				match(ZOMBIE);
				}
				break;
			case PLAYER:
				_localctx = new NameOfPlayerContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(239);
				match(PLAYER);
				}
				break;
			case ENNEMI:
				_localctx = new NameOfEnnemiContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(240);
				match(ENNEMI);
				}
				break;
			case AMMO:
				_localctx = new NameOfAmmoContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(241);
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
				setState(242);
				usable();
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
		enterRule(_localctx, 36, RULE_rcase);
		try {
			setState(248);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DIRT:
				_localctx = new NameOfDirtContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(245);
				match(DIRT);
				}
				break;
			case ROCK:
				_localctx = new NameOfRockContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(246);
				match(ROCK);
				}
				break;
			case VINES:
				_localctx = new NameOfVinesContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(247);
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
		enterRule(_localctx, 38, RULE_exprG);
		int _la;
		try {
			setState(260);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,27,_ctx) ) {
			case 1:
				_localctx = new NameOfIDContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(250);
				match(ID);
				}
				break;
			case 2:
				_localctx = new NameOfExprGContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(251);
				match(ID);
				setState(252);
				match(LBRACKET);
				setState(253);
				exprD();
				setState(256);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(254);
					match(COMMA);
					setState(255);
					exprD();
					}
				}

				setState(258);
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

	public static class InstructionContext extends ParserRuleContext {
		public InstructionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_instruction; }
	 
		public InstructionContext() { }
		public void copyFrom(InstructionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class NameOfNextContext extends InstructionContext {
		public TerminalNode NEXT() { return getToken(B314Parser.NEXT, 0); }
		public ActionContext action() {
			return getRuleContext(ActionContext.class,0);
		}
		public NameOfNextContext(InstructionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfNext(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfNext(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfNext(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfIFContext extends InstructionContext {
		public TerminalNode IF() { return getToken(B314Parser.IF, 0); }
		public ExprDContext exprD() {
			return getRuleContext(ExprDContext.class,0);
		}
		public TerminalNode THEN() { return getToken(B314Parser.THEN, 0); }
		public End_ifContext end_if() {
			return getRuleContext(End_ifContext.class,0);
		}
		public List<InstructionContext> instruction() {
			return getRuleContexts(InstructionContext.class);
		}
		public InstructionContext instruction(int i) {
			return getRuleContext(InstructionContext.class,i);
		}
		public NameOfIFContext(InstructionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfIF(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfIF(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfIF(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfSetContext extends InstructionContext {
		public TerminalNode SET() { return getToken(B314Parser.SET, 0); }
		public ExprGContext exprG() {
			return getRuleContext(ExprGContext.class,0);
		}
		public TerminalNode TO() { return getToken(B314Parser.TO, 0); }
		public ExprDContext exprD() {
			return getRuleContext(ExprDContext.class,0);
		}
		public NameOfSetContext(InstructionContext ctx) { copyFrom(ctx); }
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
	public static class NameOfNoInstrContext extends InstructionContext {
		public TerminalNode NOINSTR() { return getToken(B314Parser.NOINSTR, 0); }
		public NameOfNoInstrContext(InstructionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfNoInstr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfNoInstr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfNoInstr(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfWhileContext extends InstructionContext {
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
		public NameOfWhileContext(InstructionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfWhile(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfWhile(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfWhile(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfComputeContext extends InstructionContext {
		public TerminalNode COMPUTE() { return getToken(B314Parser.COMPUTE, 0); }
		public ExprDContext exprD() {
			return getRuleContext(ExprDContext.class,0);
		}
		public NameOfComputeContext(InstructionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfCompute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfCompute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfCompute(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InstructionContext instruction() throws RecognitionException {
		InstructionContext _localctx = new InstructionContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_instruction);
		int _la;
		try {
			setState(292);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NOINSTR:
				_localctx = new NameOfNoInstrContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(262);
				match(NOINSTR);
				}
				break;
			case IF:
				_localctx = new NameOfIFContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(263);
				match(IF);
				setState(264);
				exprD();
				setState(265);
				match(THEN);
				setState(267); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(266);
					instruction();
					}
					}
					setState(269); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << IF) | (1L << COMPUTE) | (1L << NEXT) | (1L << WHILE) | (1L << SET) | (1L << NOINSTR))) != 0) );
				setState(271);
				end_if();
				}
				break;
			case WHILE:
				_localctx = new NameOfWhileContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(273);
				match(WHILE);
				setState(274);
				exprD();
				setState(275);
				match(DO);
				setState(277); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(276);
					instruction();
					}
					}
					setState(279); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << IF) | (1L << COMPUTE) | (1L << NEXT) | (1L << WHILE) | (1L << SET) | (1L << NOINSTR))) != 0) );
				setState(281);
				match(DONE);
				}
				break;
			case SET:
				_localctx = new NameOfSetContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(283);
				match(SET);
				setState(284);
				exprG();
				setState(285);
				match(TO);
				setState(286);
				exprD();
				}
				break;
			case COMPUTE:
				_localctx = new NameOfComputeContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(288);
				match(COMPUTE);
				setState(289);
				exprD();
				}
				break;
			case NEXT:
				_localctx = new NameOfNextContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(290);
				match(NEXT);
				setState(291);
				action();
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

	public static class End_ifContext extends ParserRuleContext {
		public End_ifContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_end_if; }
	 
		public End_ifContext() { }
		public void copyFrom(End_ifContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class NameOfDoneContext extends End_ifContext {
		public TerminalNode DONE() { return getToken(B314Parser.DONE, 0); }
		public NameOfDoneContext(End_ifContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfDone(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfDone(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfDone(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NameOfElseInstructionDoneContext extends End_ifContext {
		public TerminalNode ELSE() { return getToken(B314Parser.ELSE, 0); }
		public TerminalNode DONE() { return getToken(B314Parser.DONE, 0); }
		public List<InstructionContext> instruction() {
			return getRuleContexts(InstructionContext.class);
		}
		public InstructionContext instruction(int i) {
			return getRuleContext(InstructionContext.class,i);
		}
		public NameOfElseInstructionDoneContext(End_ifContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).enterNameOfElseInstructionDone(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof B314Listener ) ((B314Listener)listener).exitNameOfElseInstructionDone(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof B314Visitor ) return ((B314Visitor<? extends T>)visitor).visitNameOfElseInstructionDone(this);
			else return visitor.visitChildren(this);
		}
	}

	public final End_ifContext end_if() throws RecognitionException {
		End_ifContext _localctx = new End_ifContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_end_if);
		int _la;
		try {
			setState(303);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ELSE:
				_localctx = new NameOfElseInstructionDoneContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(294);
				match(ELSE);
				setState(296); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(295);
					instruction();
					}
					}
					setState(298); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << IF) | (1L << COMPUTE) | (1L << NEXT) | (1L << WHILE) | (1L << SET) | (1L << NOINSTR))) != 0) );
				setState(300);
				match(DONE);
				}
				break;
			case DONE:
				_localctx = new NameOfDoneContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(302);
				match(DONE);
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
		enterRule(_localctx, 44, RULE_action);
		try {
			setState(313);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case MOVE:
				_localctx = new NameOfMoveDirectionContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(305);
				match(MOVE);
				{
				setState(306);
				direction();
				}
				}
				break;
			case SHOOT:
				_localctx = new NameOfShootDirectionContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(307);
				match(SHOOT);
				{
				setState(308);
				direction();
				}
				}
				break;
			case USE:
				_localctx = new NameOfUseUsableContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(309);
				match(USE);
				{
				setState(310);
				usable();
				}
				}
				break;
			case DO:
				_localctx = new NameOfDoNothingContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(311);
				match(DO);
				setState(312);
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
		enterRule(_localctx, 46, RULE_usable);
		try {
			setState(319);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case MAP:
				_localctx = new NameOfMapContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(315);
				match(MAP);
				}
				break;
			case RADIO:
				_localctx = new NameOfRadioContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(316);
				match(RADIO);
				}
				break;
			case FRUITS:
				_localctx = new NameOfFruitsContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(317);
				match(FRUITS);
				}
				break;
			case SODA:
				_localctx = new NameOfSodaContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(318);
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
		enterRule(_localctx, 48, RULE_direction);
		try {
			setState(325);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NORTH:
				_localctx = new NameOfNorthContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(321);
				match(NORTH);
				}
				break;
			case SOUTH:
				_localctx = new NameOfSouthContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(322);
				match(SOUTH);
				}
				break;
			case EAST:
				_localctx = new NameOfEastContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(323);
				match(EAST);
				}
				break;
			case WEST:
				_localctx = new NameOfWestContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(324);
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

	public static class FctDeclContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(B314Parser.ID, 0); }
		public TerminalNode AS() { return getToken(B314Parser.AS, 0); }
		public TerminalNode FUNCTION() { return getToken(B314Parser.FUNCTION, 0); }
		public TerminalNode COLON() { return getToken(B314Parser.COLON, 0); }
		public TerminalNode DO() { return getToken(B314Parser.DO, 0); }
		public TerminalNode DONE() { return getToken(B314Parser.DONE, 0); }
		public ScalarContext scalar() {
			return getRuleContext(ScalarContext.class,0);
		}
		public TerminalNode VOID() { return getToken(B314Parser.VOID, 0); }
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
		public List<TerminalNode> COMMA() { return getTokens(B314Parser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(B314Parser.COMMA, i);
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
		enterRule(_localctx, 50, RULE_fctDecl);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(327);
			match(ID);
			setState(328);
			match(AS);
			setState(329);
			match(FUNCTION);
			{
			setState(338);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ID) {
				{
				setState(330);
				varDecl();
				setState(335);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(331);
					match(COMMA);
					setState(332);
					varDecl();
					}
					}
					setState(337);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			}
			setState(340);
			match(COLON);
			setState(343);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INTEGER:
			case BOOLEAN:
			case SQUARE:
				{
				setState(341);
				scalar();
				}
				break;
			case VOID:
				{
				setState(342);
				match(VOID);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(354);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DECLARE) {
				{
				setState(345);
				match(DECLARE);
				setState(346);
				match(LOCAL);
				setState(350); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(347);
					varDecl();
					setState(348);
					match(SEMICOLON);
					}
					}
					setState(352); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==ID );
				}
			}

			setState(356);
			match(DO);
			setState(358); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(357);
				instruction();
				}
				}
				setState(360); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << IF) | (1L << COMPUTE) | (1L << NEXT) | (1L << WHILE) | (1L << SET) | (1L << NOINSTR))) != 0) );
			setState(362);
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
		enterRule(_localctx, 52, RULE_impDecl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(364);
			match(IMPORT);
			setState(365);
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
		enterRule(_localctx, 54, RULE_fileDecl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(367);
			fileName();
			setState(368);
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
		enterRule(_localctx, 56, RULE_fileName);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(370);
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
		"\3\u0430\ud6d1\u8206\uad2d\u4417\uaef1\u8d80\uaadd\3R\u0177\4\2\t\2\4"+
		"\3\t\3\4\4\t\4\4\5\t\5\4\6\t\6\4\7\t\7\4\b\t\b\4\t\t\t\4\n\t\n\4\13\t"+
		"\13\4\f\t\f\4\r\t\r\4\16\t\16\4\17\t\17\4\20\t\20\4\21\t\21\4\22\t\22"+
		"\4\23\t\23\4\24\t\24\4\25\t\25\4\26\t\26\4\27\t\27\4\30\t\30\4\31\t\31"+
		"\4\32\t\32\4\33\t\33\4\34\t\34\4\35\t\35\4\36\t\36\3\2\3\2\5\2?\n\2\3"+
		"\3\3\3\3\3\3\3\3\3\3\3\3\3\7\3H\n\3\f\3\16\3K\13\3\3\3\7\3N\n\3\f\3\16"+
		"\3Q\13\3\3\3\3\3\3\4\3\4\3\4\3\4\3\4\3\4\3\4\3\4\7\4]\n\4\f\4\16\4`\13"+
		"\4\3\4\3\4\3\4\3\4\7\4f\n\4\f\4\16\4i\13\4\3\4\3\4\3\5\3\5\3\5\3\5\3\6"+
		"\3\6\3\6\3\6\3\7\3\7\3\7\3\7\3\7\6\7z\n\7\r\7\16\7{\5\7~\n\7\3\7\3\7\6"+
		"\7\u0082\n\7\r\7\16\7\u0083\3\7\3\7\3\b\3\b\5\b\u008a\n\b\3\t\3\t\3\n"+
		"\3\n\3\n\5\n\u0091\n\n\3\13\3\13\3\13\3\13\3\13\5\13\u0098\n\13\3\13\3"+
		"\13\3\f\3\f\3\f\3\f\3\r\3\r\3\r\3\r\3\r\3\r\3\r\3\r\7\r\u00a8\n\r\f\r"+
		"\16\r\u00ab\13\r\5\r\u00ad\n\r\3\r\3\r\3\r\3\r\3\r\3\r\5\r\u00b5\n\r\3"+
		"\r\3\r\5\r\u00b9\n\r\3\r\3\r\5\r\u00bd\n\r\3\16\3\16\3\16\3\16\3\16\3"+
		"\16\3\16\5\16\u00c6\n\16\3\16\3\16\5\16\u00ca\n\16\3\17\3\17\3\17\3\17"+
		"\3\17\5\17\u00d1\n\17\3\20\3\20\3\20\3\20\3\20\5\20\u00d8\n\20\3\21\3"+
		"\21\3\21\3\21\3\21\3\21\3\21\3\21\3\21\3\21\5\21\u00e4\n\21\3\22\3\22"+
		"\3\22\3\22\3\22\3\22\3\22\3\22\5\22\u00ee\n\22\3\23\3\23\3\23\3\23\3\23"+
		"\3\23\5\23\u00f6\n\23\3\24\3\24\3\24\5\24\u00fb\n\24\3\25\3\25\3\25\3"+
		"\25\3\25\3\25\5\25\u0103\n\25\3\25\3\25\5\25\u0107\n\25\3\26\3\26\3\26"+
		"\3\26\3\26\6\26\u010e\n\26\r\26\16\26\u010f\3\26\3\26\3\26\3\26\3\26\3"+
		"\26\6\26\u0118\n\26\r\26\16\26\u0119\3\26\3\26\3\26\3\26\3\26\3\26\3\26"+
		"\3\26\3\26\3\26\3\26\5\26\u0127\n\26\3\27\3\27\6\27\u012b\n\27\r\27\16"+
		"\27\u012c\3\27\3\27\3\27\5\27\u0132\n\27\3\30\3\30\3\30\3\30\3\30\3\30"+
		"\3\30\3\30\5\30\u013c\n\30\3\31\3\31\3\31\3\31\5\31\u0142\n\31\3\32\3"+
		"\32\3\32\3\32\5\32\u0148\n\32\3\33\3\33\3\33\3\33\3\33\3\33\7\33\u0150"+
		"\n\33\f\33\16\33\u0153\13\33\5\33\u0155\n\33\3\33\3\33\3\33\5\33\u015a"+
		"\n\33\3\33\3\33\3\33\3\33\3\33\6\33\u0161\n\33\r\33\16\33\u0162\5\33\u0165"+
		"\n\33\3\33\3\33\6\33\u0169\n\33\r\33\16\33\u016a\3\33\3\33\3\34\3\34\3"+
		"\34\3\35\3\35\3\35\3\36\3\36\3\36\2\2\37\2\4\6\b\n\f\16\20\22\24\26\30"+
		"\32\34\36 \"$&(*,.\60\62\64\668:\2\2\u01a5\2>\3\2\2\2\4@\3\2\2\2\6T\3"+
		"\2\2\2\bl\3\2\2\2\np\3\2\2\2\f}\3\2\2\2\16\u0089\3\2\2\2\20\u008b\3\2"+
		"\2\2\22\u0090\3\2\2\2\24\u0092\3\2\2\2\26\u009b\3\2\2\2\30\u00b4\3\2\2"+
		"\2\32\u00c9\3\2\2\2\34\u00d0\3\2\2\2\36\u00d7\3\2\2\2 \u00e3\3\2\2\2\""+
		"\u00ed\3\2\2\2$\u00f5\3\2\2\2&\u00fa\3\2\2\2(\u0106\3\2\2\2*\u0126\3\2"+
		"\2\2,\u0131\3\2\2\2.\u013b\3\2\2\2\60\u0141\3\2\2\2\62\u0147\3\2\2\2\64"+
		"\u0149\3\2\2\2\66\u016e\3\2\2\28\u0171\3\2\2\2:\u0174\3\2\2\2<?\5\6\4"+
		"\2=?\5\4\3\2><\3\2\2\2>=\3\2\2\2?\3\3\2\2\2@A\7\27\2\2AB\7\24\2\2BI\7"+
		"\30\2\2CD\5\26\f\2DE\7\20\2\2EH\3\2\2\2FH\5\64\33\2GC\3\2\2\2GF\3\2\2"+
		"\2HK\3\2\2\2IG\3\2\2\2IJ\3\2\2\2JO\3\2\2\2KI\3\2\2\2LN\5*\26\2ML\3\2\2"+
		"\2NQ\3\2\2\2OM\3\2\2\2OP\3\2\2\2PR\3\2\2\2QO\3\2\2\2RS\5\b\5\2S\5\3\2"+
		"\2\2TU\7\27\2\2UV\7\24\2\2V^\7\30\2\2WX\5\26\f\2XY\7\20\2\2Y]\3\2\2\2"+
		"Z]\5\64\33\2[]\5\66\34\2\\W\3\2\2\2\\Z\3\2\2\2\\[\3\2\2\2]`\3\2\2\2^\\"+
		"\3\2\2\2^_\3\2\2\2_a\3\2\2\2`^\3\2\2\2ab\7\32\2\2bc\7\33\2\2cg\7\34\2"+
		"\2df\5\n\6\2ed\3\2\2\2fi\3\2\2\2ge\3\2\2\2gh\3\2\2\2hj\3\2\2\2ig\3\2\2"+
		"\2jk\5\b\5\2k\7\3\2\2\2lm\7\35\2\2mn\7\36\2\2no\5\f\7\2o\t\3\2\2\2pq\7"+
		"\32\2\2qr\5\30\r\2rs\5\f\7\2s\13\3\2\2\2tu\7\27\2\2uy\7\31\2\2vw\5\26"+
		"\f\2wx\7\20\2\2xz\3\2\2\2yv\3\2\2\2z{\3\2\2\2{y\3\2\2\2{|\3\2\2\2|~\3"+
		"\2\2\2}t\3\2\2\2}~\3\2\2\2~\177\3\2\2\2\177\u0081\7\37\2\2\u0080\u0082"+
		"\5*\26\2\u0081\u0080\3\2\2\2\u0082\u0083\3\2\2\2\u0083\u0081\3\2\2\2\u0083"+
		"\u0084\3\2\2\2\u0084\u0085\3\2\2\2\u0085\u0086\7 \2\2\u0086\r\3\2\2\2"+
		"\u0087\u008a\5\20\t\2\u0088\u008a\5\24\13\2\u0089\u0087\3\2\2\2\u0089"+
		"\u0088\3\2\2\2\u008a\17\3\2\2\2\u008b\u008c\5\22\n\2\u008c\21\3\2\2\2"+
		"\u008d\u0091\7:\2\2\u008e\u0091\79\2\2\u008f\u0091\7;\2\2\u0090\u008d"+
		"\3\2\2\2\u0090\u008e\3\2\2\2\u0090\u008f\3\2\2\2\u0091\23\3\2\2\2\u0092"+
		"\u0093\5\20\t\2\u0093\u0094\7\22\2\2\u0094\u0097\7N\2\2\u0095\u0096\7"+
		"\17\2\2\u0096\u0098\7N\2\2\u0097\u0095\3\2\2\2\u0097\u0098\3\2\2\2\u0098"+
		"\u0099\3\2\2\2\u0099\u009a\7\23\2\2\u009a\25\3\2\2\2\u009b\u009c\7M\2"+
		"\2\u009c\u009d\7\3\2\2\u009d\u009e\5\16\b\2\u009e\27\3\2\2\2\u009f\u00b5"+
		"\5\32\16\2\u00a0\u00b5\5\"\22\2\u00a1\u00b5\5(\25\2\u00a2\u00ac\7M\2\2"+
		"\u00a3\u00a4\7\22\2\2\u00a4\u00a9\5\30\r\2\u00a5\u00a6\7\17\2\2\u00a6"+
		"\u00a8\5\30\r\2\u00a7\u00a5\3\2\2\2\u00a8\u00ab\3\2\2\2\u00a9\u00a7\3"+
		"\2\2\2\u00a9\u00aa\3\2\2\2\u00aa\u00ad\3\2\2\2\u00ab\u00a9\3\2\2\2\u00ac"+
		"\u00a3\3\2\2\2\u00ac\u00ad\3\2\2\2\u00ad\u00ae\3\2\2\2\u00ae\u00b5\7\23"+
		"\2\2\u00af\u00b0\7\r\2\2\u00b0\u00b1\5\30\r\2\u00b1\u00b2\7\16\2\2\u00b2"+
		"\u00b5\3\2\2\2\u00b3\u00b5\5 \21\2\u00b4\u009f\3\2\2\2\u00b4\u00a0\3\2"+
		"\2\2\u00b4\u00a1\3\2\2\2\u00b4\u00a2\3\2\2\2\u00b4\u00af\3\2\2\2\u00b4"+
		"\u00b3\3\2\2\2\u00b5\u00bc\3\2\2\2\u00b6\u00b9\5\34\17\2\u00b7\u00b9\5"+
		"\36\20\2\u00b8\u00b6\3\2\2\2\u00b8\u00b7\3\2\2\2\u00b9\u00ba\3\2\2\2\u00ba"+
		"\u00bb\5\30\r\2\u00bb\u00bd\3\2\2\2\u00bc\u00b8\3\2\2\2\u00bc\u00bd\3"+
		"\2\2\2\u00bd\31\3\2\2\2\u00be\u00ca\7N\2\2\u00bf\u00ca\7\62\2\2\u00c0"+
		"\u00ca\7\63\2\2\u00c1\u00c2\7\64\2\2\u00c2\u00ca\7\65\2\2\u00c3\u00c6"+
		"\5\60\31\2\u00c4\u00c6\7H\2\2\u00c5\u00c3\3\2\2\2\u00c5\u00c4\3\2\2\2"+
		"\u00c6\u00c7\3\2\2\2\u00c7\u00ca\7\61\2\2\u00c8\u00ca\7\66\2\2\u00c9\u00be"+
		"\3\2\2\2\u00c9\u00bf\3\2\2\2\u00c9\u00c0\3\2\2\2\u00c9\u00c1\3\2\2\2\u00c9"+
		"\u00c5\3\2\2\2\u00c9\u00c8\3\2\2\2\u00ca\33\3\2\2\2\u00cb\u00d1\7\4\2"+
		"\2\u00cc\u00d1\7\6\2\2\u00cd\u00d1\7\b\2\2\u00ce\u00d1\7\7\2\2\u00cf\u00d1"+
		"\7\t\2\2\u00d0\u00cb\3\2\2\2\u00d0\u00cc\3\2\2\2\u00d0\u00cd\3\2\2\2\u00d0"+
		"\u00ce\3\2\2\2\u00d0\u00cf\3\2\2\2\u00d1\35\3\2\2\2\u00d2\u00d8\7\24\2"+
		"\2\u00d3\u00d8\7\25\2\2\u00d4\u00d8\7\f\2\2\u00d5\u00d8\7\13\2\2\u00d6"+
		"\u00d8\7\n\2\2\u00d7\u00d2\3\2\2\2\u00d7\u00d3\3\2\2\2\u00d7\u00d4\3\2"+
		"\2\2\u00d7\u00d5\3\2\2\2\u00d7\u00d6\3\2\2\2\u00d8\37\3\2\2\2\u00d9\u00e4"+
		"\7.\2\2\u00da\u00e4\7/\2\2\u00db\u00dc\7G\2\2\u00dc\u00dd\7\5\2\2\u00dd"+
		"\u00e4\5\62\32\2\u00de\u00df\7I\2\2\u00df\u00e0\7\5\2\2\u00e0\u00e4\5"+
		"\62\32\2\u00e1\u00e2\7\26\2\2\u00e2\u00e4\5\30\r\2\u00e3\u00d9\3\2\2\2"+
		"\u00e3\u00da\3\2\2\2\u00e3\u00db\3\2\2\2\u00e3\u00de\3\2\2\2\u00e3\u00e1"+
		"\3\2\2\2\u00e4!\3\2\2\2\u00e5\u00ee\5$\23\2\u00e6\u00e7\7\67\2\2\u00e7"+
		"\u00e8\7\22\2\2\u00e8\u00e9\5\30\r\2\u00e9\u00ea\7\17\2\2\u00ea\u00eb"+
		"\5\30\r\2\u00eb\u00ec\7\23\2\2\u00ec\u00ee\3\2\2\2\u00ed\u00e5\3\2\2\2"+
		"\u00ed\u00e6\3\2\2\2\u00ee#\3\2\2\2\u00ef\u00f6\5&\24\2\u00f0\u00f6\7"+
		"E\2\2\u00f1\u00f6\7F\2\2\u00f2\u00f6\7G\2\2\u00f3\u00f6\7H\2\2\u00f4\u00f6"+
		"\5\60\31\2\u00f5\u00ef\3\2\2\2\u00f5\u00f0\3\2\2\2\u00f5\u00f1\3\2\2\2"+
		"\u00f5\u00f2\3\2\2\2\u00f5\u00f3\3\2\2\2\u00f5\u00f4\3\2\2\2\u00f6%\3"+
		"\2\2\2\u00f7\u00fb\7J\2\2\u00f8\u00fb\7K\2\2\u00f9\u00fb\7L\2\2\u00fa"+
		"\u00f7\3\2\2\2\u00fa\u00f8\3\2\2\2\u00fa\u00f9\3\2\2\2\u00fb\'\3\2\2\2"+
		"\u00fc\u0107\7M\2\2\u00fd\u00fe\7M\2\2\u00fe\u00ff\7\22\2\2\u00ff\u0102"+
		"\5\30\r\2\u0100\u0101\7\17\2\2\u0101\u0103\5\30\r\2\u0102\u0100\3\2\2"+
		"\2\u0102\u0103\3\2\2\2\u0103\u0104\3\2\2\2\u0104\u0105\7\23\2\2\u0105"+
		"\u0107\3\2\2\2\u0106\u00fc\3\2\2\2\u0106\u00fd\3\2\2\2\u0107)\3\2\2\2"+
		"\u0108\u0127\7\60\2\2\u0109\u010a\7!\2\2\u010a\u010b\5\30\r\2\u010b\u010d"+
		"\7\"\2\2\u010c\u010e\5*\26\2\u010d\u010c\3\2\2\2\u010e\u010f\3\2\2\2\u010f"+
		"\u010d\3\2\2\2\u010f\u0110\3\2\2\2\u0110\u0111\3\2\2\2\u0111\u0112\5,"+
		"\27\2\u0112\u0127\3\2\2\2\u0113\u0114\7+\2\2\u0114\u0115\5\30\r\2\u0115"+
		"\u0117\7\37\2\2\u0116\u0118\5*\26\2\u0117\u0116\3\2\2\2\u0118\u0119\3"+
		"\2\2\2\u0119\u0117\3\2\2\2\u0119\u011a\3\2\2\2\u011a\u011b\3\2\2\2\u011b"+
		"\u011c\7 \2\2\u011c\u0127\3\2\2\2\u011d\u011e\7,\2\2\u011e\u011f\5(\25"+
		"\2\u011f\u0120\78\2\2\u0120\u0121\5\30\r\2\u0121\u0127\3\2\2\2\u0122\u0123"+
		"\7)\2\2\u0123\u0127\5\30\r\2\u0124\u0125\7*\2\2\u0125\u0127\5.\30\2\u0126"+
		"\u0108\3\2\2\2\u0126\u0109\3\2\2\2\u0126\u0113\3\2\2\2\u0126\u011d\3\2"+
		"\2\2\u0126\u0122\3\2\2\2\u0126\u0124\3\2\2\2\u0127+\3\2\2\2\u0128\u012a"+
		"\7#\2\2\u0129\u012b\5*\26\2\u012a\u0129\3\2\2\2\u012b\u012c\3\2\2\2\u012c"+
		"\u012a\3\2\2\2\u012c\u012d\3\2\2\2\u012d\u012e\3\2\2\2\u012e\u012f\7 "+
		"\2\2\u012f\u0132\3\2\2\2\u0130\u0132\7 \2\2\u0131\u0128\3\2\2\2\u0131"+
		"\u0130\3\2\2\2\u0132-\3\2\2\2\u0133\u0134\7&\2\2\u0134\u013c\5\62\32\2"+
		"\u0135\u0136\7\'\2\2\u0136\u013c\5\62\32\2\u0137\u0138\7(\2\2\u0138\u013c"+
		"\5\60\31\2\u0139\u013a\7\37\2\2\u013a\u013c\7-\2\2\u013b\u0133\3\2\2\2"+
		"\u013b\u0135\3\2\2\2\u013b\u0137\3\2\2\2\u013b\u0139\3\2\2\2\u013c/\3"+
		"\2\2\2\u013d\u0142\7=\2\2\u013e\u0142\7>\2\2\u013f\u0142\7?\2\2\u0140"+
		"\u0142\7@\2\2\u0141\u013d\3\2\2\2\u0141\u013e\3\2\2\2\u0141\u013f\3\2"+
		"\2\2\u0141\u0140\3\2\2\2\u0142\61\3\2\2\2\u0143\u0148\7A\2\2\u0144\u0148"+
		"\7B\2\2\u0145\u0148\7C\2\2\u0146\u0148\7D\2\2\u0147\u0143\3\2\2\2\u0147"+
		"\u0144\3\2\2\2\u0147\u0145\3\2\2\2\u0147\u0146\3\2\2\2\u0148\63\3\2\2"+
		"\2\u0149\u014a\7M\2\2\u014a\u014b\7\3\2\2\u014b\u0154\7$\2\2\u014c\u0151"+
		"\5\26\f\2\u014d\u014e\7\17\2\2\u014e\u0150\5\26\f\2\u014f\u014d\3\2\2"+
		"\2\u0150\u0153\3\2\2\2\u0151\u014f\3\2\2\2\u0151\u0152\3\2\2\2\u0152\u0155"+
		"\3\2\2\2\u0153\u0151\3\2\2\2\u0154\u014c\3\2\2\2\u0154\u0155\3\2\2\2\u0155"+
		"\u0156\3\2\2\2\u0156\u0159\7\21\2\2\u0157\u015a\5\20\t\2\u0158\u015a\7"+
		"<\2\2\u0159\u0157\3\2\2\2\u0159\u0158\3\2\2\2\u015a\u0164\3\2\2\2\u015b"+
		"\u015c\7\27\2\2\u015c\u0160\7\31\2\2\u015d\u015e\5\26\f\2\u015e\u015f"+
		"\7\20\2\2\u015f\u0161\3\2\2\2\u0160\u015d\3\2\2\2\u0161\u0162\3\2\2\2"+
		"\u0162\u0160\3\2\2\2\u0162\u0163\3\2\2\2\u0163\u0165\3\2\2\2\u0164\u015b"+
		"\3\2\2\2\u0164\u0165\3\2\2\2\u0165\u0166\3\2\2\2\u0166\u0168\7\37\2\2"+
		"\u0167\u0169\5*\26\2\u0168\u0167\3\2\2\2\u0169\u016a\3\2\2\2\u016a\u0168"+
		"\3\2\2\2\u016a\u016b\3\2\2\2\u016b\u016c\3\2\2\2\u016c\u016d\7 \2\2\u016d"+
		"\65\3\2\2\2\u016e\u016f\7%\2\2\u016f\u0170\58\35\2\u0170\67\3\2\2\2\u0171"+
		"\u0172\5:\36\2\u0172\u0173\7R\2\2\u01739\3\2\2\2\u0174\u0175\7M\2\2\u0175"+
		";\3\2\2\2,>GIO\\^g{}\u0083\u0089\u0090\u0097\u00a9\u00ac\u00b4\u00b8\u00bc"+
		"\u00c5\u00c9\u00d0\u00d7\u00e3\u00ed\u00f5\u00fa\u0102\u0106\u010f\u0119"+
		"\u0126\u012c\u0131\u013b\u0141\u0147\u0151\u0154\u0159\u0162\u0164\u016a";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}