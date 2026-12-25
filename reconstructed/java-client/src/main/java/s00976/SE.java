package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class SE implements Ui<Integer> {
   public void onChange(java.lang.Object var1) {
      this.j((Integer)(var1));
   }



   private final Sf aJr;
   private final PY aJx;
   private final Ui aJy;
   SE(Sf var1, PY var2, Ui var3) {
      this.aJr = var1;
      this.aJx = var2;
      this.aJy = var3;
   }

   public void j(@Nullable Integer var1) {
      ((Qd)this.aJx).TM();
      Integer var2 = (Integer)((Qd)this.aJx).TK();
      this.aJy.onChange(var2);
   }
}
