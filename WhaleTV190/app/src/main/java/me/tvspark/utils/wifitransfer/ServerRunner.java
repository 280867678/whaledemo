package me.tvspark.utils.wifitransfer;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

/* loaded from: classes.dex */
public class ServerRunner {
    private static SimpleFileServer Le;
    public static boolean Lf;

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, String str2, String str3) {
        SimpleFileServer ej = SimpleFileServer.ej();
        ej.title = str;
        ej.Lg = str2;
        ej.Lh = str3;
        Le = ej;
        try {
            if (Lf) {
                return;
            }
            final SimpleFileServer simpleFileServer = Le;
            simpleFileServer.KM = new ServerSocket();
            simpleFileServer.KM.bind(simpleFileServer.hostname != null ? new InetSocketAddress(simpleFileServer.hostname, simpleFileServer.KL) : new InetSocketAddress(simpleFileServer.KL));
            simpleFileServer.KN = new Thread(new Runnable() { // from class: me.tvspark.utils.wifitransfer.NanoHTTPD.1
                @Override // java.lang.Runnable
                public void run() {
                    do {
                        try {
                            final Socket accept = simpleFileServer.KM.accept();
                            new StringBuilder("accept request from ").append(accept.getInetAddress());
                            InputStream inputStream = accept.getInputStream();
                            OutputStream outputStream = accept.getOutputStream();
                            final HTTPSession hTTPSession = new HTTPSession(simpleFileServer.KO.eg(), inputStream, outputStream);
                            simpleFileServer.KP.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(new Runnable() { // from class: me.tvspark.utils.wifitransfer.NanoHTTPD.1.1
                                {
                                    AnonymousClass1.this = this;
                                }

                                @Override // java.lang.Runnable
                                public void run() {
                                    hTTPSession.run();
                                    if (accept != null) {
                                        try {
                                            accept.close();
                                        } catch (IOException unused) {
                                        }
                                    }
                                }
                            });
                        } catch (IOException unused) {
                        }
                    } while (!simpleFileServer.KM.isClosed());
                }
            });
            simpleFileServer.KN.setDaemon(true);
            simpleFileServer.KN.setName("NanoHttpd Main Listener");
            simpleFileServer.KN.start();
            Lf = true;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void ei() {
        if (Le != null) {
            SimpleFileServer simpleFileServer = Le;
            try {
                simpleFileServer.KM.close();
                simpleFileServer.KN.join();
            } catch (IOException e) {
                e.printStackTrace();
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            Lf = false;
        }
    }
}
