package net.badlion.a;
import mc.*;


class aHM implements At.a {
   private final aHI cBk;
   private final String cBj;
   aHM(aHI var1, String var2) {
      this.cBk = var1;
      this.cBj = var2;
   }

   @Override
   public void onClick() {
      if (db.minecraft.UP() != null) {
         db.getInstance().getWrapper().suggestCommand(this.cBj);
      }
   }
}
