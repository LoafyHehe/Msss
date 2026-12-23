// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        if (var1 == null || var1 == 0) {
            // jump to target [offset 59]
        }
        if (r0 == null || r0 == 0) {
            // jump to target [offset 56]
        }
        if (0 >= r1) {
            // jump to target [offset 44]
        }
        Socket var11 = new Socket();
        InetSocketAddress var12 = new InetSocketAddress(var1[0], p1);
        var11.connect(var12, 15000);
        return var11;
        var11.close();
        if (0 != var11) {
            // jump to target [offset 12]
        }
        if ((var12 instanceof IOException) != null && (var12 instanceof IOException) != 0) {
            // jump to target [offset 7]
        }
        y5.p(var12);
        return 0;
        throw var12;
        SocketException var25 = new SocketException("not reachable");
        throw var25;
        SocketException var27 = new SocketException("Impossible: empty address list");
        throw var27;
    }
}
