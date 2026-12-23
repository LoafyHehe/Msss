// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.q7.c;
import ax.ts.e;
import ax.w6.j;
import ax.x6.a0;
import ax.x6.k0;
import ax.x6.m1;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.logging.Logger;

public class l extends i implements m1 {

    private static final Logger u;
    static l$g v;
    private SimpleDateFormat h;
    private l$d i;
    private e j;
    private final Object k;
    private l$e l;
    private String m;
    private String n;
    private String o;
    private String p;
    private boolean q;
    private boolean r;
    private int s;
    private boolean t;

    static {
        Logger var1 = Logger.getLogger("FileManager.FtpFileHelper");
        l.u = var1;
        return;
    }

    public l() {
        super();
        Object var1 = new Object();
        this.k = var1;
        this.t = false;
        return;
    }

    public static int A0() {
        return 21;
    }

    private static int B0(int p0) {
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

    private ax.ts.i C0(String p0) {
        boolean var1 = "/".equals(p0);
        if (var1) {
            return null;
        }
        String var2 = h1.h(p0);
        String var3 = h1.s(p0);
        int var4 = this.u0(this.j, var3);
        boolean var5 = q.c(var4);
        if (!var5) {
            if (var4 == 550) {
                return null;
            }
            int var6 = this.j.R();
            g.g(var6, "ChangeWorkingDirectory Error :");
            return null;
        }
        l$a var7 = new l$a(this, var2);
        ax.ts.i[] var8 = this.j.l1(null, var7);
        if (var8.length == 0) {
            return null;
        }
        return var8[0];
        b var10 = c.h();
        b var11 = var10.f();
        b var12 = var11.d("FTP ILLEGALSTATE");
        b var13 = var12.l(var9);
        StringBuilder var14 = new StringBuilder("mode: ");
        int var15 = this.j.K0();
        var14.append(var15);
        String var16 = var14.toString();
        b var17 = var13.g(var16);
        var17.h();
        String var18 = var9.getMessage();
        e.f(var18, "IllegalState : ");
        return null;
    }

    private String D0(long p0) {
        if (this.h == null) {
            SimpleDateFormat var1 = new SimpleDateFormat("yyyyMMddHHmmss", Locale.US);
            this.h = var1;
            TimeZone var2 = DesugarTimeZone.getTimeZone("UTC");
            var1.setTimeZone(var2);
        }
        Date var3 = new Date(p0, r5);
        String var4 = this.h.format(var3);
        return var4;
    }

    public static l$g E0(Context p0) {
        if (l.v == null) {
            Context var1 = p0.getApplicationContext();
            l$g var2 = new l$g(var1);
            l.v = var2;
        }
        return var2;
    }

    public static void F0(Context p0) {
        boolean var1 = l.L0();
        if (var1) {
            i.a0(p0);
        }
        return;
    }

    private boolean H0(int p0) {
        boolean var1 = q.a(p0);
        if (!var1) {
            boolean var2 = q.b(p0);
            if (var2) {
            } else {
                return false;
            }
        }
        return true;
    }

    public static boolean I0(int p0) {
        if (p0 >= 100000000) {
            return true;
        }
        return false;
    }

    private static boolean L0() {
        if (Build$VERSION.SDK_INT <= 28) {
            return false;
        }
        return true;
    }

    public static ax.ts.i M0(String p0, String p1) {
        char var1 = p0.charAt(0);
        if (var1 != 32) {
            String var2 = p0.toLowerCase(Locale.ROOT);
            boolean var3 = p0.startsWith("250-modify");
            if (var3) {
                String var4 = p0.substring(4);
                ax.ts.i var5 = g.g(var4);
                return var5;
            }
            boolean var6 = var2.startsWith("250 end");
            if (var6) {
                return null;
            }
            int var7 = p0.length();
            if (var7 >= 2) {
                boolean var8 = p0.endsWith("; ");
                if (var8) {
                    boolean var9 = p0.startsWith("Size=");
                    if (var9) {
                        boolean var10 = "/".equals(p1);
                        if (var10) {
                            String[] var11 = p0.split(" ", 2);
                            if (var11.length == 2) {
                                int var12 = var11[1].length();
                                if (var12 != 0) { break; }
                                String var13 = e.a(p0, p1);
                            }
                        }
                    }
                }
                ax.ts.i var14 = g.g(var13);
                if (var14 != null) {
                    return var14;
                }
            }
        }
        boolean var15 = p0.equals(" /");
        if (var15) {
            boolean var16 = "/".equals(p1);
            if (var16) {
                ax.ts.i var17 = new ax.ts.i();
                var17.q(1);
                var17.l(p1);
                Calendar var18 = Calendar.getInstance();
                var18.setTimeInMillis(0L, 1);
                var17.n(p0);
                var17.p(var18);
                return var17;
            }
        }
        char var19 = p0.charAt(0);
        if (var19 != 32) {
            String var20 = " ".concat(p0);
        }
        int var21 = var20.length();
        if (var21 >= 3) {
            String var22 = var20.replaceAll("^\\s+", "");
            ax.ts.i var23 = g.g(var22);
            return var23;
        }
        String var24 = e.b("Invalid server reply (MLST): '", var20, "'");
        a var25 = new a(var24);
        throw var25;
    }

    private void N0() {
        this.b();
        this.s0();
        return;
    }

    private boolean Q0(e p0, j p1, long p2, boolean p3) {
        if (r2 > 0) {
            boolean var1 = this.T0();
            if (var1) {
                boolean var2 = p0.w();
                if (var2) {
                    if (p3) {
                        String var3 = p1.v();
                        String var4 = this.D0(p2, r7);
                        int var5 = p0.X(var3, var4);
                    } else {
                        String var6 = p1.s();
                        String var7 = this.D0(p2, r7);
                        int var8 = p0.X(var6, var7);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    private boolean S0() {
        if (this.s == 1) {
            return false;
        }
        return true;
    }

    private boolean T0() {
        boolean var1 = this.j.Z0("MFMT");
        return var1;
    }

    private boolean U0() {
        boolean var1 = this.j.Z0("MLSD");
        if (!var1) {
            boolean var2 = this.j.Z0("MLST");
            if (var2) {
            } else {
                return false;
            }
        }
        return true;
    }

    private boolean V0() {
        boolean var1 = this.j.Z0("MLST");
        return var1;
    }

    private void W0() {
        boolean var1 = this.a();
        if (var1) {
            boolean var2 = this.j.v();
            if (!var2) {
            } else {
            }
        }
        if (1 != 0) {
            this.s0();
            return;
        }
        boolean var4 = this.j.w1();
        var6.printStackTrace();
        if ((1 ^ var4) != 0) {
            this.N0();
        }
        return;
        throw var5;
        throw var3;
    }

    public static int n0(int p0) {
        int var1 = l.B0(p0);
        return var1;
    }

    public static void o0(e p0) {
        l.z0(p0);
        return;
    }

    public static Logger p0() {
        return l.u;
    }

    public static e q0(l p0) {
        return p0.j;
    }

    public static l$e r0(l p0) {
        return p0.l;
    }

    private void s0() {
        Context var1 = this.p();
        int var2 = this.t();
        l$d var3 = new l$d(var1, this, var2, null);
        o var4 = var3.h(new Object[0]);
        Object var5 = var4.l();
        return;
        var6.printStackTrace();
        return;
    }

    private boolean t0(String p0) {
        boolean var1 = p0.equals(this.n);
        if (var1) {
            return true;
        }
        int var2 = this.u0(this.j, p0);
        boolean var3 = q.c(var2);
        return var3;
    }

    private int u0(e p0, String p1) {
        String var1 = h1.P(p1);
        boolean var2 = p0.B0(var1);
        int var3 = p0.R();
        if (var2) {
            if (p0 != this.j) { break; }
            this.n = p1;
            return var3;
        }
        if (var3 == 550) {
            boolean var4 = "/".equals(p1);
            if (var4) {
                String var5 = p0.r1();
                if (var5 == null) {
                } else {
                    boolean var6 = "/".equals(var5);
                    if (var6) {
                        return 250;
                    }
                    int var7 = p0.I();
                    boolean var8 = q.c(var7);
                    if (var8) { continue; }
                }
            }
        }
        return var3;
    }

    private boolean v0(String p0) {
        boolean var1 = "/".equals(p0);
        if (var1) {
            return true;
        }
        if (p0 != null) {
            boolean var2 = p0.equals(this.m);
            if (var2) {
                int var3 = this.u0(this.j, p0);
                boolean var4 = q.c(var3);
                if (var4) {
                    return true;
                }
            }
        }
        return false;
    }

    private j w0(String p0, IOException p1) {
        j var1 = d.b(p0, p1);
        return var1;
    }

    private j x0(String p0, int p1, String p2, boolean p3) {
        StringBuilder var1 = new StringBuilder();
        var1.append(p0);
        var1.append(" (");
        var1.append(p2);
        var1.append(")");
        String var2 = var1.toString();
        if (p1 == 550) {
            if (p2 != null) {
                String var3 = p2.toLowerCase();
                boolean var4 = var3.contains("no such");
                if (!var4) {
                    boolean var5 = var3.contains("not found");
                    if (var5) {
                    } else {
                        boolean var6 = var3.contains("access");
                        if (!var6) {
                            boolean var7 = var3.contains("permission");
                            if (var7) {
                            } else {
                                boolean var8 = var3.contains("not empty");
                                if (!var8) { break; }
                                k var9 = new k(var2);
                                return var9;
                                boolean var10 = var3.contains("already exist");
                                if (!var10) { break; }
                                f var11 = new f(false);
                                return var11;
                                b.e(p2);
                                if (!p3) { break; }
                                t var12 = new t(var2);
                                return var12;
                                e var13 = new e(var2);
                                return var13;
                            }
                        }
                        e var14 = new e(var2);
                        return var14;
                    }
                }
                t var15 = new t(var2);
                return var15;
            }
            if (p3) {
                t var16 = new t(var2);
                return var16;
            }
            e var17 = new e(var2);
            return var17;
        }
        if (p1 == 452) {
            s var18 = new s(var2);
            return var18;
        }
        if (p1 == 552) {
            s var19 = new s(var2);
            return var19;
        }
        if (p1 == 553) {
            if (p2 != null) {
                String var20 = p2.toLowerCase();
                boolean var21 = var20.contains("access");
                if (!var21) {
                    boolean var22 = var20.contains("permission");
                    if (var22) {
                    } else {
                        boolean var23 = var20.contains("name");
                        if (!var23) { break; }
                        o var24 = new o(var2);
                        return var24;
                    }
                }
                e var25 = new e(var2);
                return var25;
            }
            e var26 = new e(var2);
            return var26;
        }
        if (p1 == 425) {
            q var27 = new q(var2);
            return var27;
        }
        if (p1 == 426) {
            q var28 = new q(var2);
            return var28;
        }
        j var29 = new j(var2);
        return var29;
    }

    private static void z0(e p0) {
        if (p0 != null) {
            boolean var1 = p0.w();
            if (var1) {
                p0.o();
                return;
                var2.printStackTrace();
            }
        }
        return;
    }

    public j A(String p0) {
        this.W0();
        boolean var1 = this.V0();
        if (var1) {
            ax.ts.i var2 = this.K0(this.j, p0);
            var4.printStackTrace();
            var5.printStackTrace();
            boolean var7 = "/".equals(var3);
            if (!var7) {
                b var8 = c.h();
                b var9 = var8.f();
                b var10 = var9.d("FTP INVALID REPLY!!!! FIX CODE FOR THIS CASE");
                b var11 = var10.l(var5);
                StringBuilder var12 = new StringBuilder();
                String var13 = this.j.S();
                var12.append(var13);
                var12.append(",path:");
                var12.append(var3);
                var12.append(" ,welcomeMessage:");
                var12.append(this.o);
                String var14 = var12.toString();
                b var15 = var11.g(var14);
                var15.h();
                var6.printStackTrace();
                b var16 = c.h();
                b var17 = var16.f();
                b var18 = var17.d("FTP MLST ERROR");
                b var19 = var18.l(var6);
                String var20 = this.j.S();
                b var21 = var19.g(var20);
                var21.h();
            }
        }
        if (0 == 0) {
            ax.ts.i var22 = this.C0(var3);
        } else {
            String var23 = 0.b();
            String var24 = var23.trim();
            boolean var25 = h1.B(var24);
            if (!var25) {
                String var26 = h1.V(var24);
                String var27 = h1.h(var26);
                0.l(var27);
            }
            String var28 = h1.h(var3);
            boolean var29 = var27.equals(var28);
            if (var29) { continue; }
            ax.ts.i var30 = this.C0(var3);
            continue;
        }
        if (var22 == null) {
            boolean var31 = this.v0(var3);
            g0 var32 = new g0(this, var3, var31);
            return var32;
        }
        g0 var33 = new g0(this, this.j, var22, var3, true);
        return var33;
        throw var3;
        b var38 = c.h();
        b var39 = var38.d("PARSER ERROR");
        b var40 = var39.l(var34);
        var40.h();
        g.m(var34);
        return null;
        g.m(var35);
        return null;
        g.m(var36);
        return null;
        j var41 = this.w0("FTP getfileinfo", var37);
        throw var41;
    }

    public InputStream B(String p0, String p1, String p2) {
        if (this.q) {
            return null;
        }
        InputStream var1 = this.x(p0, p1);
        return var1;
    }

    public boolean C(j p0) {
        return true;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.h();
        if (var1) {
            boolean var2 = p0.isDirectory();
            b.c(var2);
            this.W0();
            String var3 = p0.s();
            String var4 = p0.v();
            boolean var5 = this.S0();
            if (var5) {
                this.j.A1(true);
            } else {
                int var7 = this.u0(this.j, var4);
                boolean var8 = q.c(var7);
                if (var8) {
                    boolean var9 = this.U0();
                    if (var9) {
                        List var10 = this.J0(var3, var4, true);
                        if (var10 != null) {
                            return var10;
                            var11.printStackTrace();
                        }
                    }
                    List var17 = this.J0(var3, var4, false);
                    return var17;
                }
                String var18 = this.j.S();
                j var19 = this.x0("FTP listChildren CWD", var7, var18, false);
                throw var19;
            }
            throw var6;
            g.m(var20);
            return null;
            g.m(var21);
            return null;
            b var26 = c.h();
            b var27 = var26.d("PARSER ERROR");
            b var28 = var27.l(var22);
            var28.h();
            g.m(var22);
            return null;
            g.m(var23);
            return null;
            g.m(var24);
            return null;
            StringBuilder var29 = new StringBuilder("FTP listchildren FTPS=");
            boolean var30 = this.G0();
            var29.append(var30);
            String var31 = var29.toString();
            j var32 = this.w0(var31, var25);
            throw var32;
        }
        e.n();
        return null;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        if (this.q) {
            return null;
        }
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

    public boolean G0() {
        return (this.j instanceof l$j);
    }

    public InputStream H(j p0, long p1) {
        if (this.l != null) {
            if (this.q) {
                this.W0();
            } else {
                e var2 = this.l.f();
                this.r = true;
                if (!this.r) {
                    this.R0(true);
                    this.W0();
                    if (this.j == this.j) {
                    } else {
                    }
                    int var4 = this.j.c();
                    if (var4 != 2) {
                        boolean var5 = this.j.z1(2);
                        if (var5) {
                            this.j.b(2);
                        } else {
                            this.j.b(0);
                            this.j.C1(p1, r8);
                            boolean var7 = this.j.w();
                            if (var7) {
                                String var8 = p0.v();
                                InputStream var9 = this.j.v1(var8);
                                if (var9 == null) { break; }
                                l$f var10 = new l$f(this, this.j, var9);
                                return var10;
                                int var11 = this.j.R();
                                String var12 = this.j.S();
                                j var13 = this.x0("FTP getInputStream", var11, var12, true);
                                throw var13;
                            }
                            q var14 = new q("FTP client is not connected");
                            throw var14;
                        }
                    }
                    throw var6;
                }
                String var15 = var3.getMessage();
                j var16 = new j(var15, var3);
                throw var16;
            }
            j var17 = this.w0("FTP getinputstream", var1);
            throw var17;
        }
        h var18 = new h("Not connected : ftp");
        throw var18;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        if (this.i != null) {
            boolean var1 = this.i.isCancelled();
            if (!var1) {
                boolean var2 = this.i.e();
            } else {
                Context var4 = this.p();
                int var5 = this.t();
                l$d var6 = new l$d(var4, this, var5, p2);
                o var7 = var6.i(new Object[0]);
                this.i = var6;
                return;
            }
        }
        var3.printStackTrace();
        if (p2 != null) {
            p2.H();
            String var8 = var3.getMessage();
            p2.W(false, var8);
        }
        return;
    }

    public boolean J() {
        return true;
    }

    public List J0(String p0, String p1, boolean p2) {
        ArrayList var1 = new ArrayList();
        if (p2) {
            ax.ts.i[] var2 = this.j.o1();
            int var3 = this.j.R();
            boolean var4 = q.c(var3);
            if (!var4) {
                if (var3 != 425) {
                    if (var3 != 426) { break; }
                }
                this.N0();
                return null;
            }
            if (0 >= var2.length) { break; }
            if (var2[0] != null) {
                String var5 = var2[0].b();
                boolean var6 = h1.D(var5);
                if (!var6) {
                    String var7 = var2[0].b();
                    boolean var8 = var7.startsWith("/");
                    if (var8) {
                    } else {
                        String var9 = var2[0].b();
                        String var10 = var9.trim();
                        boolean var11 = TextUtils.isEmpty(var10);
                        if (!var11) {
                            String var12 = var2[0].b();
                            String var13 = h1.R(p1, var12);
                            g0 var14 = new g0(this, this.j, var2[0], var13, false);
                            boolean var15 = var1.add(var14);
                        } else {
                            b var16 = c.q("FTP EMPTY FILE NAME 1");
                            StringBuilder var17 = new StringBuilder("name:");
                            String var18 = var2[0].b();
                            var17.append(var18);
                            var17.append(",size:");
                            long var19 = var2[0].d();
                            var17.append(var19, var4);
                            var17.append(",dir:");
                            boolean var20 = var2[0].g();
                            var17.append(var20);
                            String var21 = var17.toString();
                            b var22 = var16.g(var21);
                            var22.h();
                        }
                    }
                }
            }
            continue;
        }
        p var23 = this.j.d1(null, null);
        int var24 = this.j.R();
        if (var24 != 425) {
            if (var24 == 426) {
            } else {
                ArrayList var25 = new ArrayList();
                boolean var26 = var23.g();
                if (var26) {
                    boolean var27 = this.j.w();
                    if (var27) {
                        ax.ts.i[] var28 = var23.f(1);
                        if (var28.length <= 0) { continue; }
                        if (var28[0] != null) {
                            boolean var29 = var25.add(var28[0]);
                            continue;
                        }
                        continue;
                    }
                    e.g("FTP disconnected while operation");
                    return null;
                }
                int var30 = var25.size();
                if (0 < var30) {
                    Object var31 = var25.get(0);
                    if (var31 != null) {
                        String var32 = var31.b();
                        boolean var33 = h1.D(var32);
                        if (!var33) {
                            String var34 = var31.b();
                            String var35 = var34.trim();
                            boolean var36 = TextUtils.isEmpty(var35);
                            if (!var36) {
                                String var37 = var31.b();
                                String var38 = var37.trim();
                                String var39 = h1.R(p1, var38);
                                g0 var40 = new g0(this, this.j, var31, var39, true);
                                boolean var41 = var1.add(var40);
                            } else {
                                b var42 = c.q("FTP EMPTY FILE NAME 2");
                                StringBuilder var43 = new StringBuilder("name:");
                                String var44 = var31.b();
                                var43.append(var44);
                                var43.append(",size:");
                                long var45 = var31.d();
                                var43.append(var45, r5);
                                var43.append(",dir:");
                                boolean var46 = var31.g();
                                var43.append(var46);
                                String var47 = var43.toString();
                                b var48 = var42.g(var47);
                                var48.h();
                            }
                        }
                    }
                    continue;
                }
                int var49 = var1.size();
                if (var49 == 0) {
                    boolean var50 = this.H0(var24);
                    if (!var50) {
                        if (0 == 0) { break; }
                        Field var51 = p.class.getDeclaredField("a");
                        var51.setAccessible(true);
                        Object var52 = var51.get(var23);
                        StringBuilder var53 = new StringBuilder();
                        if (var52 != null) {
                            Iterator var54 = var52.iterator();
                            boolean var55 = var54.hasNext();
                            if (var55) {
                                Object var56 = var54.next();
                                if (var56 == null) { continue; }
                                boolean var57 = var56.endsWith(" .");
                                if (var57) { continue; }
                                boolean var58 = var56.endsWith(" ..");
                                if (var58) { continue; }
                                boolean var59 = var56.equals("..");
                                if (var59) { continue; }
                                boolean var60 = var56.equals("﻿");
                                if (var60) { continue; }
                                var53.append(var56);
                                var53.append("\n");
                                continue;
                            }
                        }
                        String var61 = var53.toString();
                        String var62 = var61.trim();
                        boolean var63 = TextUtils.isEmpty(var62);
                        if (var63) {
                        } else {
                            b var64 = c.h();
                            b var65 = var64.f();
                            b var66 = var65.b("FTP PARSE ERROR");
                            StringBuilder var67 = new StringBuilder();
                            var67.append(var53);
                            var67.append(",welcome:");
                            var67.append(this.o);
                            var67.append(",system:");
                            var67.append(this.p);
                            String var68 = var67.toString();
                            b var69 = var66.g(var68);
                            var69.h();
                            j var70 = new j("FTP Parse error");
                            throw var70;
                            String var71 = this.j.S();
                            j var72 = this.x0("FTP List", var24, var71, false);
                            throw var72;
                        }
                    }
                }
                return var1;
            }
        }
        this.N0();
        boolean var73 = this.G0();
        if (var73) {
        } else {
        }
        String var74 = this.j.S();
        j var75 = this.x0("FTP List data channel", var24, var74, false);
        throw var75;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, ax.c7.i p8) {
        this.W0();
        boolean var1 = p0.h();
        b.a(var1);
        if (this.q) {
        } else {
            e var4 = this.l.f();
            this.r = true;
            if (!this.r) {
                this.R0(true);
                continue;
                if (this.j == this.j) {
                } else {
                }
                String var9 = p0.K();
                int var10 = this.u0(this.j, var9);
                boolean var11 = q.c(var10);
                if (var11) {
                    this.j.a(30);
                    String var12 = p0.s();
                    OutputStream var13 = this.j.E1(var12);
                    this.j.a(-1);
                    if (var13 == null) {
                        int var14 = this.j.R();
                        String var15 = this.j.S();
                        StringBuilder var16 = new StringBuilder("StoreFileStream returns null : reply : ");
                        var16.append(var14);
                        var16.append(":");
                        var16.append(var15);
                        String var17 = var16.toString();
                        l.u.severe(var17);
                        boolean var18 = this.j.w();
                        if (var18) {
                            int var19 = this.j.R();
                            boolean var20 = q.a(var19);
                            if (var20) {
                                this.j.o();
                            } else {
                                j var22 = this.x0("FTP writeFile STOR", var14, var15, false);
                                throw var22;
                                InputStream var23 = p1.b();
                                long var24 = j0.c(var23, var13, p3, r12, p7, p8);
                                var13.close();
                                boolean var25 = this.j.w();
                                if (!var25) { break; }
                                boolean var26 = this.j.C0();
                                if (!var26) { break; }
                                StringBuilder var27 = new StringBuilder();
                                var27.append("FTP ERROR : ");
                                int var28 = this.j.R();
                                var27.append(var28);
                                var27.append(":");
                                String var29 = this.j.S();
                                var27.append(var29);
                                String var30 = var27.toString();
                                j var31 = new j(var30);
                                throw var31;
                                var33.printStackTrace();
                                l.u.fine("FTP completePendingCommand Error");
                                this.j.o();
                                if (l.u < 0) { break; }
                                j var34 = new j("FTP ERROR : completePendingCommand error 2");
                                throw var34;
                                boolean var35 = this.j.f();
                                if (!var35) { break; }
                                if ((0 + 1) >= 20) { break; }
                                if (p7 == null) { continue; }
                                boolean var36 = p7.isCancelled();
                                if (var36) { break; }
                                continue;
                                a var37 = new a();
                                throw var37;
                                this.j.o();
                                if (var35 < 0) { break; }
                                j var38 = new j("FTP ERROR : completePendingCommand error 1");
                                throw var38;
                                l.u.fine("FTP client is disconnected");
                                if (l.u < 0) { break; }
                                if (p4 == null) { break; }
                                long var39 = p4.longValue();
                                if (l.u <= 0) { break; }
                                long var40 = p4.longValue();
                                boolean var41 = this.Q0(this.j, p0, var40, p4, 0);
                                if (var23 == null) { break; }
                                var23.close();
                                if (this.j == this.j) { break; }
                                this.l.i(this.j);
                                return;
                                q var43 = new q("FTP ERROR : Socket is disconnected");
                                throw var43;
                                continue;
                                String var46 = this.j.S();
                                j var47 = this.x0("FTP writeFile CWD", var10, var46, false);
                                throw var47;
                            }
                        }
                    }
                }
                throw var21;
                continue;
            }
            String var50 = var7.getMessage();
            j var51 = new j(var50, var7);
            throw var51;
        }
        j var52 = this.w0("FTP writefile", var3);
        throw var52;
        if (0 != 0) {
            0.close();
        }
        if (0 != 0) {
            0.close();
        }
        if (0 != 0) {
            if (0 != this.j) {
                this.l.i(null);
            }
        }
        throw var2;
    }

    public ax.ts.i K0(e p0, String p1) {
        int var1 = p0.k0(g.z0, p1);
        boolean var2 = q.c(var1);
        if (var2) {
            String[] var3 = p0.T();
            if (var3.length < 2) {
                StringBuilder var4 = new StringBuilder("invalid reply : ");
                String var5 = p0.S();
                var4.append(var5);
                String var6 = var4.toString();
                l.u.severe(var6);
                return null;
            }
            boolean var7 = var3[1].startsWith("550");
            if (var7) {
                String var8 = p0.X0();
                int var9 = p0.R();
                if (var9 == 250) {
                    StringBuilder var10 = new StringBuilder("Invalid getStatus reply : ");
                    var10.append(var8);
                    String var11 = var10.toString();
                    l.u.severe(var11);
                    int var12 = p0.P();
                    this.N0();
                }
                return null;
            }
            ax.ts.i var13 = l.M0(var3[1], p1);
            return var13;
        }
        return null;
    }

    public void L(j p0, j p1, c p2, ax.c7.i p3) {
        if (this.q) {
            File var1 = p0.Q();
            k var2 = z.f(var1);
            String var3 = var1.getAbsolutePath();
            j var4 = var2.A(var3);
            boolean var5 = var4.h();
            k0 var6 = this.s(p0);
            String var7 = p0.m();
            long var8 = p0.i();
            long var9 = p0.j();
            Long var10 = Long.valueOf(var9, r3);
            a0 var11 = p0.u();
            l$b var12 = new l$b(this, p3);
            var2.K(var4, var6, var7, var8, r16, var10, var11, null, p2, var12);
            String var13 = var1.getAbsolutePath();
            j var14 = var2.A(var13);
            k0 var15 = var2.x(var14);
            String var16 = p0.m();
            long var17 = p0.i();
            long var18 = p0.j();
            Long var19 = Long.valueOf(var18, r7);
            a0 var20 = p0.u();
            l$c var21 = new l$c(this, p3);
            this.K(p1, var15, var16, var17, r5, var19, var20, null, p2, var21);
            if (!var5) {
                var2.Q(var14);
            }
            return;
        }
        k0 var22 = this.s(p0);
        String var23 = p0.m();
        long var24 = p0.i();
        long var25 = p0.j();
        Long var26 = Long.valueOf(var25, this.q);
        a0 var27 = p0.u();
        this.K(p1, var22, var23, var24, r5, var26, var27, null, p2, p3);
        return;
    }

    public void M(j p0, j p1, c p2, ax.c7.i p3) {
        this.W0();
        boolean var1 = p1.h();
        b.a(var1);
        long var2 = p0.i();
        String var3 = p0.v();
        String var4 = p1.v();
        boolean var5 = this.j.t1(var3, var4);
        if (var5) {
            if (p3 != null) {
                p3.a(var2, r1, var2, r1);
            } else {
                return;
                int var7 = this.j.R();
                String var8 = this.j.S();
                j var9 = this.x0("FTP moveFile", var7, var8, true);
                throw var9;
            }
        }
        throw var6;
        j var11 = this.w0("FTP moveFile", var10);
        throw var11;
    }

    public boolean N(j p0) {
        this.W0();
        String var1 = p0.v();
        boolean var2 = this.j.n1(var1);
        return var2;
        throw var3;
        var4.printStackTrace();
        return false;
    }

    public boolean O(j p0) {
        boolean var1 = this.l(p0);
        return var1;
    }

    public void O0(e p0) {
        this.j = p0;
        l$e var1 = new l$e(this);
        this.l = var1;
        return;
    }

    public boolean P() {
        return false;
    }

    public void P0(String p0) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1) {
            String var2 = this.y();
            this.m = var2;
            return;
        }
        this.m = p0;
        return;
    }

    public void Q(j p0) {
        this.W0();
        String var1 = p0.K();
        boolean var2 = this.t0(var1);
        if (var2) {
            boolean var3 = p0.isDirectory();
            if (var3) {
                String var4 = p0.s();
                boolean var5 = this.j.s1(var4);
                if (var5) {
                } else {
                    int var6 = this.j.R();
                    String var7 = this.j.S();
                    j var8 = this.x0("FTP deleteFile", var6, var7, true);
                    throw var8;
                    String var10 = p0.s();
                    boolean var11 = this.j.E0(var10);
                    if (!var11) { break; }
                }
            }
            return;
            int var12 = this.j.R();
            String var13 = this.j.S();
            j var14 = this.x0("FTP deleteFile", var12, var13, true);
            throw var14;
        }
        j var15 = new j("deleteFile - CWD not successful");
        throw var15;
        throw var9;
        var16.printStackTrace();
        j var17 = this.w0("FTP deleteFile", var16);
        throw var17;
    }

    public boolean R(j p0, j p1) {
        return true;
    }

    public void R0(boolean p0) {
        this.q = p0;
        return;
    }

    public boolean Y() {
        return this.t;
    }

    public boolean a() {
        if (this.j != null) {
            boolean var1 = this.j.w();
            if (var1) {
                return true;
            }
        }
        return false;
    }

    public void b() {
        this.n = null;
        l.z0(this.j);
        if (this.l != null) {
            this.l.b();
        } else {
            return;
        }
        throw var1;
    }

    public boolean d(j p0, long p1) {
        if (r3 < 0) {
            return false;
        }
        if (!(p0 instanceof g0)) {
            return false;
        }
        this.W0();
        boolean var1 = this.Q0(this.j, p0, p1, r6, 1);
        return var1;
        throw var2;
    }

    public boolean l0() {
        if (this.q) {
            return false;
        }
        return true;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        this.o(p0, p1, p2, p3, p4, p5);
        return;
        throw var1;
        continue;
    }

    public String r() {
        return this.m;
    }

    public void y0(String p0, String p1) {
        this.o = p0;
        this.p = p1;
        this.s = 0;
        if (p0 != null) {
            boolean var1 = p0.contains("FileZilla Server");
            if (var1) {
                this.s = 1;
                return;
            }
            boolean var2 = p0.contains("ESP8266");
            if (var2) {
                this.s = 2;
                this.R0(true);
                return;
            }
            boolean var3 = p0.contains("lima-city.de");
            if (var3) {
                this.t = true;
            }
        }
        return;
    }
}
