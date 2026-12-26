package mc;
import java.net.InetAddress;
import java.net.UnknownHostException;
import net.badlion.a.aO;
import net.badlion.a.db;
import net.badlion.client.Wrapper;

class awz$1 extends Thread {
   private final String val$ip;
   private final bdd val$handshakeAddress;
   private final int val$port;
   private final awz this$0;
   awz$1(awz var1, String var2, bdd var3, String var4, int var5) {
      super(var2);
      this.this$0 = var1;
      this.val$handshakeAddress = var3;
      this.val$ip = var4;
      this.val$port = var5;
   }

   @Override
   public void run() {
      InetAddress var1 = null;

      try {
         if (this.this$0.h) {
            return;
         }

         var1 = InetAddress.getByName(awz.access$000(this.this$0));
         ek var2 = ek.a(var1, awz.access$100(this.this$0), awz.access$200(this.this$0).t.f());
         var2.a(new bcx(var2, awz.access$300(this.this$0), this.this$0.i));
         this.this$0.g = var2;
         ((aO)db.getInstance().fC().ayr()).a(this.this$0.g);
         if (db.getInstance().getActiveModProfile().getReplay().isEnabled() && db.getInstance().getActiveModProfile().getReplay().azv().booleanValue()) {
            db.getInstance().fC().stopRecording();
            db.getInstance().fC().startRecording();
         }

         this.this$0.g.a(new jc(47, this.val$handshakeAddress.a(), this.val$handshakeAddress.b(), el.d));
         this.this$0.g.a(new jl(awz.access$400(this.this$0).L().e()));
         Wrapper.getInstance().setCurrentConnection(var1.getHostAddress() + ":" + awz.access$100(this.this$0));
      } catch (UnknownHostException var5) {
         if (this.this$0.h) {
            return;
         }

         awz.access$500().error("Couldn't connect to server", var5);
         this.this$0.setError(new axh(this.this$0.i, "connect.failed", new fb("disconnect.genericReason", "Unknown host")));
      } catch (Exception var6) {
         if (this.this$0.h) {
            return;
         }

         awz.access$500().error("Couldn't connect to server", var6);
         String var3 = var6.toString();
         if (var1 != null) {
            String var4 = this.val$ip + ":" + this.val$port;
            var3 = var3.replaceAll(var4, "");
         }

         this.this$0.setError(new axh(this.this$0.i, "connect.failed", new fb("disconnect.genericReason", var3)));
      }
   }
}
