package net.optifine.http;

public class HttpPipelineConnection extends Thread {
   private final String url;
   public HttpPipelineConnection(String url, Object file, Object listener) { this.url = url; }
   public String getUrl() { return this.url; }
   public Object getFile() { return null; }
   public void close() {}
   public Exception getException() { return null; }
   public int getStatus() { return 0; }

   public Object getNextRequestReceive() { return null; }
   public java.io.InputStream getInputStream() { return null; }
   public Object getNextRequestSend() { return null; }
   public java.io.OutputStream getOutputStream() { return null; }
   public String getHost() { return null; }
   public int getPort() { return 0; }
   public java.net.Proxy getProxy() { return null; }
   public void setSocket(java.net.Socket s) { }

}
