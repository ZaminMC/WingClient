package net.badlion.a;
import mc.*;


class so implements Runnable {
   private final sm MU;
   so(sm var1) {
      this.MU = var1;
   }

   @Override
   public void run() {
      sg.a(sm.access_MT(this.MU), false);
      sg.b(sm.access_MT(this.MU), true);
      if (sg.a(sm.access_MT(this.MU)) == null && !sg.d(sm.access_MT(this.MU)).isEmpty()) {
         sg.a(sm.access_MT(this.MU), (sg.a)sg.d(sm.access_MT(this.MU)).get(0));
      }
   }
}
