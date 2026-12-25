package mc;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.clientcommon.util.bB;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bmj implements bmm, bnj {
   private static final Logger a = LogManager.getLogger();
   public final Map<jy, bmk> b = new ConcurrentHashMap<>();
   private final List<bmm> c = Lists.newArrayList();
   public final Map<String, Integer> d = Maps.newHashMap();
   private bni e;

   public bmj(bni var1) {
      this.e = var1;
   }

   public void a(jy var1) {
      Object var2 = this.b.get(var1);
      if (var2 == null) {
         var2 = new bme(var1);
         this.a(var1, (bmk)var2);
      }

      bml.b(((bmk)var2).b());
   }

   public boolean a(jy var1, bmn var2) {
      if (this.a(var1, (bmk)var2)) {
         this.c.add(var2);
         return true;
      } else {
         return false;
      }
   }

   public boolean a(jy var1, bmk var2) {
      boolean var3 = true;

      try {
         if (var1.a().contains("skins/")) {
            bB.cHK++;
         }

         var2.a(this.e);
      } catch (IOException var8) {
         a.warn("Failed to load texture: " + var1, var8);
         var2 = bml.a;
         this.b.put(var1, (bmk)var2);
         var3 = false;
      } catch (Throwable var9) {
         b var5 = McNames.profStart(var9, "Registering texture");
         c var6 = var5.a("Resource location being registered");
         var6.a("Resource location", var1);
         var6.a("Texture object class", new bmj$1(this, (bmk)var2));
         throw new e(var5);
      }

      this.b.put(var1, (bmk)var2);
      return var3;
   }

   public bmk b(jy var1) {
      return this.b.get(var1);
   }

   public jy a(String var1, blz var2) {
      Integer var3 = this.d.get(var1);
      if (var3 == null) {
         var3 = 1;
      } else {
         var3 = var3 + 1;
      }

      this.d.put(var1, var3);
      jy var4 = new jy(String.format("dynamic/%s_%d", var1, var3));
      this.a(var4, var2);
      return var4;
   }

   public void e() {
      for (bmm var2 : this.c) {
         var2.e();
      }
   }

   public void c(jy var1) {
      bmk var2 = this.b(var1);
      if (var2 != null) {
         bml.a(var2.b());
         this.b.remove(var1);
      }
   }

   public void a(bni var1) {
      for (Entry var3 : this.b.entrySet()) {
         this.a((jy)var3.getKey(), (bmk)var3.getValue());
      }
   }
}
