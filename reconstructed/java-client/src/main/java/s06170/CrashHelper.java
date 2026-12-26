package mc;

public final class CrashHelper {
   private CrashHelper() {
   }

   public static b make(Throwable var0, String var1) {
      return b.a(var0, var1);
   }

   public static c category(b var0, String var1) {
      return var0.a(var1);
   }

   public static void addBlockInfo(c var0, cj var1, alz var2) {
      c.a(var0, var1, var2);
   }

   public static e reported(b var0) {
      return new e(var0);
   }
}
