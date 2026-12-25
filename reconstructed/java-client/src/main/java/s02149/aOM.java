package net.badlion.a;
import mc.*;
import mc.cx;
import mc.zw;


import com.google.common.collect.Iterators;
import java.util.Iterator;

class aOM implements Iterable<Ve> {
   private final aOL cUw;
   aOM(aOL var1) {
      this.cUw = var1;
   }

   @Override
   public Iterator<Ve> iterator() {
      return Iterators.transform(zw.e.iterator(), new aON(this));
   }
}
