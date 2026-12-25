package mc;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;

class bdg$2 extends ChannelInitializer<Channel> {
   private final bde val$server;
   private final bdd val$serveraddress;
   private final bdg this$0;
   bdg$2(bdg var1, bdd var2, bde var3) {
      this.this$0 = var1;
      this.val$serveraddress = var2;
      this.val$server = var3;
   }

   protected void initChannel(Channel var1) {
      try {
         var1.config().setOption(ChannelOption.TCP_NODELAY, true);
      } catch (ChannelException var3) {
      }

      var1.pipeline().addLast(new ChannelHandler[]{new bdg$2$1(this)});
   }
}
