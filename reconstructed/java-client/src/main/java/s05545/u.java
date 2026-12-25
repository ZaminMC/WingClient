package net.badlion.clientcommon.mods.render;
import mc.*;


import java.util.Comparator;

class u implements Comparator<g.c> {



   public int compare(Object var1, Object var2) {
      return this.a((net.badlion.clientcommon.mods.render.g.c)var1, (net.badlion.clientcommon.mods.render.g.c)var2);
   }


   public int a(g.c var1, g.c var2) {
      return g.c.d(var1).compareTo(g.c.d(var2));
   }
}
