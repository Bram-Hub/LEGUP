package edu.rpi.legup.puzzle.thermometer.rules;

import edu.rpi.legup.model.gameboard.Board;
import edu.rpi.legup.model.gameboard.PuzzleElement;
import edu.rpi.legup.model.rules.CaseRule;
import edu.rpi.legup.model.tree.TreeTransition;
import java.util.ArrayList;

// TODO:This rule is unimplemented
public class SatisfyMercuryCaseRule extends CaseRule {
    public SatisfyMercuryCaseRule() {
        super(
                "THERM-CASE-0002",
                "Satisfy Mercury",
                "There are multiple ways column/row requirements can be fufilled",
                "edu/rpi/legup/images/thermometer/SatisfyMercury.png");
    }

    /**
     * Checks whether the child node logically follows from the parent node at the specific
     * puzzleElement index using this rule
     *
     * @param transition transition to check
     * @param puzzleElement equivalent puzzleElement
     * @return null if the child node logically follow from the parent node at the specified
     *     puzzleElement, otherwise error message
     */
    @Override
    public String checkRuleRawAt(TreeTransition transition, PuzzleElement puzzleElement) {
        return null;
    }

    /**
     * Gets the possible cases at a specific location based on this case rule
     *
     * @param board         the current board state
     * @param puzzleElement equivalent puzzleElement
     * @param extraArgs
     * @return a list of elements the specified could be
     */
    @Override
    public ArrayList<Board> getCasesFrom(Board board, PuzzleElement puzzleElement, Object... extraArgs) {
        return null;
    }

    @Override
    public Board getApplicableLocationsBoard(Board board) {
        return null;
    }
}
