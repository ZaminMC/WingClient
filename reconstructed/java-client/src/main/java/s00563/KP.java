package net.badlion.a;
import mc.*;


import com.mlomb.freetypejni.Library;

class KP extends Thread {
   private final KN aqz;
   KP(KN var1) {
      this.aqz = var1;
   }

   @Override
   public void run() {
      synchronized (KN.LA()) {
         for (Library var3 : (Iterable<Library>) KN.LA()) {
            var3.delete();
         }

         KN.LA().clear();
      }
   }
}
