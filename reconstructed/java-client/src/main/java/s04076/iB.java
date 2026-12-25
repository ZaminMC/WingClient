package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class iB implements Function<String, zu<?>> {
   public zu<?> apply(String var1) {
      return this.aw(var1);
   }
   public zu<?> apply(Object var1) {
      return this.aw((String)var1);
   }

   private final ir Bl;
   iB(ir var1) {
      this.Bl = var1;
   }

   public zu<?> aw(String var1) {
      return new Ah(var1).bT("patch-notes-menu-h5");
   }
}
