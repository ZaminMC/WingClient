package mc;
import com.google.common.base.Function;

final class zw$16 implements Function<zx, String> {
   public String apply(zx var1) {
      return (var1.i() & 1) == 1 ? "wet" : "dry";
   }
}
