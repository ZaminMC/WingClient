package net.badlion.a;
import mc.*;


public enum amm {
   PARTICLES(LC.cW("Particles")),
   LINE(LC.cW("Lines")),
   ARROW(LC.cW("Arrows")),
   LINE_DASHED(LC.cW("Dashed Lines")),
   ARROW_DASHED(LC.cW("Dashed Arrows")),
   NONE(LC.cW("Disabled"));
   public int d;
   public int e;
   public int f;
   public int g;
   public int h;
   public int c;

   private final String displayName;

   private amm(String var3) {
      this.displayName = var3;
   }

   public String getDisplayName() {
      return LC.translate(this.displayName);
   }
}
