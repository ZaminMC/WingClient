package net.optifine.gui;

import mc.axu;

public class GuiMessage extends axu {
   private String message1;
   private String message2;
   public GuiMessage(String msg1, String msg2) { this.message1 = msg1; this.message2 = msg2; }
   public GuiMessage(axu screen, String msg1, String msg2) { this.message1 = msg1; this.message2 = msg2; }
}
