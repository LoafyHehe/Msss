// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import ax.c7.h;
import ax.h7.a;
import ax.q7.c;
import ax.x6.a0;
import ax.x6.k0;
import ax.x6.o0;
import ax.x6.s1;
import java.io.InputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

public abstract class i implements c {

    private static boolean g = false;
    private Context a;
    private o0 b;
    private Set c;
    private Set d;
    private final Object e;
    private ReentrantLock f;

    public i() {
        super();
        HashSet var1 = new HashSet();
        Set var2 = DesugarCollections.synchronizedSet(var1);
        this.c = var2;
        HashSet var3 = new HashSet();
        Set var4 = DesugarCollections.synchronizedSet(var3);
        this.d = var4;
        Object var5 = new Object();
        this.e = var5;
        ReentrantLock var6 = new ReentrantLock();
        this.f = var6;
        return;
    }

    private InputStream S(String p0) {
        j var1 = this.A(p0);
        File var2 = var1.Q();
        boolean var3 = e0.L(var2, var1);
        if (var3) {
            t var4 = t.b();
            var4.e(var2);
        } else {
            boolean var6 = this.d.add(p0);
            InputStream var7 = this.H(var1, 0L, r3);
            long var8 = var1.i();
            i$b var9 = new i$b(this, p0);
            j0.f(var7, var2, var8, r4, var9);
            t var10 = t.b();
            var10.c(var2);
            t var11 = t.b();
            var11.a();
            boolean var12 = this.d.remove(p0);
            FileInputStream var13 = new FileInputStream(var2);
            return var13;
            boolean var15 = this.d.remove(var13);
            throw var14;
        }
        var5.printStackTrace();
        return null;
    }

    public static String T(j p0) {
        String var1 = e0.d0(p0);
        return var1;
    }

    private Bitmap U(MediaDataSource p0) {
        Bitmap var1 = v.h(p0, 512);
        if (var1 == null) {
        }
        return null;
    }

    public static void a0(Context p0) {
        if (i.g) {
        } else {
            if (p0 != null) {
                boolean var1 = v.h0(p0);
                if (var1) {
                    i.g = true;
                }
            }
        }
        return;
    }

    public static Set e(i p0) {
        return p0.d;
    }

    public static boolean k(Collection p0, j p1) {
        Iterator var1 = p0.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            String var4 = p1.v();
            String var5 = var3.v();
            boolean var6 = var4.equals(var5);
            if (!var6) { continue; }
            return true;
        }
        return false;
    }

    public Bitmap V(MediaMetadataRetriever p0) {
        Bitmap var1 = v.i(p0, 512);
        return var1;
    }

    public Bitmap W(j p0, c p1) {
        String var1 = p0.v();
        boolean var2 = this.d.add(var1);
        i$a var3 = new i$a(this, var1, p1);
        MediaDataSource var4 = this.w(p0, var3);
        Bitmap var5 = this.U(var4);
        if (var5 == null) {
            boolean var6 = var3.isCancelled();
            if (!var6) {
            } else {
                a var7 = new a();
                throw var7;
            }
        }
        boolean var9 = this.d.remove(var1);
        return var5;
        boolean var10 = this.d.remove(var1);
        throw var8;
        boolean var11 = this.d.remove(var1);
        return null;
    }

    public Bitmap X(String p0) {
        j var1 = this.A(p0);
        Bitmap var2 = this.W(var1, null);
        return var2;
        return null;
    }

    public boolean Y() {
        return false;
    }

    public void Z(Context p0, o0 p1) {
        this.a = p0;
        this.b = p1;
        return;
    }

    public boolean b0() {
        return false;
    }

    public boolean c0(j p0) {
        c0 var1 = p0.x();
        if (c0.n0 == var1) {
            String var2 = p0.r();
            boolean var3 = d0.V(var2);
            if (var3) {
                boolean var4 = "dng".equals(var2);
                if (var4) {
                    return true;
                }
                String var5 = e0.d0(p0);
                Context var6 = this.p();
                File var7 = d.p(var6, var5);
                if (var7 != null) {
                    return true;
                }
                return false;
            }
            return true;
        }
        if (c0.Z == var1) {
            boolean var8 = t.q0();
            if (var8) {
                return true;
            }
        }
        return false;
    }

    public boolean d0(j p0) {
        return true;
    }

    public List e0(j p0) {
        List var1 = this.D(p0, i$f.q);
        return var1;
    }

    public void f(String p0) {
        boolean var1 = this.d.remove(p0);
        return;
    }

    public boolean f0() {
        return false;
    }

    public void g() {
        this.c.clear();
        return;
    }

    public void g0(c$a p0, boolean p1, Object p2) {
        if (p0 == null) {
            return;
        }
        i$c var1 = new i$c(this, p0, p1, p2);
        this.i0(var1);
        return;
    }

    public void h(c$a p0) {
        this.I(null, null, p0);
        return;
    }

    public a h0(String p0, int p1) {
        b.g("Proxy file is not supported");
        t var1 = new t("Proxy file is not supported");
        throw var1;
    }

    public void i() {
        this.f.lock();
        return;
    }

    public void i0(Runnable p0) {
        v.b0(p0);
        return;
    }

    public void j() {
        this.f.unlock();
        return;
    }

    public boolean j0() {
        return false;
    }

    public boolean k0() {
        return false;
    }

    public boolean l(j p0) {
        boolean var1 = p0.h();
        if (var1) {
            return false;
        }
        k0 var2 = j0.e(new byte[0]);
        String var3 = p0.m();
        this.K(p0, var2, var3, 0L, r7, null, false, 1, null, 0);
        return true;
        continue;
        var4.printStackTrace();
        return false;
    }

    public boolean l0() {
        return true;
    }

    public abstract void m(j p0, String p1, boolean p2, boolean p3, h p4, c p5);

    public void m0(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, ax.c7.i p8) {
        b.f();
        j var1 = new j("Not supported");
        throw var1;
    }

    public void n(j p0) {
        b var1 = l.d("FILL FILE SIZE");
        StringBuilder var2 = new StringBuilder("Loation:");
        ax.l6.i var3 = p0.G();
        String var4 = var3.A();
        var2.append(var4);
        String var5 = var2.toString();
        b var6 = var1.g(var5);
        var6.h();
        j var7 = new j("Not supported");
        throw var7;
    }

    public void o(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        Stack var1 = new Stack();
        Object var2 = var1.push(p0);
        boolean var3 = var1.isEmpty();
        if (!var3) {
            Object var4 = var1.pop();
            if (p5 != null) {
                boolean var5 = p5.isCancelled();
                if (var5) {
                } else {
                    ax.l6.i var6 = var4.G();
                    boolean var7 = ax.l6.i.z0(var6, var4);
                    if (var7) {
                        b var8 = b.k();
                        List var9 = var8.g(var4);
                        if (var9 != null) { break; }
                        List var10 = this.e0(var4);
                        b var11 = b.k();
                        var11.m(var4, var10);
                    } else {
                        List var13 = this.e0(var4);
                        if (var13 == null) {
                        } else {
                            u var14 = u.c("Search");
                            List var15 = u.g(var13, var14);
                            boolean var16 = e0.U(var4);
                            List var17 = e0.k(var15, p1, p2, var16);
                            if (p3) {
                                List var18 = e0.k(var15, null, p2, var16);
                                Iterator var19 = var18.iterator();
                                boolean var20 = var19.hasNext();
                                if (!var20) { break; }
                                Object var21 = var19.next();
                                boolean var22 = var21.isDirectory();
                                if (!var22) { continue; }
                                boolean var23 = d0.n2(var4);
                                if (var23) { continue; }
                                Object var24 = var1.push(var21);
                                continue;
                            }
                            boolean var25 = var1.isEmpty();
                            if (var17 != null) {
                                boolean var26 = var17.isEmpty();
                                if (!var26) { break; }
                            }
                            if (!var25) { continue; }
                            p4.c0(var17, var25);
                            continue;
                            var12.printStackTrace();
                            continue;
                        }
                    }
                }
            }
        }
        return;
    }

    public Context p() {
        return this.a;
    }

    public long q() {
        boolean var1 = this.b0();
        if (var1) {
            s1 var2 = this.z();
            if (var2 != null) {
                if (r5 != 0) {
                    if (r2 >= 0) {
                        return var2.d;
                    }
                }
            }
        }
        return -1L;
    }

    public String r() {
        String var1 = this.b.e();
        return var1;
    }

    public k0 s(j p0) {
        i$e var1 = new i$e(this, p0);
        return var1;
    }

    public int t() {
        int var1 = this.b.b();
        return var1;
    }

    public ax.l6.i u() {
        ax.l6.i var1 = this.b.d();
        return var1;
    }

    public o0 v() {
        return this.b;
    }

    public MediaDataSource w(j p0, c p1) {
        boolean var1 = t.w1();
        j1 var2 = new j1(this, p0, p1);
        return var2;
    }

    public InputStream x(String p0, String p1) {
        boolean var1 = this.a();
        if (!var1) {
            return null;
        }
        boolean var2 = this.c.contains(p1);
        if (var2) {
            return null;
        }
        String var3 = h1.h(p1);
        c0 var4 = d0.i(var3);
        String var5 = h1.k(p1);
        if (var4 == c0.n0) {
            boolean var6 = d0.Z(var5);
            if (var6) {
                Context var7 = this.p();
                float var8 = v.s(var7);
                InputStream var9 = this.S(p1);
                InputStream var10 = c.e(var9, (var8 * 1124073472));
                if (var10 != null) { break; }
                InputStream var11 = b.n();
            } else {
                InputStream var12 = this.S(p1);
                if (var4 == c0.Z) {
                    boolean var13 = t.q0();
                    if (var13) {
                        Bitmap var14 = this.X(p1);
                        if (var14 != null) {
                            ByteArrayOutputStream var15 = new ByteArrayOutputStream(32768);
                            boolean var16 = var14.compress(Bitmap$CompressFormat.PNG, 0, var15);
                            byte[] var17 = var15.toByteArray();
                            ByteArrayInputStream var18 = new ByteArrayInputStream(var17);
                        } else {
                            String var19 = x.g(var5, "");
                            boolean var20 = d0.M(var19);
                            if (var20) { continue; }
                            boolean var21 = d0.b0(var19);
                            if (var21) {
                                continue;
                            }
                            b.f();
                            continue;
                        }
                    }
                }
            }
        }
        if (var10 == null) {
            boolean var22 = this.c.add(p1);
        }
        return var10;
        return null;
    }

    public String y() {
        String var1 = this.b.e();
        return var1;
    }

    public s1 z() {
        return null;
    }
}
