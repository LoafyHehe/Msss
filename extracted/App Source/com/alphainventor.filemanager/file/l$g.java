// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        HashMap var3 = new HashMap();
        this.e = var3;
        this.a = p0;
        g1 var6 = new g1(i.P0);
        this.c = var6;
        return;
    }

    private int t(g p0) {
        String var1 = p0.e();
        InetAddress var2 = p0.g();
        int var3 = p0.i();
        Set var4 = this.e.entrySet();
        Iterator var5 = var4.iterator();
        boolean var6 = var5.hasNext();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 57]
        }
        Object var10 = var5.next();
        Object var11 = var10.getValue();
        String var12 = var11.a.b();
        boolean var13 = v.j(var12, var1);
        if (var13 == null || var13 == 0) {
            // jump to target [offset -28]
        }
        String var17 = var11.a.d();
        String var18 = var2.getHostAddress();
        boolean var19 = v.j(var17, var18);
        if (var19 == null || var19 == 0) {
            // jump to target [offset -42]
        }
        int var23 = var11.a.h();
        if (var23 != var3) {
            // jump to target [offset -48]
        }
        Object var27 = var10.getKey();
        int var28 = var27.intValue();
        return var28;
        return 0;
    }

    private void w(SharedPreferences$Editor p0, int p1, String p2, String p3, String p4) {
        String var1 = this.c.e(p2, p3);
        String var2 = this.c.e(p2, p4);
        StringBuilder var3 = new StringBuilder("version_");
        StringBuilder var4 = var3.append(p1);
        String var5 = var3.toString();
        SharedPreferences$Editor var6 = p0.putInt(var5, 4);
        StringBuilder var7 = new StringBuilder("username_");
        StringBuilder var8 = var7.append(p1);
        String var9 = var7.toString();
        SharedPreferences$Editor var10 = var6.putString(var9, var1);
        StringBuilder var11 = new StringBuilder("password_");
        StringBuilder var12 = var11.append(p1);
        String var13 = var11.toString();
        SharedPreferences$Editor var14 = var10.putString(var13, var2);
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
        StringBuilder var15 = var14.append(p0);
        String var16 = var14.toString();
        SharedPreferences$Editor var17 = var13.remove(var16);
        boolean var18 = var17.commit();
        return;
    }

    public s i(int p0) {
        boolean var1 = l.I0(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 47]
        }
        o var5 = this.p(p0);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 20]
        }
        s var9 = new s(i.P0, p0, 0, "", 0, 0, 0L, r9, 0L, r11);
        return var9;
        String var11 = var5.b();
        s var12 = new s(i.P0, p0, var11, "", 0, 0, 0L, 0L, 0L, r12);
        return var12;
        SharedPreferences var14 = this.a.getSharedPreferences("FTPPrefs", 0);
        int var15 = i.d("version_", p0, var14, 0);
        String var16 = d.q("name_", p0, var14, 0);
        String var17 = d.q("username_", p0, var14, "anonymous");
        String var18 = d.q("initialPath_", p0, var14, 0);
        long var19 = l.k("created_", p0, var14, 0L, 0);
        long var20 = l.k("sortindex_", p0, var14, 0L, 0);
        String var21 = d.q("host_", p0, var14, 0);
        if (var15 < 4) {
            // jump to target [offset 12]
        }
        int var25 = l.n0(var15);
        String var26 = this.c.a(var25, var21, var17);
        s var27 = new s(i.P0, p0, var16, var26, var21, var18, var19, 0L, var20, r12);
        return var27;
    }

    public List j() {
        ArrayList var1 = new ArrayList();
        SharedPreferences var2 = this.a.getSharedPreferences("FTPPrefs", 0);
        int var3 = var2.getInt("count", 0);
        if (0 >= var3) {
            // jump to target [offset 21]
        }
        String var7 = d.q("host_", 0, var2, 0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 9]
        }
        s var11 = this.i(0);
        boolean var12 = var1.add(var11);
        return var1;
    }

    public void o(int p0, long p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("FTPPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("sortindex_");
        StringBuilder var4 = var3.append(p0);
        String var5 = var3.toString();
        SharedPreferences$Editor var6 = var2.putLong(var5, p1, r6);
        var2.apply();
        return;
    }

    public o p(int p0) {
        boolean var1 = l.I0(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 20]
        }
        Integer var5 = Integer.valueOf(p0);
        Object var6 = this.e.get(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        return var6.a;
        return 0;
        o var12 = new o();
        SharedPreferences var13 = this.a.getSharedPreferences("FTPPrefs", 0);
        int var14 = i.d("version_", var6.a, var13, 0);
        StringBuilder var15 = new StringBuilder("name_");
        StringBuilder var16 = var15.append(var6.a);
        String var17 = var15.toString();
        String var18 = var13.getString(var17, "");
        var12.q(var18);
        String var20 = d.q("host_", var6.a, var13, "");
        String var21 = d.q("username_", var6.a, var13, "anonymous");
        String var22 = d.q("password_", var6.a, var13, "");
        int var23 = l.n0(var14);
        if (var14 < 4) {
            // jump to target [offset 14]
        }
        String var27 = this.c.a(var23, var20, var21);
        String var28 = this.c.a(var23, var20, var22);
        String var29 = this.c.a(var23, var20, var22);
        boolean var30 = TextUtils.isEmpty(var22);
        if (var30 != null && var30 != 0) {
            // jump to target [offset 11]
        }
        boolean var34 = v.j(var22, var29);
        if (var34 != null && var34 != 0) {
            // jump to target [offset 3]
        }
        SharedPreferences$Editor var38 = var13.edit();
        this.w(var38, var6.a, var20, var27, var29);
        var38.apply();
        var12.s(var20);
        StringBuilder var42 = new StringBuilder("port_");
        StringBuilder var43 = var42.append(var6.a);
        String var44 = var42.toString();
        int var45 = var13.getInt(var44, 21);
        var12.z(var45);
        var12.D(var27);
        var12.y(var29);
        StringBuilder var49 = new StringBuilder("initialPath_");
        StringBuilder var50 = var49.append(var6.a);
        String var51 = var49.toString();
        String var52 = var13.getString(var51, 0);
        var12.v(var52);
        StringBuilder var54 = new StringBuilder("mode_");
        StringBuilder var55 = var54.append(var6.a);
        String var56 = var54.toString();
        boolean var57 = var13.getBoolean(var56, 0);
        var12.w(var57);
        StringBuilder var59 = new StringBuilder("charset_");
        StringBuilder var60 = var59.append(var6.a);
        String var61 = var59.toString();
        String var62 = var13.getString(var61, 0);
        var12.p(var62);
        int var64 = i.d("security_", var6.a, var13, -1);
        if (var64 >= 0) {
            // jump to target [offset 6]
        }
        var12.C(0);
        return var12;
        var12.C(1);
        if (var64 <= 0) {
            // jump to target [offset 3]
        }
        var12.x(1);
        return var12;
    }

    public void q(int p0, o p1, k p2, boolean p3) {
        if (p0 != -100) {
            // jump to target [offset 6]
        }
        int var4 = this.s();
        if (p3 == null || p3 == 0) {
            // jump to target [offset 23]
        }
        l$g$a var8 = new l$g$a(this, p2, var4, p1);
        l$d var9 = new l$d(this.a, p1, var8);
        this.b = var9;
        o var11 = var9.h(new Object[0]);
        return;
        this.x(new Object[0], p1);
        p2.a(i.P0, new Object[0]);
        return;
    }

    public void r(int p0) {
        Integer var1 = Integer.valueOf(p0);
        Object var2 = this.e.get(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 5]
        }
        var2.c = 0;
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
        if (var2 == null || var2 == 0) {
            // jump to target [offset 30]
        }
        Integer var6 = Integer.valueOf(var2);
        Object var7 = this.e.get(var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 16]
        }
        boolean var11 = v.j(var1, var7.b);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 8]
        }
        if (var7.c != 1) {
            // jump to target [offset 3]
        }
        return var2;
        return 0;
    }

    public int v(g p0, String p1, String p2) {
        String var1 = p0.e();
        InetAddress var2 = p0.g();
        int var3 = p0.i();
        String var4 = p0.h();
        boolean var5 = p0.m();
        int var6 = this.t(p0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 68]
        }
        Integer var10 = Integer.valueOf(var6);
        Object var11 = this.e.get(var10);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 54]
        }
        String var15 = var11.a.k();
        boolean var16 = v.j(var15, p1);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 27]
        }
        String var20 = var11.a.g();
        boolean var21 = v.j(var20, p2);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 15]
        }
        boolean var25 = v.j(var4, var11.b);
        if (var25 != null && var25 != 0) {
            // jump to target [offset 6]
        }
        var11.b = var4;
        var11.c = 0;
        return var6;
        var11.a.D(var25);
        var11.a.y(p2);
        var11.b = var4;
        var11.c = 0;
        return var6;
        this.d = var11;
        o var38 = new o();
        var38.q(var11.a);
        String var40 = var2.getHostAddress();
        var38.s(var40);
        var38.z(var3);
        var38.D(var11.a);
        var38.y(p2);
        var38.w(0);
        var38.p(0);
        var38.C(var5);
        l$k var48 = new l$k(var38, var4);
        Integer var49 = Integer.valueOf(this.d);
        Object var50 = this.e.put(var49, var48);
        return this.d;
    }

    public void x(int p0, o p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("FTPPrefs", 0);
        int var2 = var1.getInt("count", 0);
        if (p0 < var2) {
            // jump to target [offset 3]
        }
        SharedPreferences$Editor var6 = var1.edit();
        String var7 = p1.d();
        String var8 = p1.k();
        String var9 = p1.g();
        this.w(var6, p0, var7, var8, var9);
        String var11 = d.c(p0, "host_");
        String var12 = p1.d();
        SharedPreferences$Editor var13 = var6.putString(var11, var12);
        String var14 = d.c(p0, "port_");
        int var15 = p1.h();
        SharedPreferences$Editor var16 = var13.putInt(var14, var15);
        String var17 = d.c(p0, "name_");
        String var18 = p1.b();
        SharedPreferences$Editor var19 = var16.putString(var17, var18);
        String var20 = d.c(p0, "initialPath_");
        String var21 = p1.f();
        SharedPreferences$Editor var22 = var19.putString(var20, var21);
        String var23 = d.c(p0, "charset_");
        String var24 = p1.a();
        SharedPreferences$Editor var25 = var22.putString(var23, var24);
        String var26 = d.c(p0, "mode_");
        boolean var27 = p1.m();
        SharedPreferences$Editor var28 = var25.putBoolean(var26, var27);
        if (1 == null || 1 == 0) {
            // jump to target [offset 36]
        }
        String var32 = d.c(p0, "created_");
        long var33 = System.currentTimeMillis();
        SharedPreferences$Editor var34 = var6.putLong(var32, var33, var8);
        StringBuilder var35 = new StringBuilder("sortindex_");
        StringBuilder var36 = var35.append(p0);
        String var37 = var35.toString();
        long var38 = System.currentTimeMillis();
        SharedPreferences$Editor var39 = var6.putLong(var37, var38, var8);
        boolean var40 = p1.o();
        if (var40 == null || var40 == 0) {
            // jump to target [offset 14]
        }
        String var44 = d.c(p0, "security_");
        boolean var45 = p1.n();
        SharedPreferences$Editor var46 = var6.putInt(var44, var45);
        StringBuilder var47 = new StringBuilder("security_");
        StringBuilder var48 = var47.append(p0);
        String var49 = var47.toString();
        SharedPreferences$Editor var50 = var6.putInt(var49, -1);
        if (1 == null || 1 == 0) {
            // jump to target [offset 7]
        }
        SharedPreferences$Editor var54 = var6.putInt("count", var49);
        boolean var55 = var6.commit();
        return;
    }

    public void y(int p0) {
        Integer var1 = Integer.valueOf(p0);
        Object var2 = this.e.get(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 5]
        }
        var2.c = 1;
        return;
    }
}
