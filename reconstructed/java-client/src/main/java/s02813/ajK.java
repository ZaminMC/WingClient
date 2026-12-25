package net.badlion.a;
import mc.*;


import java.util.Set;

class ajK implements Runnable {
   private final ajJ bqa;
   private final Set bpZ;
   ajK(ajJ var1, Set var2) {
      this.bqa = var1;
      this.bpZ = var2;
   }

   @Override
   public void run() {
      ajI.a(this.bqa.bpY, this.bpZ);
   }
}
