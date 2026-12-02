package com.lothrazar.storagenetwork.gui;

import com.lothrazar.storagenetwork.util.SsnConsts;

public enum NetworkScreenSize {

  //normal has the crafting table
  //large is the original inventory and remote with no crafting table
  NORMAL, LARGE, EXPANDED;

  private static final int EXPANDED_COLUMNS = 16;
  public static final int EXPANDED_WIDTH = 22 + EXPANDED_COLUMNS * SsnConsts.SQ;
  public static final int EXPANDED_FRAME_HEIGHT = 160;
  public static final int EXPANDED_CRAFTING_LEFT = (EXPANDED_WIDTH - 128) / 2;
  public static final int EXPANDED_PLAYER_LEFT = (EXPANDED_WIDTH - 176) / 2;
  public static final int EXPANDED_SEARCH_LEFT = 8;

  public static int expandedLinesForHeight(int height) {
    int available = (height - EXPANDED_FRAME_HEIGHT - 20) / SsnConsts.SQ;
    return Math.max(1, Math.min(EXPANDED.lines(), available));
  }

  public int lines() {
    switch (this) {
      case NORMAL:
        return 4;
      case LARGE:
        return 8;
      case EXPANDED:
        return 21;
    }
    return 0;
  }

  public int columns() {
    switch (this) {
      case NORMAL:
      case LARGE:
        return 9;
      case EXPANDED:
        return EXPANDED_COLUMNS;
    }
    return 0;
  }

  public boolean isCrafting() {
    return this != LARGE;
  }
}