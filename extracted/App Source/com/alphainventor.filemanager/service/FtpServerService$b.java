// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.service.FtpServerService$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.service;

import java.net.Socket;

class FtpServerService$b extends Thread {

    private boolean X;
    private String Y;
    private boolean Z;
    final FtpServerService n0;
    private Socket q;

    public FtpServerService$b(FtpServerService p0, Socket p1, boolean p2, String p3, boolean p4) {
        this.n0 = p0;
        super();
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p4;
        return;
    }

    public void a() {
        if (this.q == null || this.q == 0) {
            // jump to target [offset 10]
        }
        this.q.close();
        return;
        this.q.printStackTrace();
        return;
    }

    public void run() {
        SocketAddress var1 = this.q.getRemoteSocketAddress();
        if ((var1 instanceof InetSocketAddress) == null || (var1 instanceof InetSocketAddress) == 0) {
            // jump to target [offset 9]
        }
        InetAddress var5 = var1.getAddress();
        if (0 == null || 0 == 0) {
            // jump to target [offset 16]
        }
        HashSet var9 = FtpServerService.g(this.n0);
        boolean var10 = var9.contains(0);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 4]
        }
        InputStream var14 = this.q.getInputStream();
        InputStreamReader var15 = new InputStreamReader(var14);
        BufferedReader var16 = new BufferedReader(var15, 8192);
        OutputStream var17 = this.q.getOutputStream();
        BufferedOutputStream var18 = new BufferedOutputStream(var17);
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 28]
        }
        byte[] var22 = "421 Too Many Connections\r\n".getBytes();
        var18.write(var22);
        var18.flush();
        var22.printStackTrace();
        Context var26 = this.n0.getApplicationContext();
        a var27 = new a(var26, this.q, var18, this.X, this.Y);
        var27.t();
        var27.O("220 File Manager ready \r\n");
        a$a var30 = new a$a();
        String var31 = var16.readLine();
        if (var31 == null || var31 == 0) {
            // jump to target [offset 79]
        }
        var30.a();
        var27.C(var31, var30, 0);
        if (var30.c == null || var30.c == 0) {
            // jump to target [offset 36]
        }
        InputStream var40 = var27.m();
        InputStreamReader var41 = new InputStreamReader(var40);
        BufferedReader var42 = new BufferedReader(var41, 8192);
        BufferedOutputStream var43 = var27.n();
        if (var27.a == null || var27.a == 0) {
            // jump to target [offset 21]
        }
        FtpServerService$e var47 = FtpServerService.k(this.n0);
        if (var47 == null || var47 == 0) {
            // jump to target [offset 13]
        }
        FtpServerService$e var51 = FtpServerService.k(this.n0);
        var51.b(var27.a);
        if (var27.b == null || var27.b == 0) {
            // jump to target [offset -75]
        }
        FtpServerService.h(this.n0, var22);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 5]
        }
        var27.e();
        var42.close();
        if (var43 == null || var43 == 0) {
            // jump to target [offset 37]
        }
        var43.close();
        var22.printStackTrace();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 5]
        }
        var27.e();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 7]
        }
        var27.close();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 3]
        }
        this.a();
        FtpServerService.i(this.n0, this);
        return;
        if (var27 == null || var27 == 0) {
            // jump to target [offset 5]
        }
        var27.e();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 7]
        }
        var27.close();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 5]
        }
        var27.close();
        throw this.n0;
    }
}
