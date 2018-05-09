// Generated from /Users/giovannipuzzo/Library/Mobile Documents/com~apple~CloudDocs/Informatique/UNIVERSITE DE NAMUR/UES/Théorie des langages ; Syntaxe et sémantique/Projet(2ème quad.)/1718_IHDCB332_COMPILATEUR_GROUPE10/src/main/antlr4/be/unamur/info/b314/compiler/B314.g4 by ANTLR 4.7
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link B314Parser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface B314Visitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by the {@code Strategy}
	 * labeled alternative in {@link B314Parser#b314}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStrategy(B314Parser.StrategyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code World}
	 * labeled alternative in {@link B314Parser#b314}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWorld(B314Parser.WorldContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Import}
	 * labeled alternative in {@link B314Parser#b314}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImport(B314Parser.ImportContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#b314World}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitB314World(B314Parser.B314WorldContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#declareArena}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclareArena(B314Parser.DeclareArenaContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#importFile}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportFile(B314Parser.ImportFileContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#worldInstruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWorldInstruction(B314Parser.WorldInstructionContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#ifInstr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfInstr(B314Parser.IfInstrContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#casualElse}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCasualElse(B314Parser.CasualElseContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#whileInstr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileInstr(B314Parser.WhileInstrContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#ifInstrWorld}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfInstrWorld(B314Parser.IfInstrWorldContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#worldElse}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWorldElse(B314Parser.WorldElseContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#whileInstrWorld}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileInstrWorld(B314Parser.WhileInstrWorldContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#instruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstruction(B314Parser.InstructionContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#computeExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComputeExpr(B314Parser.ComputeExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfPopWorld}
	 * labeled alternative in {@link B314Parser#popWorld}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfPopWorld(B314Parser.NameOfPopWorldContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfSet}
	 * labeled alternative in {@link B314Parser#setVariable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfSet(B314Parser.NameOfSetContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#b314Strategy}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitB314Strategy(B314Parser.B314StrategyContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#clauseDefault}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClauseDefault(B314Parser.ClauseDefaultContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#clauseWhen}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClauseWhen(B314Parser.ClauseWhenContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#instrBloc}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstrBloc(B314Parser.InstrBlocContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfScalar}
	 * labeled alternative in {@link B314Parser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfScalar(B314Parser.NameOfScalarContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfArray}
	 * labeled alternative in {@link B314Parser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfArray(B314Parser.NameOfArrayContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#scalar}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitScalar(B314Parser.ScalarContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Bool}
	 * labeled alternative in {@link B314Parser#primitive}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBool(B314Parser.BoolContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Int}
	 * labeled alternative in {@link B314Parser#primitive}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInt(B314Parser.IntContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfSquare}
	 * labeled alternative in {@link B314Parser#primitive}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfSquare(B314Parser.NameOfSquareContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#array}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArray(B314Parser.ArrayContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#varDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarDecl(B314Parser.VarDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#exprD}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprD(B314Parser.ExprDContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#fctCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFctCall(B314Parser.FctCallContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Num}
	 * labeled alternative in {@link B314Parser#exprEnt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNum(B314Parser.NumContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfLatitude}
	 * labeled alternative in {@link B314Parser#exprEnt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfLatitude(B314Parser.NameOfLatitudeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfLongitude}
	 * labeled alternative in {@link B314Parser#exprEnt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfLongitude(B314Parser.NameOfLongitudeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfGridSize}
	 * labeled alternative in {@link B314Parser#exprEnt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfGridSize(B314Parser.NameOfGridSizeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfAmmoOrUsableCount}
	 * labeled alternative in {@link B314Parser#exprEnt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfAmmoOrUsableCount(B314Parser.NameOfAmmoOrUsableCountContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfLife}
	 * labeled alternative in {@link B314Parser#exprEnt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfLife(B314Parser.NameOfLifeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfPlus}
	 * labeled alternative in {@link B314Parser#operation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfPlus(B314Parser.NameOfPlusContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfMinus}
	 * labeled alternative in {@link B314Parser#operation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfMinus(B314Parser.NameOfMinusContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfMulti}
	 * labeled alternative in {@link B314Parser#operation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfMulti(B314Parser.NameOfMultiContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfDivion}
	 * labeled alternative in {@link B314Parser#operation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfDivion(B314Parser.NameOfDivionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfModulo}
	 * labeled alternative in {@link B314Parser#operation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfModulo(B314Parser.NameOfModuloContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfAnd}
	 * labeled alternative in {@link B314Parser#operator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfAnd(B314Parser.NameOfAndContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfOr}
	 * labeled alternative in {@link B314Parser#operator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfOr(B314Parser.NameOfOrContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfLessthan}
	 * labeled alternative in {@link B314Parser#operator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfLessthan(B314Parser.NameOfLessthanContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfgreaterthan}
	 * labeled alternative in {@link B314Parser#operator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfgreaterthan(B314Parser.NameOfgreaterthanContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfEquals}
	 * labeled alternative in {@link B314Parser#operator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfEquals(B314Parser.NameOfEqualsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfTrue}
	 * labeled alternative in {@link B314Parser#exprBool}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfTrue(B314Parser.NameOfTrueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfFalse}
	 * labeled alternative in {@link B314Parser#exprBool}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfFalse(B314Parser.NameOfFalseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfEnnemiIsDirection}
	 * labeled alternative in {@link B314Parser#exprBool}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfEnnemiIsDirection(B314Parser.NameOfEnnemiIsDirectionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfGraalIsDirection}
	 * labeled alternative in {@link B314Parser#exprBool}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfGraalIsDirection(B314Parser.NameOfGraalIsDirectionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfNotExprD}
	 * labeled alternative in {@link B314Parser#exprBool}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfNotExprD(B314Parser.NameOfNotExprDContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfContent}
	 * labeled alternative in {@link B314Parser#exprCase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfContent(B314Parser.NameOfContentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfExprCase}
	 * labeled alternative in {@link B314Parser#exprCase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfExprCase(B314Parser.NameOfExprCaseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfCase}
	 * labeled alternative in {@link B314Parser#content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfCase(B314Parser.NameOfCaseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfZombie}
	 * labeled alternative in {@link B314Parser#content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfZombie(B314Parser.NameOfZombieContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfPlayer}
	 * labeled alternative in {@link B314Parser#content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfPlayer(B314Parser.NameOfPlayerContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfEnnemi}
	 * labeled alternative in {@link B314Parser#content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfEnnemi(B314Parser.NameOfEnnemiContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfAmmo}
	 * labeled alternative in {@link B314Parser#content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfAmmo(B314Parser.NameOfAmmoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfUsable}
	 * labeled alternative in {@link B314Parser#content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfUsable(B314Parser.NameOfUsableContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfGraal}
	 * labeled alternative in {@link B314Parser#content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfGraal(B314Parser.NameOfGraalContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfDirt}
	 * labeled alternative in {@link B314Parser#rcase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfDirt(B314Parser.NameOfDirtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfRock}
	 * labeled alternative in {@link B314Parser#rcase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfRock(B314Parser.NameOfRockContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfVines}
	 * labeled alternative in {@link B314Parser#rcase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfVines(B314Parser.NameOfVinesContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#exprG}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprG(B314Parser.ExprGContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfMoveDirection}
	 * labeled alternative in {@link B314Parser#action}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfMoveDirection(B314Parser.NameOfMoveDirectionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfShootDirection}
	 * labeled alternative in {@link B314Parser#action}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfShootDirection(B314Parser.NameOfShootDirectionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfUseUsable}
	 * labeled alternative in {@link B314Parser#action}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfUseUsable(B314Parser.NameOfUseUsableContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfDoNothing}
	 * labeled alternative in {@link B314Parser#action}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfDoNothing(B314Parser.NameOfDoNothingContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfMap}
	 * labeled alternative in {@link B314Parser#usable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfMap(B314Parser.NameOfMapContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfRadio}
	 * labeled alternative in {@link B314Parser#usable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfRadio(B314Parser.NameOfRadioContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfFruits}
	 * labeled alternative in {@link B314Parser#usable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfFruits(B314Parser.NameOfFruitsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfSoda}
	 * labeled alternative in {@link B314Parser#usable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfSoda(B314Parser.NameOfSodaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfNorth}
	 * labeled alternative in {@link B314Parser#direction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfNorth(B314Parser.NameOfNorthContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfSouth}
	 * labeled alternative in {@link B314Parser#direction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfSouth(B314Parser.NameOfSouthContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfEast}
	 * labeled alternative in {@link B314Parser#direction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfEast(B314Parser.NameOfEastContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameOfWest}
	 * labeled alternative in {@link B314Parser#direction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameOfWest(B314Parser.NameOfWestContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#varFuncDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarFuncDecl(B314Parser.VarFuncDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#fctDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFctDecl(B314Parser.FctDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#impDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImpDecl(B314Parser.ImpDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#fileDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFileDecl(B314Parser.FileDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link B314Parser#fileName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFileName(B314Parser.FileNameContext ctx);
}