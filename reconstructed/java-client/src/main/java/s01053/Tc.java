package net.badlion.a;
import mc.*;


import java.util.concurrent.atomic.AtomicReference;
import org.jetbrains.annotations.Nullable;

class Tc implements Ui<String> {





   private final SZ aJK;
   private final aMR aJL;
   private final AtomicReference aJM;
   Tc(SZ var1, aMR var2, AtomicReference var3) {
      this.aJK = var1;
      this.aJL = var2;
      this.aJM = var3;
   }

   public void onChange(@Nullable String var1) {
      if (db.jG.k(Xv.a.KEY_LSHIFT) || db.jG.k(Xv.a.KEY_RSHIFT)) {
         var1 = this.aJL.defaultValue;
         ((Qd)this.aJM.get()).s(var1);
      }

      this.aJL.setValue(var1);
   }
}
