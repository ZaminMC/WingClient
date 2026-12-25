package net.badlion.a;
import mc.*;


import org.apache.commons.io.FileUtils;

class va implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final uZ Qc;
   va(uZ var1) {
      this.Qc = var1;
   }

   public void f(Boolean var1) {
      if (var1) {
         try {
            FileUtils.deleteDirectory(this.Qc.Qa.FX());
            uT.a(this.Qc.PZ).remove(this.Qc.Qa);
         } catch (Exception var3) {
            uT.access$500().error("An error occurred while attempting to delete a resource pack folder!", var3);
         }
      }
   }
}
