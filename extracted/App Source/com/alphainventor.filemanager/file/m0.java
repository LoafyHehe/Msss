// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.m0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.q7.o;
import ax.w6.j;
import ax.x6.a0;
import ax.x6.g1;
import ax.x6.k0;
import ax.x6.s1;
import java.io.InputStream;
import java.util.List;
import java.util.logging.Logger;

public class m0 extends i {

    private static final Logger l;
    private static m0$e m;
    private ax.um.i h;
    private boolean i;
    private o j;
    private j k;

    static {
        Logger var1 = Logger.getLogger("FileManager.YandexFileHelper");
        m0.l = var1;
        return;
    }

    public m0() {
        super();
        return;
    }

    public static m0$e A0(Context p0) {
        if (m0.m == null) {
            Context var1 = p0.getApplicationContext();
            m0$e var2 = new m0$e(var1);
            m0.m = var2;
        }
        return var2;
    }

    public static boolean B0(String p0, String p1) {
        if (p1 != null) {
            boolean var1 = p1.equals("0");
            if (!var1) {
                long var2 = System.currentTimeMillis();
                int var3 = Integer.parseInt(p1);
            } else {
            }
        }
        if (p0 != null) {
            if (p0 != null) {
                long var4 = System.currentTimeMillis();
                if (0L >= 0) { break; }
            }
            return true;
        }
        return false;
    }

    private static void C0(ax.c7.i p0, long p1) {
        if (p0 != null) {
            p0.a(p1, r2, p1, r2);
        }
        return;
    }

    private void D0(ax.um.i p0) {
        this.h = p0;
        if (p0 != null) {
        } else {
        }
        this.i = false;
        this.k = null;
        return;
    }

    public static void E0(Activity p0, String p1, b$d p2) {
        String var1 = m0.x0(p0);
        boolean var2 = TextUtils.isEmpty(p1);
        if (!var2) {
            String var3 = d.s(var1, "&login_hint=", p1);
        }
        b var4 = b.D(p0, var3, null, null, null, "https://yxb31d3cb91f694e99bc65b2ed68322b14.oauth.yandex.ru/auth/finish?platform=android", p2);
        var4.show();
        return;
        continue;
        b var7 = ax.jm.c.h();
        b var8 = var7.d("WEBVIEW CREATE");
        b var9 = var8.l(var5);
        var9.h();
        Toast var10 = Toast.makeText(p0, 2131951934, 1);
        var10.show();
        Toast var11 = Toast.makeText(var10, 2131951934, 1);
        var11.show();
        return;
    }

    private static void F0(ax.q7.c p0) {
        if (p0 != null) {
            boolean var1 = p0.isCancelled();
            if (!var1) {
            } else {
                b.j();
            }
        }
        return;
    }

    private void H0(ax.xm.c p0, ax.q7.c p1) {
        if (p0 != null) {
            if (p0 != ax.xm.c.e) {
                c$b var1 = p0.b();
                if (var1 != c$b.q) {
                    String var2 = p0.a();
                    boolean var3 = TextUtils.isEmpty(var2);
                    if (var3) {
                    } else {
                        m0.F0(p1);
                        ax.um.i var4 = this.z0();
                        d var5 = var4.g(p0);
                        boolean var6 = var5.b();
                        if (!var6) {
                            boolean var7 = var5.c();
                            if (var7) {
                            } else {
                                String var8 = var5.a();
                                StringBuilder var9 = new StringBuilder("Yandex operation failed: ");
                                var9.append(var8);
                                String var10 = var9.toString();
                                j var11 = new j(var10);
                                throw var11;
                                Thread.sleep(2000L, var6);
                                continue;
                                Thread var13 = Thread.currentThread();
                                var13.interrupt();
                                y5.p(var12);
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    private void I0(j p0, k0 p1, long p2, boolean p3, ax.q7.c p4, ax.c7.i p5) {
        m0.F0(p4);
        ax.um.i var1 = this.z0();
        String var2 = p0.v();
        ax.xm.c var3 = var1.i(var2, p3);
        ax.um.i var4 = this.z0();
        m0$a var5 = new m0$a(this, p1, p2, r5);
        m0$b var6 = new m0$b(this, p5, p4);
        var4.m(var3, var5, var6);
        return;
        if (p4 != null) {
            boolean var8 = p4.isCancelled();
            if (!var8) {
            } else {
                a var9 = new a(var7);
                throw var9;
            }
        }
        if ((var7 instanceof IOException)) {
            Throwable var10 = var7.getCause();
            if ((var10 instanceof j)) {
                Throwable var11 = var7.getCause();
                throw var11;
            }
        }
        j var12 = this.u0("yandex writeFile", var7);
        throw var12;
    }

    public static String n0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = m0.w0(p0, p1, p2);
        return var1;
    }

    public static Logger o0() {
        return m0.l;
    }

    public static o p0(m0 p0) {
        return p0.j;
    }

    public static o q0(m0 p0, o p1) {
        p0.j = p1;
        return p1;
    }

    public static int r0(int p0) {
        int var1 = m0.y0(p0);
        return var1;
    }

    public static void s0(m0 p0, ax.um.i p1) {
        p0.D0(p1);
        return;
    }

    private static void t0(j p0, ax.q7.c p1) {
        boolean var1 = p0.h();
        if (var1) {
            m0.F0(p1);
            return;
        }
        e.n();
        return;
    }

    private j u0(String p0, Exception p1) {
        if ((p1 instanceof j)) {
            return p1;
        }
        if ((p1 instanceof g)) {
            int var1 = p1.a();
            if (var1 != 401) {
                if (var1 != 409) {
                    if (var1 != 413) {
                        if (var1 != 429) {
                            if (var1 != 500) {
                                if (var1 == 507) { break; }
                                if (var1 == 403) { break; }
                                if (var1 == 404) { break; }
                                switch (var1) { /* cases omitted */ }
                                j var2 = new j(p1);
                                return var2;
                                t var3 = new t(p1);
                                return var3;
                                s var4 = new s(p1);
                                return var4;
                            }
                        }
                        int var5 = p1.a();
                        String var6 = String.valueOf(var5);
                        y var7 = new y(var6, p1);
                        return var7;
                    }
                    d0 var8 = new d0(p1);
                    return var8;
                }
                f var9 = new f(false, p1);
                return var9;
            }
            e var10 = new e(p1);
            return var10;
        }
        j var11 = d.b(p0, p1);
        return var11;
    }

    private void v0(j p0) {
        boolean var1 = p0.h();
        if (var1) {
            ax.um.i var2 = this.z0();
            String var3 = p0.v();
            ax.xm.c var4 = var2.b(var3, false);
            this.H0(var4, null);
            return;
            j var7 = this.u0("yandex deleteFile", var5);
            throw var7;
            g.m(var6);
            return;
        }
        e.n();
        return;
    }

    private static String w0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = d.q("account_name_", p2, p0, null);
        int var2 = ax.a5.i.d("version_", p2, p0, 0);
        if (var2 < 4) {
            return var1;
        }
        int var3 = m0.y0(var2);
        a var4 = a.a();
        String var5 = var4.b(ax.l6.i.Y0);
        String var6 = p1.a(var3, var5, var1);
        return var6;
    }

    private static String x0(Context p0) {
        g var1 = g.c(p0);
        String var2 = var1.a(ax.l6.i.Y0);
        Locale var3 = Locale.getDefault();
        String var4 = var3.getLanguage();
        boolean var5 = "ru".equalsIgnoreCase(var4);
        if (var5) {
            String var6 = e.a("https://oauth.yandex.ru/authorize?response_type=token&client_id=", var2);
            return var6;
        }
        String var7 = e.a("https://oauth.yandex.com/authorize?response_type=token&client_id=", var2);
        return var7;
    }

    private static int y0(int p0) {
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

    private ax.um.i z0() {
        if (this.i) {
            if (this.h != null) {
                return this.h;
            }
        }
        h var1 = new h("Not connected : yandex");
        throw var1;
    }

    public j A(String p0) {
        String var1 = h1.V(p0);
        boolean var2 = h1.a.equals(var1);
        if (var2) {
            if (this.k != null) {
                return this.k;
            }
        }
        ax.um.i var3 = this.z0();
        g$a var4 = new g$a();
        g$a var5 = var4.d(var1);
        g$a var6 = var5.e("S");
        g var7 = var6.a();
        e var8 = var3.h(var7);
        y1 var9 = new y1(this, var8, var1);
        if (var2) {
            this.k = var9;
            return var9;
        } else {
            return var9;
            j var12 = this.u0("yandex getFileInfo", var10);
            throw var12;
        }
        int var13 = var11.a();
        if (var13 == 404) {
            y1 var14 = new y1(this, null, var10);
            return var14;
        }
        j var15 = this.u0("yandex getFileInfo", var11);
        throw var15;
    }

    public InputStream B(String p0, String p1, String p2) {
        if (p2 != null) {
            boolean var1 = p2.startsWith("url=");
            if (!var1) {
            } else {
                String var2 = p2.substring(4);
            }
        }
        ax.um.i var3 = this.z0();
        g$a var4 = new g$a();
        g$a var5 = var4.d(p1);
        g$a var6 = var5.e("S");
        g var7 = var6.a();
        e var8 = var3.h(var7);
        String var9 = var8.h();
        boolean var10 = TextUtils.isEmpty(var9);
        if (var10) {
            return null;
        }
        String var11 = var8.h();
        if (var11 == null) {
            return null;
        }
        ax.um.i var12 = this.z0();
        InputStream var13 = var12.f(var11, 0L, r1);
        return var13;
    }

    public boolean C(j p0) {
        return true;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.h();
        if (var1) {
            boolean var2 = p0.isDirectory();
            b.c(var2);
            ArrayList var3 = new ArrayList();
            ax.um.i var4 = this.z0();
            g$a var5 = new g$a();
            String var6 = p0.v();
            g$a var7 = var5.d(var6);
            Integer var8 = Integer.valueOf(1000);
            g$a var9 = var7.b(var8);
            Integer var10 = Integer.valueOf(0);
            g$a var11 = var9.c(var10);
            g$a var12 = var11.e("S");
            g var13 = var12.a();
            e var14 = var4.h(var13);
            f var15 = var14.i();
            if (var15 == null) {
            } else {
                List var16 = var15.a();
            }
            if (var16 != null) {
                boolean var17 = var16.isEmpty();
                if (var17) {
                } else {
                    Iterator var18 = var16.iterator();
                    boolean var19 = var18.hasNext();
                    if (var19) {
                        Object var20 = var18.next();
                        if (var20 == null) { continue; }
                        b var21 = var20.g();
                        if (var21 == null) { continue; }
                        y1 var22 = new y1(this, var20, null);
                        boolean var23 = var3.add(var22);
                        continue;
                    } else {
                        int var25 = var16.size();
                        int var26 = var15.b();
                        if (var26 > (0 + var25)) { continue; }
                        return var3;
                    }
                }
            }
            j var27 = this.u0("yandex listChildren", var24);
            throw var27;
        }
        e.n();
        return null;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        if ((p0 instanceof y1)) {
            boolean var1 = p0.X();
            if (!var1) {
            } else {
                String var2 = p0.W();
                if (var2 == null) {
                    return null;
                }
                StringBuilder var3 = new StringBuilder("url=");
                String var4 = Uri.encode(var2);
                var3.append(var4);
                String var5 = var3.toString();
                String var6 = e0.g0(p0, var5);
                return var6;
            }
        }
        return null;
    }

    public void G(j p0) {
        this.v0(p0);
        return;
    }

    public void G0(Activity p0, Fragment p1, String p2, int p3, c$a p4) {
        m0$c var1 = new m0$c(this, p0, p2, p3, p1, p4);
        v.Y(var1);
        return;
    }

    public InputStream H(j p0, long p1) {
        boolean var1 = p0.h();
        if (var1) {
            ax.um.i var2 = this.z0();
            String var3 = p0.v();
            InputStream var4 = var2.e(var3, p1, r4);
            return var4;
            j var6 = this.u0("yandex getInputStream", var5);
            throw var6;
        }
        e.n();
        return null;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        if (this.j != null) {
            boolean var1 = this.j.isCancelled();
            if (!var1) {
                boolean var2 = this.j.e();
            } else {
                Context var4 = this.p();
                int var5 = this.t();
                m0$d var6 = new m0$d(var4, p0, p1, this, var5, p2);
                this.j = var6;
                o var7 = var6.i(new Object[0]);
                return;
                continue;
            }
        }
        if (p2 != null) {
            p2.H();
            String var10 = var3.getMessage();
            p2.W(false, var10);
        }
        return;
    }

    public boolean J() {
        return false;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, ax.q7.c p7, ax.c7.i p8) {
        this.I0(p0, p1, p3, r5, null, p7, p8);
        return;
    }

    public void L(j p0, j p1, ax.q7.c p2, ax.c7.i p3) {
        m0.t0(p0, p2);
        ax.um.i var1 = this.z0();
        String var2 = p0.v();
        String var3 = p1.v();
        ax.xm.c var4 = var1.a(var2, var3, false);
        if (var4 != null) {
            String var5 = var4.a();
            if (var5 != null) {
                this.H0(var4, p2);
                long var6 = p0.i();
                m0.C0(p3, var6, var4);
                return;
            } else {
                j var9 = new j("response body null error");
                throw var9;
                j var10 = this.u0("yandex copyFile", var7);
                throw var10;
            }
        }
        throw var8;
    }

    public void M(j p0, j p1, ax.q7.c p2, ax.c7.i p3) {
        m0.t0(p0, p2);
        boolean var1 = p1.h();
        b.a(var1);
        ax.um.i var2 = this.z0();
        String var3 = p0.v();
        String var4 = p1.v();
        ax.xm.c var5 = var2.l(var3, var4, false);
        if (var5 != null) {
            String var6 = var5.a();
            if (var6 != null) {
                this.H0(var5, p2);
                long var7 = p0.i();
                m0.C0(p3, var7, var5);
                return;
            } else {
                j var10 = new j("response body null error");
                throw var10;
                j var11 = this.u0("yandex moveFile", var8);
                throw var11;
            }
        }
        throw var9;
    }

    public boolean N(j p0) {
        boolean var1 = p0.h();
        if (var1) {
            return false;
        }
        ax.um.i var2 = this.z0();
        String var3 = p0.v();
        ax.xm.c var4 = var2.k(var3);
        if (var4 != null) {
            String var5 = var4.a();
            if (var5 != null) {
                return true;
            }
        }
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
        this.v0(p0);
        return;
    }

    public boolean R(j p0, j p1) {
        return true;
    }

    public boolean a() {
        if (this.i) {
            if (this.h != null) {
                return true;
            }
        }
        return false;
    }

    public void b() {
        this.i = false;
        this.k = null;
        return;
    }

    public boolean b0() {
        return true;
    }

    public boolean k0() {
        return true;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, ax.q7.c p5) {
        this.o(p0, p1, p2, p3, p4, p5);
        return;
    }

    public void m0(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, ax.q7.c p7, ax.c7.i p8) {
        this.I0(p0, p1, p3, r5, 1, p7, p8);
        return;
    }

    public s1 z() {
        ax.um.i var1 = this.z0();
        b var2 = var1.c();
        long var3 = var2.a();
        long var4 = var2.b();
        s1 var5 = new s1(var3, r3, var4, r5);
        return var5;
        j var7 = this.u0("yandex getStorageSpace", var6);
        throw var7;
    }
}
