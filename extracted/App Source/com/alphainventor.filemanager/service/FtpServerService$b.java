// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (this.q != null) {
            this.q.close();
            return;
            var1.printStackTrace();
        }
        return;
    }

    public void run() {
        SocketAddress var1 = this.q.getRemoteSocketAddress();
        if ((var1 instanceof InetSocketAddress)) {
            InetAddress var2 = var1.getAddress();
        } else {
        }
        if (0 != 0) {
            HashSet var3 = FtpServerService.g(this.n0);
            boolean var4 = var3.contains(null);
            if (var4) {
            } else {
            }
        }
        InputStream var5 = this.q.getInputStream();
        InputStreamReader var6 = new InputStreamReader(var5);
        BufferedReader var7 = new BufferedReader(var6, 8192);
        OutputStream var8 = this.q.getOutputStream();
        BufferedOutputStream var9 = new BufferedOutputStream(var8);
        if (this.Z) {
            byte[] var10 = "421 Too Many Connections\r\n".getBytes();
            var9.write(var10);
            var9.flush();
            var12.printStackTrace();
        } else {
            Context var14 = this.n0.getApplicationContext();
            a var15 = new a(var14, this.q, var9, this.X, this.Y);
            var15.t();
            var15.O("220 File Manager ready \r\n");
            a$a var16 = new a$a();
            String var17 = var7.readLine();
            if (var17 != null) {
                var16.a();
                var15.C(var17, var16, false);
                if (var16.c) {
                    InputStream var18 = var15.m();
                    InputStreamReader var19 = new InputStreamReader(var18);
                    BufferedReader var20 = new BufferedReader(var19, 8192);
                    BufferedOutputStream var21 = var15.n();
                    continue;
                    continue;
                }
                if (var16.a != null) {
                    FtpServerService$e var26 = FtpServerService.k(this.n0);
                    if (var26 != null) {
                        FtpServerService$e var27 = FtpServerService.k(this.n0);
                        var27.b(var16.a);
                    }
                }
                if (!var16.b) { continue; }
                FtpServerService.h(this.n0, null);
                continue;
            }
            if (var15 != null) {
                var15.e();
            }
            var7.close();
            if (var9 == null) { break; }
            var9.close();
        }
        var13.printStackTrace();
        if (0 != 0) {
            0.e();
        }
        if (var7 != null) {
            var7.close();
        }
        if (var9 != null) {
            continue;
        }
        this.a();
        FtpServerService.i(this.n0, this);
        return;
        if (0 != 0) {
            0.e();
        }
        if (var7 != null) {
            var7.close();
        }
        if (var9 != null) {
            var9.close();
        }
        throw var11;
    }
}
