package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Td implements Ui<String> {





   private final SZ aJK;
   private final Qd aJN;
   private final Ui aJO;
   Td(SZ var1, Qd var2, Ui var3) {
      this.aJK = var1;
      this.aJN = var2;
      this.aJO = var3;
   }

   public void onChange(@Nullable String var1) {
      this.aJN.TM();
      this.aJO.onChange(this.aJN.TK());
   }
}
