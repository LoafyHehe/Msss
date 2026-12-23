// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.b$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.os.ParcelFileDescriptor;
import ax.q7.o;
import java.io.IOException;
import java.nio.charset.Charset;

class b$b extends o {

    c$a h;
    IOException i;
    final b j;

    public b$b(b p0, c$a p1) {
        this.j = p0;
        super(o$e.X);
        this.h = p1;
        return;
    }

    private void A(ParcelFileDescriptor p0) {
        Charset var1 = this.x(p0);
        e0.j0(p0, 0L, r2);
        FileDescriptor var3 = p0.getFileDescriptor();
        FileInputStream var4 = new FileInputStream(var3);
        Closeable var5 = b.w0(this.j, var4);
        FileChannel var6 = a.f(var4);
        String var7 = var1.name();
        j1 var8 = j1.T0(var6, var7);
        j1 var9 = b.y0(this.j, var8);
        return;
        b.p("reset parcel file descriptor position error", var8);
        return;
    }

    private void w() {
        boolean var1 = b.u0(this.j, 0);
        b$g var2 = b.z0(this.j, 0);
        j1 var3 = b.x0(this.j);
        j0.a(var3);
        j1 var5 = b.y0(this.j, 0);
        Closeable var6 = b.v0(this.j);
        j0.a(var6);
        Closeable var8 = b.w0(this.j, 0);
        ParcelFileDescriptor var9 = b.B0(this.j);
        j0.a(var9);
        ParcelFileDescriptor var11 = b.C0(this.j, 0);
        return;
    }

    private Charset x(ParcelFileDescriptor p0) {
        FileDescriptor var1 = p0.getFileDescriptor();
        ParcelFileDescriptor var2 = ParcelFileDescriptor.dup(var1);
        FileDescriptor var3 = var2.getFileDescriptor();
        Charset var4 = e.b(var3);
        j0.a(var2);
        return var4;
        j0.a(var2);
        throw var4;
    }

    public Object g(Object[] p0) {
        Boolean var1 = this.y(p0);
        return var1;
    }

    public void q(Object p0) {
        this.z(p0);
        return;
    }

    public void r() {
        if (this.h == null || this.h == 0) {
            // jump to target [offset 5]
        }
        this.h.H();
        return;
    }

    public Boolean y(String[] p0) {
        b$g var1 = b.z0(this.j, b$g.q);
        int var2 = b.A0(this.j);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 39]
        }
        ParcelFileDescriptor var6 = b.B0(this.j);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 25]
        }
        ParcelFileDescriptor var10 = b.B0(this.j);
        this.A(var10);
        IOException var12 = new IOException("parcel file descriptor not created from fd");
        throw var12;
        t var14 = b.D0(this.j);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 224]
        }
        t var18 = b.D0(this.j);
        boolean var19 = var18.b0();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 32]
        }
        t var23 = b.D0(this.j);
        ParcelFileDescriptor var24 = var23.V(1);
        ParcelFileDescriptor var25 = b.C0(this.j, var24);
        ParcelFileDescriptor var26 = b.B0(this.j);
        this.A(var26);
        IOException var28 = new IOException("get parcel file descriptor error", var26);
        throw var28;
        t var30 = b.D0("get parcel file descriptor error");
        File var31 = var30.w0();
        boolean var32 = b.q1(var31);
        boolean var33 = b.o1(var31);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 7]
        }
        Charset var37 = e.f(var31);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 7]
        }
        Charset var41 = e.d(var31);
        Charset var42 = e.a(var31);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 23]
        }
        b$g var46 = b.z0(this.j, b$g.X);
        String var47 = var42.name();
        j1 var48 = j1.V0(var31, var47);
        j1 var49 = b.y0(this.j, var48);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 21]
        }
        b$g var53 = b.z0(this.j, b$g.Y);
        String var54 = var42.name();
        j1 var55 = j1.U0(var48, var54);
        j1 var56 = b.y0(this.j, var55);
        b$g var57 = b.z0(var54, this.j);
        String var58 = var42.name();
        j1 var59 = j1.S0(var55, var58);
        j1 var60 = b.y0(this.j, var59);
        File var61 = b.F0(this.j);
        File var62 = b.E0(this.j, var61);
        j1 var63 = b.x0(this.j);
        boolean var64 = b.l1(var63, 0);
        boolean var65 = b.p0(this.j, var64);
        j1 var66 = b.x0(this.j);
        b.q0(this.j, var66);
        Context var68 = this.j.p();
        i var69 = this.j.u();
        int var70 = this.j.t();
        File var71 = b.t0(var68, var69, var70);
        File var72 = b.s0(this.j, var71);
        File var73 = b.r0(this.j);
        if (var73 == null || var73 == 0) {
            // jump to target [offset 11]
        }
        File var77 = b.r0(this.j);
        boolean var78 = var77.mkdirs();
        boolean var79 = b.u0(this.j, 1);
        return Boolean.TRUE;
        return Boolean.FALSE;
        this.i = Boolean.FALSE;
        IOException var83 = new IOException(Boolean.FALSE);
        this.i = var83;
        IOException var85 = new IOException(Boolean.FALSE);
        this.i = var85;
        IOException var87 = new IOException(Boolean.FALSE);
        this.i = var87;
        this.w();
        return Boolean.FALSE;
    }

    public void z(Boolean p0) {
        if (this.h == null || this.h == 0) {
            // jump to target [offset 11]
        }
        boolean var4 = p0.booleanValue();
        this.h.W(var4, this.i);
        return;
    }
}
