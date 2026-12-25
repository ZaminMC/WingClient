package net.badlion.a;
import mc.*;


class aAc implements Runnable {
   private final aAa cpL;
   private final String cpM;
   aAc(aAa var1, String var2) {
      this.cpL = var1;
      this.cpM = var2;
   }

   @Override
   public void run() {
      db.getInstance().getWrapper().sendStreamsMessage(this.cpM);
   }
}
