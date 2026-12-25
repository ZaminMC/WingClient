package net.badlion.a;
import mc.*;


class ru implements At.a {
   private final rq Mm;
   private final YK Mn;
   ru(rq var1, YK var2) {
      this.Mm = var1;
      this.Mn = var2;
   }

   @Override
   public void onClick() {
      if (!rq.c(this.Mm).contains(this.Mn.getInternalName())) {
         rq.c(this.Mm).add(this.Mn.getInternalName());
      } else {
         rq.c(this.Mm).remove(this.Mn.getInternalName());
      }
   }
}
