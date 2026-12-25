package net.badlion.a;
import mc.*;


import java.io.File;

class uU implements net.badlion.clientcommon.util.cx<File> {
   public void update(File var1) {
      this.g(var1);
   }
   public void update(Object var1) {
      this.g((File)var1);
   }

   private final uT PZ;
   uU(uT var1) {
      this.PZ = var1;
   }

   public void g(File var1) {
      uT.a(this.PZ).clear();
      uT.a(this.PZ, var1);
   }
}
