package net.badlion.a;
import mc.*;


class wv implements net.badlion.clientcommon.util.cx<Integer> {





   private final wf QT;
   wv(wf var1) {
      this.QT = var1;
   }

   public void update(Integer var1) {
      awP var2 = awE.ckW;
      if (var2 != null) {
         var2.H(var1);
         if (var2.ej() != awQ.ALL) {
            awE.ckT.getRenderSchematic().refresh();
         }
      }
   }
}
