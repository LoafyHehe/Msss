// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.i0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.c7.i;
import ax.h7.a;
import ax.q7.c;
import ax.w6.j;
import ax.x6.a0;
import ax.x6.k0;
import ax.x6.m1;
import ax.x6.o0;
import ax.x6.p1;
import ax.x6.q1;
import ax.x6.r1;
import ax.x6.s1;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.logging.Logger;

public class i0 extends i implements m1 {

    public static final String n;
    private static final Logger o;
    private static i0$b p;
    private h0 h;
    private boolean i;
    private String j;
    r1 k;
    p1 l;
    q1 m;

    static {
        Logger var1 = Logger.getLogger("FileManager.SmbFileHelper");
        i0.o = var1;
        return;
    }

    public i0() {
        super();
        return;
    }

    private String A0() {
        Context var1 = this.p();
        SharedPreferences var2 = var1.getSharedPreferences("SMBPrefs", 0);
        StringBuilder var3 = new StringBuilder("lastResolvedIp_");
        int var4 = this.t();
        var3.append(var4);
        String var5 = var3.toString();
        String var6 = var2.getString(var5, null);
        return var6;
    }

    private static String B0(String p0) {
        int var1 = p0.indexOf("/", 1);
        if (var1 == -1) {
            String var2 = p0.substring(1);
            return var2;
        }
        String var3 = p0.substring(1, var1);
        return var3;
    }

    public static String E0(String p0, String p1) {
        String var1 = l.l(p0, p1);
        return var1;
    }

    private boolean F0() {
        Context var1 = this.p();
        SharedPreferences var2 = var1.getSharedPreferences("SMBPrefs", 0);
        StringBuilder var3 = new StringBuilder("hostConcatDomain_");
        int var4 = this.t();
        var3.append(var4);
        String var5 = var3.toString();
        boolean var6 = var2.getBoolean(var5, false);
        return var6;
    }

    public static boolean G0(String p0) {
        boolean var1 = "/".equals(p0);
        if (var1) {
            return false;
        }
        boolean var2 = p0.startsWith("/");
        if (!var2) {
            return false;
        }
        int var3 = p0.indexOf("/", 1);
        if (var3 < 0) {
            return true;
        }
        return false;
    }

    private void I0(boolean p0) {
        Context var1 = this.p();
        SharedPreferences var2 = var1.getSharedPreferences("SMBPrefs", 0);
        SharedPreferences$Editor var3 = var2.edit();
        StringBuilder var4 = new StringBuilder("hostConcatDomain_");
        int var5 = this.t();
        var4.append(var5);
        String var6 = var4.toString();
        SharedPreferences$Editor var7 = var3.putBoolean(var6, p0);
        var3.apply();
        return;
    }

    private void K0(String p0) {
        Context var1 = this.p();
        SharedPreferences var2 = var1.getSharedPreferences("SMBPrefs", 0);
        SharedPreferences$Editor var3 = var2.edit();
        StringBuilder var4 = new StringBuilder("lastResolvedIp_");
        int var5 = this.t();
        var4.append(var5);
        String var6 = var4.toString();
        SharedPreferences$Editor var7 = var3.putString(var6, p0);
        var3.apply();
        return;
    }

    private boolean M0() {
        if (this.h.a != i0$c.q) {
            if (this.h.a == i0$c.X) {
            } else {
                return false;
            }
        }
        return true;
    }

    private boolean N0() {
        if (this.h.a != i0$c.Y) {
            if (this.h.a == i0$c.X) {
            } else {
                return false;
            }
        }
        return true;
    }

    private void O0(j p0, k0 p1, long p2, Long p3, boolean p4, c p5, i p6) {
        boolean var1 = this.M0();
        if (var1) {
            OutputStream var2 = this.l.h(p0, p4);
        } else {
            OutputStream var5 = this.m.q(p0, p4);
            continue;
            InputStream var6 = p1.b();
            long var7 = j0.c(var6, var2, p2, r5, p5, p6);
            if (var2 != null) {
                var2.close();
                var8.printStackTrace();
            }
            if (var6 != null) {
                var6.close();
            }
            if (p3 != null) {
                long var9 = p3.longValue();
                boolean var10 = this.d(p0, var9, p2);
            }
            return;
            continue;
            continue;
        }
        if ((var4 instanceof z0)) {
            j var15 = p1.a("smb1 writeFile", var4);
            Class var16 = var15.getClass();
            boolean var17 = j.class.equals(var16);
            if (var17) {
            } else {
                throw var15;
            }
        }
        boolean var19 = this.M0();
        if (!var19) {
            Throwable var20 = var4.getCause();
            if ((var20 instanceof f0)) {
                j var21 = q1.g(var4);
                throw var21;
            }
        }
        j var22 = this.t0("smb write file", var4);
        throw var22;
        if (0 != 0) {
            0.close();
            var23.printStackTrace();
        }
        if (0 != 0) {
            0.close();
        }
        throw var3;
    }

    public static int n0(int p0) {
        int var1 = i0.w0(p0);
        return var1;
    }

    public static void o0(i0 p0) {
        p0.u0();
        return;
    }

    public static boolean p0(i0 p0) {
        boolean var1 = p0.F0();
        return var1;
    }

    public static void q0(i0 p0, boolean p1) {
        p0.I0(p1);
        return;
    }

    public static String r0(i0 p0) {
        String var1 = p0.A0();
        return var1;
    }

    public static void s0(i0 p0, String p1) {
        p0.K0(p1);
        return;
    }

    private j t0(String p0, IOException p1) {
        Throwable var1 = p1.getCause();
        if (var1 != null) {
            if ((var1 instanceof TimeoutException)) {
                q var2 = new q(p0, p1);
                return var2;
            }
            Throwable var3 = var1.getCause();
            if (var1 != var3) {
                Throwable var4 = var1.getCause();
                continue;
            }
            continue;
        }
        j var5 = d.b(p0, p1);
        return var5;
    }

    private void u0() {
        if (this.m != null) {
            this.m.l();
        }
        return;
    }

    private static int w0(int p0) {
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

    public static i0$b y0(Context p0) {
        if (i0.p == null) {
            Context var1 = p0.getApplicationContext();
            i0$b var2 = new i0$b(var1);
            i0.p = var2;
        }
        return var2;
    }

    public j A(String p0) {
        r1 var1 = this.x0(p0);
        return var1;
    }

    public InputStream B(String p0, String p1, String p2) {
        InputStream var1 = this.x(p0, p1);
        return var1;
    }

    public boolean C(j p0) {
        return true;
    }

    public h0 C0() {
        return this.h;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.h();
        if (var1) {
            boolean var2 = p0.isDirectory();
            b.c(var2);
            boolean var3 = this.M0();
            if (var3) {
                List var4 = this.l.n(p0);
                return var4;
            }
            List var5 = this.m.w(p0);
            return var5;
        }
        e.n();
        return null;
    }

    public String D0(String p0) {
        String var1 = this.v0();
        String var2 = i0.E0(var1, p0);
        return var2;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        boolean var1 = this.c0(p0);
        if (!var1) {
            return null;
        }
        String var2 = i.T(p0);
        return var2;
    }

    public void G(j p0) {
        b.g("not support delete file recursively");
        return;
    }

    public InputStream H(j p0, long p1) {
        h0 var1 = this.C0();
        if (var1 != null) {
            boolean var2 = this.N0();
            if (!var2) {
                InputStream var3 = this.l.f(p0, p1, r5);
                return var3;
            }
            InputStream var4 = this.m.p(p0, p1, r5);
            return var4;
            boolean var6 = this.M0();
            if (var6) {
                InputStream var7 = this.l.f(var4, p1, r5);
                return var7;
            }
            throw var5;
        }
        h var8 = new h("Not connected to server");
        throw var8;
    }

    public void H0(boolean p0) {
        this.i = p0;
        return;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        Context var1 = this.p();
        int var2 = this.t();
        i0$a var3 = new i0$a(var1, this, p2, var2);
        o var4 = var3.i(new String[0]);
        return;
        var5.printStackTrace();
        if (p2 != null) {
            p2.H();
            String var6 = var5.getMessage();
            p2.W(false, var6);
        }
        return;
    }

    public boolean J() {
        return false;
    }

    public void J0(String p0) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1) {
            String var2 = this.y();
            this.j = var2;
            this.k = null;
            return;
        }
        this.j = p0;
        this.k = null;
        return;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        boolean var1 = p0.h();
        b.a(var1);
        this.O0(p0, p1, p3, r4, p4, null, p7, p8);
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

    public void L0(h0 p0) {
        this.H0(true);
        this.h = p0;
        if (p0.a != i0$c.q) {
            if (p0.a != i0$c.X) { break; }
        }
        this.l.q(p0.c, p0.d);
        if (this.m != null) {
            this.m.F(p0.h, p0.g, p0.i);
        }
        return;
    }

    public void M(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        long var2 = p0.i();
        boolean var3 = this.M0();
        if (var3) {
            this.l.o(p0, p1);
        } else {
            this.m.x(p0, p1);
        }
        if (p3 != null) {
            p3.a(var2, r1, var2, r1);
        }
        return;
    }

    public boolean N(j p0) {
        boolean var1 = this.M0();
        if (var1) {
            boolean var2 = this.l.c(p0);
            return var2;
        }
        boolean var3 = this.m.i(p0);
        return var3;
    }

    public boolean O(j p0) {
        boolean var1 = this.M0();
        if (var1) {
            boolean var2 = this.l.b(p0);
            return var2;
        }
        boolean var3 = this.m.h(p0);
        return var3;
    }

    public boolean P() {
        return false;
    }

    public void Q(j p0) {
        boolean var1 = this.M0();
        if (var1) {
            this.l.d(p0);
            return;
        }
        this.m.k(p0);
        return;
    }

    public boolean R(j p0, j p1) {
        i var1 = p0.G();
        if (var1 == i.R0) {
            i var2 = p1.G();
            if (var2 != i.R0) {
            } else {
                String var3 = p0.K();
                String var4 = p1.K();
                boolean var5 = "/".equals(var3);
                if (!var5) {
                    boolean var6 = "/".equals(var4);
                    if (var6) {
                    } else {
                        String var7 = i0.B0(var3);
                        String var8 = i0.B0(var4);
                        boolean var9 = var7.equals(var8);
                        return var9;
                    }
                }
            }
        }
        return false;
    }

    public void Z(Context p0, o0 p1) {
        super.Z(p0, p1);
        p1 var1 = new p1(this);
        this.l = var1;
        boolean var2 = t.i();
        if (var2) {
            q1 var3 = new q1(this);
            this.m = var3;
        }
        return;
    }

    public boolean a() {
        return this.i;
    }

    public void b() {
        this.H0(false);
        this.u0();
        return;
    }

    public boolean d(j p0, long p1) {
        if (r3 < 0) {
            return false;
        }
        if (!(p0 instanceof r1)) {
            return false;
        }
        boolean var1 = this.M0();
        if (var1) {
            this.l.p(p0, p1, r7);
        } else {
            this.m.E(p0, p1, r7);
            return true;
        }
        var2.printStackTrace();
        return false;
    }

    public boolean d0(j p0) {
        if (p0 == null) {
            return false;
        }
        boolean var1 = h1.F(p0);
        if (var1) {
            return false;
        }
        return true;
    }

    public boolean f0() {
        return false;
    }

    public a h0(String p0, int p1) {
        boolean var1 = this.a();
        if (var1) {
            boolean var2 = this.M0();
            if (!var2) {
                a var3 = this.m.D(p0, p1);
                return var3;
            }
            String var4 = h1.f(p0);
            StringBuilder var5 = new StringBuilder("SMB1 does not support proxy file :");
            var5.append(this.h.a);
            var5.append(",");
            var5.append(var4);
            String var6 = var5.toString();
            b.g(var6);
            t var7 = new t("SMB1 does not support proxy file.");
            throw var7;
        }
        h var8 = new h("Not connected to server");
        throw var8;
    }

    public boolean j0() {
        return false;
    }

    public boolean k0() {
        return false;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        this.o(p0, p1, p2, p3, p4, p5);
        return;
        throw var1;
        continue;
    }

    public void m0(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        this.O0(p0, p1, p3, r5, p4, 1, p7, p8);
        return;
    }

    public String r() {
        return this.j;
    }

    public String v0() {
        return this.h.d;
    }

    public r1 x0(String p0) {
        if (p0 == null) {
            b var1 = c.h();
            b var2 = var1.d("SMBGFI!!!:");
            b var3 = var2.j();
            StringBuilder var4 = new StringBuilder("smbtype:");
            String var5 = this.h.a.name();
            var4.append(var5);
            String var6 = var4.toString();
            b var7 = var3.g(var6);
            var7.h();
        }
        boolean var8 = p0.equals(this.j);
        if (var8) {
            if (this.k != null) {
                return this.k;
            }
        }
        h0 var9 = this.C0();
        if (var9 != null) {
            boolean var10 = this.M0();
            if (var10) {
                r1 var11 = this.l.e(p0);
            } else {
                r1 var12 = this.m.o(p0);
            }
            if (var8) {
                this.k = var12;
            }
            return var12;
        }
        String var13 = h1.f(p0);
        b var14 = c.h();
        b var15 = var14.f();
        b var16 = var15.b("NOT CONNECT CALL GET FILE INFO");
        b var17 = var16.j();
        StringBuilder var18 = new StringBuilder("ext:");
        var18.append(var13);
        String var19 = var18.toString();
        b var20 = var17.g(var19);
        var20.h();
        h var21 = new h("Not connected to server");
        throw var21;
    }

    public s1 z0(j p0) {
        boolean var1 = this.M0();
        if (var1) {
            s1 var2 = this.l.i(p0);
            return var2;
        }
        s1 var3 = this.m.s(p0);
        return var3;
    }
}
