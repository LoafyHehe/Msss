// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.c0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.c7.i;
import ax.nl.a;
import ax.nl.v;
import ax.nl.x;
import ax.q7.c;
import ax.w6.j;
import ax.x6.a0;
import ax.x6.g1;
import ax.x6.k0;
import ax.x6.s1;
import java.io.InputStream;
import java.util.List;
import java.util.logging.Logger;

public class c0 extends i {

    private static final Logger l;
    private static final String m;
    private static c0$d n;
    private a h;
    private x i;
    private v j;
    private final Object k;

    static {
        Logger var1 = Logger.getLogger("FileManager.PCloudFileHelper");
        c0.l = var1;
        String var2 = StandardCharsets.UTF_8.name();
        c0.m = var2;
        return;
    }

    public c0() {
        super();
        Object var1 = new Object();
        this.k = var1;
        return;
    }

    public static c0$d A0(Context p0) {
        if (c0.n == null) {
            Context var1 = p0.getApplicationContext();
            c0$d var2 = new c0$d(var1);
            c0.n = var2;
        }
        return var2;
    }

    private v B0() {
        if (this.j == null) {
            Context var1 = this.p();
            float var2 = v.s(var1);
            if ((var2 * 1124073472) > 1024) {
            }
            v var3 = new v(1024, 1024);
            this.j = var3;
            return var3;
        }
        return this.j;
    }

    private boolean C0(int p0) {
        if (p0 != 2055) {
            if (p0 != 2001) {
                if (p0 != 2002) {
                    if (p0 != 2009) {
                        if (p0 == 2005) {
                        } else {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    private static void D0(i p0, long p1, long p2) {
        if (p0 != null) {
            p0.a(p1, r2, p2, r4);
        }
        return;
    }

    private static void E0(SharedPreferences$Editor p0, g1 p1, int p2, String p3, String p4, String p5) {
        a var1 = a.a();
        String var2 = var1.b(i.Z0);
        StringBuilder var3 = new StringBuilder("version_");
        var3.append(p2);
        String var4 = var3.toString();
        SharedPreferences$Editor var5 = p0.putInt(var4, 4);
        String var6 = d.c(p2, "token_");
        String var7 = p1.e(var2, p3);
        SharedPreferences$Editor var8 = var5.putString(var6, var7);
        String var9 = d.c(p2, "accountid_");
        String var10 = p1.e(var2, p4);
        SharedPreferences$Editor var11 = var8.putString(var9, var10);
        String var12 = d.c(p2, "email_");
        String var13 = p1.e(var2, p5);
        SharedPreferences$Editor var14 = var11.putString(var12, var13);
        return;
    }

    private void F0(a p0, x p1) {
        this.h = p0;
        this.i = p1;
        return;
        throw var1;
    }

    private static void G0(c p0) {
        if (p0 != null) {
            boolean var1 = p0.isCancelled();
            if (!var1) {
            } else {
                b var2 = new b();
                throw var2;
            }
        }
        return;
    }

    private void H0(j p0, k0 p1, String p2, long p3, Long p4, boolean p5, c p6, i p7) {
        if (!p5) {
            boolean var1 = p0.h();
            b.a(var1);
        }
        this.t0();
        if (p6 != null) {
            boolean var2 = p6.isCancelled();
            if (!var2) {
            } else {
                b.j();
                return;
            }
        }
        if (r2 < 0) {
            this.J0(p0, p1, p2, p4, p5, p6, p7);
            return;
        }
        this.I0(p0, p1, p2, p3, r16, p4, p5, p6, p7);
        return;
    }

    private void I0(j p0, k0 p1, String p2, long p3, Long p4, boolean p5, c p6, i p7) {
        c0$a var1 = new c0$a(this, p6, p1, p3, r7);
        if (p4 != null) {
            long var2 = p4.longValue();
            Date var3 = new Date(var2, p1);
        } else {
            continue;
            a var7 = new a(p7);
            w$a var8 = w.a();
            if (p5) {
                w$a var9 = var8.b(p5);
            }
            String var10 = p0.K();
            String var11 = this.w0(var10);
            String var12 = p0.s();
            w var13 = var8.a();
            h var14 = this.h.e(var11, var12, var1, var3, var7, var13);
            Object var15 = var14.execute();
            if (!p5) {
                if (var15 != null) {
                    String var16 = var15.name();
                    if (var16 != null) {
                        String var17 = var15.name();
                        String var18 = p0.s();
                        boolean var19 = var17.equals(var18);
                        if (var19) {
                        } else {
                            boolean var20 = var15.g();
                            f var21 = new f(var20);
                            throw var21;
                        }
                    }
                }
            }
            return;
            j var22 = this.u0("writeFile", var4);
            throw var22;
            boolean var23 = d.d(var5, b.class);
            if (var23) {
                a var24 = new a(var5);
                throw var24;
            }
            j var25 = this.u0("writeFile", var5);
            throw var25;
        }
        throw var6;
    }

    private void J0(j p0, k0 p1, String p2, Long p3, boolean p4, c p5, i p6) {
        InputStream var1 = p1.b();
        Context var2 = this.p();
        File var3 = a.m(var2, p0);
        StringBuilder var4 = new StringBuilder();
        String var5 = p0.s();
        var4.append(var5);
        long var6 = System.currentTimeMillis();
        var4.append(var6, r6);
        var4.append(".tmp");
        String var7 = var4.toString();
        File var8 = new File(var3, var7);
        j0.f(var1, var8, -1L, r6, p5);
        k var9 = z.f(var8);
        String var10 = var8.getAbsolutePath();
        j var11 = var9.A(var10);
        k0 var12 = var9.x(var11);
        long var13 = var8.length();
        this.I0(p0, var12, p2, var13, r8, p3, p4, p5, p6);
        j0.a(null);
        boolean var14 = var8.exists();
        if (var14) {
            boolean var15 = var8.delete();
        }
        return;
        continue;
        continue;
        continue;
        continue;
        j var30 = this.u0("pcloud upload unknown size", var17);
        throw var30;
        throw var18;
        throw var19;
        j0.a(null);
        if (var8 != null) {
            boolean var33 = var8.exists();
            if (var33) {
                boolean var34 = var8.delete();
            }
        }
        throw var16;
    }

    public static void n0(i p0, long p1, long p2) {
        c0.D0(p0, p1, r2, p2, r4);
        return;
    }

    public static void o0(c p0) {
        c0.G0(p0);
        return;
    }

    public static void p0(c0 p0, a p1, x p2) {
        p0.F0(p1, p2);
        return;
    }

    public static String q0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = c0.y0(p0, p1, p2);
        return var1;
    }

    public static String r0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = c0.x0(p0, p1, p2);
        return var1;
    }

    public static void s0(SharedPreferences$Editor p0, g1 p1, int p2, String p3, String p4, String p5) {
        c0.E0(p0, p1, p2, p3, p4, p5);
        return;
    }

    private void t0() {
        boolean var1 = this.a();
        if (var1) {
            return;
        }
        h var2 = new h("Not connected");
        throw var2;
    }

    private j u0(String p0, Exception p1) {
        if ((p1 instanceof b)) {
            int var1 = p1.a();
            if (var1 != 2003) {
                if (var1 != 1000) {
                    if (var1 == 2007) {
                    } else {
                        boolean var2 = this.C0(var1);
                        if (var2) {
                            t var3 = new t();
                            return var3;
                        }
                        if (var1 == 2008) {
                            s var4 = new s(p1);
                            return var4;
                        }
                        if (var1 == 2006) {
                            k var5 = new k();
                            return var5;
                        }
                        if (var1 == 2004) {
                            f var6 = new f(false);
                            return var6;
                        }
                        if (var1 != 2028) { break; }
                        l var7 = new l(p1);
                        return var7;
                    }
                }
            }
            e var8 = new e(p1);
            return var8;
        }
        if ((p1 instanceof a)) {
            int var9 = p1.a();
            String var10 = u.j("Error (", var9, ")");
            i var11 = new i(var10, p1);
            return var11;
        }
        j var12 = d.b(p0, p1);
        return var12;
    }

    private void v0(j p0, boolean p1) {
        this.t0();
        boolean var1 = p0.h();
        if (var1) {
            String var2 = p0.v();
            String var3 = this.w0(var2);
            boolean var4 = p0.isDirectory();
            if (var4) {
                h var5 = this.h.k(var3, p1);
            } else {
                h var7 = this.h.h(var3);
                Object var8 = var7.execute();
                if (var8 != null) {
                    boolean var9 = var8.booleanValue();
                    if (var9) {
                        return;
                    }
                }
                j var10 = new j("Failed to delete");
                throw var10;
            }
            j var11 = this.u0("deleteFile", var6);
            throw var11;
        }
        e.n();
        return;
    }

    private String w0(String p0) {
        String var1 = URLEncoder.encode(p0, c0.m);
        return var1;
    }

    private static String x0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = d.q("accountid_", p2, p0, null);
        int var2 = i.d("version_", p2, p0, 0);
        if (var2 < 4) {
            return var1;
        }
        int var3 = c0.z0(var2);
        a var4 = a.a();
        String var5 = var4.b(i.Z0);
        String var6 = p1.a(var3, var5, var1);
        return var6;
    }

    private static String y0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = d.q("email_", p2, p0, null);
        int var2 = i.d("version_", p2, p0, 0);
        if (var2 < 4) {
            return var1;
        }
        int var3 = c0.z0(var2);
        a var4 = a.a();
        String var5 = var4.b(i.Z0);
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
        this.t0();
        boolean var1 = h1.a.equals(p0);
        if (var1) {
            e1 var2 = new e1(this, p0);
            return var2;
        }
        String var3 = this.w0(p0);
        h var4 = this.h.m(var3);
        Object var5 = var4.execute();
        long var6 = var5.l();
        String var7 = e1.Z(var6, r3);
        e1 var8 = new e1(this, var7, var5, p0);
        return var8;
        if ((var9 instanceof b)) {
            int var10 = var9.a();
            boolean var11 = this.C0(var10);
            if (var11) {
                String var12 = h1.s(p0);
                j var13 = this.A(var12);
                e1 var14 = new e1(this, var13, p0);
                return var14;
            }
        }
        j var15 = this.u0("getFileInfo", var9);
        throw var15;
    }

    public InputStream B(String p0, String p1, String p2) {
        if (p2 != null) {
            boolean var1 = p2.startsWith("fileid=");
            if (!var1) {
            } else {
                String var2 = p2.substring(7);
            }
        }
        j var3 = this.A(p1);
        if (var3 != null) {
            boolean var4 = var3.h();
            if (!var4) {
                return null;
            }
        }
        String var5 = var3.n();
        if (this.h == null) {
            return null;
        }
        if (var5 != null) {
            boolean var6 = var5.isEmpty();
            if (!var6) {
                char var7 = var5.charAt(0);
                if (var7 != 102) {
                } else {
                    long var8 = e1.X(var5);
                    if (r2 < 0) {
                        return null;
                    }
                    v var9 = this.B0();
                    h var10 = this.h.b(var8, var7, var9, 1);
                    Object var11 = var10.execute();
                    InputStream var12 = var11.O0();
                }
            }
        }
        return var12;
    }

    public boolean C(j p0) {
        return true;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.h();
        if (var1) {
            if (this.h == null) {
                boolean var2 = this.a();
                if (this.h == null) {
                } else {
                }
                StringBuilder var3 = new StringBuilder("FolderApi == null:connected = ");
                var3.append(var2);
                var3.append(":");
                var3.append(false);
                String var4 = var3.toString();
                j var5 = new j(var4);
                d.c(var5);
                throw var5;
            }
            boolean var6 = p0.isDirectory();
            b.c(var6);
            ArrayList var7 = new ArrayList();
            String var8 = p0.v();
            String var9 = this.w0(var8);
            h var10 = this.h.l(var9);
            Object var11 = var10.execute();
            List var12 = var11.b();
            Iterator var13 = var12.iterator();
            boolean var14 = var13.hasNext();
            if (var14) {
                Object var15 = var13.next();
                String var16 = p0.v();
                String var17 = var15.name();
                String var18 = h1.R(var16, var17);
                String var19 = p0.n();
                e1 var20 = new e1(this, var19, var15, var18);
                boolean var21 = var7.add(var20);
                continue;
            } else {
                return var7;
            }
            j var23 = this.u0("listChildren", var22);
            throw var23;
        }
        e.n();
        return null;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        boolean var1 = p0.Y();
        if (var1) {
            StringBuilder var2 = new StringBuilder("fileid=");
            String var3 = p0.n();
            String var4 = Uri.encode(var3);
            var2.append(var4);
            String var5 = var2.toString();
            String var6 = e0.g0(p0, var5);
            return var6;
        }
        return null;
    }

    public void G(j p0) {
        this.v0(p0, true);
        return;
    }

    public InputStream H(j p0, long p1) {
        boolean var1 = p0.h();
        if (var1) {
            this.t0();
            s var2 = p0.W();
            if (var2 != null) {
                m$a var3 = m.b();
                m$a var4 = var3.c(true);
                m$a var5 = var4.d(true);
                m var6 = var5.a();
                String var7 = p0.v();
                String var8 = this.w0(var7);
                h var9 = this.h.f(var8, var6);
                Object var10 = var9.execute();
                if (var10 != null) {
                    URL var11 = var10.a();
                } else {
                    if (0 != 0) {
                        URLConnection var14 = 0.openConnection();
                        if (this.h > 0) {
                            StringBuilder var15 = new StringBuilder("bytes=");
                            var15.append(p1, r9);
                            var15.append("-");
                            String var16 = var15.toString();
                            var14.setRequestProperty("Range", var16);
                        }
                        int var17 = var14.getResponseCode();
                        if (this.h > 0) {
                            if (var17 == 206) {
                            } else {
                                StringBuilder var18 = new StringBuilder("Range request failed: ");
                                var18.append(var17);
                                String var19 = var18.toString();
                                IOException var20 = new IOException(var19);
                                throw var20;
                            }
                        }
                        if (var17 >= 200) {
                            if (var17 < 300) {
                                InputStream var21 = var14.getInputStream();
                                return var21;
                            }
                        }
                        StringBuilder var22 = new StringBuilder("HTTP status: ");
                        var22.append(var17);
                        String var23 = var22.toString();
                        IOException var24 = new IOException(var23);
                        throw var24;
                    }
                    j var25 = new j("No pCloud download URL");
                    throw var25;
                    j var26 = this.u0("getInputStream", var12);
                    throw var26;
                }
                throw var13;
            }
            e.n();
            return null;
        }
        e.n();
        return null;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        if (p2 != null) {
            p2.H();
        }
        int var1 = this.t();
        AtomicBoolean var2 = new AtomicBoolean(false);
        AtomicInteger var3 = new AtomicInteger(0);
        Context var4 = this.p();
        SharedPreferences var5 = var4.getSharedPreferences("PCloudCloudPrefs", 0);
        g1 var6 = new g1(i.Z0);
        String var7 = c0.x0(var5, var6, var1);
        String var8 = c0.y0(var5, var6, var1);
        StringBuilder var9 = new StringBuilder("version_");
        var9.append(var1);
        String var10 = var9.toString();
        int var11 = var5.getInt(var10, 0);
        StringBuilder var12 = new StringBuilder("token_");
        var12.append(var1);
        String var13 = var12.toString();
        String var14 = var5.getString(var13, null);
        if (var11 == 0) {
        } else {
            int var15 = c0.z0(var11);
            a var16 = a.a();
            String var17 = var16.b(i.Z0);
            String var18 = var6.a(var15, var17, var14);
        }
        if (var11 < 4) {
            if (var11 != 0) {
                if (var14 != null) {
                    boolean var19 = v.j(var14, var18);
                    if (var19) { break; }
                } else {
                    SharedPreferences$Editor var20 = var5.edit();
                    c0.E0(var20, var6, var1, var18, var7, var8);
                    var20.apply();
                    StringBuilder var21 = new StringBuilder("apihost_");
                    var21.append(var1);
                    String var22 = var21.toString();
                    String var23 = var5.getString(var22, null);
                    boolean var24 = TextUtils.isEmpty(var18);
                    if (!var24) {
                        boolean var25 = TextUtils.isEmpty(var23);
                        if (!var25) { break; }
                    }
                    a$a var26 = o.a();
                    c var27 = e.c(var18);
                    a$a var28 = var26.b(var27);
                    a$a var29 = var28.c(var23);
                    a var30 = var29.a();
                    h var31 = var30.j();
                    c0$b var32 = new c0$b(this, var30, var1, p1, var2, var3, p2, p0);
                    var31.f0(var32);
                    return;
                    this.F0(null, null);
                    this.g0(p2, false, null);
                    return;
                }
            }
        }
        this.F0(null, null);
        this.g0(p2, false, null);
        return;
    }

    public boolean J() {
        return false;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        this.H0(p0, p1, p2, p3, p4, p4, null, p7, p8);
        return;
    }

    public void L(j p0, j p1, c p2, i p3) {
        boolean var1 = p0.h();
        if (var1) {
            this.t0();
            String var2 = p0.v();
            String var3 = this.w0(var2);
            String var4 = p1.v();
            String var5 = this.w0(var4);
            h var6 = this.h.d(var3, var5, false);
            Object var7 = var6.execute();
            if (var7 != null) {
                if (p3 != null) {
                    long var8 = p0.i();
                    p3.a(var8, var7, var8, var7);
                    return;
                } else {
                    return;
                    j var10 = new j("No copied file");
                    throw var10;
                }
            }
            j var11 = this.u0("copyFile", var9);
            throw var11;
        }
        e.n();
        return;
    }

    public void M(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        boolean var2 = p0.h();
        if (var2) {
            this.t0();
            String var3 = p0.v();
            String var4 = this.w0(var3);
            String var5 = p1.v();
            String var6 = this.w0(var5);
            boolean var7 = p0.isDirectory();
            if (var7) {
                h var8 = this.h.c(var4, var6);
                Object var9 = var8.execute();
                if (var9 != null) {
                } else {
                    j var10 = new j("No moved Folder");
                    throw var10;
                    h var12 = this.h.i(var4, var6);
                    Object var13 = var12.execute();
                    if (var13 == null) { break; }
                }
            }
            return;
            j var14 = new j("No moved file");
            throw var14;
            j var15 = this.u0("moveFile", var11);
            throw var15;
        }
        e.n();
        return;
    }

    public boolean N(j p0) {
        boolean var1 = this.a();
        if (!var1) {
            return false;
        }
        String var2 = p0.v();
        String var3 = this.w0(var2);
        h var4 = this.h.n(var3);
        Object var5 = var4.execute();
        if (var5 == null) {
            return false;
        }
        String var6 = p0.s();
        String var7 = var5.name();
        boolean var8 = var6.equals(var7);
        if (!var8) {
            boolean var9 = var5.delete();
            return false;
        }
        return true;
        return false;
    }

    public boolean O(j p0) {
        boolean var1 = this.a();
        if (!var1) {
            return false;
        }
        boolean var2 = p0.h();
        if (var2) {
            return false;
        }
        String var3 = p0.K();
        String var4 = this.w0(var3);
        String var5 = p0.s();
        h var6 = this.h.a(var4, var5, l.a, w.c);
        Object var7 = var6.execute();
        if (var7 == null) {
            return false;
        }
        String var8 = p0.s();
        String var9 = var7.name();
        boolean var10 = var8.equals(var9);
        if (!var10) {
            boolean var11 = var7.delete();
            return false;
        }
        return true;
        return false;
    }

    public boolean P() {
        return true;
    }

    public void Q(j p0) {
        this.v0(p0, false);
        return;
    }

    public boolean R(j p0, j p1) {
        return true;
    }

    public boolean a() {
        if (this.h != null) {
        } else {
        }
        return false;
        throw var1;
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
        }
        this.t0();
        this.o(p0, p1, p2, p3, p4, p5);
        return;
    }

    public void m0(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        this.H0(p0, p1, p2, p3, p4, p4, 1, p7, p8);
        return;
    }

    public s1 z() {
        this.t0();
        h var1 = this.h.j();
        Object var2 = var1.execute();
        if (var2 != null) {
            long var3 = var2.a();
            long var4 = var2.c();
            s1 var5 = new s1(var3, r3, var4, r5);
            return var5;
        } else {
            j var8 = new j("No pCloud user info");
            throw var8;
            j var9 = this.u0("getStorageSpace", var6);
            throw var9;
        }
        throw var7;
    }
}
