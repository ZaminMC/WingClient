package net.badlion.a;
import mc.*;


final class Su implements Ui<Integer> {
   public void onChange(Integer var1) {
      this.j(var1);
   }
   public void onChange(Object var1) {
      this.j((Integer)var1);
   }

   public void j(Integer var1) {
      db.getInstance().fK().k("ofDynamicLights", var1);
      aLV.update(var1);
      db.jp.b(new Sv(this), 20L);
   }
}
