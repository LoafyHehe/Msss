// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.f0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import com.jcraft.jsch.SocketFactory;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

class f0$b implements SocketFactory {

    public f0$b() {
        super();
        return;
    }

    public InputStream a(Socket p0) {
        InputStream var1 = p0.getInputStream();
        return var1;
    }

    public OutputStream b(Socket p0) {
        OutputStream var1 = p0.getOutputStream();
        return var1;
    }

    public Socket c(String p0, int p1) {
        InetAddress[] var1 = InetAddress.getAllByName(p0);
        if (var1 != null) {
            if (var1.length != 0) {
                if (0 < var1.length) {
                    Socket var2 = new Socket();
                    InetSocketAddress var3 = new InetSocketAddress(var1[0], p1);
                    var2.connect(var3, 15000);
                    return var2;
                    var2.close();
                    if (0 == (var1.length + var1.length)) {
                        if (!(var4 instanceof IOException)) {
                            y5.p(var4);
                            return null;
                        }
                        throw var4;
                    }
                    continue;
                }
                SocketException var5 = new SocketException("not reachable");
                throw var5;
            }
        }
        SocketException var6 = new SocketException("Impossible: empty address list");
        throw var6;
    }
}
