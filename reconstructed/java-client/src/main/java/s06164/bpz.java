package mc;

import mc.bph.a;
import com.google.common.collect.Lists;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;
import net.badlion.a.cp;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bpz implements bnj, km {
   private static final Logger b = LogManager.getLogger();
   private static final Gson c = new GsonBuilder().registerTypeAdapter(bph.class, new cp()).create();
   private static final ParameterizedType d = new bpz$1();
   public static final bpw a = new bpw(new jy("meta:missing_sound"), 0.0, 0.0, false);
   public final bqa e = new bqa();
   private final bpx f;
   private final bni g;

   public bpz(bni var1, avh var2) {
      this.g = var1;
      this.f = new bpx(this, var2);
   }

   public void a(bni var1) {
      this.f.a();
      this.e.a();

      for (String var3 : var1.a()) {
         try {
            for (InputStream var5 : var1.getAllStreams(new jy(var3, "sounds.json"))) {
               try {
                  Map var6 = this.a(var5);

                  for (Entry var8 : (Iterable<Entry>) var6.entrySet()) {
                     this.a(new jy(var3, (String)var8.getKey()), (bph)var8.getValue());
                  }
               } catch (RuntimeException var9) {
                  b.warn("Invalid sounds.json", var9);
               }
            }
         } catch (IOException var10) {
         }
      }
   }

   protected Map<String, bph> a(InputStream var1) {
      Map var2;
      try {
         var2 = (Map)c.fromJson(new InputStreamReader(var1), d);
      } finally {
         IOUtils.closeQuietly(var1);
      }

      return var2;
   }

   private void a(jy var1, bph var2) {
      boolean var3 = !this.e.d(var1);
      bpy var4;
      if (!var3 && !var2.b()) {
         var4 = (bpy)this.e.a(var1);
      } else {
         if (!var3) {
            b.debug("Replaced sound event location {}", new Object[]{var1});
         }

         var4 = new bpy(var1, 1.0, 1.0, var2.c());
         this.e.a(var4);
      }

      for (a var6 : var2.a()) {
         String var7 = var6.a();
         jy var8 = new jy(var7);
         String var9 = var7.contains(":") ? var8.b() : var1.b();
         Object var10;
         switch (var6.e()) {
            case a:
               jy var11 = new jy(var9, "sounds/" + var8.a() + ".ogg");
               InputStream var12 = null;

               try {
                  var12 = this.g.a(var11).b();
               } catch (FileNotFoundException var18) {
                  b.warn("File {} does not exist, cannot add it to event {}", new Object[]{var11, var1});
                  continue;
               } catch (IOException var19) {
                  b.warn("Could not load sound file " + var11 + ", cannot add it to event " + var1, var19);
                  continue;
               } finally {
                  IOUtils.closeQuietly(var12);
               }

               var10 = new bqc(new bpw(var11, var6.c(), var6.b(), var6.f()), var6.d());
               break;
            case b:
               var10 = new bpz$2(this, var9, var6);
               break;
            default:
               throw new IllegalStateException("IN YOU FACE");
         }

         var4.a((bqb)var10);
      }
   }

   public bpy a(jy var1) {
      return (bpy)this.e.a(var1);
   }

   public void a(bpj var1) {
      this.f.c(var1);
   }

   public void a(bpj var1, int var2) {
      this.f.a(var1, var2);
   }

   public void a(wn var1, float var2) {
      this.f.a(var1, var2);
   }

   public void a() {
      this.f.e();
   }

   public void b() {
      this.f.c();
   }

   public void d() {
      this.f.b();
   }

   public void c() {
      this.f.d();
   }

   public void e() {
      this.f.f();
   }

   public void a(bpg var1, float var2) {
      if (var1 == bpg.a && var2 <= 0.0F) {
         this.b();
      }

      this.f.a(var1, var2);
   }

   public void b(bpj var1) {
      this.f.b(var1);
   }

   public bpy a(bpg... var1) {
      ArrayList var2 = Lists.newArrayList();

      for (jy var4 : this.e.c()) {
         bpy var5 = (bpy)this.e.a(var4);
         if (ArrayUtils.contains(var1, var5.d())) {
            var2.add(var5);
         }
      }

      return var2.isEmpty() ? null : (bpy)var2.get(new Random().nextInt(var2.size()));
   }

   public boolean c(bpj var1) {
      return this.f.a(var1);
   }
}
