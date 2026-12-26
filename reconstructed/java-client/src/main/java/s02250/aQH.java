package net.badlion.a;
import mc.*;
import mc.pk;


import com.google.common.base.Function;
import javax.annotation.Nullable;

final class aQH implements Function<pk, UI> {





   @Nullable
   public UI apply(@Nullable pk var1) {
      return var1.getBadlionEntity();
   }
}
