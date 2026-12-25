package net.badlion.a;
import mc.*;


import org.lwjgl.input.Mouse;

class az implements net.badlion.clientcommon.util.ac<PW> {
   public void accept(PW var1) {
      this.a(var1);
   }
   public void accept(Object var1) {
      this.a((PW)var1);
   }

   private final av eQ;
   private final int eR;
   private final int eS;
   az(av var1, int var2, int var3) {
      this.eQ = var1;
      this.eR = var2;
      this.eS = var3;
   }

   public void a(PW var1) {
      int var2 = 0;
      if (var1.aK(this.eR, this.eS)) {
         var2 = Mouse.getDWheel();
      }

      var1.a(this.eQ.l, this.eQ.m, this.eR, this.eS, var2, av.a(this.eQ));
   }
}
