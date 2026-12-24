package mc;
public class bde {
   public int bacRank;
   public int bacCount;
   public String a;
   public String b;
   public String c;
   public String d;
   public long e;
   public int f = 47;
   public String g = "1.8.9";
   public boolean h;
   public String i;
   private bde.a j = BdeNames.cc();
   private String k;
   private boolean l;
   public boolean bacEnabled = false;
   public String bacName = null;

   public bde(String var1, String var2, boolean var3) {
      this.a = var1;
      this.b = var2;
      this.l = var3;
   }

   public bde(String var1, String var2, boolean var3, int var4, int var5) {
      this.a = var1;
      this.b = var2;
      this.l = var3;
      this.bacCount = var4;
      this.bacRank = var5;
   }

   public dn a() {
      dn var1 = new dn();
      var1.a("name", this.a);
      var1.a("ip", this.b);
      if (this.k != null) {
         var1.a("icon", this.k);
      }

      if (this.j == BdeNames.ca()) {
         var1.a("acceptTextures", true);
      } else if (this.j == BdeNames.cb()) {
         var1.a("acceptTextures", false);
      }

      return var1;
   }

   public bde.a b() {
      return this.j;
   }

   public void a(bde.a var1) {
      this.j = var1;
   }

   public static bde a(dn var0) {
      bde var1 = new bde(var0.j("name"), var0.j("ip"), false);
      if (var0.b("icon", 8)) {
         var1.a(var0.j("icon"));
      }

      if (var0.b("acceptTextures", 1)) {
         if (var0.n("acceptTextures")) {
            var1.a(BdeNames.ca());
         } else {
            var1.a(BdeNames.cb());
         }
      } else {
         var1.a(BdeNames.cc());
      }

      return var1;
   }

   public String c() {
      return this.k;
   }

   public void a(String var1) {
      this.k = var1;
   }

   public boolean d() {
      return this.l;
   }

   public void a(bde var1) {
      this.b = var1.b;
      this.a = var1.a;
      this.a(var1.b());
      this.k = var1.k;
      this.l = var1.l;
   }

   public static enum a {
      a("enabled"),
      b("disabled"),
      c("prompt");

      private final eu d;

      private a(String var3) {
         this.d = new fb("addServer.resourcePack." + var3);
      }

      public eu a() {
         return this.d;
      }
   }
}
