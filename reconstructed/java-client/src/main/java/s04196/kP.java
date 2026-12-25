package net.badlion.a;
import mc.*;


class kP implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final kN Dn;
   kP(kN var1) {
      this.Dn = var1;
   }

   public void f(Boolean var1) {
      if (var1 != null && var1) {
         kL.a(this.Dn.Dm).setLabel(LC.b("Downloaded Resource Pack"));
         kL.a(this.Dn.Dm).bT("data-pack-view-menu-download-success");
      } else {
         kL.a(this.Dn.Dm).setLabel(LC.b("Download Resource Pack"));
         kL.a(this.Dn.Dm).bT("data-pack-view-menu-download-error");
      }
   }
}
