package com.lubarov.daniel.multiweb;

import com.lubarov.daniel.blog.BlogHandler;
import com.lubarov.daniel.web.http.server.Handler;
import com.lubarov.daniel.web.http.server.HttpServer;
import com.lubarov.daniel.web.http.server.util.ExceptionHandlingHandler;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class BlogApp {
  private BlogApp() {}

  public static void main(String[] args) throws Exception {
    Handler blog = BlogHandler.getHandler();
    HttpServer server = new HttpServer.Builder()
        .setExecutor(new ThreadPoolExecutor(8, 8, 0, TimeUnit.MILLISECONDS,
            new ArrayBlockingQueue<>(32), r -> new Thread(r, "blog worker")))
        .setHandler(new ExceptionHandlingHandler(request ->
            request.getResource().equals("/_version")
                ? VersionHandler.singleton.handle(request)
                : blog.handle(request)))
        .setPort(8080)
        .build();
    server.start();
    server.join();
  }
}
