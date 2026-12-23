// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.c7.i;
import ax.ca.m0;
import ax.ca.r2;
import ax.l9.m;
import ax.q7.c;
import ax.x6.a0;
import ax.x6.g1;
import ax.x6.k0;
import ax.x6.s1;
import java.io.InputStream;
import java.util.HashSet;
import java.util.List;
import java.util.logging.Logger;

public class g extends i {

    private static final Logger o;
    static g$a p;
    static final HashSet q;
    private ax.t9.a h;
    private g$b i;
    private c$a j;
    private boolean k;
    private boolean l;
    private String m;
    private boolean n;

    static {
        Logger var1 = Logger.getLogger("FileManager.DropboxFileHelper");
        g.o = var1;
        List var2 = Arrays.asList(var1);
        HashSet var3 = new HashSet(var2);
        g.q = var3;
        return;
    }

    public g() {
        super();
        return;
    }

    public static g$a A0(Context p0) {
        if (g.p == null) {
            Context var1 = p0.getApplicationContext();
            g$a var2 = new g$a(var1);
            g.p = var2;
        }
        return var2;
    }

    private static void B0(Context p0) {
        return;
    }

    private ax.w6.j C0(String p0, ax.l9.j p1, m0 p2) {
        boolean var1 = p2.b();
        if (var1) {
            t var2 = new t(p1);
            return var2;
        }
        boolean var3 = p2.c();
        if (var3) {
            e var4 = new e(p0, p1);
            return var4;
        }
        return null;
    }

    private static m D0() {
        m$b var1 = m.e("FileManager/2.8.3");
        m$b var2 = var1.b(b.e);
        m var3 = var2.a();
        return var3;
    }

    private void E0(boolean p0) {
        if (this.j != null) {
            this.j.W(p0, null);
        }
        return;
    }

    private static boolean K0(Activity p0) {
        g.B0(p0);
        g var1 = g.c(p0);
        String var2 = var1.a(i.V0);
        m var3 = g.D0();
        com.dropbox.core.android.a.b(p0, var2, var3);
        return true;
        b var5 = c.h();
        b var6 = var5.d("Dropbox OAuth Error");
        b var7 = var6.l(var4);
        var7.h();
        return false;
    }

    private void L0(ax.t9.a p0, k0 p1, long p2, Long p3, String p4, boolean p5, c p6, i p7) {
        boolean var1 = p1.a();
        if (var1) {
        } else {
        }
        if (0 < 1) {
            InputStream var2 = p1.b();
            i1 var3 = new i1(var2, 0L, r4, p2, r6, p6, p7);
            f var4 = p0.a();
            t1 var5 = var4.v(p4);
            t1 var6 = var5.e(Boolean.FALSE);
            if (p5) {
                t1 var7 = var6.g(s2.d);
            } else {
                t1 var14 = var6.g(s2.c);
                if (p3 != null) {
                    long var15 = p3.longValue();
                    if (r12 > 0) {
                        long var16 = p3.longValue();
                        Date var17 = new Date(var16, r13);
                        t1 var18 = var6.f(var17);
                    }
                }
                if (var17 >= 0) {
                    Object var19 = var6.c(var3, p2, r6);
                } else {
                    Object var20 = var6.b(var3);
                }
                var3.close();
                return;
                Throwable var21 = var9.getCause();
                if ((var21 instanceof ax.w6.a)) {
                    Throwable var22 = var9.getCause();
                    throw var22;
                }
                ax.w6.j var23 = d.b("dropbox uploadfile", var9);
                throw var23;
                ax.w6.j var24 = this.u0("dropbox uploadfile", var10);
                throw var24;
                ax.w6.j var25 = this.u0("upload", var11);
                throw var25;
                var12.printStackTrace();
                var3.close();
            }
            var13.printStackTrace();
            continue;
            continue;
            var3.close();
            throw var8;
        }
        ax.w6.j var28 = d.b("Maxed out upload attempts to Dropbox", null);
        throw var28;
    }

    private ax.w6.j M0(String p0, ax.l9.j p1, r2 p2) {
        boolean var1 = p2.e();
        if (var1) {
            s var2 = new s(p0, p1);
            return var2;
        }
        boolean var3 = p2.f();
        if (var3) {
            e var4 = new e(p0, p1);
            return var4;
        }
        boolean var5 = p2.d();
        if (var5) {
            o var6 = new o(p0, p1);
            return var6;
        }
        return null;
    }

    public static String n0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = g.y0(p0, p1, p2);
        return var1;
    }

    public static void o0(g p0, boolean p1) {
        p0.E0(p1);
        return;
    }

    public static boolean p0(g p0) {
        return p0.k;
    }

    public static boolean q0(g p0, boolean p1) {
        p0.k = p1;
        return p1;
    }

    public static boolean r0(Activity p0) {
        boolean var1 = g.K0(p0);
        return var1;
    }

    public static String s0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = g.x0(p0, p1, p2);
        return var1;
    }

    private void t0(ax.t9.a p0, k0 p1, long p2, Long p3, String p4, boolean p5, c p6, i p7) {
        if (r0 < 0) {
            b.g("File too small, use upload() instead.");
            return;
        }
        boolean var1 = p1.a();
        if (var1) {
        } else {
        }
        if (0 < 1) {
            if (var1) {
                if (0 > 0) {
                    InputStream var2 = p1.c(0L, r12);
                    i1 var3 = new i1(var2, 0L, r12, p2, r14, p6, p7);
                } else {
                    InputStream var4 = p1.b();
                    i1 var5 = new i1(var4, 0L, r16, p2, r18, p6, p7);
                }
            }
            if (0 == 0) {
                f var6 = p0.a();
                l2 var7 = var6.A();
                Object var8 = var7.f(var5, 4194304L, r2);
                String var9 = var8.a();
                continue;
            }
            a2 var17 = new a2(null, 0L, r12);
            if (r10 > 0) {
                f var18 = p0.a();
                z1 var19 = var18.x(var17);
                Object var20 = var19.f(var5, 4194304L, r2);
                a2 var21 = new a2(null, (0L + 4194304L), r12);
                continue;
            }
            a$a var22 = ax.ca.a.a(p4);
            a$a var23 = var22.b(Boolean.FALSE);
            if (p5) {
                a$a var24 = var23.d(s2.d);
            } else {
                a$a var25 = var23.d(s2.c);
            }
            if (p3 != null) {
                long var26 = p3.longValue();
                if (p2 > 0) {
                    long var27 = p3.longValue();
                    Date var28 = new Date(var27, r2);
                    a$a var29 = var23.c(var28);
                }
            }
            ax.ca.a var30 = var23.a();
            f var31 = p0.a();
            e2 var32 = var31.y(var17, var30);
            Object var33 = var32.f(var5, (p2 - 0L), var4);
            if (var33 != null) {
                long var34 = var33.f();
                if (var31 >= 0) {
                } else {
                    ax.w6.j var35 = new ax.w6.j("The size of the uploaded file is different from the source");
                    throw var35;
                }
            }
            var5.close();
            return;
            Throwable var36 = var11.getCause();
            if ((var36 instanceof ax.w6.a)) {
                Throwable var37 = var11.getCause();
                throw var37;
            }
            ax.w6.j var38 = new ax.w6.j(var11);
            throw var38;
            ax.w6.j var39 = this.u0("chunk_upload", var12);
            throw var39;
            boolean var41 = var13.Y.e();
            if (var41) {
                f2 var42 = var13.Y.d();
                boolean var43 = var42.d();
                if (var43) {
                    f2 var44 = var13.Y.d();
                    g2 var45 = var44.b();
                    long var46 = var45.a();
                    var5.close();
                } else {
                    ax.w6.j var47 = new ax.w6.j(var13);
                    throw var47;
                    boolean var48 = var14.Y.d();
                    if (var48) {
                        g2 var49 = var14.Y.b();
                        long var50 = var49.a();
                        continue;
                    }
                    ax.w6.j var51 = new ax.w6.j(var14);
                    throw var51;
                    var5.close();
                    throw var10;
                    var5.close();
                }
            }
            continue;
        }
        ax.w6.j var52 = d.b("Maxed out upload attempts to Dropbox", null);
        throw var52;
    }

    private ax.w6.j u0(String p0, ax.l9.j p1) {
        if ((p1 instanceof ax.l9.a)) {
            e var1 = new e(p0, p1);
            return var1;
        }
        if ((p1 instanceof d)) {
            int var2 = p1.a();
            if (var2 == 507) {
                s var3 = new s(p0, p1);
                return var3;
            }
        }
        if ((p1 instanceof p)) {
            if (p1.Y != null) {
                boolean var4 = p1.Y.c();
                if (var4) {
                    m0 var5 = p1.Y.b();
                    if (var5 != null) {
                        m0 var6 = p1.Y.b();
                        ax.w6.j var7 = this.C0(p0, p1, var6);
                        if (var7 != null) {
                            return var7;
                        }
                    }
                }
            }
        }
        if ((p1 instanceof v1)) {
            if (p1.Y != null) {
                boolean var8 = p1.Y.d();
                if (var8) {
                    o2 var9 = p1.Y.c();
                    if (var9 != null) {
                        o2 var10 = p1.Y.c();
                        r2 var11 = var10.a();
                        if (var11 != null) {
                            o2 var12 = p1.Y.c();
                            r2 var13 = var12.a();
                            ax.w6.j var14 = this.M0(p0, p1, var13);
                            if (var14 != null) {
                                return var14;
                            }
                        }
                    }
                }
            }
        }
        if ((p1 instanceof w0)) {
            if (p1.Y != null) {
                boolean var15 = p1.Y.n();
                if (var15) {
                    s var16 = new s(p0, p1);
                    return var16;
                }
                boolean var17 = p1.Y.l();
                if (var17) {
                    m0 var18 = p1.Y.j();
                    if (var18 != null) {
                        m0 var19 = p1.Y.j();
                        ax.w6.j var20 = this.C0(p0, p1, var19);
                        if (var20 == null) { break; }
                        return var20;
                    }
                }
                boolean var21 = p1.Y.m();
                if (var21) {
                    r2 var22 = p1.Y.k();
                    if (var22 != null) {
                        r2 var23 = p1.Y.k();
                        ax.w6.j var24 = this.M0(p0, p1, var23);
                        if (var24 != null) {
                            return var24;
                        }
                    }
                }
            }
        }
        if ((p1 instanceof k0)) {
            if (p1.Y != null) {
                boolean var25 = p1.Y.d();
                if (var25) {
                    m0 var26 = p1.Y.c();
                    if (var26 != null) {
                        m0 var27 = p1.Y.c();
                        ax.w6.j var28 = this.C0(p0, p1, var27);
                        if (var28 != null) {
                            return var28;
                        }
                    }
                }
            }
        }
        if ((p1 instanceof i)) {
            if (p1.Y != null) {
                boolean var29 = p1.Y.e();
                if (var29) {
                    m0 var30 = p1.Y.c();
                    if (var30 != null) {
                        m0 var31 = p1.Y.c();
                        ax.w6.j var32 = this.C0(p0, p1, var31);
                        if (var32 == null) { break; }
                        return var32;
                    }
                }
                boolean var33 = p1.Y.f();
                if (var33) {
                    r2 var34 = p1.Y.d();
                    if (var34 != null) {
                        r2 var35 = p1.Y.d();
                        ax.w6.j var36 = this.M0(p0, p1, var35);
                        if (var36 != null) {
                            return var36;
                        }
                    }
                }
            }
        }
        ax.w6.j var37 = d.b(p0, p1);
        return var37;
    }

    public static ax.t9.a v0(String p0) {
        m var1 = g.D0();
        ax.t9.a var2 = new ax.t9.a(var1, p0);
        return var2;
    }

    public static ax.t9.a w0(ax.q9.a p0) {
        m var1 = g.D0();
        ax.t9.a var2 = new ax.t9.a(var1, p0);
        return var2;
    }

    private static String x0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = d.q("app_accountid_", p2, p0, null);
        int var2 = i.d("version_", p2, p0, 0);
        if (var2 < 4) {
            return var1;
        }
        int var3 = g.z0(var2);
        ax.t6.a var4 = ax.t6.a.a();
        String var5 = var4.b(i.V0);
        String var6 = p1.a(var3, var5, var1);
        return var6;
    }

    private static String y0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = d.q("app_email_", p2, p0, null);
        int var2 = i.d("version_", p2, p0, 0);
        if (var2 < 4) {
            return var1;
        }
        int var3 = g.z0(var2);
        ax.t6.a var4 = ax.t6.a.a();
        String var5 = var4.b(i.V0);
        String var6 = p1.a(var3, var5, var1);
        return var6;
    }

    private static int z0(int p0) {
        if (p0 != 3) {
            if (p0 == 4) {
            } else {
                if (p0 == 2) {
                    return 2;
                }
                if (p0 <= 1) {
                    return 0;
                }
                StringBuilder var1 = new StringBuilder("invalid pref version:");
                var1.append(p0);
                String var2 = var1.toString();
                b.g(var2);
                return 0;
            }
        }
        return 3;
    }

    public j A(String p0) {
        boolean var1 = "/".equals(p0);
        if (var1) {
            q var2 = new q(this, "/");
            return var2;
        }
        boolean var3 = this.a();
        if (var3) {
            f var4 = this.h.a();
            p0 var5 = var4.j(p0);
            q var6 = new q(this, var5);
            return var6;
            var7.printStackTrace();
            ax.w6.j var9 = d.b("dropbox getfileinfo", var7);
            throw var9;
            if ((var8 instanceof b0)) {
                boolean var10 = var8.Y.c();
                if (var10) {
                    m0 var11 = var8.Y.b();
                    if (var11 == m0.c) {
                        q var12 = new q(this, var7);
                        return var12;
                    }
                }
            }
            ax.w6.j var13 = this.u0("getFileInfo", var8);
            throw var13;
        }
        b var14 = c.h();
        b var15 = var14.f();
        b var16 = var15.b("NOT CONNECT CALL GET FILE INFO");
        b var17 = var16.j();
        var17.h();
        h var18 = new h("Not connected to server");
        throw var18;
    }

    public InputStream B(String p0, String p1, String p2) {
        if (this.h == null) {
            return null;
        }
        f var1 = this.h.a();
        c0 var2 = var1.l(p1);
        c0 var3 = var2.d(p1.q);
        c0 var4 = var3.e(r1.Y);
        i var5 = var4.c();
        InputStream var6 = var5.b();
        return var6;
        var7.printStackTrace();
        return null;
    }

    public boolean C(j p0) {
        return true;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.h();
        if (var1) {
            boolean var2 = p0.isDirectory();
            b.c(var2);
            boolean var3 = this.a();
            if (var3) {
                boolean var4 = h1.F(p0);
                if (var4) {
                } else {
                    String var6 = p0.v();
                    ArrayList var7 = new ArrayList();
                    f var8 = this.h.a();
                    l0 var9 = var8.n(var6);
                    List var10 = var9.b();
                    if (var10 != null) {
                        Iterator var11 = var10.iterator();
                        boolean var12 = var11.hasNext();
                        if (var12) {
                            Object var13 = var11.next();
                            String var14 = var13.b();
                            if (var14 == null) {
                                String var15 = var13.c();
                                if (var15 != null) { break; }
                                continue;
                            }
                            q var16 = new q(this, var13);
                            boolean var17 = var7.add(var16);
                            continue;
                        }
                    }
                    boolean var18 = var9.c();
                    if (!var18) {
                        return var7;
                    }
                    f var19 = this.h.a();
                    String var20 = var9.a();
                    l0 var21 = var19.p(var20);
                    continue;
                }
                ax.w6.j var22 = this.u0("listChildren", var5);
                throw var22;
            }
            b var23 = c.h();
            b var24 = var23.f();
            b var25 = var24.b("NOT CONNECT CALL LISTCHILDREN");
            b var26 = var25.j();
            var26.h();
            h var27 = new h("Not connected to server");
            throw var27;
        }
        e.n();
        return null;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        String var1 = p0.r();
        boolean var2 = g.q.contains(var1);
        if (var2) {
            String var3 = e0.d0(p0);
            return var3;
        }
        return null;
    }

    public void F0() {
        if (this.k) {
            this.l = true;
        }
        return;
    }

    public void G(j p0) {
        f var1 = this.h.a();
        String var2 = p0.v();
        ax.ca.j var3 = var1.f(var2);
        return;
        b var6 = c.h();
        b var7 = var6.f();
        b var8 = var7.b("Dropbox Delete");
        b var9 = var8.l(var4);
        StringBuilder var10 = new StringBuilder("path:");
        String var11 = p0.v();
        var10.append(var11);
        String var12 = var10.toString();
        b var13 = var9.g(var12);
        var13.h();
        g.m(var4);
        return;
        var5.printStackTrace();
        ax.w6.j var14 = this.u0("deleteFile", var5);
        throw var14;
    }

    public void G0() {
        if (this.k) {
            if (this.l) {
                if (this.i != null) {
                    o$f var1 = this.i.m();
                    boolean var2 = var1.equals(o$f.Y);
                    if (!var2) { break; }
                }
                ax.q9.a var3 = com.dropbox.core.android.a.a();
                if (var3 != null) {
                    Context var4 = this.p();
                    g$b var5 = new g$b(var4, this, this.j, var3);
                    this.i = var5;
                    o var6 = var5.i(new Void[0]);
                } else {
                    this.j.W(false, null);
                }
                this.k = false;
                this.l = false;
                this.j = null;
            }
        }
        return;
    }

    public InputStream H(j p0, long p1) {
        boolean var1 = this.a();
        if (var1) {
            f var2 = this.h.a();
            String var3 = p0.v();
            n var4 = var2.h(var3);
            if (r4 > 0) {
                c var5 = var4.b(p1, r8);
            } else {
                i var9 = var4.c();
                InputStream var10 = var9.b();
                return var10;
                b var11 = l.d("dropbox path problem");
                StringBuilder var12 = new StringBuilder("path:");
                String var13 = p0.v();
                var12.append(var13);
                String var14 = var12.toString();
                b var15 = var11.g(var14);
                var15.h();
                String var16 = var6.getMessage();
                StringBuilder var17 = new StringBuilder("dropbox getInputStream : ");
                var17.append(var16);
                String var18 = var17.toString();
                ax.w6.j var19 = new ax.w6.j(var18, var6);
                throw var19;
                StringBuilder var20 = new StringBuilder("dropbox getinputstream : ");
                String var21 = var7.getMessage();
                var20.append(var21);
                String var22 = var20.toString();
                ax.w6.j var23 = this.u0(var22, var7);
                throw var23;
            }
            StringBuilder var24 = new StringBuilder("dropbox getinputstream : ");
            s var25 = var8.b();
            var24.append(var25);
            var24.append(" ; ");
            String var26 = var8.getMessage();
            var24.append(var26);
            String var27 = var24.toString();
            ax.w6.j var28 = this.u0(var27, var8);
            throw var28;
        }
        h var29 = new h("Not connected : dropbox");
        throw var29;
    }

    public void H0(ax.t9.a p0) {
        if (this.n) {
            boolean var1 = TextUtils.isEmpty(this.m);
            if (!var1) {
                g.o.fine("Use dropbox team space");
                ax.y9.a var2 = ax.y9.a.c(this.m);
                ax.t9.a var3 = p0.d(var2);
                this.h = var3;
                return;
            }
        }
        g.o.fine("Use dropbox user space");
        this.h = p0;
        return;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        if (!this.k) {
            g1 var1 = new g1(i.V0);
            Context var2 = this.p();
            SharedPreferences var3 = var2.getSharedPreferences("DropboxPrefs", 0);
            StringBuilder var4 = new StringBuilder("version_");
            int var5 = this.t();
            var4.append(var5);
            String var6 = var4.toString();
            int var7 = var3.getInt(var6, 0);
            if (var7 == 0) {
                StringBuilder var8 = new StringBuilder("access_token_");
                int var9 = this.t();
                var8.append(var9);
                String var10 = var8.toString();
                String var11 = var3.getString(var10, null);
                StringBuilder var12 = new StringBuilder("credential_");
                int var13 = this.t();
                var12.append(var13);
                String var14 = var12.toString();
                String var15 = var3.getString(var14, null);
            } else {
                int var16 = g.z0(var7);
                ax.t6.a var17 = ax.t6.a.a();
                String var18 = var17.b(i.V0);
                StringBuilder var19 = new StringBuilder("access_token_");
                int var20 = this.t();
                var19.append(var20);
                String var21 = var19.toString();
                String var22 = var3.getString(var21, null);
                String var23 = var1.a(var16, var18, var22);
                int var24 = g.z0(var7);
                ax.t6.a var25 = ax.t6.a.a();
                String var26 = var25.b(i.V0);
                StringBuilder var27 = new StringBuilder("credential_");
                int var28 = this.t();
                var27.append(var28);
                String var29 = var27.toString();
                String var30 = var3.getString(var29, null);
                String var31 = var1.a(var24, var26, var30);
            }
            StringBuilder var32 = new StringBuilder("app_rootspaceid_");
            int var33 = this.t();
            var32.append(var33);
            String var34 = var32.toString();
            String var35 = var3.getString(var34, null);
            StringBuilder var36 = new StringBuilder("app_userootspace_");
            int var37 = this.t();
            var36.append(var37);
            String var38 = var36.toString();
            boolean var39 = var3.getBoolean(var38, false);
            this.I0(var35);
            this.J0(var39);
            if (var31 != null) {
                Object var40 = ax.q9.a.f.i(var31);
            }
            this.j = p2;
            p2.H();
            if (var23 == null) {
                if (0 == 0) {
                    if (p0 == null) {
                        this.E0(false);
                    } else {
                        boolean var41 = g.K0(p0);
                        this.k = var41;
                        if (!var41) {
                            this.E0(false);
                            g$c var42 = new g$c(this, p0, var23, null);
                            o var43 = var42.i(new Void[0]);
                        }
                    }
                }
            }
        }
        return;
    }

    public void I0(String p0) {
        this.m = p0;
        return;
    }

    public boolean J() {
        return false;
    }

    public void J0(boolean p0) {
        this.n = p0;
        return;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        boolean var1 = p0.h();
        b.a(var1);
        String var2 = p0.v();
        if (p0 >= 0) {
            if (p0 == null) {
            } else {
                this.t0(this.h, p1, p3, r4, p4, var2, null, p7, p8);
                return;
            }
        }
        this.L0(this.h, p1, p3, r4, p4, var2, null, p7, p8);
        return;
    }

    public void L(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        long var2 = p0.i();
        f var3 = this.h.a();
        String var4 = p0.v();
        String var5 = p1.v();
        y0 var6 = var3.b(var4, var5);
        if (var6 != null) {
            p0 var7 = var6.a();
            if (var7 != null) {
                if (p3 != null) {
                    p3.a(var2, r1, var2, r1);
                    return;
                } else {
                    return;
                    ax.w6.j var9 = new ax.w6.j("Dropbox copy returns null entry");
                    throw var9;
                }
            }
        }
        ax.w6.j var10 = this.u0("copyFile", var8);
        throw var10;
    }

    public void M(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        long var2 = p0.i();
        f var3 = this.h.a();
        String var4 = p0.v();
        String var5 = p1.v();
        y0 var6 = var3.r(var4, var5);
        if (var6 != null) {
            p0 var7 = var6.a();
            if (var7 != null) {
                if (p3 != null) {
                    p3.a(var2, r1, var2, r1);
                    return;
                } else {
                    return;
                    ax.w6.j var10 = new ax.w6.j("null result");
                    throw var10;
                    d.d("dropbox move", var8);
                    ax.w6.j var11 = new ax.w6.j("moveFile", var8);
                    throw var11;
                }
            }
        }
        ax.w6.j var12 = this.u0("moveFile", var9);
        throw var12;
    }

    public boolean N(j p0) {
        f var1 = this.h.a();
        String var2 = p0.v();
        e var3 = var1.d(var2, false);
        if (var3 != null) {
            x var4 = var3.a();
            if (var4 != null) {
                return true;
            } else {
                return false;
            }
        }
        var5.printStackTrace();
        return false;
    }

    public boolean O(j p0) {
        boolean var1 = this.l(p0);
        return var1;
    }

    public boolean P() {
        return true;
    }

    public void Q(j p0) {
        this.G(p0);
        return;
    }

    public boolean R(j p0, j p1) {
        return true;
    }

    public boolean a() {
        if (this.h != null) {
            return true;
        }
        return false;
    }

    public void b() {
        return;
    }

    public boolean b0() {
        return true;
    }

    public boolean j0() {
        return true;
    }

    public boolean k0() {
        return true;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        if (!p3) {
            this.o(p0, p1, p2, p3, p4, p5);
            return;
        } else {
            String var2 = p0.v();
            boolean var3 = "/".equals(var2);
            if (var3) {
            } else {
                String var5 = p0.v();
                f var6 = this.h.a();
                h1 var7 = var6.t(p1);
                e1$a var8 = e1.a();
                e1$a var9 = var8.d(var5);
                Long var10 = Long.valueOf(1000L, r1);
                e1$a var11 = var9.c(var10);
                e1$a var12 = var11.b(Boolean.TRUE);
                e1 var13 = var12.a();
                h1 var14 = var7.b(var13);
                i1 var15 = var7.a();
                ArrayList var16 = new ArrayList();
                if (var15 != null) {
                    List var17 = var15.a();
                    if (var17 != null) {
                        List var18 = var15.a();
                        Iterator var19 = var18.iterator();
                        boolean var20 = var19.hasNext();
                        if (var20) {
                            Object var21 = var19.next();
                            q0 var22 = var21.a();
                            if (var22 == null) { continue; }
                            boolean var23 = var22.c();
                            if (!var23) { continue; }
                            p0 var24 = var22.b();
                            String var25 = var24.b();
                            if (var25 == null) {
                                String var26 = var24.c();
                                if (var26 != null) { break; }
                                continue;
                            }
                            q var27 = new q(this, var24);
                            boolean var28 = var16.add(var27);
                            continue;
                        }
                    }
                }
                List var29 = e0.k(var16, null, p2, false);
                p4.c0(var29, true);
                return;
            }
            var4.printStackTrace();
            ax.w6.j var30 = this.u0("doSearch", var4);
            throw var30;
        }
        throw var1;
    }

    public void m0(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        String var1 = p0.v();
        if (p0 >= 0) {
            if (p0 != null) { break; }
        }
        this.t0(this.h, p1, p3, r7, p4, var1, 1, p7, p8);
        return;
        this.L0(this.h, p1, p3, r7, p4, var1, 1, p7, p8);
        return;
    }

    public s1 z() {
        b var1 = this.h.b();
        h var2 = var1.b();
        g var3 = var2.a();
        boolean var4 = var3.f();
        if (var4) {
            e var5 = var3.c();
            long var6 = var5.a();
            long var7 = var2.b();
            s1 var8 = new s1(var6, var4, var7, r4);
            return var8;
        } else {
            boolean var10 = var3.g();
            if (var10) {
                ax.ia.j var11 = var3.d();
                long var12 = var11.a();
                ax.ia.j var13 = var3.d();
                long var14 = var13.b();
                s1 var15 = new s1(var12, r3, var14, var3);
                return var15;
            }
            return null;
        }
        ax.w6.j var16 = this.u0("storagespace", var9);
        throw var16;
    }
}
