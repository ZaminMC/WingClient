package net.badlion.a;
import mc.*;


class YV implements net.badlion.clientcommon.util.cx<Boolean> {





   private final YS aSi;
   private final Zk aSj;
   YV(YS var1, Zk var2) {
      this.aSi = var1;
      this.aSj = var2;
   }

   public void update(Boolean var1) {
      YS.aoz().update(var1);
      if (this.aSj.aoO() != null) {
         this.aSj.aoO().update(var1);
      }
   }
}
