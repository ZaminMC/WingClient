package mc;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;

final class bpx$2 extends URLStreamHandler {
   private final jy val$localvar_getURLForSoundResource_0;
   bpx$2(jy var1) {
      this.val$localvar_getURLForSoundResource_0 = var1;
   }

   @Override
   protected URLConnection openConnection(URL var1) {
      return new bpx$2$1(this, var1);
   }
}
