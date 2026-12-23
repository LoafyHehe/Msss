// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        this.g0 = 1;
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
        return 1;
    }

    public void g() {
        boolean var1 = this.Z0("UTF8");
        if (var1 != null && var1 != 0) {
            // jump to target [offset 10]
        }
        boolean var5 = this.Z0("UTF-8");
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return;
        this.m0("UTF-8");
        String var11 = this.O();
        InputStreamReader var12 = new InputStreamReader(this.e, var11);
        a var13 = new a(var12);
        this.x = var13;
        String var15 = this.O();
        OutputStreamWriter var16 = new OutputStreamWriter(this.f, var15);
        BufferedWriter var17 = new BufferedWriter(var16);
        this.y = var17;
        return;
    }

    public void i() {
        super.i();
        int var2 = this.R();
        if (var2 != 220) {
            // jump to target [offset 8]
        }
        String var6 = this.S();
        this.i0 = var6;
        return;
    }

    public Socket v0(String p0, String p1) {
        Socket var1 = super.v0(p0, p1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var6 = var1.getSendBufferSize();
        if (var6 <= 1048576) {
            // jump to target [offset 10]
        }
        var1.setSendBufferSize(524288);
        if (this.g0 == null || this.g0 == 0) {
            // jump to target [offset 33]
        }
        if (this.h0 <= 0) {
            // jump to target [offset 29]
        }
        var1.setSoLinger(1, this.h0);
        Logger var18 = l.p0();
        StringBuilder var19 = new StringBuilder("set so linger:");
        int var20 = var1.getSoLinger();
        StringBuilder var21 = var19.append(var20);
        String var22 = var19.toString();
        var18.fine(var22);
        return var1;
        y5.p(var1);
        return 0;
    }
}
