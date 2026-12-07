//package com.example.demo1.quanco;
package com.example.demo2.game.covua.quanco;

/*import com.example.demo1.Core.Board;
import com.example.demo1.Core.Pos;
import com.example.demo1.Core.Side;*/
import com.example.demo2.game.covua.Core.Board;
import com.example.demo2.game.covua.Core.Pos;
import com.example.demo2.game.covua.Core.Side;

import java.util.ArrayList;
import java.util.List;

public class ma extends Piece {
    private static final int[][] OFFSETS = {
            {2, 1}, {2, -1}, {-2, 1}, {-2, -1},
            {1, 2}, {1, -2}, {-1, 2}, {-1, -2}
    };

    public ma(Side side) { super(side); }

    @Override
    public List<Pos> getPseudoMoves(Board board, Pos from) {
        List<Pos> moves = new ArrayList<>();
        for (int[] o : OFFSETS) {
            Pos to = from.plus(o[0], o[1]);
            if (canLandOn(board, to)) moves.add(to);
        }
        return moves;
    }

    @Override public String getName() { return "ma"; }
    @Override public int getValue() { return 320; }
    @Override protected char getWhiteSymbol() { return '♘'; }
}