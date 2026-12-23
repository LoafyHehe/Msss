// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.l$i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.ts.e;
import java.net.Socket;

class l$i extends e implements l$h {

    boolean g0;
    int h0;
    String i0;
    int j0;

    public l$i() {
        super();
        return;
    }

    public void a(int p0) {
        this.g0 = true;
        this.h0 = p0;
        return;
    }

    public void b(int p0) {
        this.j0 = p0;
        return;
    }

    public int c() {
        return this.j0;
    }

    public String e() {
        return this.i0;
    }

    public boolean f() {
        this.E();
        return true;
    }

    public void g() {
        boolean var1 = this.Z0("UTF8");
        if (!var1) {
            boolean var2 = this.Z0("UTF-8");
            if (var2) {
            } else {
                return;
            }
        }
        this.m0("UTF-8");
        String var3 = this.O();
        InputStreamReader var4 = new InputStreamReader(this.e, var3);
        a var5 = new a(var4);
        this.x = var5;
        String var6 = this.O();
        OutputStreamWriter var7 = new OutputStreamWriter(this.f, var6);
        BufferedWriter var8 = new BufferedWriter(var7);
        this.y = var8;
        return;
    }

    public void i() {
        super.i();
        int var1 = this.R();
        if (var1 == 220) {
            String var2 = this.S();
            this.i0 = var2;
        }
        return;
    }

    public Socket v0(String p0, String p1) {
        Socket var1 = super.v0(p0, p1);
        if (var1 == null) {
            return null;
        }
        int var2 = var1.getSendBufferSize();
        if (var2 > 1048576) {
            var1.setSendBufferSize(524288);
        } else {
            if (this.g0) {
                if (this.h0 > 0) {
                    var1.setSoLinger(true, this.h0);
                    Logger var4 = l.p0();
                    StringBuilder var5 = new StringBuilder("set so linger:");
                    int var6 = var1.getSoLinger();
                    var5.append(var6);
                    String var7 = var5.toString();
                    var4.fine(var7);
                }
            }
            return var1;
        }
        y5.p(var3);
        return null;
    }
}
