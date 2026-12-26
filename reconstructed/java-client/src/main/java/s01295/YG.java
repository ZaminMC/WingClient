package net.badlion.a;
import mc.*;


import java.io.File;
import org.apache.commons.io.FilenameUtils;

class YG implements Runnable {
   private final YC aRP;
   private final YB aRR;
   private final Yl aRS;
   private final net.badlion.clientcommon.util.ac aRT;
   YG(YC var1, YB var2, Yl var3, net.badlion.clientcommon.util.ac var4) {
      this.aRP = var1;
      this.aRR = var2;
      this.aRS = var3;
      this.aRT = var4;
   }

   @Override
   public void run() {
      try {
         if (!((java.util.Set)YG.__ref("c", this.aRP)).add(this.aRR.randomUUID())) {
            return;
         }

         if (net.badlion.clientcommon.util.x.x(((java.io.File)YG.__ref("d", this.aRP))) >= 1024L) {
            ((org.apache.logging.log4j.Logger)YG.__ref("vV")).info("Saving mod profile to config: {}", this.aRR.getName());
            String var1 = null;
            if (this.aRS != null) {
               var1 = null;
            }

            this.aRP.a(new File(((java.io.File)YG.__ref("d", this.aRP)), FilenameUtils.getName(this.aRR.getName() + ".zip")), String.valueOf(YG.__ref("e", this.aRP)), var1);
            return;
         }

         if (!db.kK && db.jl != null) {
            db.getInstance()
               .fJ()
               .a(new aHI().lM(LC.b("Mod Profile")).lN(LC.b("You are low on disk space, Badlion Client did not save your settings.")).a(aHH.a.WARNING).byS());
         } else {
            ((org.apache.logging.log4j.Logger)YG.__ref("vV")).warn("You are low on disk space, Badlion Client did not save your settings");
         }
      } catch (Exception var5) {
         ((org.apache.logging.log4j.Logger)YG.__ref("vV")).info("Failed to save mod profile: {}", this.aRR.getName());
         ((org.apache.logging.log4j.Logger)YG.__ref("vV")).catching(var5);
         if (!db.kK && db.jl != null) {
            db.getInstance().fJ().a(new aHI().a(aHH.a.ERROR).lM(LC.b("Mod Profiles")).lN(LC.b("Failed to save profile {0}", this.aRR.getName())).byS());
         }

         return;
      } finally {
         ((java.util.Set)YG.__ref("c", this.aRP)).remove(this.aRR.randomUUID());
         if (this.aRT != null) {
            this.aRT.accept(this.aRS);
         }
      }
   }

   private static Object __ref(String m, Object... args) {
      try {
         for (java.lang.reflect.Method mm : YC.class.getDeclaredMethods()) {
            if (mm.getName().equals(m) && mm.getParameterCount() == (m.equals("vV") ? 0 : (m.equals("a") ? 2 : 1))) {
               mm.setAccessible(true);
               return mm.invoke(null, args);
            }
         }
      } catch (Throwable var3) {
      }

      return null;
   }
}
