package puzzles.fillapix.rules;

import edu.rpi.legup.model.tree.TreeNode;
import edu.rpi.legup.model.tree.TreeTransition;
import edu.rpi.legup.puzzle.fillapix.Fillapix;
import edu.rpi.legup.puzzle.fillapix.FillapixBoard;
import edu.rpi.legup.puzzle.fillapix.FillapixCell;
import edu.rpi.legup.puzzle.fillapix.FillapixCellType;
import edu.rpi.legup.puzzle.fillapix.rules.MirrorDirectRule;
import edu.rpi.legup.save.InvalidFileFormatException;
import legup.MockGameBoardFacade;
import legup.TestUtilities;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

public class MirrorDirectRuleTest {

    private static final MirrorDirectRule RULE = new MirrorDirectRule();
    private static Fillapix fillapix;

    @BeforeClass
    public static void setUp() {
        MockGameBoardFacade.getInstance();
        fillapix = new Fillapix();
    }

    /**
     * Tests the Mirror Direct Rule on a 4x1 board.
     * There are two value tiles of 1 in 2nd & 3rd columns.
     * Currently, the left 1-Tile has 1 black tile in range, so the right 1-Tile needs 1 black tile as well.
     * This colors the right column of the board so it matches the precolored left column.
     */
    @Test
    public void MirrorDirectRuleTest_4x1Sides1MatchTest () throws InvalidFileFormatException {
        TestUtilities.importTestBoard(
                "puzzles/fillapix/rules/MirrorDirectRule/4x1Sides1Match", fillapix );
        TreeNode rootNode = fillapix.getTree().getRootNode();
        TreeTransition transition = rootNode.getChildren().getFirst();
        transition.setRule(RULE);

        FillapixBoard board = (FillapixBoard) transition.getBoard(); // Reset Board

        // loop through all cells within the board. i = x, j = y
        for ( int i = 0; i < 4; i++ ) {
            FillapixCell cell = board.getCell(i, 0); // set the current cell
            Assert.assertNotNull(cell);

            // only color black the 4th (last) column
            if ( i == 3 ) {
                cell.setCellType(FillapixCellType.BLACK); // 1: BLACK
                board.addModifiedData(cell);
            }
        }

        // Test once gone through entire board
        Assert.assertNull(RULE.checkRule(transition));
    }

    /**
     * Tests the Mirror Direct Rule on a 4x3 board.
     * There are two value tiles of 6 in 2nd & 3rd columns of the middle row.
     * Currently, the left 6-Tile has 3 black tiles in range, so the right 6-Tile needs 3 black tiles as well.
     * This colors the right column of the board so it matches the precolored left column.
     */
    @Test
    public void MirrorDirectRuleTest_4x3Sides6MatchTest () throws InvalidFileFormatException {
        TestUtilities.importTestBoard(
                "puzzles/fillapix/rules/MirrorDirectRule/4x3Sides6Match", fillapix );
        TreeNode rootNode = fillapix.getTree().getRootNode();
        TreeTransition transition = rootNode.getChildren().getFirst();
        transition.setRule(RULE);

        FillapixBoard board = (FillapixBoard) transition.getBoard(); // Reset Board

        // loop through all cells within the board. i = x, j = y
        for ( int i = 0; i < 4; i++ ) {
            for ( int j = 0; j < 3; j++ ) {
                FillapixCell cell = board.getCell(i, j); // set the current cell
                Assert.assertNotNull(cell);

                // only color black the 4th (last) column
                if ( i == 3 ) {
                    cell.setCellType(FillapixCellType.BLACK); // 1: BLACK
                    board.addModifiedData(cell);
                }

            }
        }

        // Test once gone through entire board
        Assert.assertNull(RULE.checkRule(transition));
    }

    /**
     * Tests a false application of the Mirror Direct Rule on a 4x3 board.
     * There is a value tile of 6 in the 2nd column & a value tile of 5 in the 3rd columns of the middle row.
     * Currently, the left 6-Tile has 3 black tiles in range, but the right 5-tile does not equal/mirror 6.
     * This colors the right column of the board so it matches the precolored left column, a false application.
     */
    @Test
    public void MirrorDirectRuleTest_4x3FalseValueMatchTest () throws InvalidFileFormatException {
        TestUtilities.importTestBoard(
                "puzzles/fillapix/rules/MirrorDirectRule/4x3FalseValueMatch", fillapix );
        TreeNode rootNode = fillapix.getTree().getRootNode();
        TreeTransition transition = rootNode.getChildren().getFirst();
        transition.setRule(RULE);

        FillapixBoard board = (FillapixBoard) transition.getBoard(); // Reset Board

        // loop through all cells within the board. i = x, j = y
        for ( int i = 0; i < 4; i++ ) {
            for ( int j = 0; j < 3; j++ ) {
                FillapixCell cell = board.getCell(i, j); // set the current cell
                Assert.assertNotNull(cell);

                // only color black the 4th (last) column
                if ( i == 3 ) {
                    cell.setCellType(FillapixCellType.BLACK); // 1: BLACK
                    board.addModifiedData(cell);
                }

            }
        }

        // Test once gone through entire board
        Assert.assertNotNull(RULE.checkRule(transition));
    }

    /**
     * Tests a false application of the Mirror Direct Rule on a 4x3 board.
     * There are two value tiles of 6 in 2nd & 3rd columns of the middle row.
     * Currently, the left 6-Tile has 2 black tiles in range, so the right 6-Tile needs 2 black tiles as well.
     * This colors the entire right column of the board (3-tiles), this doesn't match the 2 tiles of the left column.
     */
    @Test
    public void MirrorDirectRuleTest_4x3FalseBlackMatchTest () throws InvalidFileFormatException {
        TestUtilities.importTestBoard(
                "puzzles/fillapix/rules/MirrorDirectRule/4x3FalseBlackMatch", fillapix );
        TreeNode rootNode = fillapix.getTree().getRootNode();
        TreeTransition transition = rootNode.getChildren().getFirst();
        transition.setRule(RULE);

        FillapixBoard board = (FillapixBoard) transition.getBoard(); // Reset Board

        // loop through all cells within the board. i = x, j = y
        for ( int i = 0; i < 4; i++ ) {
            for ( int j = 0; j < 3; j++ ) {
                FillapixCell cell = board.getCell(i, j); // set the current cell
                Assert.assertNotNull(cell);

                // only color black the top 2 tiles of the 4th (last) column
                if ( i == 3 && j != 2 ) {
                    cell.setCellType(FillapixCellType.BLACK); // 1: BLACK
                    board.addModifiedData(cell);
                }

            }
        }

        // Test once gone through entire board
        Assert.assertNotNull(RULE.checkRule(transition));
    }

    /**
     * Tests a false application of the Mirror Direct Rule on a 4x3 board.
     * There are two value tiles of 6 in 2nd & 3rd columns of the middle row.
     * Currently, the left 6-Tile has 3 black tiles in range, so the right 6-Tile needs 3 black tiles as well.
     * The right 6-Tile has 2 of the 3 necessary black tiles in the right column.
     * This colors a tile within the shared range of the value tiles, a false application.
     */
    @Test
    public void MirrorDirectRuleTest_4x3FalseSharedTilesTest () throws InvalidFileFormatException {
        TestUtilities.importTestBoard(
                "puzzles/fillapix/rules/MirrorDirectRule/4x3FalseSharedTiles", fillapix );
        TreeNode rootNode = fillapix.getTree().getRootNode();
        TreeTransition transition = rootNode.getChildren().getFirst();
        transition.setRule(RULE);

        FillapixBoard board = (FillapixBoard) transition.getBoard(); // Reset Board

        // loop through all cells within the board. i = x, j = y
        for ( int i = 0; i < 4; i++ ) {
            for ( int j = 0; j < 3; j++ ) {
                FillapixCell cell = board.getCell(i, j); // set the current cell
                Assert.assertNotNull(cell);

                // only color black the tile at (2,0)
                if ( i == 2 && j == 0 ) {
                    cell.setCellType(FillapixCellType.BLACK); // 1: BLACK
                    board.addModifiedData(cell);
                }

            }
        }

        // Test once gone through entire board
        Assert.assertNotNull(RULE.checkRule(transition));
    }
}
