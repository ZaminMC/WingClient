package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class YW implements net.badlion.clientcommon.util.cx<MutableBoolean> {





   private final YS aSi;
   private final Zo aSk;
   YW(YS var1, Zo var2) {
      this.aSi = var1;
      this.aSk = var2;
   }

   public void update(MutableBoolean var1) {
      YS.aoz().update(var1.booleanValue());
      if (this.aSk.Dw() != null) {
         this.aSk.Dw().update(var1);
      }
   }
}
