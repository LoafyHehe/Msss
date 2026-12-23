// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        AtomicBoolean var1 = new AtomicBoolean(false);
        this.h = var1;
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
        if (!var1) {
            return null;
        }
        String var2 = h1.h(p1);
        c0 var3 = d0.i(var2);
        if (c0.n0 == var3) {
            InputStream var4 = this.q0(p1);
            return var4;
            var5.printStackTrace();
        } else {
            if (c0.Z == var3) {
                ParcelFileDescriptor var6 = this.r0(p1);
                Context var7 = this.p();
                FileDescriptor var8 = var6.getFileDescriptor();
                Bitmap var9 = v.g(var7, null, var8, null, 512);
                var6.close();
                if (var6 != null) {
                    var6.close();
                }
                throw var10;
                if (var6 != null) {
                    continue;
                }
                if (var9 == null) {
                    Bitmap var12 = a.b();
                }
                ByteArrayOutputStream var13 = new ByteArrayOutputStream();
                boolean var14 = var12.compress(Bitmap$CompressFormat.PNG, 0, var13);
                byte[] var15 = var13.toByteArray();
                ByteArrayInputStream var16 = new ByteArrayInputStream(var15);
                return var16;
            }
            if (c0.X == var3) {
                ParcelFileDescriptor var17 = this.r0(p1);
                Context var18 = this.p();
                FileDescriptor var19 = var17.getFileDescriptor();
                byte[] var20 = v.k(var18, null, var19);
                var17.close();
                if (var20 != null) {
                    ByteArrayInputStream var21 = new ByteArrayInputStream(var20);
                    return var21;
                }
            }
        }
        return null;
    }

    public boolean C(j p0) {
        boolean var1 = t.H0();
        if (var1) {
            return true;
        }
        return false;
    }

    public List D(j p0, i$f p1) {
        List var1 = n.J(this, p0);
        return var1;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        if (p0 == null) {
            return null;
        }
        c0 var1 = p0.x();
        if (c0.n0 != var1) {
            if (c0.X != var1) {
                if (c0.Z == var1) {
                } else {
                    return null;
                }
            }
        }
        String var2 = e0.d0(p0);
        return var2;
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
        if (p2 != null) {
            p2.H();
        }
        boolean var1 = t.V1();
        if (var1) {
            Context var2 = this.p();
            o0 var3 = this.v();
            boolean var4 = n.C(var2, var3, null);
            if (var4) {
                Context var5 = this.p();
                o0 var6 = this.v();
                String var7 = n.x(var5, var6, null);
                Uri var8 = Uri.parse(var7);
                this.i = var8;
                boolean var9 = this.h.compareAndSet(false, true);
                if (p2 == null) { break; }
                p2.W(true, null);
                return;
            }
        }
        boolean var10 = this.h.compareAndSet(true, false);
        if (p2 != null) {
            p2.W(false, null);
        }
        return;
    }

    public boolean J() {
        return false;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        boolean var1 = p0.h();
        if (!var1) {
            n.Q(this, p0, p1, p3, r4, p4, p6, p7, p8);
            return;
        }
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
        this.K(p1, var1, var2, var3, r5, var5, var6, null, p2, p3);
        return;
    }

    public void M(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        Context var2 = this.p();
        String var3 = p0.K();
        String var4 = p1.K();
        boolean var5 = var3.equals(var4);
        if (var5) {
            n.M(var2, p0, p1, p2, p3);
            return;
        }
        boolean var6 = t.H0();
        if (var6) {
            i var7 = p0.G();
            i var8 = p1.G();
            if (var7 == var8) {
                n.K(var2, p0, p1, p2, p3);
                return;
            }
        }
        n.L(this, p0, p1, p2, p3);
        return;
    }

    public boolean N(j p0) {
        boolean var1 = p0.h();
        if (var1) {
            return false;
        }
        Uri var2 = n.d(this, p0, true);
        if (var2 != null) {
            return true;
        }
        return false;
        var3.printStackTrace();
        return false;
    }

    public boolean O(j p0) {
        boolean var1 = p0.h();
        if (var1) {
            return false;
        }
        Uri var2 = n.d(this, p0, false);
        if (var2 != null) {
            return true;
        }
        return false;
    }

    public boolean P() {
        return false;
    }

    public void Q(j p0) {
        n.g(this, p0);
        return;
    }

    public boolean R(j p0, j p1) {
        return true;
    }

    public boolean a() {
        boolean var1 = this.h.get();
        return var1;
    }

    public void b() {
        boolean var1 = this.h.compareAndSet(true, false);
        return;
    }

    public boolean b0() {
        return true;
    }

    public OutputStream c(String p0, boolean p1) {
        j var1 = this.A(p0);
        OutputStream var2 = n.u(this, var1, p1);
        return var2;
        y5.p(var3);
        return null;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        this.o(p0, p1, p2, p3, p4, p5);
        return;
    }

    public void o0(String p0, long p1) {
        j var1 = this.A(p0);
        n.P(this, var1, p1, r3);
        return;
        y5.p(var2);
        return;
    }

    public j p0(String p0, Uri p1) {
        Context var1 = this.p();
        ContentResolver var2 = var1.getContentResolver();
        Cursor var3 = var2.query(p1, m.g, null, null, null);
        if (var3 != null) {
            boolean var4 = var3.moveToFirst();
            if (var4) {
                String var5 = h1.s(p0);
                o var6 = new o(this, var5, var3);
                j0.a(var3);
                return var6;
            } else {
                o var10 = new o(this, p0);
                j0.a(var3);
                return var10;
                j var11 = new j("query return null");
                throw var11;
                StringBuilder var12 = new StringBuilder("getFileInfo : ");
                Class var13 = var8.getClass();
                String var14 = var13.getSimpleName();
                var12.append(var14);
                var12.append(":");
                String var15 = var8.getMessage();
                var12.append(var15);
                String var16 = var12.toString();
                j var17 = d.a(var16, var8);
                throw var17;
            }
        }
        String var18 = var9.getMessage();
        boolean var19 = TextUtils.isEmpty(var18);
        if (!var19) {
            String var20 = var9.getMessage();
            boolean var21 = var20.contains("FileNotFoundException");
            if (!var21) {
                var9.printStackTrace();
                b var22 = c.h();
                b var23 = var22.f();
                b var24 = var23.b("DOCUMENT FILE EXCEPTION DO NOT CONTAIN FILENOTFOUND");
                b var25 = var24.l(var9);
                var25.h();
            }
        }
        o var26 = new o(this, var8);
        j0.a(var3);
        return var26;
        j0.a(var3);
        throw var7;
    }

    public Uri s0() {
        return this.i;
    }

    public s1 z() {
        i var1 = this.u();
        boolean var2 = i.V(var1);
        if (var2) {
            Context var3 = this.p();
            o0 var4 = this.v();
            s1 var5 = n.k(var3, this, var4, this.i);
            return var5;
        }
        return null;
    }
}
