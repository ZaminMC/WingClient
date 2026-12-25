package net.badlion.a;
import mc.*;


class tA implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final ty Oi;
   tA(ty var1) {
      this.Oi = var1;
   }

   public void av(String var1) {
      if (!var1.isEmpty() && ty.wG().matcher(var1).matches()) {
         long var2 = ty.a(this.Oi, var1);
         if (var2 > ty.a(this.Oi).end.longValue()) {
            ty.a(this.Oi).end.setValue(var2 + 100L);
         }

         if (var2 < ty.a(this.Oi).end.longValue()) {
            ty.a(this.Oi).start.setValue(var2);
         }
      }
   }
}
