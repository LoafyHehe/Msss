// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        FileDescriptor var2 = p0.getFileDescriptor();
        FileInputStream var3 = new FileInputStream(var2);
        Closeable var4 = b.w0(this.j, var3);
        FileChannel var5 = a.f(var3);
        String var6 = var1.name();
        j1 var7 = j1.T0(var5, var6);
        j1 var8 = b.y0(this.j, var7);
        return;
        b.p("reset parcel file descriptor position error", var9);
        return;
    }

    private void w() {
        boolean var1 = b.u0(this.j, false);
        b$g var2 = b.z0(this.j, null);
        j1 var3 = b.x0(this.j);
        j0.a(var3);
        j1 var4 = b.y0(this.j, null);
        Closeable var5 = b.v0(this.j);
        j0.a(var5);
        Closeable var6 = b.w0(this.j, null);
        ParcelFileDescriptor var7 = b.B0(this.j);
        j0.a(var7);
        ParcelFileDescriptor var8 = b.C0(this.j, null);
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
        throw var5;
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
        if (this.h != null) {
            this.h.H();
        }
        return;
    }

    public Boolean y(String[] p0) {
        b$g var1 = b.z0(this.j, b$g.q);
        int var2 = b.A0(this.j);
        if (var2 != 0) {
            ParcelFileDescriptor var3 = b.B0(this.j);
            if (var3 != null) {
                ParcelFileDescriptor var4 = b.B0(this.j);
                this.A(var4);
            } else {
                IOException var9 = new IOException("parcel file descriptor not created from fd");
                throw var9;
                t var10 = b.D0(this.j);
                if (var10 != null) {
                    t var11 = b.D0(this.j);
                    boolean var12 = var11.b0();
                    if (var12) {
                        t var13 = b.D0(this.j);
                        ParcelFileDescriptor var14 = var13.V(true);
                        ParcelFileDescriptor var15 = b.C0(this.j, var14);
                        ParcelFileDescriptor var16 = b.B0(this.j);
                        this.A(var16);
                        IOException var18 = new IOException("get parcel file descriptor error", var17);
                        throw var18;
                    }
                    t var19 = b.D0(this.j);
                    File var20 = var19.w0();
                    boolean var21 = b.q1(var20);
                    boolean var22 = b.o1(var20);
                    if (var21) {
                        Charset var23 = e.f(var20);
                    } else {
                        if (var22) {
                            Charset var24 = e.d(var20);
                        } else {
                            Charset var25 = e.a(var20);
                        }
                    }
                    if (var21) {
                        b$g var26 = b.z0(this.j, b$g.X);
                        String var27 = var25.name();
                        j1 var28 = j1.V0(var20, var27);
                        j1 var29 = b.y0(this.j, var28);
                    } else {
                        if (var22) {
                            b$g var30 = b.z0(this.j, b$g.Y);
                            String var31 = var25.name();
                            j1 var32 = j1.U0(var20, var31);
                            j1 var33 = b.y0(this.j, var32);
                        } else {
                            b$g var34 = b.z0(this.j, b$g.q);
                            String var35 = var25.name();
                            j1 var36 = j1.S0(var20, var35);
                            j1 var37 = b.y0(this.j, var36);
                        }
                    }
                    File var38 = b.F0(this.j);
                    File var39 = b.E0(this.j, var38);
                    j1 var40 = b.x0(this.j);
                    boolean var41 = b.l1(var40, null);
                    boolean var42 = b.p0(this.j, var41);
                    j1 var43 = b.x0(this.j);
                    b.q0(this.j, var43);
                    Context var44 = this.j.p();
                    i var45 = this.j.u();
                    int var46 = this.j.t();
                    File var47 = b.t0(var44, var45, var46);
                    File var48 = b.s0(this.j, var47);
                    File var49 = b.r0(this.j);
                    if (var49 != null) {
                        File var50 = b.r0(this.j);
                        boolean var51 = var50.mkdirs();
                    }
                    boolean var52 = b.u0(this.j, true);
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
                this.i = var5;
                IOException var53 = new IOException(var6);
                this.i = var53;
                IOException var54 = new IOException(var7);
                this.i = var54;
            }
        }
        IOException var55 = new IOException(var8);
        this.i = var55;
        this.w();
        return Boolean.FALSE;
    }

    public void z(Boolean p0) {
        if (this.h != null) {
            boolean var1 = p0.booleanValue();
            this.h.W(var1, this.i);
        }
        return;
    }
}
