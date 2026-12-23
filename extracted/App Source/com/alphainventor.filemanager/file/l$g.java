// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.l$g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;
import ax.c7.k;
import ax.k7.g;
import ax.u6.o;
import ax.u6.s;
import ax.x6.g1;
import ax.x6.k1;
import java.util.HashMap;
import java.util.List;

public class l$g extends k1 {

    Context a;
    l$d b;
    g1 c;
    int d;
    HashMap e;

    public l$g(Context p0) {
        super();
        this.d = 100000000;
        HashMap var1 = new HashMap();
        this.e = var1;
        this.a = p0;
        g1 var2 = new g1(i.P0);
        this.c = var2;
        return;
    }

    private int t(g p0) {
        String var1 = p0.e();
        InetAddress var2 = p0.g();
        int var3 = p0.i();
        Set var4 = this.e.entrySet();
        Iterator var5 = var4.iterator();
        boolean var6 = var5.hasNext();
        if (var6) {
            Object var7 = var5.next();
            Object var8 = var7.getValue();
            String var9 = var8.a.b();
            boolean var10 = v.j(var9, var1);
            if (!var10) { continue; }
            String var11 = var8.a.d();
            String var12 = var2.getHostAddress();
            boolean var13 = v.j(var11, var12);
            if (!var13) { continue; }
            int var14 = var8.a.h();
            if (var14 != var3) { continue; }
            Object var15 = var7.getKey();
            int var16 = var15.intValue();
            return var16;
        }
        return 0;
    }

    private void w(SharedPreferences$Editor p0, int p1, String p2, String p3, String p4) {
        String var1 = this.c.e(p2, p3);
        String var2 = this.c.e(p2, p4);
        StringBuilder var3 = new StringBuilder("version_");
        var3.append(p1);
        String var4 = var3.toString();
        SharedPreferences$Editor var5 = p0.putInt(var4, 4);
        StringBuilder var6 = new StringBuilder("username_");
        var6.append(p1);
        String var7 = var6.toString();
        SharedPreferences$Editor var8 = var5.putString(var7, var1);
        StringBuilder var9 = new StringBuilder("password_");
        var9.append(p1);
        String var10 = var9.toString();
        SharedPreferences$Editor var11 = var8.putString(var10, var2);
        return;
    }

    public void c(int p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("FTPPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        SharedPreferences$Editor var3 = c.o("version_", p0, var2);
        SharedPreferences$Editor var4 = c.o("name_", p0, var3);
        SharedPreferences$Editor var5 = c.o("host_", p0, var4);
        SharedPreferences$Editor var6 = c.o("port_", p0, var5);
        SharedPreferences$Editor var7 = c.o("username_", p0, var6);
        SharedPreferences$Editor var8 = c.o("password_", p0, var7);
        SharedPreferences$Editor var9 = c.o("initialPath_", p0, var8);
        SharedPreferences$Editor var10 = c.o("mode_", p0, var9);
        SharedPreferences$Editor var11 = c.o("security_", p0, var10);
        SharedPreferences$Editor var12 = c.o("charset_", p0, var11);
        SharedPreferences$Editor var13 = c.o("created_", p0, var12);
        StringBuilder var14 = new StringBuilder("sortindex_");
        var14.append(p0);
        String var15 = var14.toString();
        SharedPreferences$Editor var16 = var13.remove(var15);
        boolean var17 = var16.commit();
        return;
    }

    public s i(int p0) {
        boolean var1 = l.I0(p0);
        if (var1) {
            o var2 = this.p(p0);
            if (var2 == null) {
                s var3 = new s(i.P0, p0, null, "", null, null, 0L, r9, 0L, r11);
                return var3;
            }
            String var4 = var2.b();
            s var5 = new s(i.P0, p0, var4, "", null, null, 0L, r10, 0L, r12);
            return var5;
        }
        SharedPreferences var6 = this.a.getSharedPreferences("FTPPrefs", 0);
        int var7 = i.d("version_", p0, var6, 0);
        String var8 = d.q("name_", p0, var6, null);
        String var9 = d.q("username_", p0, var6, "anonymous");
        String var10 = d.q("initialPath_", p0, var6, null);
        long var11 = l.k("created_", p0, var6, 0L, r7);
        long var12 = l.k("sortindex_", p0, var6, 0L, r7);
        String var13 = d.q("host_", p0, var6, null);
        if (var7 >= 4) {
            int var14 = l.n0(var7);
            String var15 = this.c.a(var14, var13, var9);
        }
        s var16 = new s(i.P0, p0, var8, var15, var13, var10, var11, r10, var12, r12);
        return var16;
    }

    public List j() {
        ArrayList var1 = new ArrayList();
        SharedPreferences var2 = this.a.getSharedPreferences("FTPPrefs", 0);
        int var3 = var2.getInt("count", 0);
        if (0 < var3) {
            String var4 = d.q("host_", 0, var2, null);
            if (var4 != null) {
                s var5 = this.i(0);
                boolean var6 = var1.add(var5);
            }
            continue;
        }
        return var1;
    }

    public void o(int p0, long p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("FTPPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("sortindex_");
        var3.append(p0);
        String var4 = var3.toString();
        SharedPreferences$Editor var5 = var2.putLong(var4, p1, r6);
        var2.apply();
        return;
    }

    public o p(int p0) {
        boolean var1 = l.I0(p0);
        if (var1) {
            Integer var2 = Integer.valueOf(p0);
            Object var3 = this.e.get(var2);
            if (var3 != null) {
                return var3.a;
            }
            return null;
        }
        o var4 = new o();
        SharedPreferences var5 = this.a.getSharedPreferences("FTPPrefs", 0);
        int var6 = i.d("version_", p0, var5, 0);
        StringBuilder var7 = new StringBuilder("name_");
        var7.append(p0);
        String var8 = var7.toString();
        String var9 = var5.getString(var8, "");
        var4.q(var9);
        String var10 = d.q("host_", p0, var5, "");
        String var11 = d.q("username_", p0, var5, "anonymous");
        String var12 = d.q("password_", p0, var5, "");
        int var13 = l.n0(var6);
        if (var6 >= 4) {
            String var14 = this.c.a(var13, var10, var11);
            String var15 = this.c.a(var13, var10, var12);
        } else {
            String var16 = this.c.a(var13, var10, var12);
            boolean var17 = TextUtils.isEmpty(var12);
            if (!var17) {
                boolean var18 = v.j(var12, var16);
                if (!var18) {
                } else {
                }
            }
            SharedPreferences$Editor var19 = var5.edit();
            this.w(var19, p0, var10, var11, var16);
            var19.apply();
        }
        var4.s(var10);
        StringBuilder var20 = new StringBuilder("port_");
        var20.append(p0);
        String var21 = var20.toString();
        int var22 = var5.getInt(var21, 21);
        var4.z(var22);
        var4.D(var11);
        var4.y(var16);
        StringBuilder var23 = new StringBuilder("initialPath_");
        var23.append(p0);
        String var24 = var23.toString();
        String var25 = var5.getString(var24, null);
        var4.v(var25);
        StringBuilder var26 = new StringBuilder("mode_");
        var26.append(p0);
        String var27 = var26.toString();
        boolean var28 = var5.getBoolean(var27, false);
        var4.w(var28);
        StringBuilder var29 = new StringBuilder("charset_");
        var29.append(p0);
        String var30 = var29.toString();
        String var31 = var5.getString(var30, null);
        var4.p(var31);
        int var32 = i.d("security_", p0, var5, -1);
        if (var32 < 0) {
            var4.C(false);
            return var4;
        }
        var4.C(true);
        if (var32 > 0) {
        }
        var4.x(true);
        return var4;
    }

    public void q(int p0, o p1, k p2, boolean p3) {
        if (p0 == -100) {
            int var1 = this.s();
        }
        if (p3) {
            l$g$a var2 = new l$g$a(this, p2, var1, p1);
            l$d var3 = new l$d(this.a, p1, var2);
            this.b = var3;
            o var4 = var3.h(new Object[0]);
            return;
        }
        this.x(var1, p1);
        p2.a(i.P0, var1);
        return;
    }

    public void r(int p0) {
        Integer var1 = Integer.valueOf(p0);
        Object var2 = this.e.get(var1);
        if (var2 != null) {
            var2.c = false;
        }
        return;
    }

    public int s() {
        SharedPreferences var1 = this.a.getSharedPreferences("FTPPrefs", 0);
        int var2 = var1.getInt("count", 0);
        return var2;
    }

    public int u(g p0) {
        String var1 = p0.h();
        int var2 = this.t(p0);
        if (var2 != 0) {
            Integer var3 = Integer.valueOf(var2);
            Object var4 = this.e.get(var3);
            if (var4 != null) {
                boolean var5 = v.j(var1, var4.b);
                if (var5) {
                    if (var4.c == 1) {
                        return var2;
                    }
                }
            }
        }
        return 0;
    }

    public int v(g p0, String p1, String p2) {
        String var1 = p0.e();
        InetAddress var2 = p0.g();
        int var3 = p0.i();
        String var4 = p0.h();
        boolean var5 = p0.m();
        int var6 = this.t(p0);
        if (var6 != 0) {
            Integer var7 = Integer.valueOf(var6);
            Object var8 = this.e.get(var7);
            if (var8 != null) {
                String var9 = var8.a.k();
                boolean var10 = v.j(var9, p1);
                if (var10) {
                    String var11 = var8.a.g();
                    boolean var12 = v.j(var11, p2);
                    if (var12) {
                        boolean var13 = v.j(var4, var8.b);
                        if (!var13) {
                            var8.b = var4;
                            var8.c = false;
                        }
                        return var6;
                    }
                }
                var8.a.D(p1);
                var8.a.y(p2);
                var8.b = var4;
                var8.c = false;
                return var6;
            }
        }
        this.d = (r6 + this.d);
        o var14 = new o();
        var14.q(var1);
        String var15 = var2.getHostAddress();
        var14.s(var15);
        var14.z(var3);
        var14.D(p1);
        var14.y(p2);
        var14.w(false);
        var14.p(null);
        var14.C(var5);
        l$k var16 = new l$k(var14, var4);
        Integer var17 = Integer.valueOf(this.d);
        Object var18 = this.e.put(var17, var16);
        return this.d;
    }

    public void x(int p0, o p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("FTPPrefs", 0);
        int var2 = var1.getInt("count", 0);
        if (p0 >= var2) {
        }
        SharedPreferences$Editor var3 = var1.edit();
        String var4 = p1.d();
        String var5 = p1.k();
        String var6 = p1.g();
        this.w(var3, p0, var4, var5, var6);
        String var7 = d.c(p0, "host_");
        String var8 = p1.d();
        SharedPreferences$Editor var9 = var3.putString(var7, var8);
        String var10 = d.c(p0, "port_");
        int var11 = p1.h();
        SharedPreferences$Editor var12 = var9.putInt(var10, var11);
        String var13 = d.c(p0, "name_");
        String var14 = p1.b();
        SharedPreferences$Editor var15 = var12.putString(var13, var14);
        String var16 = d.c(p0, "initialPath_");
        String var17 = p1.f();
        SharedPreferences$Editor var18 = var15.putString(var16, var17);
        String var19 = d.c(p0, "charset_");
        String var20 = p1.a();
        SharedPreferences$Editor var21 = var18.putString(var19, var20);
        String var22 = d.c(p0, "mode_");
        boolean var23 = p1.m();
        SharedPreferences$Editor var24 = var21.putBoolean(var22, var23);
        if (1 != 0) {
            String var25 = d.c(p0, "created_");
            long var26 = System.currentTimeMillis();
            SharedPreferences$Editor var27 = var3.putLong(var25, var26, var5);
            StringBuilder var28 = new StringBuilder("sortindex_");
            var28.append(p0);
            String var29 = var28.toString();
            long var30 = System.currentTimeMillis();
            SharedPreferences$Editor var31 = var3.putLong(var29, var30, var5);
        }
        boolean var32 = p1.o();
        if (var32) {
            String var33 = d.c(p0, "security_");
            boolean var34 = p1.n();
            SharedPreferences$Editor var35 = var3.putInt(var33, var34);
        } else {
            StringBuilder var36 = new StringBuilder("security_");
            var36.append(p0);
            String var37 = var36.toString();
            SharedPreferences$Editor var38 = var3.putInt(var37, -1);
        }
        if (1 != 0) {
            SharedPreferences$Editor var39 = var3.putInt("count", (var37 + p0));
        }
        boolean var40 = var3.commit();
        return;
    }

    public void y(int p0) {
        Integer var1 = Integer.valueOf(p0);
        Object var2 = this.e.get(var1);
        if (var2 != null) {
            var2.c = true;
        }
        return;
    }
}
