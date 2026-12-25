package net.badlion.a;
import mc.*;


import com.google.common.base.Function;
import org.apache.commons.lang3.mutable.MutableBoolean;

class As implements Function<Boolean, Boolean> {
   public Boolean apply(Boolean var1) {
      return this.d(var1);
   }
   public Boolean apply(Object var1) {
      return this.d((Boolean)var1);
   }

   private final MutableBoolean Yh;
   As(MutableBoolean var1) {
      this.Yh = var1;
   }

   public Boolean d(Boolean var1) {
      this.Yh.setValue(var1);
      return var1;
   }
}
