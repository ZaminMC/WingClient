package net.badlion.a;
import mc.*;


class att implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final atn bZf;
   att(atn var1) {
      this.bZf = var1;
   }

   public void av(String var1) {
      atn.a(this.bZf, false);
      atn.a(this.bZf).kr(var1);
   }
}
