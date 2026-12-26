package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class QP implements Ui<String> {





   private final Qw aHM;
   private final PP aHI;
   private final Wr aHJ;
   QP(Qw var1, PP var2, Wr var3) {
      this.aHM = var1;
      this.aHI = var2;
      this.aHJ = var3;
   }

   public void onChange(@Nullable String var1) {
      this.aHI.d(this.aHJ);
   }
}
