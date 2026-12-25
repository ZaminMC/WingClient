package net.badlion.clientcommon.mods.render;
import mc.*;


import com.google.common.base.Function;
import net.badlion.a.gc;

class bQ implements Function<gc, String> {
   public String apply(gc var1) {
      return this.c(var1);
   }
   public String apply(Object var1) {
      return this.c((gc)var1);
   }

   private final bF cdg;
   bQ(bF var1) {
      this.cdg = var1;
   }

   public String c(gc var1) {
      return var1.getExampleString();
   }
}
