package net.badlion.a;
import mc.*;


import java.util.Comparator;
import java.util.Set;
import net.badlion.clientcommon.mods.render.crosshair.Preset;

class CG implements Comparator<Preset> {
   public int compare(Preset var1, Preset var2) {
      return this.a(var1, var2);
   }
   public int compare(Object var1, Object var2) {
      return this.a((Preset)var1, (Preset)var2);
   }

   private final CF abp;
   private final net.badlion.clientcommon.mods.render.aq abn;
   private final Set abo;
   CG(CF var1, net.badlion.clientcommon.mods.render.aq var2, Set var3) {
      this.abp = var1;
      this.abn = var2;
      this.abo = var3;
   }

   public int a(Preset var1, Preset var2) {
      return !this.abn.bed().equals(var1) && !this.abn.bed().equals(var2)
         ? -Boolean.compare(this.abo.contains(var1), this.abo.contains(var2))
         : -Boolean.compare(this.abn.bed().equals(var1), this.abn.bed().equals(var2));
   }
}
