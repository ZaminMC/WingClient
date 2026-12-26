package mc;
import java.util.List;
import net.badlion.a.cM;
import net.badlion.a.db;
import org.lwjgl.opengl.GL11;

public class bfy extends bfh {
   @Override
   public void a(adf var1) {
      if (this.b) {
         List var2 = this.a;
         int var3 = 0;

         for (int var4 = var2.size(); var3 < var4; var3++) {
            bht var5 = (bht)var2.get(var3);
            bmt var6 = var5.b(var1.ordinal());
            bfl.E();
            this.a(var5);
            var5.f();
            var6.a();
            this.a();
            if (var6.faceVertexCount != null && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue() && cM.eQ()) {
               var6.drawArraysCulled(var5.j(), 7);
            } else {
               var6.a(7);
            }

            bfl.F();
         }

         bqs.g(bqs.R, 0);
         bfl.G();
         this.a.clear();
      }
   }

   public void a() {
      GL11.glVertexPointer(3, 5126, 28, 0L);
      GL11.glColorPointer(4, 5121, 28, 12L);
      GL11.glTexCoordPointer(2, 5126, 28, 16L);
      bqs.l(bqs.r);
      GL11.glTexCoordPointer(2, 5122, 28, 24L);
      bqs.l(bqs.q);
   }

}
