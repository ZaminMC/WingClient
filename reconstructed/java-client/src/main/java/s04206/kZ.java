package net.badlion.a;
import mc.*;


class kZ implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final kW Dx;
   private final UD Dz;
   kZ(kW var1, UD var2) {
      this.Dx = var1;
      this.Dz = var2;
   }

   public void av(String var1) {
      UD var2 = new UD(var1, db.minecraft.VM().a(false, var1));
      var2.setPath(this.Dz.getPath() + "/");
      var2.h(this.Dz);
      var2.dN("");
      var2.dy(true);
      this.Dz.getChildren().add(var2);
      this.Dx.a(var2);
      kW.b(this.Dx).a(kW.qP(), kW.qQ());
      this.Dx.qK();
   }
}
