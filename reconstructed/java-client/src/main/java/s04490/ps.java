package net.badlion.a;
import mc.*;


class ps implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final net.badlion.a.pr Ki;
   ps(net.badlion.a.pr var1) {
      this.Ki = var1;
   }

   public void av(String var1) {
      net.badlion.a.pr.a(this.Ki, var1);
   }
}
