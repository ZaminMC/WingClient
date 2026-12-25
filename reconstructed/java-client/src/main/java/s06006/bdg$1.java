package mc;
import com.mojang.authlib.GameProfile;
import org.apache.commons.lang3.ArrayUtils;

class bdg$1 implements jp {
   private final bde val$server;
   private final ek val$networkmanager;
   private final bdg this$0;
   private boolean d;
   private boolean e;
   private long f;

   bdg$1(bdg var1, ek var2, bde var3) {
      this.this$0 = var1;
      this.val$networkmanager = var2;
      this.val$server = var3;
      this.d = false;
      this.e = false;
      this.f = 0L;
   }

   public void a(jr var1) {
      if (this.e) {
         this.val$networkmanager.a(new fa("Received unrequested status"));
      } else {
         this.e = true;
         js var2 = var1.a();
         if (var2.a() != null) {
            this.val$server.d = var2.a().d();
         } else {
            this.val$server.d = "";
         }

         if (var2.c() != null) {
            this.val$server.g = var2.c().a();
            this.val$server.f = var2.c().b();
         } else {
            this.val$server.g = "Old";
            this.val$server.f = 0;
         }

         if (var2.b() == null) {
            this.val$server.c = a.i + "???";
         } else {
            this.val$server.c = var2.b().b() + "/" + var2.b().a();
            if (ArrayUtils.isNotEmpty(var2.b().c())) {
               StringBuilder var3 = new StringBuilder();

               for (GameProfile var7 : var2.b().c()) {
                  if (var3.length() > 0) {
                     var3.append("\n");
                  }

                  var3.append(var7.getName());
               }

               if (var2.b().c().length < var2.b().b()) {
                  if (var3.length() > 0) {
                     var3.append("\n");
                  }

                  var3.append("... and ").append(var2.b().b() - var2.b().c().length).append(" more ...");
               }

               this.val$server.i = var3.toString();
            }
         }

         if (var2.d() != null) {
            String var8 = var2.d();
            if (var8.startsWith("data:image/png;base64,")) {
               this.val$server.a(var8.substring("data:image/png;base64,".length()));
            } else {
               bdg.c().error("Invalid server icon (unknown format)");
            }
         } else {
            this.val$server.a(null);
         }

         this.f = ave.J();
         this.val$networkmanager.a(new ju(this.f));
         this.d = true;
      }
   }

   public void a(jq var1) {
      long var2 = this.f;
      long var4 = ave.J();
      this.val$server.e = var4 - var2;
      this.val$networkmanager.a(new fa("Finished"));
   }

   public void a(eu var1) {
      if (!this.d) {
         bdg.c().error("Can't ping " + this.val$server.b + ": " + var1.c());
         this.val$server.d = a.e + "Can't connect to server.";
         this.val$server.c = "";
         this.val$server.e = -1L;
         bdg.a(this.this$0, this.val$server);
      } else if (this.val$server.e == -2L) {
         this.val$server.e = -1L;
      }
   }
}
