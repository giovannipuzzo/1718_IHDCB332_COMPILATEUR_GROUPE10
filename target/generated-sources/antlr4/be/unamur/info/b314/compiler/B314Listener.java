// Generated from be/unamur/info/b314/compiler/B314.g4 by ANTLR 4.6
package be.unamur.info.b314.compiler;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link B314Parser}.
 */
public interface B314Listener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by the {@code Strategy}
	 * labeled alternative in {@link B314Parser#b314}.
	 * @param ctx the parse tree
	 */
	void enterStrategy(B314Parser.StrategyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Strategy}
	 * labeled alternative in {@link B314Parser#b314}.
	 * @param ctx the parse tree
	 */
	void exitStrategy(B314Parser.StrategyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code World}
	 * labeled alternative in {@link B314Parser#b314}.
	 * @param ctx the parse tree
	 */
	void enterWorld(B314Parser.WorldContext ctx);
	/**
	 * Exit a parse tree produced by the {@code World}
	 * labeled alternative in {@link B314Parser#b314}.
	 * @param ctx the parse tree
	 */
	void exitWorld(B314Parser.WorldContext ctx);
	/**
	 * Enter a parse tree produced by {@link B314Parser#b314World}.
	 * @param ctx the parse tree
	 */
	void enterB314World(B314Parser.B314WorldContext ctx);
	/**
	 * Exit a parse tree produced by {@link B314Parser#b314World}.
	 * @param ctx the parse tree
	 */
	void exitB314World(B314Parser.B314WorldContext ctx);
	/**
	 * Enter a parse tree produced by {@link B314Parser#b314Strategy}.
	 * @param ctx the parse tree
	 */
	void enterB314Strategy(B314Parser.B314StrategyContext ctx);
	/**
	 * Exit a parse tree produced by {@link B314Parser#b314Strategy}.
	 * @param ctx the parse tree
	 */
	void exitB314Strategy(B314Parser.B314StrategyContext ctx);
	/**
	 * Enter a parse tree produced by {@link B314Parser#clauseDefault}.
	 * @param ctx the parse tree
	 */
	void enterClauseDefault(B314Parser.ClauseDefaultContext ctx);
	/**
	 * Exit a parse tree produced by {@link B314Parser#clauseDefault}.
	 * @param ctx the parse tree
	 */
	void exitClauseDefault(B314Parser.ClauseDefaultContext ctx);
	/**
	 * Enter a parse tree produced by {@link B314Parser#clauseWhen}.
	 * @param ctx the parse tree
	 */
	void enterClauseWhen(B314Parser.ClauseWhenContext ctx);
	/**
	 * Exit a parse tree produced by {@link B314Parser#clauseWhen}.
	 * @param ctx the parse tree
	 */
	void exitClauseWhen(B314Parser.ClauseWhenContext ctx);
	/**
	 * Enter a parse tree produced by {@link B314Parser#instrBloc}.
	 * @param ctx the parse tree
	 */
	void enterInstrBloc(B314Parser.InstrBlocContext ctx);
	/**
	 * Exit a parse tree produced by {@link B314Parser#instrBloc}.
	 * @param ctx the parse tree
	 */
	void exitInstrBloc(B314Parser.InstrBlocContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfScalar}
	 * labeled alternative in {@link B314Parser#type}.
	 * @param ctx the parse tree
	 */
	void enterNameOfScalar(B314Parser.NameOfScalarContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfScalar}
	 * labeled alternative in {@link B314Parser#type}.
	 * @param ctx the parse tree
	 */
	void exitNameOfScalar(B314Parser.NameOfScalarContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfArray}
	 * labeled alternative in {@link B314Parser#type}.
	 * @param ctx the parse tree
	 */
	void enterNameOfArray(B314Parser.NameOfArrayContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfArray}
	 * labeled alternative in {@link B314Parser#type}.
	 * @param ctx the parse tree
	 */
	void exitNameOfArray(B314Parser.NameOfArrayContext ctx);
	/**
	 * Enter a parse tree produced by {@link B314Parser#scalar}.
	 * @param ctx the parse tree
	 */
	void enterScalar(B314Parser.ScalarContext ctx);
	/**
	 * Exit a parse tree produced by {@link B314Parser#scalar}.
	 * @param ctx the parse tree
	 */
	void exitScalar(B314Parser.ScalarContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Bool}
	 * labeled alternative in {@link B314Parser#primitive}.
	 * @param ctx the parse tree
	 */
	void enterBool(B314Parser.BoolContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Bool}
	 * labeled alternative in {@link B314Parser#primitive}.
	 * @param ctx the parse tree
	 */
	void exitBool(B314Parser.BoolContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Int}
	 * labeled alternative in {@link B314Parser#primitive}.
	 * @param ctx the parse tree
	 */
	void enterInt(B314Parser.IntContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Int}
	 * labeled alternative in {@link B314Parser#primitive}.
	 * @param ctx the parse tree
	 */
	void exitInt(B314Parser.IntContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfSquare}
	 * labeled alternative in {@link B314Parser#primitive}.
	 * @param ctx the parse tree
	 */
	void enterNameOfSquare(B314Parser.NameOfSquareContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfSquare}
	 * labeled alternative in {@link B314Parser#primitive}.
	 * @param ctx the parse tree
	 */
	void exitNameOfSquare(B314Parser.NameOfSquareContext ctx);
	/**
	 * Enter a parse tree produced by {@link B314Parser#array}.
	 * @param ctx the parse tree
	 */
	void enterArray(B314Parser.ArrayContext ctx);
	/**
	 * Exit a parse tree produced by {@link B314Parser#array}.
	 * @param ctx the parse tree
	 */
	void exitArray(B314Parser.ArrayContext ctx);
	/**
	 * Enter a parse tree produced by {@link B314Parser#varDecl}.
	 * @param ctx the parse tree
	 */
	void enterVarDecl(B314Parser.VarDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link B314Parser#varDecl}.
	 * @param ctx the parse tree
	 */
	void exitVarDecl(B314Parser.VarDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link B314Parser#exprD}.
	 * @param ctx the parse tree
	 */
	void enterExprD(B314Parser.ExprDContext ctx);
	/**
	 * Exit a parse tree produced by {@link B314Parser#exprD}.
	 * @param ctx the parse tree
	 */
	void exitExprD(B314Parser.ExprDContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Num}
	 * labeled alternative in {@link B314Parser#exprEnt}.
	 * @param ctx the parse tree
	 */
	void enterNum(B314Parser.NumContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Num}
	 * labeled alternative in {@link B314Parser#exprEnt}.
	 * @param ctx the parse tree
	 */
	void exitNum(B314Parser.NumContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfLatitude}
	 * labeled alternative in {@link B314Parser#exprEnt}.
	 * @param ctx the parse tree
	 */
	void enterNameOfLatitude(B314Parser.NameOfLatitudeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfLatitude}
	 * labeled alternative in {@link B314Parser#exprEnt}.
	 * @param ctx the parse tree
	 */
	void exitNameOfLatitude(B314Parser.NameOfLatitudeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfLongitude}
	 * labeled alternative in {@link B314Parser#exprEnt}.
	 * @param ctx the parse tree
	 */
	void enterNameOfLongitude(B314Parser.NameOfLongitudeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfLongitude}
	 * labeled alternative in {@link B314Parser#exprEnt}.
	 * @param ctx the parse tree
	 */
	void exitNameOfLongitude(B314Parser.NameOfLongitudeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfGridSize}
	 * labeled alternative in {@link B314Parser#exprEnt}.
	 * @param ctx the parse tree
	 */
	void enterNameOfGridSize(B314Parser.NameOfGridSizeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfGridSize}
	 * labeled alternative in {@link B314Parser#exprEnt}.
	 * @param ctx the parse tree
	 */
	void exitNameOfGridSize(B314Parser.NameOfGridSizeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfAmmoOrUsableCount}
	 * labeled alternative in {@link B314Parser#exprEnt}.
	 * @param ctx the parse tree
	 */
	void enterNameOfAmmoOrUsableCount(B314Parser.NameOfAmmoOrUsableCountContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfAmmoOrUsableCount}
	 * labeled alternative in {@link B314Parser#exprEnt}.
	 * @param ctx the parse tree
	 */
	void exitNameOfAmmoOrUsableCount(B314Parser.NameOfAmmoOrUsableCountContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfLife}
	 * labeled alternative in {@link B314Parser#exprEnt}.
	 * @param ctx the parse tree
	 */
	void enterNameOfLife(B314Parser.NameOfLifeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfLife}
	 * labeled alternative in {@link B314Parser#exprEnt}.
	 * @param ctx the parse tree
	 */
	void exitNameOfLife(B314Parser.NameOfLifeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfPlus}
	 * labeled alternative in {@link B314Parser#operation}.
	 * @param ctx the parse tree
	 */
	void enterNameOfPlus(B314Parser.NameOfPlusContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfPlus}
	 * labeled alternative in {@link B314Parser#operation}.
	 * @param ctx the parse tree
	 */
	void exitNameOfPlus(B314Parser.NameOfPlusContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfMinus}
	 * labeled alternative in {@link B314Parser#operation}.
	 * @param ctx the parse tree
	 */
	void enterNameOfMinus(B314Parser.NameOfMinusContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfMinus}
	 * labeled alternative in {@link B314Parser#operation}.
	 * @param ctx the parse tree
	 */
	void exitNameOfMinus(B314Parser.NameOfMinusContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfMulti}
	 * labeled alternative in {@link B314Parser#operation}.
	 * @param ctx the parse tree
	 */
	void enterNameOfMulti(B314Parser.NameOfMultiContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfMulti}
	 * labeled alternative in {@link B314Parser#operation}.
	 * @param ctx the parse tree
	 */
	void exitNameOfMulti(B314Parser.NameOfMultiContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfDivion}
	 * labeled alternative in {@link B314Parser#operation}.
	 * @param ctx the parse tree
	 */
	void enterNameOfDivion(B314Parser.NameOfDivionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfDivion}
	 * labeled alternative in {@link B314Parser#operation}.
	 * @param ctx the parse tree
	 */
	void exitNameOfDivion(B314Parser.NameOfDivionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfModulo}
	 * labeled alternative in {@link B314Parser#operation}.
	 * @param ctx the parse tree
	 */
	void enterNameOfModulo(B314Parser.NameOfModuloContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfModulo}
	 * labeled alternative in {@link B314Parser#operation}.
	 * @param ctx the parse tree
	 */
	void exitNameOfModulo(B314Parser.NameOfModuloContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfAnd}
	 * labeled alternative in {@link B314Parser#operator}.
	 * @param ctx the parse tree
	 */
	void enterNameOfAnd(B314Parser.NameOfAndContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfAnd}
	 * labeled alternative in {@link B314Parser#operator}.
	 * @param ctx the parse tree
	 */
	void exitNameOfAnd(B314Parser.NameOfAndContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfOr}
	 * labeled alternative in {@link B314Parser#operator}.
	 * @param ctx the parse tree
	 */
	void enterNameOfOr(B314Parser.NameOfOrContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfOr}
	 * labeled alternative in {@link B314Parser#operator}.
	 * @param ctx the parse tree
	 */
	void exitNameOfOr(B314Parser.NameOfOrContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfLessthan}
	 * labeled alternative in {@link B314Parser#operator}.
	 * @param ctx the parse tree
	 */
	void enterNameOfLessthan(B314Parser.NameOfLessthanContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfLessthan}
	 * labeled alternative in {@link B314Parser#operator}.
	 * @param ctx the parse tree
	 */
	void exitNameOfLessthan(B314Parser.NameOfLessthanContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfgreaterthan}
	 * labeled alternative in {@link B314Parser#operator}.
	 * @param ctx the parse tree
	 */
	void enterNameOfgreaterthan(B314Parser.NameOfgreaterthanContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfgreaterthan}
	 * labeled alternative in {@link B314Parser#operator}.
	 * @param ctx the parse tree
	 */
	void exitNameOfgreaterthan(B314Parser.NameOfgreaterthanContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfAssign}
	 * labeled alternative in {@link B314Parser#operator}.
	 * @param ctx the parse tree
	 */
	void enterNameOfAssign(B314Parser.NameOfAssignContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfAssign}
	 * labeled alternative in {@link B314Parser#operator}.
	 * @param ctx the parse tree
	 */
	void exitNameOfAssign(B314Parser.NameOfAssignContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfTrue}
	 * labeled alternative in {@link B314Parser#exprBool}.
	 * @param ctx the parse tree
	 */
	void enterNameOfTrue(B314Parser.NameOfTrueContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfTrue}
	 * labeled alternative in {@link B314Parser#exprBool}.
	 * @param ctx the parse tree
	 */
	void exitNameOfTrue(B314Parser.NameOfTrueContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfFalse}
	 * labeled alternative in {@link B314Parser#exprBool}.
	 * @param ctx the parse tree
	 */
	void enterNameOfFalse(B314Parser.NameOfFalseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfFalse}
	 * labeled alternative in {@link B314Parser#exprBool}.
	 * @param ctx the parse tree
	 */
	void exitNameOfFalse(B314Parser.NameOfFalseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfEnnemiIsDirection}
	 * labeled alternative in {@link B314Parser#exprBool}.
	 * @param ctx the parse tree
	 */
	void enterNameOfEnnemiIsDirection(B314Parser.NameOfEnnemiIsDirectionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfEnnemiIsDirection}
	 * labeled alternative in {@link B314Parser#exprBool}.
	 * @param ctx the parse tree
	 */
	void exitNameOfEnnemiIsDirection(B314Parser.NameOfEnnemiIsDirectionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfGraalIsDirection}
	 * labeled alternative in {@link B314Parser#exprBool}.
	 * @param ctx the parse tree
	 */
	void enterNameOfGraalIsDirection(B314Parser.NameOfGraalIsDirectionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfGraalIsDirection}
	 * labeled alternative in {@link B314Parser#exprBool}.
	 * @param ctx the parse tree
	 */
	void exitNameOfGraalIsDirection(B314Parser.NameOfGraalIsDirectionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfNotExprD}
	 * labeled alternative in {@link B314Parser#exprBool}.
	 * @param ctx the parse tree
	 */
	void enterNameOfNotExprD(B314Parser.NameOfNotExprDContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfNotExprD}
	 * labeled alternative in {@link B314Parser#exprBool}.
	 * @param ctx the parse tree
	 */
	void exitNameOfNotExprD(B314Parser.NameOfNotExprDContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfContent}
	 * labeled alternative in {@link B314Parser#exprCase}.
	 * @param ctx the parse tree
	 */
	void enterNameOfContent(B314Parser.NameOfContentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfContent}
	 * labeled alternative in {@link B314Parser#exprCase}.
	 * @param ctx the parse tree
	 */
	void exitNameOfContent(B314Parser.NameOfContentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfExprCase}
	 * labeled alternative in {@link B314Parser#exprCase}.
	 * @param ctx the parse tree
	 */
	void enterNameOfExprCase(B314Parser.NameOfExprCaseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfExprCase}
	 * labeled alternative in {@link B314Parser#exprCase}.
	 * @param ctx the parse tree
	 */
	void exitNameOfExprCase(B314Parser.NameOfExprCaseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfCase}
	 * labeled alternative in {@link B314Parser#content}.
	 * @param ctx the parse tree
	 */
	void enterNameOfCase(B314Parser.NameOfCaseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfCase}
	 * labeled alternative in {@link B314Parser#content}.
	 * @param ctx the parse tree
	 */
	void exitNameOfCase(B314Parser.NameOfCaseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfZombie}
	 * labeled alternative in {@link B314Parser#content}.
	 * @param ctx the parse tree
	 */
	void enterNameOfZombie(B314Parser.NameOfZombieContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfZombie}
	 * labeled alternative in {@link B314Parser#content}.
	 * @param ctx the parse tree
	 */
	void exitNameOfZombie(B314Parser.NameOfZombieContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfPlayer}
	 * labeled alternative in {@link B314Parser#content}.
	 * @param ctx the parse tree
	 */
	void enterNameOfPlayer(B314Parser.NameOfPlayerContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfPlayer}
	 * labeled alternative in {@link B314Parser#content}.
	 * @param ctx the parse tree
	 */
	void exitNameOfPlayer(B314Parser.NameOfPlayerContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfEnnemi}
	 * labeled alternative in {@link B314Parser#content}.
	 * @param ctx the parse tree
	 */
	void enterNameOfEnnemi(B314Parser.NameOfEnnemiContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfEnnemi}
	 * labeled alternative in {@link B314Parser#content}.
	 * @param ctx the parse tree
	 */
	void exitNameOfEnnemi(B314Parser.NameOfEnnemiContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfAmmo}
	 * labeled alternative in {@link B314Parser#content}.
	 * @param ctx the parse tree
	 */
	void enterNameOfAmmo(B314Parser.NameOfAmmoContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfAmmo}
	 * labeled alternative in {@link B314Parser#content}.
	 * @param ctx the parse tree
	 */
	void exitNameOfAmmo(B314Parser.NameOfAmmoContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfUsable}
	 * labeled alternative in {@link B314Parser#content}.
	 * @param ctx the parse tree
	 */
	void enterNameOfUsable(B314Parser.NameOfUsableContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfUsable}
	 * labeled alternative in {@link B314Parser#content}.
	 * @param ctx the parse tree
	 */
	void exitNameOfUsable(B314Parser.NameOfUsableContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfDirt}
	 * labeled alternative in {@link B314Parser#rcase}.
	 * @param ctx the parse tree
	 */
	void enterNameOfDirt(B314Parser.NameOfDirtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfDirt}
	 * labeled alternative in {@link B314Parser#rcase}.
	 * @param ctx the parse tree
	 */
	void exitNameOfDirt(B314Parser.NameOfDirtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfRock}
	 * labeled alternative in {@link B314Parser#rcase}.
	 * @param ctx the parse tree
	 */
	void enterNameOfRock(B314Parser.NameOfRockContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfRock}
	 * labeled alternative in {@link B314Parser#rcase}.
	 * @param ctx the parse tree
	 */
	void exitNameOfRock(B314Parser.NameOfRockContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfVines}
	 * labeled alternative in {@link B314Parser#rcase}.
	 * @param ctx the parse tree
	 */
	void enterNameOfVines(B314Parser.NameOfVinesContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfVines}
	 * labeled alternative in {@link B314Parser#rcase}.
	 * @param ctx the parse tree
	 */
	void exitNameOfVines(B314Parser.NameOfVinesContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfID}
	 * labeled alternative in {@link B314Parser#exprG}.
	 * @param ctx the parse tree
	 */
	void enterNameOfID(B314Parser.NameOfIDContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfID}
	 * labeled alternative in {@link B314Parser#exprG}.
	 * @param ctx the parse tree
	 */
	void exitNameOfID(B314Parser.NameOfIDContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfExprG}
	 * labeled alternative in {@link B314Parser#exprG}.
	 * @param ctx the parse tree
	 */
	void enterNameOfExprG(B314Parser.NameOfExprGContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfExprG}
	 * labeled alternative in {@link B314Parser#exprG}.
	 * @param ctx the parse tree
	 */
	void exitNameOfExprG(B314Parser.NameOfExprGContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfNoInstr}
	 * labeled alternative in {@link B314Parser#instruction}.
	 * @param ctx the parse tree
	 */
	void enterNameOfNoInstr(B314Parser.NameOfNoInstrContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfNoInstr}
	 * labeled alternative in {@link B314Parser#instruction}.
	 * @param ctx the parse tree
	 */
	void exitNameOfNoInstr(B314Parser.NameOfNoInstrContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfIF}
	 * labeled alternative in {@link B314Parser#instruction}.
	 * @param ctx the parse tree
	 */
	void enterNameOfIF(B314Parser.NameOfIFContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfIF}
	 * labeled alternative in {@link B314Parser#instruction}.
	 * @param ctx the parse tree
	 */
	void exitNameOfIF(B314Parser.NameOfIFContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfWhile}
	 * labeled alternative in {@link B314Parser#instruction}.
	 * @param ctx the parse tree
	 */
	void enterNameOfWhile(B314Parser.NameOfWhileContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfWhile}
	 * labeled alternative in {@link B314Parser#instruction}.
	 * @param ctx the parse tree
	 */
	void exitNameOfWhile(B314Parser.NameOfWhileContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfSet}
	 * labeled alternative in {@link B314Parser#instruction}.
	 * @param ctx the parse tree
	 */
	void enterNameOfSet(B314Parser.NameOfSetContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfSet}
	 * labeled alternative in {@link B314Parser#instruction}.
	 * @param ctx the parse tree
	 */
	void exitNameOfSet(B314Parser.NameOfSetContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfCompute}
	 * labeled alternative in {@link B314Parser#instruction}.
	 * @param ctx the parse tree
	 */
	void enterNameOfCompute(B314Parser.NameOfComputeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfCompute}
	 * labeled alternative in {@link B314Parser#instruction}.
	 * @param ctx the parse tree
	 */
	void exitNameOfCompute(B314Parser.NameOfComputeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfNext}
	 * labeled alternative in {@link B314Parser#instruction}.
	 * @param ctx the parse tree
	 */
	void enterNameOfNext(B314Parser.NameOfNextContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfNext}
	 * labeled alternative in {@link B314Parser#instruction}.
	 * @param ctx the parse tree
	 */
	void exitNameOfNext(B314Parser.NameOfNextContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfElseInstructionDone}
	 * labeled alternative in {@link B314Parser#end_if}.
	 * @param ctx the parse tree
	 */
	void enterNameOfElseInstructionDone(B314Parser.NameOfElseInstructionDoneContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfElseInstructionDone}
	 * labeled alternative in {@link B314Parser#end_if}.
	 * @param ctx the parse tree
	 */
	void exitNameOfElseInstructionDone(B314Parser.NameOfElseInstructionDoneContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfDone}
	 * labeled alternative in {@link B314Parser#end_if}.
	 * @param ctx the parse tree
	 */
	void enterNameOfDone(B314Parser.NameOfDoneContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfDone}
	 * labeled alternative in {@link B314Parser#end_if}.
	 * @param ctx the parse tree
	 */
	void exitNameOfDone(B314Parser.NameOfDoneContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfMoveDirection}
	 * labeled alternative in {@link B314Parser#action}.
	 * @param ctx the parse tree
	 */
	void enterNameOfMoveDirection(B314Parser.NameOfMoveDirectionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfMoveDirection}
	 * labeled alternative in {@link B314Parser#action}.
	 * @param ctx the parse tree
	 */
	void exitNameOfMoveDirection(B314Parser.NameOfMoveDirectionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfShootDirection}
	 * labeled alternative in {@link B314Parser#action}.
	 * @param ctx the parse tree
	 */
	void enterNameOfShootDirection(B314Parser.NameOfShootDirectionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfShootDirection}
	 * labeled alternative in {@link B314Parser#action}.
	 * @param ctx the parse tree
	 */
	void exitNameOfShootDirection(B314Parser.NameOfShootDirectionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfUseUsable}
	 * labeled alternative in {@link B314Parser#action}.
	 * @param ctx the parse tree
	 */
	void enterNameOfUseUsable(B314Parser.NameOfUseUsableContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfUseUsable}
	 * labeled alternative in {@link B314Parser#action}.
	 * @param ctx the parse tree
	 */
	void exitNameOfUseUsable(B314Parser.NameOfUseUsableContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfDoNothing}
	 * labeled alternative in {@link B314Parser#action}.
	 * @param ctx the parse tree
	 */
	void enterNameOfDoNothing(B314Parser.NameOfDoNothingContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfDoNothing}
	 * labeled alternative in {@link B314Parser#action}.
	 * @param ctx the parse tree
	 */
	void exitNameOfDoNothing(B314Parser.NameOfDoNothingContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfMap}
	 * labeled alternative in {@link B314Parser#usable}.
	 * @param ctx the parse tree
	 */
	void enterNameOfMap(B314Parser.NameOfMapContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfMap}
	 * labeled alternative in {@link B314Parser#usable}.
	 * @param ctx the parse tree
	 */
	void exitNameOfMap(B314Parser.NameOfMapContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfRadio}
	 * labeled alternative in {@link B314Parser#usable}.
	 * @param ctx the parse tree
	 */
	void enterNameOfRadio(B314Parser.NameOfRadioContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfRadio}
	 * labeled alternative in {@link B314Parser#usable}.
	 * @param ctx the parse tree
	 */
	void exitNameOfRadio(B314Parser.NameOfRadioContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfFruits}
	 * labeled alternative in {@link B314Parser#usable}.
	 * @param ctx the parse tree
	 */
	void enterNameOfFruits(B314Parser.NameOfFruitsContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfFruits}
	 * labeled alternative in {@link B314Parser#usable}.
	 * @param ctx the parse tree
	 */
	void exitNameOfFruits(B314Parser.NameOfFruitsContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfSoda}
	 * labeled alternative in {@link B314Parser#usable}.
	 * @param ctx the parse tree
	 */
	void enterNameOfSoda(B314Parser.NameOfSodaContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfSoda}
	 * labeled alternative in {@link B314Parser#usable}.
	 * @param ctx the parse tree
	 */
	void exitNameOfSoda(B314Parser.NameOfSodaContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfNorth}
	 * labeled alternative in {@link B314Parser#direction}.
	 * @param ctx the parse tree
	 */
	void enterNameOfNorth(B314Parser.NameOfNorthContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfNorth}
	 * labeled alternative in {@link B314Parser#direction}.
	 * @param ctx the parse tree
	 */
	void exitNameOfNorth(B314Parser.NameOfNorthContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfSouth}
	 * labeled alternative in {@link B314Parser#direction}.
	 * @param ctx the parse tree
	 */
	void enterNameOfSouth(B314Parser.NameOfSouthContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfSouth}
	 * labeled alternative in {@link B314Parser#direction}.
	 * @param ctx the parse tree
	 */
	void exitNameOfSouth(B314Parser.NameOfSouthContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfEast}
	 * labeled alternative in {@link B314Parser#direction}.
	 * @param ctx the parse tree
	 */
	void enterNameOfEast(B314Parser.NameOfEastContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfEast}
	 * labeled alternative in {@link B314Parser#direction}.
	 * @param ctx the parse tree
	 */
	void exitNameOfEast(B314Parser.NameOfEastContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameOfWest}
	 * labeled alternative in {@link B314Parser#direction}.
	 * @param ctx the parse tree
	 */
	void enterNameOfWest(B314Parser.NameOfWestContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameOfWest}
	 * labeled alternative in {@link B314Parser#direction}.
	 * @param ctx the parse tree
	 */
	void exitNameOfWest(B314Parser.NameOfWestContext ctx);
	/**
	 * Enter a parse tree produced by {@link B314Parser#fctDecl}.
	 * @param ctx the parse tree
	 */
	void enterFctDecl(B314Parser.FctDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link B314Parser#fctDecl}.
	 * @param ctx the parse tree
	 */
	void exitFctDecl(B314Parser.FctDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link B314Parser#impDecl}.
	 * @param ctx the parse tree
	 */
	void enterImpDecl(B314Parser.ImpDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link B314Parser#impDecl}.
	 * @param ctx the parse tree
	 */
	void exitImpDecl(B314Parser.ImpDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link B314Parser#fileDecl}.
	 * @param ctx the parse tree
	 */
	void enterFileDecl(B314Parser.FileDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link B314Parser#fileDecl}.
	 * @param ctx the parse tree
	 */
	void exitFileDecl(B314Parser.FileDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link B314Parser#fileName}.
	 * @param ctx the parse tree
	 */
	void enterFileName(B314Parser.FileNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link B314Parser#fileName}.
	 * @param ctx the parse tree
	 */
	void exitFileName(B314Parser.FileNameContext ctx);
}