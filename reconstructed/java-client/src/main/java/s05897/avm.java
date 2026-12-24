package mc;
import com.google.common.collect.Maps;
import com.mojang.authlib.GameProfile;
import com.mojang.util.UUIDTypeAdapter;
import java.util.Map;
import java.util.UUID;

public class avm {
   private String a;
   private final String b;
   private String userId;
   private String c;
   private final avm.a d;

   public avm(String var1, String var2, String var3, String var4) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = AvmNames.ca()(var4);
      this.userId = "";
   }

   public avm(String var1, String var2, String var3, String var4, String var5) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = AvmNames.ca()(var4);
      this.userId = var5;
   }

   public void setToken(String var1) {
      this.c = var1;
   }

   public String a() {
      return "token:" + this.c + ":" + this.b;
   }

   public String b() {
      return this.b;
   }

   public UUID getPlayerUUID() {
      return UUID.fromString(this.b.replaceFirst("([0-9a-fA-F]{8})([0-9a-fA-F]{4})([0-9a-fA-F]{4})([0-9a-fA-F]{4})([0-9a-fA-F]+)", "$1-$2-$3-$4-$5"));
   }

   public String c() {
      return this.a;
   }

   public String d() {
      return this.c;
   }

   public GameProfile e() {
      try {
         UUID var1 = UUIDTypeAdapter.fromString(this.b());
         return new GameProfile(var1, this.c());
      } catch (IllegalArgumentException var2) {
         return new GameProfile((UUID)null, this.c());
      }
   }

   public avm.a f() {
      return this.d;
   }

   public String getUserId() {
      return this.userId;
   }

   public void setUsername(String var1) {
      this.a = var1;
   }

   public static enum a {
      a("legacy"),
      b("mojang");

      private static final Map<String, avm.a> c = Maps.newHashMap();
      private final String d;

      private a(String var3) {
         this.d = var3;
      }

      public static avm.a a(String var0) {
         return c.get(var0.toLowerCase());
      }

      static {
         for (avm.a var3 : values()) {
            c.put(var3.d, var3);
         }
      }
   }
}
