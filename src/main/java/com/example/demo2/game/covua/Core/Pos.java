//package com.example.demo1.Core;
package com.example.demo2.game.covua.Core;

public record Pos(int row, int col) {
    public boolean isValid() {
        return row >= 0 && row < 8 && col >= 0 && col < 8;
    }

    public Pos plus(int dr, int dc) {
        return new Pos(row + dr, col + dc);
    }
}