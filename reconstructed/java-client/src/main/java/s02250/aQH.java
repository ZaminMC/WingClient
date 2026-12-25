package net.badlion.a;
import mc.*;
import mc.pk;


import com.google.common.base.Function;
import javax.annotation.Nullable;

final class aQH implements Function<pk, UI> {
   public java.lang.Object apply(java.lang.Object var1) {
      return this.A((pk)(var1));
   }



   @Nullable
   public UI A(@Nullable pk var1) {
      return var1.getBadlionEntity();
   }
}
