package net.badlion.a;
import mc.*;


class ic implements net.badlion.clientcommon.util.cx<Boolean> {





   private final hX AL;
   ic(hX var1) {
      this.AL = var1;
   }

   public void update(Boolean var1) {
      if (var1) {
         dE var2 = db.getInstance().fu();
         if (!var2.hn()) {
            var2.x(true);
         }

         var2.ho();
         var2.w(true);
         db.getInstance().fB();
         this.AL.close();
         db.getInstance().fI().k(yQ.Aj());
      }
   }
}
