package net.minecraft.realms;

public class DisconnectedRealmsScreen extends RealmsScreen {
   private final RealmsScreen parent;
   private final String title;
   private final mc.eu reason;

   public DisconnectedRealmsScreen(RealmsScreen var1, String var2, mc.eu var3) {
      this.parent = var1;
      this.title = var2;
      this.reason = var3;
   }

   public mc.awr getProxy() {
      return new mc.awr(this);
   }
}
