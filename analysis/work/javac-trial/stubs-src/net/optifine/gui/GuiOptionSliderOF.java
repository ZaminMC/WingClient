package net.optifine.gui;

import mc.avs;
import mc.avh;

public class GuiOptionSliderOF extends avs {
   private final avh.a option;

   public GuiOptionSliderOF(int var1, int var2, int var3, avh.a var4) {
      super(var1, var2, var3, 150, 20, "");
      this.option = var4;
   }

   public avh.a c() {
      return this.option;
   }
}
