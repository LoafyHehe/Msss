// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.c7.i;
import ax.q7.c;
import ax.x6.a0;
import ax.x6.k;
import ax.x6.k0;
import ax.x6.s1;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class f extends k {

    private AtomicBoolean h;
    private Uri i;

    public f() {
        super();
        AtomicBoolean var2 = new AtomicBoolean(0);
        this.h = var2;
        return;
    }

    private InputStream q0(String p0) {
        ParcelFileDescriptor var1 = this.r0(p0);
        ParcelFileDescriptor$AutoCloseInputStream var2 = new ParcelFileDescriptor$AutoCloseInputStream(var1);
        return var2;
    }

    private ParcelFileDescriptor r0(String p0) {
        j var1 = this.A(p0);
        Uri var2 = var1.e0();
        Context var3 = this.p();
        ParcelFileDescriptor var4 = n.o(var3, var2, "r");
        return var4;
    }

    public j A(String p0) {
        o0 var1 = this.v();
        Uri var2 = n.e(var1, this.i, p0);
        j var3 = this.p0(p0, var2);
        return var3;
    }

    public InputStream B(String p0, String p1, String p2) {
        boolean var1 = this.a();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var6 = h1.h(p1);
        c0 var7 = d0.i(var6);
        if (c0.n0 != var7) {
            // jump to target [offset 13]
        }
        InputStream var11 = this.q0(p1);
        return var11;
        var11.printStackTrace();
        if (c0.Z != var11) {
            // jump to target [offset 70]
        }
        ParcelFileDescriptor var17 = this.r0(p1);
        Context var18 = this.p();
        FileDescriptor var19 = var17.getFileDescriptor();
        Bitmap var20 = v.g(var18, 0, var19, 0, 512);
        var17.close();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 5]
        }
        var17.close();
        throw var18;
        if (var17 == null || var17 == 0) {
            // jump to target [offset 3]
        }
        if (var17 != null && var17 != 0) {
            // jump to target [offset 6]
        }
        Bitmap var33 = a.b();
        ByteArrayOutputStream var34 = new ByteArrayOutputStream();
        boolean var35 = var33.compress(Bitmap$CompressFormat.PNG, 0, var34);
        byte[] var36 = var34.toByteArray();
        ByteArrayInputStream var37 = new ByteArrayInputStream(var36);
        return var37;
        if (c0.X != var36) {
            // jump to target [offset 34]
        }
        ParcelFileDescriptor var42 = this.r0(var37);
        Context var43 = this.p();
        FileDescriptor var44 = var42.getFileDescriptor();
        byte[] var45 = v.k(var43, var33, var44);
        var42.close();
        if (var33 == null || var33 == 0) {
            // jump to target [offset 8]
        }
        ByteArrayInputStream var50 = new ByteArrayInputStream(var33);
        return var50;
        return var33;
    }

    public boolean C(j p0) {
        boolean var1 = t.H0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public List D(j p0, i$f p1) {
        List var1 = n.J(this, p0);
        return var1;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        c0 var5 = p0.x();
        if (c0.n0 == var5) {
            // jump to target [offset 12]
        }
        if (c0.X == var5) {
            // jump to target [offset 8]
        }
        if (c0.Z != var5) {
            // jump to target [offset 3]
        }
        return 0;
        String var16 = e0.d0(p0);
        return var16;
    }

    public void G(j p0) {
        b.g("not support delete file recursively");
        return;
    }

    public InputStream H(j p0, long p1) {
        Context var1 = this.p();
        InputStream var2 = n.t(var1, p0, p1, r4);
        return var2;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        if (p2 == null || p2 == 0) {
            // jump to target [offset 5]
        }
        p2.H();
        boolean var5 = t.V1();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 45]
        }
        Context var9 = this.p();
        o0 var10 = this.v();
        boolean var11 = n.C(var9, var10, 0);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 31]
        }
        Context var15 = this.p();
        o0 var16 = this.v();
        String var17 = n.x(var15, var16, 0);
        Uri var18 = Uri.parse(var17);
        this.i = var18;
        boolean var20 = this.h.compareAndSet(0, 1);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 16]
        }
        p2.W(1, 0);
        return;
        boolean var26 = this.h.compareAndSet(1, 0);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 5]
        }
        p2.W(0, 0);
        return;
    }

    public boolean J() {
        return 0;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        boolean var1 = p0.h();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 17]
        }
        n.Q(this, p0, p1, p3, r4, p4, p6, p7, p8);
        return;
        a.m("DocumentFile writefile already exists");
        return;
    }

    public void L(j p0, j p1, c p2, i p3) {
        k0 var1 = this.s(p0);
        String var2 = p0.m();
        long var3 = p0.i();
        long var4 = p0.j();
        Long var5 = Long.valueOf(var4, r1);
        a0 var6 = p0.u();
        this.K(p1, var1, var2, var3, r5, var5, var6, 0, p2, p3);
        return;
    }

    public void M(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        Context var3 = this.p();
        String var4 = p0.K();
        String var5 = p1.K();
        boolean var6 = var4.equals(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 6]
        }
        n.M(var3, p0, p1, p2, p3);
        return;
        boolean var12 = t.H0();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 16]
        }
        i var16 = p0.G();
        i var17 = p1.G();
        if (var16 != var17) {
            // jump to target [offset 6]
        }
        n.K(var3, p0, p1, p2, p3);
        return;
        n.L(this, p0, p1, p2, p3);
        return;
    }

    public boolean N(j p0) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        Uri var6 = n.d(this, p0, 1);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        var6.printStackTrace();
        return 0;
    }

    public boolean O(j p0) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        Uri var6 = n.d(this, p0, 0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean P() {
        return 0;
    }

    public void Q(j p0) {
        n.g(this, p0);
        return;
    }

    public boolean R(j p0, j p1) {
        return 1;
    }

    public boolean a() {
        boolean var1 = this.h.get();
        return var1;
    }

    public void b() {
        boolean var1 = this.h.compareAndSet(1, 0);
        return;
    }

    public boolean b0() {
        return 1;
    }

    public OutputStream c(String p0, boolean p1) {
        j var1 = this.A(p0);
        OutputStream var2 = n.u(this, var1, p1);
        return var2;
        y5.p(var2);
        return 0;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        this.o(p0, p1, p2, p3, p4, p5);
        return;
    }

    public void o0(String p0, long p1) {
        j var1 = this.A(p0);
        n.P(this, var1, p1, r3);
        return;
        y5.p(var1);
        return;
    }

    public j p0(String p0, Uri p1) {
        Context var1 = this.p();
        ContentResolver var2 = var1.getContentResolver();
        Cursor var3 = var2.query(p1, m.g, 0, 0, 0);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 40]
        }
        boolean var7 = var3.moveToFirst();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 25]
        }
        String var11 = h1.s(p0);
        o var12 = new o(this, var11, var3);
        j0.a(var3);
        return var12;
        o var15 = new o(this, var11);
        j0.a(var3);
        return var15;
        j var18 = new j("query return null");
        throw var18;
        StringBuilder var20 = new StringBuilder("getFileInfo : ");
        Class var21 = var11.getClass();
        String var22 = var21.getSimpleName();
        StringBuilder var23 = var20.append(var22);
        StringBuilder var24 = var20.append(":");
        String var25 = var11.getMessage();
        StringBuilder var26 = var20.append(var25);
        String var27 = var20.toString();
        j var28 = d.a(var27, var11);
        throw var28;
        String var30 = var27.getMessage();
        boolean var31 = TextUtils.isEmpty(var30);
        if (var31 != null && var31 != 0) {
            // jump to target [offset 38]
        }
        String var35 = var27.getMessage();
        boolean var36 = var35.contains("FileNotFoundException");
        if (var36 != null && var36 != 0) {
            // jump to target [offset 26]
        }
        var27.printStackTrace();
        b var41 = c.h();
        b var42 = var41.f();
        b var43 = var42.b("DOCUMENT FILE EXCEPTION DO NOT CONTAIN FILENOTFOUND");
        b var44 = var43.l(var27);
        var44.h();
        o var46 = new o(this, var28);
        j0.a(var3);
        return var46;
        j0.a(var3);
        throw var28;
    }

    public Uri s0() {
        return this.i;
    }

    public s1 z() {
        i var1 = this.u();
        boolean var2 = i.V(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 17]
        }
        Context var6 = this.p();
        o0 var7 = this.v();
        s1 var8 = n.k(var6, this, var7, this.i);
        return var8;
        return 0;
    }
}
