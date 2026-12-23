// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.l0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.c7.i;
import ax.q7.c;
import ax.w6.j;
import ax.x6.a0;
import ax.x6.k0;
import ax.x6.s1;
import java.io.InputStream;
import java.util.List;
import java.util.logging.Logger;

public class l0 extends i {

    private static final Logger u;
    private static l0$c v;
    boolean h;
    String i;
    String j;
    boolean k;
    String l;
    String m;
    ax.km.a n;
    protected ax.q7.o o;
    j p;
    int q;
    private boolean r;
    private Integer s;
    private Boolean t;

    static {
        Logger var1 = Logger.getLogger("FileManager.WebDAVFileHelper");
        l0.u = var1;
        return;
    }

    public l0() {
        super();
        return;
    }

    public static int A0() {
        return 443;
    }

    private static int C0(int p0) {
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

    public static l0$c E0(Context p0) {
        if (l0.v == null) {
            Context var1 = p0.getApplicationContext();
            l0$c var2 = new l0$c(var1);
            l0.v = var2;
        }
        return var2;
    }

    private boolean I0() {
        Context var1 = this.p();
        SharedPreferences var2 = var1.getSharedPreferences("WebDAVPrefs", 0);
        StringBuilder var3 = new StringBuilder("expectcontinue_");
        int var4 = this.t();
        var3.append(var4);
        String var5 = var3.toString();
        boolean var6 = this.z0();
        boolean var7 = var2.getBoolean(var5, var6);
        return var7;
    }

    private static String N0(ax.u6.o p0) {
        String var1 = l0.r0(p0);
        String var2 = p0.f();
        boolean var3 = TextUtils.isEmpty(var2);
        if (!var3) {
            String var4 = p0.f();
            String var5 = h1.V(var4);
            String var6 = l.l(var1, var5);
            return var6;
        }
        return var1;
    }

    public static void O0(Context p0) {
        if (Build$VERSION.SDK_INT < 29) {
            i.a0(p0);
        }
        return;
    }

    private boolean R0(int p0) {
        if (p0 != ServerType.TYPE_COMMON) {
            if (p0 == ServerType.TYPE_NGINX) {
            } else {
                return false;
            }
        }
        return true;
    }

    private void S0(boolean p0) {
        Context var1 = this.p();
        SharedPreferences var2 = var1.getSharedPreferences("WebDAVPrefs", 0);
        SharedPreferences$Editor var3 = var2.edit();
        StringBuilder var4 = new StringBuilder("expectcontinue_");
        int var5 = this.t();
        var4.append(var5);
        String var6 = var4.toString();
        SharedPreferences$Editor var7 = var3.putBoolean(var6, p0);
        var7.apply();
        return;
    }

    private void X0(j p0, k0 p1, String p2, long p3, Long p4, boolean p5, c p6, i p7, boolean p8) {
        boolean var1 = p0.h();
        b.a(var1);
        ax.km.a var2 = this.K0(p3, r6);
        if (var2 == null) {
            ax.km.a var3 = this.y0();
        }
        InputStream var4 = p1.b();
        String var5 = this.L0(p0);
        i1 var6 = new i1(var4, 0L, r4, p3, r6, p6, p7);
        var3.c(var5, var6, p2, p8, p3, r6, p4);
        boolean var7 = this.I0();
        if (var7 != p8) {
            this.S0(p8);
        } else {
            this.r = true;
            return;
        }
        Throwable var10 = var8.getCause();
        if (!(var10 instanceof ax.w6.a)) {
            int var11 = var8.b();
            if (var11 != 408) {
                Throwable var12 = var8.getCause();
                if (!(var12 instanceof SocketTimeoutException)) { break; }
            }
            if (!this.r) {
                this.r = true;
                this.X0(p0, p1, p2, p3, r6, p4, p5, p6, p7, (r11 ^ p8));
                return;
            }
            Throwable var13 = var8.getCause();
            if (var13 != null) {
                Throwable var14 = var8.getCause();
                Throwable var15 = var14.getCause();
                if ((var15 instanceof ax.w6.a)) {
                    Throwable var16 = var8.getCause();
                    Throwable var17 = var16.getCause();
                    throw var17;
                }
            }
            j var18 = this.t0("webdav writeFile", var8);
            throw var18;
        }
        Throwable var19 = var8.getCause();
        throw var19;
    }

    public static int n0(int p0) {
        int var1 = l0.C0(p0);
        return var1;
    }

    public static String o0(ax.u6.o p0) {
        String var1 = l0.r0(p0);
        return var1;
    }

    public static Logger p0() {
        return l0.u;
    }

    public static String q0(ax.u6.o p0) {
        String var1 = l0.N0(p0);
        return var1;
    }

    private static String r0(ax.u6.o p0) {
        boolean var1 = p0.o();
        if (var1) {
            StringBuilder var2 = new StringBuilder("https://");
            String var3 = p0.d();
            var2.append(var3);
            var2.append(":");
            int var4 = p0.h();
            var2.append(var4);
            String var5 = var2.toString();
            return var5;
        }
        StringBuilder var6 = new StringBuilder("http://");
        String var7 = p0.d();
        var6.append(var7);
        var6.append(":");
        int var8 = p0.h();
        var6.append(var8);
        String var9 = var6.toString();
        return var9;
    }

    private int x0(String p0) {
        int var1 = p0.indexOf("://");
        int var2 = p0.indexOf("/", (var1 + var1));
        return var2;
    }

    private boolean z0() {
        if (this.i != null) {
            boolean var1 = this.i.startsWith("https://magentacloud.de");
            if (var1) {
                return false;
            }
        }
        return true;
    }

    public j A(String p0) {
        boolean var1 = p0.equals("/");
        if (var1) {
            if (this.p != null) {
                return this.p;
            }
        }
        ax.km.a var2 = this.y0();
        if (var2 != null) {
            List var3 = this.Q0(var2, p0, 0, false);
            int var4 = var3.size();
            if (var4 == 0) {
                x1 var5 = new x1(this, p0);
                return var5;
            } else {
                if (!this.k) {
                    boolean var7 = this.R0(this.q);
                    if (var7) {
                        Object var8 = var3.get(0);
                        String var9 = var8.k();
                        if (var9 != null) {
                            this.w0(var9, this.j, p0);
                        }
                    }
                    this.k = true;
                }
                Object var10 = var3.get(0);
                x1 var11 = new x1(this, var10);
                if (var1) {
                    this.p = var11;
                }
                return var11;
                h var12 = new h("Not connected : webdav");
                throw var12;
            }
        }
        int var13 = var6.b();
        if (var13 == 404) {
            x1 var14 = new x1(this, p0);
            return var14;
        }
        j var15 = this.t0("webdav getfileinfo", var6);
        throw var15;
    }

    public InputStream B(String p0, String p1, String p2) {
        if (this.q == ServerType.TYPE_NEXTCLOUD) {
            if (p2 != null) {
                boolean var1 = p2.equalsIgnoreCase("haspreview=true");
                if (var1) {
                    String var2 = this.F0();
                    int var3 = this.J0();
                    String var4 = x.p1(var2, var3, p1);
                    if (var4 != null) {
                        InputStream var5 = this.D0(var4, 0L, ServerType.TYPE_NEXTCLOUD);
                    }
                    return var5;
                }
            }
        }
        InputStream var6 = this.x(p0, p1);
        return var6;
    }

    public String B0(String p0) {
        int var1 = this.x0(p0);
        String var2 = p0.substring(0, var1);
        String var3 = p0.substring(var1);
        Uri var4 = Uri.parse(var2);
        Uri$Builder var5 = new Uri$Builder();
        String var6 = var4.getScheme();
        Uri$Builder var7 = var5.scheme(var6);
        String var8 = var4.getEncodedAuthority();
        Uri$Builder var9 = var5.encodedAuthority(var8);
        Uri$Builder var10 = var5.path(var3);
        Uri var11 = var5.build();
        String var12 = var11.toString();
        return var12;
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
            ax.km.a var4 = this.y0();
            if (var4 != null) {
                String var5 = p0.v();
                List var6 = this.Q0(var4, var5, 1, true);
                Iterator var7 = var6.iterator();
                boolean var8 = var7.hasNext();
                if (var8) {
                    Object var9 = var7.next();
                    String var10 = var9.k();
                    String var11 = this.u0(var10);
                    String var12 = p0.v();
                    boolean var13 = var12.equals(var11);
                    if (var13) {
                        continue;
                    }
                    x1 var14 = new x1(this, var9);
                    boolean var15 = var3.add(var14);
                    continue;
                } else {
                    return var3;
                    b var17 = c.h();
                    b var18 = var17.f();
                    b var19 = var18.b("NULL DAV CLIENT!");
                    b var20 = var19.j();
                    StringBuilder var21 = new StringBuilder("connected:");
                    boolean var22 = this.a();
                    var21.append(var22);
                    String var23 = var21.toString();
                    b var24 = var20.g(var23);
                    var24.h();
                    h var25 = new h("No dav client is available");
                    throw var25;
                }
            }
            j var26 = this.t0("webdav listChildren", var16);
            throw var26;
        }
        e.n();
        return null;
    }

    public InputStream D0(String p0, long p1) {
        if (r2 != 0) {
            HashMap var1 = new HashMap();
            StringBuilder var2 = new StringBuilder("bytes=");
            var2.append(p1, r6);
            var2.append("-");
            String var3 = var2.toString();
            Object var4 = var1.put("Range", var3);
        } else {
        }
        ax.km.a var5 = this.y0();
        if (var5 != null) {
            if (0 != 0) {
                InputStream var6 = var5.h(p0, null);
                return var6;
            } else {
                InputStream var8 = var5.a(p0);
                return var8;
            }
            j var9 = this.t0("webdav getinputstream", var7);
            throw var9;
        }
        h var10 = new h("Not connected : webdav");
        throw var10;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        if (this.q == ServerType.TYPE_NEXTCLOUD) {
            boolean var1 = d0.N(p0);
            if (!var1) {
                return null;
            }
            boolean var2 = p0.X();
            if (var2) {
                String var3 = e0.g0(p0, "haspreview=true");
                return var3;
            }
            Context var4 = this.p();
            ax.e7.a var5 = ax.e7.a.e(var4);
            boolean var6 = var5.m();
            if (var6) {
                String var7 = e0.d0(p0);
                return var7;
            }
            return null;
        }
        boolean var8 = this.c0(p0);
        if (!var8) {
            return null;
        }
        String var9 = i.T(p0);
        return var9;
    }

    public String F0() {
        String var1 = x.g1(this.i);
        return var1;
    }

    public void G(j p0) {
        ax.km.a var1 = this.y0();
        String var2 = this.L0(p0);
        var1.delete(var2);
        return;
        Throwable var4 = var3.getCause();
        if ((var4 instanceof ProtocolException)) {
            Throwable var5 = var3.getCause();
            String var6 = var5.getMessage();
            if (var6 != null) {
                Throwable var7 = var3.getCause();
                String var8 = var7.getMessage();
                boolean var9 = var8.contains("HTTP 204");
                if (!var9) {
                    Throwable var10 = var3.getCause();
                    String var11 = var10.getMessage();
                    boolean var12 = var11.contains("HTTP 205");
                    if (!var12) { break; }
                }
                return;
            }
        }
        var3.printStackTrace();
        j var13 = this.t0("webdav deleteRecursively", var3);
        throw var13;
    }

    public String G0(j p0) {
        String var1 = p0.v();
        boolean var2 = p0.isDirectory();
        String var3 = this.H0(var1, var2);
        return var3;
    }

    public InputStream H(j p0, long p1) {
        String var1 = this.L0(p0);
        InputStream var2 = this.D0(var1, p1, r3);
        return var2;
    }

    public String H0(String p0, boolean p1) {
        StringBuilder var1 = new StringBuilder();
        String var2 = d.e(var1, this.l, p0);
        if (p1) {
            String var3 = h1.P(var2);
        }
        String var4 = this.B0(var3);
        return var4;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        if (this.o != null) {
            boolean var1 = this.o.isCancelled();
            if (!var1) {
                boolean var2 = this.o.e();
            } else {
                int var4 = this.t();
                ax.q7.o var5 = this.v0(p0, p1, this, var4, p2);
                ax.q7.o var6 = var5.i(new Object[0]);
                this.o = var5;
                return;
                continue;
            }
        }
        var3.printStackTrace();
        if (p2 != null) {
            p2.H();
            String var9 = var3.getMessage();
            p2.W(false, var9);
        }
        return;
    }

    public boolean J() {
        return false;
    }

    public int J0() {
        if (this.s == null) {
            Context var1 = this.p();
            float var2 = v.s(var1);
            Integer var3 = Integer.valueOf((var2 * 1124073472));
            this.s = var3;
        }
        int var4 = var3.intValue();
        return var4;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        boolean var1 = this.I0();
        this.X0(p0, p1, p2, p3, r5, p4, p6, p7, p8, var1);
        return;
    }

    public ax.km.a K0(long p0) {
        return null;
    }

    public void L(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        long var2 = p0.i();
        ax.km.a var3 = this.y0();
        if (this.m == null) {
            String var4 = this.L0(p0);
            String var5 = this.L0(p1);
            long var6 = p0.j();
            var3.d(var4, var5, var6, r6, 0);
        } else {
            String var8 = this.L0(p0);
            String var9 = this.G0(p1);
            long var10 = p0.j();
            var3.d(var8, var9, var10, r6, 0);
            if (p3 != null) {
                p3.a(var2, r1, var2, r1);
            }
            return;
        }
        j var11 = this.t0("webdav copyFile", var7);
        throw var11;
    }

    public String L0(j p0) {
        String var1 = p0.v();
        boolean var2 = p0.isDirectory();
        String var3 = this.M0(var1, var2);
        return var3;
    }

    public void M(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        long var2 = p0.i();
        ax.km.a var3 = this.y0();
        if (this.m == null) {
            String var4 = this.L0(p0);
            String var5 = p1.v();
            boolean var6 = p0.isDirectory();
            String var7 = this.M0(var5, var6);
            var3.e(var4, var7, false);
        } else {
            String var9 = this.L0(p0);
            String var10 = p1.v();
            boolean var11 = p0.isDirectory();
            String var12 = this.H0(var10, var11);
            var3.e(var9, var12, false);
            if (p3 != null) {
                p3.a(var2, r1, var2, r1);
            }
            return;
        }
        j var13 = this.t0("webdav moveFile", var8);
        throw var13;
    }

    public String M0(String p0, boolean p1) {
        StringBuilder var1 = new StringBuilder();
        String var2 = d.e(var1, this.i, p0);
        if (p1) {
            String var3 = h1.P(var2);
        }
        String var4 = this.B0(var3);
        return var4;
    }

    public boolean N(j p0) {
        ax.km.a var1 = this.y0();
        String var2 = p0.v();
        String var3 = this.M0(var2, true);
        var1.k(var3);
        return true;
        var4.printStackTrace();
        return false;
    }

    public boolean O(j p0) {
        boolean var1 = this.l(p0);
        return var1;
    }

    public boolean P() {
        return true;
    }

    public boolean P0() {
        if (this.i == null) {
            return false;
        }
        if (this.t == null) {
            boolean var1 = this.i.startsWith("https://webdav.pcloud.com");
            if (!var1) {
                boolean var2 = this.i.startsWith("https://ewebdav.pcloud.com");
                if (!var2) { break; }
            }
            Boolean var3 = Boolean.valueOf(true);
            this.t = var3;
        }
        boolean var4 = var3.booleanValue();
        return var4;
    }

    public void Q(j p0) {
        this.G(p0);
        return;
    }

    public List Q0(ax.km.a p0, String p1, int p2, boolean p3) {
        if (p2 == 0) {
            boolean var1 = this.P0();
            if (var1) {
                boolean var2 = "/".equals(p1);
                if (!var2) {
                    ArrayList var3 = new ArrayList();
                    String var4 = h1.s(p1);
                    String var5 = this.M0(var4, p3);
                    List var6 = p0.f(var5, 1);
                    if (var6 != null) {
                        Iterator var7 = var6.iterator();
                        boolean var8 = var7.hasNext();
                        if (var8) {
                            Object var9 = var7.next();
                            String var10 = var9.k();
                            if (var10 == null) { continue; }
                            String var11 = var9.k();
                            String var12 = this.u0(var11);
                            if (var12 == null) { continue; }
                            boolean var13 = var12.equals(p1);
                            if (!var13) { continue; }
                            boolean var14 = var3.add(var9);
                            continue;
                            var15.printStackTrace();
                            continue;
                        }
                    }
                    return var3;
                }
            }
        }
        String var16 = this.M0(p1, p3);
        List var17 = p0.f(var16, p2);
        return var17;
    }

    public boolean R(j p0, j p1) {
        return true;
    }

    public void T0(boolean p0) {
        this.h = p0;
        return;
    }

    public void U0(ax.km.a p0) {
        this.T0(true);
        this.n = p0;
        return;
    }

    public void V0(int p0) {
        this.q = p0;
        return;
    }

    public void W0(String p0, String p1) {
        this.i = p0;
        this.j = p1;
        return;
    }

    public boolean a() {
        return this.h;
    }

    public void b() {
        return;
    }

    public boolean b0() {
        if (this.q == ServerType.TYPE_NEXTCLOUD) {
            return true;
        }
        return false;
    }

    public boolean f0() {
        return false;
    }

    public boolean l(j p0) {
        boolean var1 = super.l(p0);
        return var1;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        this.o(p0, p1, p2, p3, p4, p5);
        return;
    }

    public void s0() {
        Context var1 = this.p();
        SharedPreferences var2 = var1.getSharedPreferences("WebDAVPrefs", 0);
        SharedPreferences$Editor var3 = var2.edit();
        StringBuilder var4 = new StringBuilder("expectcontinue_");
        int var5 = this.t();
        var4.append(var5);
        String var6 = var4.toString();
        SharedPreferences$Editor var7 = var3.remove(var6);
        var7.apply();
        this.r = false;
        return;
    }

    public j t0(String p0, ax.lm.a p1) {
        int var1 = p1.b();
        if (var1 != 0) {
            if (var1 != 413) {
                if (var1 != 507) {
                    switch (var1) { /* cases omitted */ }
                    j var2 = new j(p1);
                    return var2;
                    t var3 = new t(p1);
                    return var3;
                    e var4 = new e(p1);
                    return var4;
                }
                s var5 = new s(p1);
                return var5;
            }
            d0 var6 = new d0(p1);
            return var6;
        }
        j var7 = d.b(p0, p1);
        return var7;
    }

    public String u0(String p0) {
        URI var1 = new URI(p0);
        String var2 = var1.getPath();
        Uri var3 = Uri.parse(p0);
        String var4 = var3.getPath();
        if (var2 != null) {
            if (this.m != null) {
                boolean var5 = var2.startsWith(this.m);
                if (var5) {
                    int var6 = this.m.length();
                    String var7 = var2.substring(var6);
                } else {
                    b var8 = c.q("WEBDAV PATH ERROR 1");
                    StringBuilder var9 = l.m("url:", p0, ",prefix:");
                    var9.append(this.j);
                    var9.append(",rawPath:");
                    var9.append(var2);
                    String var10 = var9.toString();
                    b var11 = var8.g(var10);
                    ax.c1.a.m("Unknown URL");
                    return null;
                    boolean var12 = TextUtils.isEmpty(this.j);
                    if (!var12) {
                        boolean var13 = var2.startsWith(this.j);
                        if (var13) {
                            int var14 = this.j.length();
                            String var15 = var2.substring(var14);
                        } else {
                            b var16 = c.q("WEBDAV PATH ERROR 2");
                            StringBuilder var17 = l.m("url:", p0, ",prefix:");
                            var17.append(this.j);
                            var17.append(",rawPath:");
                            var17.append(var2);
                            String var18 = var17.toString();
                            b var19 = var16.g(var18);
                            ax.c1.a.m("Unknown URL");
                            return null;
                        }
                    }
                }
            }
            String var20 = h1.V(var7);
            return var20;
        }
        b var21 = l.d("WEBDAV PATH NULL");
        StringBuilder var22 = l.m("url:", p0, ",prefix:");
        var22.append(this.i);
        var22.append(",");
        var22.append(this.j);
        String var23 = var22.toString();
        b var24 = var21.g(var23);
        j var25 = new j();
        throw var25;
    }

    public ax.q7.o v0(Activity p0, Fragment p1, l0 p2, int p3, c$a p4) {
        Context var1 = this.p();
        int var2 = this.t();
        l0$b var3 = new l0$b(var1, this, var2, p4);
        return var3;
    }

    public void w0(String p0, String p1, String p2) {
        URI var1 = new URI(p0);
        String var2 = var1.getPath();
        Uri var3 = Uri.parse(p0);
        String var4 = var3.getPath();
        if (var2 == null) {
            b var5 = l.d("WEBDAV PATH NULL DETCT PROXY");
            StringBuilder var6 = l.m("url:", p0, ",prefix:");
            var6.append(this.i);
            var6.append(",");
            var6.append(this.j);
            String var7 = var6.toString();
            b var8 = var5.g(var7);
            return;
        }
        int var9 = var2.lastIndexOf(p2);
        if (var9 < 0) {
        } else {
            if (p1 != null) {
                boolean var10 = var2.startsWith(p1);
                if (var10) {
                } else {
                    String var11 = var2.substring(0, var9);
                    boolean var12 = TextUtils.isEmpty(var11);
                    if (var12) {
                        boolean var13 = TextUtils.isEmpty(p1);
                        if (var13) {
                            l0.u.fine("case 1");
                            this.m = null;
                        } else {
                            l0.u.fine("case 2");
                            this.m = "";
                            boolean var14 = var11.equals(p1);
                            if (var14) {
                                l0.u.fine("case 3");
                                this.m = null;
                            } else {
                                l0.u.fine("case 4");
                                this.m = var11;
                            }
                        }
                    }
                    if (this.m != null) {
                        StringBuilder var15 = l.m("WebDAV proxy detected : ", p1, " -> ");
                        var15.append(this.m);
                        String var16 = var15.toString();
                        l0.u.fine(var16);
                        boolean var17 = TextUtils.isEmpty(this.j);
                        if (!var17) {
                            int var18 = this.i.lastIndexOf(this.j);
                            String var19 = this.i.substring(0, var18);
                            StringBuilder var20 = new StringBuilder(var19);
                            var20.append(this.m);
                            String var21 = var20.toString();
                            this.l = var21;
                        } else {
                            StringBuilder var22 = g.c(this.i);
                            var22.append(this.m);
                            String var23 = var22.toString();
                            this.l = var23;
                        }
                    }
                }
            }
        }
        return;
    }

    public ax.km.a y0() {
        return this.n;
    }

    public s1 z() {
        if (this.q == ServerType.TYPE_NEXTCLOUD) {
            ax.km.a var1 = this.y0();
            if (var1 != null) {
                String var2 = this.F0();
                s1 var3 = x.l1(var1, var2);
                return var3;
            }
            h var4 = new h("Not connected : webdav");
            throw var4;
        }
        return null;
    }
}
