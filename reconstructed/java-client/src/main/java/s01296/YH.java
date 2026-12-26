package net.badlion.a;
import mc.*;


import java.io.File;
import java.util.List;
import java.util.concurrent.Callable;
import net.badlion.clientcommon.util.Pair;

class YH implements Callable<Yl> {
   public Yl call() {
      return this.aot();
   }

   private final YC aRP;
   private final File acT;
   private final List aRU;
   YH(YC var1, File var2, List var3) {
      this.aRP = var1;
      this.acT = var2;
      this.aRU = var3;
   }

   public Yl aot() {
      Pair var1 = YHBridge.loadProfile(this.aRP, this.acT);
      if ((Boolean)var1.getA()) {
         return (Yl)var1.getB();
      } else {
         YHBridge.logger().info("Failed to load mod profile, trying to load a backup if there is one.");

         for (File var3 : (Iterable<File>) this.aRU) {
            if (var3.getName().startsWith(this.acT.getName())) {
               YHBridge.logger().info("Found backup mod profile trying to load that...");
               var1 = YHBridge.loadProfile(this.aRP, var3);
               if ((Boolean)var1.getA()) {
                  YHBridge.logger().info("Successfully loaded backup mod profile: " + var3.getName());
                  return (Yl)var1.getB();
               }

               YHBridge.logger().info("Failed to load backup mod profile: " + var3.getName());
            }
         }

         return null;
      }
   }

   static final class YHBridge {
      private static org.apache.logging.log4j.Logger logger() {
         try {
            return (org.apache.logging.log4j.Logger)Class.forName("net.badlion.a.YC")
               .getDeclaredMethod("vV")
               .invoke(null);
         } catch (Throwable var1) {
            throw new RuntimeException(var1);
         }
      }

      private static Pair loadProfile(YC var0, File var1) {
         try {
            return (Pair)Class.forName("net.badlion.a.YC")
               .getDeclaredMethod("a", Class.forName("net.badlion.a.YC"), File.class)
               .invoke(null, var0, var1);
         } catch (Throwable var2) {
            throw new RuntimeException(var2);
         }
      }
   }
}
