package net.badlion.a;
import mc.*;


import com.google.common.base.Function;
import java.util.List;

final class aoN implements Function<List<String>, Boolean> {
   public Boolean apply(List var1) {
      return this.an(var1);
   }
   public Boolean apply(Object var1) {
      return this.an((List)var1);
   }

   public Boolean an(List<String> var1) {
      String var2 = (String)var1.get(0);
      return var2.contains("Pet") || var2.contains("Mount") || var2.contains("Morph") || var2.contains("All Skills");
   }
}
