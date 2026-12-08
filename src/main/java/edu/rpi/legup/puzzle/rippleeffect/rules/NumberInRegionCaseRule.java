package edu.rpi.legup.puzzle.rippleeffect.rules;

import edu.rpi.legup.model.gameboard.Board;
import edu.rpi.legup.model.gameboard.PuzzleElement;
import edu.rpi.legup.model.rules.CaseRule;
import edu.rpi.legup.model.tree.TreeNode;
import edu.rpi.legup.model.tree.TreeTransition;
import edu.rpi.legup.puzzle.rippleeffect.RippleEffectBoard;
import edu.rpi.legup.puzzle.rippleeffect.RippleEffectCell;
import edu.rpi.legup.puzzle.rippleeffect.RippleEffectCellType;
import edu.rpi.legup.puzzle.rippleeffect.RippleEffectRegion;

import javax.swing.*;
import java.util.*;

public class NumberInRegionCaseRule extends CaseRule {
    public NumberInRegionCaseRule() {
        super(
                "RIPL-CASE-0003",
                "Number in Region",
                "Add a specified value to a region in every possible way",
                "edu/rpi/legup/images/rippleeffect/cases/NumberInRegion.png"
        );
    }

    @Override
    public Board getApplicableLocationsBoard(Board board) {
        RippleEffectBoard reBoard = (RippleEffectBoard) board.copy();
        reBoard.setCaseRule(this);
        reBoard.setModifiable(false);
        for (PuzzleElement element : reBoard.getPuzzleElements())
        {
            if (((RippleEffectCell) element).getType() == RippleEffectCellType.UNKNOWN) {
                reBoard.addCasePickableElement(element);
            }
        }
        return reBoard;
    }

    @Override
    public Object[] getExtraArgs(Board board, PuzzleElement puzzleElement)
    {
        RippleEffectBoard reBoard = (RippleEffectBoard) board;
        RippleEffectCell cell = (RippleEffectCell) puzzleElement;
        RippleEffectRegion region = reBoard.getRegion(cell);

        Set<Integer> missingValues = region.getMissingValues();
        if (missingValues.isEmpty()) {
            return null;
        }

        Object selected =
                JOptionPane.showInputDialog(
                        null,
                        "Pick the number to add to the region",
                        "Number in Region",
                        JOptionPane.INFORMATION_MESSAGE,
                        null,
                        missingValues.toArray(),
                        missingValues.toArray()[0]);

        // Check if input box was closed
        if (selected == null) {
            throw (new IllegalArgumentException("Rule was cancelled."));
        }

        Object[] out = new Object[1];
        out[0] = (int) selected;
        return out;
    }

    @Override
    public ArrayList<Board> getCasesFrom(Board board, PuzzleElement puzzleElement, Object... extraArgs)
    {
        ArrayList<Board> cases = new ArrayList<>();
        if (extraArgs.length != 1 || !(extraArgs[0] instanceof Integer)) {
            return cases;
        }

        if (puzzleElement == null) {
            return cases;
        }

        RippleEffectBoard reBoard = (RippleEffectBoard) board;
        RippleEffectCell cell = (RippleEffectCell) puzzleElement;
        RippleEffectRegion region = reBoard.getRegion(cell);

        Set<Integer> missingValues = region.getMissingValues();
        if (missingValues.isEmpty()) {
            return cases;
        }

        for (RippleEffectCell c : region.getUnknownCells())
        {
            RippleEffectBoard newBoard = reBoard.copy();
            RippleEffectCell newC = newBoard.getCell(c.getLocation());
            newC.setData((int) extraArgs[0]);
            newBoard.addModifiedData(newC);
            cases.add(newBoard);
        }

        return cases;
    }

    @Override
    public String checkRuleRaw(TreeTransition transition) {
        // The default functionality of checkRuleRaw for case rules
        // should work as follows:
        //  Generate all possible iterations of boards using getCases
        //  Attempt to match the set of boards with the children found in the tre
        //  Return true if one such match exists, false otherwise
        TreeNode parent = transition.getParents().getFirst();

        // If there are no modified cells, then return true if this is the only
        // child. If it has siblings, then it should not be true
        if (transition.getBoard().getModifiedData().isEmpty()) {
            return parent.getChildren().size() == 1 ? null : INVALID_USE_MESSAGE;
        }

        Board board = parent.getBoard();
        List<TreeTransition> childTransitions = parent.getChildren();
        List<Board> childBoards = new ArrayList<>();
        childTransitions.forEach(t -> childBoards.add(t.getBoard()));

        Board possibleCasesBoard = getApplicableLocationsBoard(parent.getBoard());

        // Locate a cell where a case rule can be applied
        Set<PuzzleElement<?>> applicableLocations = new HashSet<>();
        for (PuzzleElement<?> element : possibleCasesBoard.getPuzzleElements()) {
            if (possibleCasesBoard.isPickable(element, null)) {
                applicableLocations.add(element);
            }
        }

        RippleEffectBoard reBoard = (RippleEffectBoard) board;

        // For each cell where a case rule can be applied, generate the cases
        for (PuzzleElement<?> element : applicableLocations) {
            // Generate cases for each valid number
            RippleEffectRegion region = reBoard.getRegion((RippleEffectCell) element);
            Set<Integer> missingNums = region.getMissingValues();
            for (Integer arg : missingNums)
            {
                ArrayList<Board> boards = getCasesFrom(board, element, arg);
                if (boards.size() != childBoards.size()) {
                    continue;
                }

                // For each board in the case, map the current boards to
                // respective cases.
                Map<Integer, Integer> indexMap = new HashMap<>();
                int n = boards.size();
                for (int i = 0; i < n; i++) {
                    Board caseBoard = boards.get(i);

                    // Attempt to match some board i with the caseBoard j
                    for (int j = 0; j < n; j++) {
                        Board childBoard = childBoards.get(j);

                        // If they match, and another child is already matching,
                        // the case rule was applied incorrectly. Otherwise,
                        // move to the next caseBoard/childBoard pairing
                        if (caseBoard.equalsBoard(childBoard)) {
                            if (indexMap.containsKey(j)) {
                                break;
                            }
                            indexMap.put(j, i);
                            break;
                        }
                    }

                    // If we couldn't find a match for board i, then this doesn't work
                    if (indexMap.size() <= i) {
                        break;
                    }
                }

                // If we have found a mapping that maps the n boards to each other,
                // this is a valid application of the case rule
                if (indexMap.size() == n) {
                    return null;
                }
            }
        }
        return INVALID_USE_MESSAGE;
    }


    @Override
    public String checkRuleRawAt(TreeTransition transition, PuzzleElement puzzleElement) {
        return null;
    }
}
