package net.optifine.gui;

import mc.avs;
import mc.avh;

public class GuiOptionButtonOF extends avs {
   public boolean l = true;
   private final avh.a option;
   private final String tooltip;

   public GuiOptionButtonOF(int var1, int var2, int var3, avh.a var4, String var5) {
      super(var1, var2, var3, 150, 20, "");
      this.option = var4;
      this.tooltip = var5;
   }

   public avh.a c() {
      return this.option;
   }
}
