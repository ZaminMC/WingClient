package mc;
import com.google.common.collect.Lists;
import java.util.List;

public abstract class bfh {
   private double c;
   private double d;
   private double e;
   protected List<bht> a = Lists.newArrayListWithCapacity(17424);
   protected boolean b;

   public void a(double var1, double var3, double var5) {
      this.b = true;
      this.a.clear();
      this.c = var1;
      this.d = var3;
      this.e = var5;
   }

   public void a(bht var1) {
      cj var2 = var1.j();
      bfl.b((float)(var2.n() - this.c), (float)(var2.o() - this.d), (float)(var2.p() - this.e));
   }

   public void a(bht var1, adf var2) {
      this.a.add(var1);
   }

   public abstract void a(adf var1);

   public void renderChunkLayer(List<?> var1, Object var2, Object var3) {
   }

   public void setupArrayPointers() {
   }
}
