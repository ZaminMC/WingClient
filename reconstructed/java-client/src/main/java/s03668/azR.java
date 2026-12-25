package net.badlion.a;
import mc.*;


import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;

final class azR implements FutureListener<Object> {
   private final adM cpq;
   azR(adM var1) {
      this.cpq = var1;
   }

   public void operationComplete(Future<Object> var1) {
      azQ.f(this.cpq).run();
   }
}
