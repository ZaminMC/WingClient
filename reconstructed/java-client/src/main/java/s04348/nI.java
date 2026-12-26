package net.badlion.a;
import mc.*;


import com.google.common.base.Function;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class nI implements Function<Boolean, Boolean> {





   private final nG Ho;
   private final Set Hp;
   private final Map Hq;
   private final ajY Hr;
   nI(nG var1, Set var2, Map var3, ajY var4) {
      this.Ho = var1;
      this.Hp = var2;
      this.Hq = var3;
      this.Hr = var4;
   }

   public Boolean apply(Boolean var1) {
      if (this.Hp == null) {
         this.Hq.put(nG.a(this.Ho), new HashSet());
      }

      Set var2 = (Set)this.Hq.get(nG.a(this.Ho));
      boolean var3 = var2.contains(this.Hr);
      if (this.Hr.getCategory() != null) {
         var2.removeAll(this.Hr.getCategory().getCategoryChallenges());
      }

      if (var3) {
         var2.remove(this.Hr);
      } else {
         var2.add(this.Hr);
      }

      return null;
   }
}
