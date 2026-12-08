package edu.rpi.legup.puzzle.rippleeffect;

import edu.rpi.legup.model.gameboard.GridRegion;

import java.util.HashSet;
import java.util.Set;

public class RippleEffectRegion extends GridRegion<RippleEffectCell> {
    /**
     * Returns a deep copy of the RippleEffectRegion
     *
     * @return a deep copy of the RippleEffectRegion
     */
    @Override
    public RippleEffectRegion copy() {
        RippleEffectRegion copy = new RippleEffectRegion();
        for (RippleEffectCell cell : getCells())
        {
            copy.addCell(cell.copy());
        }
        return copy;
    }

    /**
     * Returns the set of integers that are needed for the region and not satisfied
     * by a cell in the region
     *
     * @return set of missing values
     */
    public Set<Integer> getMissingValues()
    {
        Set<Integer> missingVals = new HashSet<>();
        for (int i = 1; i <= this.getSize(); ++i) {
            missingVals.add(i);
        }
        for (RippleEffectCell c : this.getCells())
        {
            if (c.getType() != RippleEffectCellType.UNKNOWN) {
                missingVals.remove(c.getData());
            }
        }
        return missingVals;
    }

    public Set<RippleEffectCell> getUnknownCells()
    {
        Set<RippleEffectCell> out = new HashSet<>();
        for (RippleEffectCell cell : getCells())
        {
            if (cell.getType() == RippleEffectCellType.UNKNOWN)
            {
                out.add(cell);
            }
        }
        return out;
    }
}
