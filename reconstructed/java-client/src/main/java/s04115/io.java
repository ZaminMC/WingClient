package net.badlion.a;
import mc.*;


class io implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final im Bb;
   io(im var1) {
      this.Bb = var1;
   }

   public void av(String var1) {
      if (im.c(this.Bb) == im.a.FRIENDS) {
         im.d(this.Bb).aK(var1);
         im.e(this.Bb).aK(var1);
         im.f(this.Bb).Bl();
      } else {
         im.g(this.Bb).aK(var1);
      }
   }
}
