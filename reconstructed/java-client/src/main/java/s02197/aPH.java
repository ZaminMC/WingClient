package net.badlion.a;
import mc.*;
import mc.adp;
import mc.adr;
import mc.avc;
import mc.wn;
import mc.zx;


import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.badlion.client.Wrapper;
import org.jetbrains.annotations.NotNull;

public class aPH implements Wd {
   public void a(Vg var1, int var2, String var3) {
      this.a(var1, var2, (int)var3);
   }
   public void a(Vg var1, int var2, int var3) {
      this.a(var1, var2, var3);
   }


   public void a(Vg var1, int var2, int var3) {
      this.a(var1, var2, var3);
   }

   @Override
   public void a(@NotNull Vg var1, int var2, int var3) {
      this.a(var1, var2, var3, true, true);
      this.cVM.a(((aOW)var1).bJk(), ((aOO)var2).bJi(), var3, var4, var5);
      zx var3 = ((aOO)var1).bJi();
      cVL.c(3, var3);
      new bks(((aPG)var2).bJt()).a(cVL, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      cVL.c(3, null);
   }

   public aQl b(@NotNull Vg var1, int var2, String var3) {
      for (blb var5 : this.cVN.getLayerRenderers()) {
         if (var5 instanceof bkn) {
            zx var6 = ((aOO)var1).bJi();
            return new aQl(((bkn)var5).getArmorResource(null, var6, var2, var3));
         }
      }

      return null;
   }
}
