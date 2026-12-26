package net.badlion.a;
import mc.*;


import java.util.List;

class aaB implements net.badlion.clientcommon.util.cx<net.badlion.clientcommon.util.t.a> {







   private final aaz aTn;
   aaB(aaz var1) {
      this.aTn = var1;
   }

   public void update(net.badlion.clientcommon.util.t.a var1) {
      if (!var1.isSuccess()) {
         aaz.access$000().warn("Failed to fetch AutoGG contents: " + var1.bAr().name());
      } else {
         aaz.a(this.aTn, (List)db.iR.fromJson(var1.getContent(), new aaC(this).getType()));
      }
   }
}
