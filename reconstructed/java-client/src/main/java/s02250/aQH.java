package net.badlion.a;
import mc.*;
import mc.pk;


import com.google.common.base.Function;
import javax.annotation.Nullable;

final class aQH implements Function<pk, UI> {
   public UI apply(pk var1) {
      return this.A(var1);
   }
   public UI apply(Object var1) {
      return this.A((pk)var1);
   }

   @Nullable
   public UI A(@Nullable pk var1) {
      return var1.getBadlionEntity();
   }
}
