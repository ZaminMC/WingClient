package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class Se implements Ui<Boolean> {
   public void onChange(java.lang.Object var1) {
      this.q((Boolean)(var1));
   }



   public void q(@Nullable Boolean var1) {
      db.getInstance().fK().k("ofRandomEntities", var1);
      db.jT.update(var1);
   }
}
