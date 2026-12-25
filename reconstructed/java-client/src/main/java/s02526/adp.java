package net.badlion.a;
import mc.*;


final class adp implements adK<adF, adk> {
   public void accept(adF var1, adk var2) {
      this.a(var1, var2);
   }
   public void accept(Object var1, Object var2) {
      this.a((adF)var1, (adk)var2);
   }

   public void a(adF var1, adk var2) {
      var1.w(var2.getString("game"), var2.getInt("coinsReceived"));
   }
}
