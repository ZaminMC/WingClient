package net.badlion.a;
import mc.*;


class mi implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final mh EW;
   mi(mh var1) {
      this.EW = var1;
   }

   public void av(String var1) {
      mh.a(this.EW);
      mh.b(this.EW).l(mh.a(this.EW, var1));
      mh.b(this.EW).bm(true);
   }
}
