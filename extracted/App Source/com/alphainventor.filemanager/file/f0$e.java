// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.f0$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.SftpATTRS;
import com.jcraft.jsch.SftpProgressMonitor;
import java.io.InputStream;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicInteger;

class f0$e {

    f0$h a;
    ChannelSftp b;
    AtomicInteger c;
    final f0 d;

    public f0$e(f0 p0, f0$h p1, ChannelSftp p2, AtomicInteger p3) {
        this.d = p0;
        super();
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a() {
        this.b.f();
        return;
    }

    public InputStream b(String p0, long p1) {
        InputStream var1 = this.b.i0(p0, null, p1, r5);
        return var1;
    }

    public String c() {
        String var1 = this.b.k0();
        return var1;
    }

    public Vector d(String p0) {
        String var1 = this.i(p0);
        Vector var2 = this.b.s0(var1);
        return var2;
    }

    public SftpATTRS e(String p0) {
        String var1 = this.i(p0);
        SftpATTRS var2 = this.b.u0(var1);
        return var2;
    }

    public void f(String p0) {
        this.b.v0(p0);
        return;
    }

    public void g(InputStream p0, String p1, SftpProgressMonitor p2) {
        String var1 = this.i(p1);
        this.b.w0(p0, var1, p2, 0);
        return;
    }

    public void h(InputStream p0, String p1, SftpProgressMonitor p2) {
        String var1 = this.i(p1);
        this.b.w0(p0, var1, p2, 4);
        return;
    }

    public String i(String p0) {
        int var1 = p0.length();
        if (0 < var1) {
            char var2 = p0.charAt(0);
            if (var2 != 92) {
                if (var2 != 63) {
                    if (var2 != 42) { break; }
                }
            }
            continue;
        }
        if (0 == 0) {
            return p0;
        }
        int var3 = p0.length();
        StringBuffer var4 = new StringBuffer((var3 + 0));
        int var5 = p0.length();
        if (0 < var5) {
            char var6 = p0.charAt(0);
            if (var6 != 92) {
                if (var6 != 63) {
                    if (var6 != 42) { break; }
                }
            }
            var4.append(92);
            var4.append(var6);
            continue;
        }
        String var7 = var4.toString();
        return var7;
    }

    public void j() {
        int var1 = this.c.decrementAndGet();
        this.a.i(this.b);
        if (var1 <= 0) {
            f0.r0(this.d);
        }
        return;
    }

    public void k(String p0, String p1) {
        String var1 = this.i(p0);
        String var2 = this.i(p1);
        this.b.A0(var1, var2);
        return;
    }

    public void l(String p0) {
        String var1 = this.i(p0);
        this.b.B0(var1);
        return;
    }

    public void m(String p0) {
        String var1 = this.i(p0);
        this.b.C0(var1);
        return;
    }

    public void n(String p0, int p1) {
        String var1 = this.i(p0);
        this.b.Z0(var1, p1);
        return;
    }

    public SftpATTRS o(String p0) {
        String var1 = this.i(p0);
        SftpATTRS var2 = this.b.c1(var1);
        return var2;
    }
}
