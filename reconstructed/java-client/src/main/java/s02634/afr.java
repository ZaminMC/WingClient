package net.badlion.a;
import mc.*;


public class afr {
   static WJ a(afr var0, WJ var1) {
      var0.bbu = var1;
      return var1;
   }

   static String a(afr var0, String var1) {
      var0.bbv = var1;
      return var1;
   }

   static String a(afr var0) {
      return var0.bbv;
   }

   static WJ b(afr var0, WJ var1) {
      var0.bbw = var1;
      return var1;
   }

   static WJ c(afr var0, WJ var1) {
      var0.bbx = var1;
      return var1;
   }

   private WJ bbu;
   private String bbv;
   private WJ bbw;
   private WJ bbx;
   private boolean bby;

   afr() {
   }

   public WJ axq() {
      if (this.bbu == null && !this.bby) {
         this.bby = true;
         db.minecraft.Vx().a(db.minecraft.lT(), new afs(this), true);
      }

      return this.bbu;
   }

   public String axr() {
      return this.bbv;
   }

   public WJ axs() {
      return this.bbw;
   }

   public WJ axt() {
      return this.bbx;
   }
}
