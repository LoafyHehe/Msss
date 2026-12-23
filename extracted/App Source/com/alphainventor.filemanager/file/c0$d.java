// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.c0$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import ax.c7.k;
import ax.nl.f;
import ax.nl.x;
import ax.u6.s;
import ax.x6.g1;
import com.alphainventor.filemanager.activity.a;
import java.util.List;

public class c0$d extends j0 {

    private Context a;
    private k b;
    private c$a c;
    private int d;
    private boolean e;
    g1 f;

    public c0$d(Context p0) {
        super();
        this.a = p0;
        g1 var3 = new g1(i.Z0);
        this.f = var3;
        return;
    }

    public static k p(c0$d p0) {
        return p0.b;
    }

    public static k q(c0$d p0, k p1) {
        p0.b = p1;
        return p1;
    }

    public static c$a r(c0$d p0) {
        return p0.c;
    }

    public static c$a s(c0$d p0, c$a p1) {
        p0.c = p1;
        return p1;
    }

    public static boolean t(c0$d p0) {
        return p0.e;
    }

    public static int u(c0$d p0) {
        return p0.d;
    }

    public boolean A(int p0, x p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("PCloudCloudPrefs", 0);
        String var2 = p1.b();
        String var3 = c0.q0(var1, this.f, p0);
        int var4 = i.d("version_", p0, var1, 0);
        String var5 = d.q("email_", p0, var1, 0);
        if (var4 < 4) {
            // jump to target [offset 12]
        }
        if (var2 == null || var2 == 0) {
            // jump to target [offset 10]
        }
        boolean var12 = v.j(var5, var3);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 4]
        }
        boolean var16 = v.j(var2, var3);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 5]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (var4 < 4) {
            // jump to target [offset 18]
        }
        a var27 = a.a();
        String var28 = var27.b(i.Z0);
        String var29 = this.f.e(var28, var2);
        SharedPreferences$Editor var30 = var1.edit();
        StringBuilder var31 = new StringBuilder("email_");
        StringBuilder var32 = var31.append(p0);
        String var33 = var31.toString();
        SharedPreferences$Editor var34 = var30.putString(var33, var29);
        var34.apply();
        return 1;
    }

    public void B(Activity p0, boolean p1) {
        g var1 = g.c(p0);
        String var2 = var1.a(i.Z0);
        a$b var3 = a.a();
        a$b var4 = var3.j(a$c.Y);
        a$b var5 = var4.h(var2);
        a$b var6 = var5.i(1);
        a$b var7 = var6.f("manageshares");
        a var8 = var7.g();
        Intent var9 = AuthorizationActivity.e(p0, var8);
        p0.startActivityForResult(var9, 10006);
        this.e = p1;
        return;
    }

    public void C(Activity p0, c$a p1, int p2) {
        this.c = p1;
        this.d = p2;
        this.B(p0, 1);
        return;
    }

    public void c(int p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("PCloudCloudPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        SharedPreferences$Editor var3 = c.o("version_", p0, var2);
        SharedPreferences$Editor var4 = c.o("accountid_", p0, var3);
        SharedPreferences$Editor var5 = c.o("email_", p0, var4);
        SharedPreferences$Editor var6 = c.o("location_name_", p0, var5);
        SharedPreferences$Editor var7 = c.o("created_", p0, var6);
        SharedPreferences$Editor var8 = c.o("sortindex_", p0, var7);
        SharedPreferences$Editor var9 = c.o("apihost_", p0, var8);
        StringBuilder var10 = new StringBuilder("token_");
        StringBuilder var11 = var10.append(p0);
        String var12 = var10.toString();
        SharedPreferences$Editor var13 = var9.remove(var12);
        boolean var14 = var13.commit();
        return;
    }

    public s i(int p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("PCloudCloudPrefs", 0);
        String var2 = c0.q0(var1, this.f, p0);
        String var3 = d.c(p0, "location_name_");
        String var4 = i.Z0.E(this.a);
        String var5 = var1.getString(var3, var4);
        long var6 = l.k("created_", p0, var1, 0L, r8);
        long var7 = l.k("sortindex_", p0, var1, 0L, r8);
        s var8 = new s(i.Z0, p0, var5, var2, 0, 0, var6, r10, var7, r12, var2);
        return var8;
    }

    public List j() {
        ArrayList var1 = new ArrayList();
        SharedPreferences var2 = this.a.getSharedPreferences("PCloudCloudPrefs", 0);
        int var3 = var2.getInt("count", 0);
        if (0 >= var3) {
            // jump to target [offset 21]
        }
        String var7 = d.q("accountid_", 0, var2, 0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 9]
        }
        s var11 = this.i(0);
        boolean var12 = var1.add(var11);
        return var1;
    }

    public void l(int p0, String p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("PCloudCloudPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("location_name_");
        StringBuilder var4 = var3.append(p0);
        String var5 = var3.toString();
        SharedPreferences$Editor var6 = var2.putString(var5, p1);
        var2.apply();
        return;
    }

    public void o(int p0, long p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("PCloudCloudPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("sortindex_");
        StringBuilder var4 = var3.append(p0);
        String var5 = var3.toString();
        SharedPreferences$Editor var6 = var2.putLong(var5, p1, r6);
        var2.apply();
        return;
    }

    public void v(a p0, k p1) {
        p1.b(i.Z0);
        this.b = p1;
        this.B(p0, 0);
        return;
    }

    public int w(String p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("PCloudCloudPrefs", 0);
        int var2 = var1.getInt("count", 0);
        if (0 >= var2) {
            // jump to target [offset 44]
        }
        StringBuilder var6 = new StringBuilder("accountid_");
        StringBuilder var7 = var6.append(0);
        String var8 = var6.toString();
        boolean var9 = var1.contains(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 21]
        }
        boolean var13 = TextUtils.isEmpty(p0);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 15]
        }
        String var17 = c0.r0(var1, this.f, 0);
        boolean var18 = p0.equals(var17);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return -1;
    }

    public int x() {
        SharedPreferences var1 = this.a.getSharedPreferences("PCloudCloudPrefs", 0);
        int var2 = var1.getInt("count", 0);
        return var2;
    }

    public void y(int p0, Intent p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 12]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 181]
        }
        this.c.W(0, 0);
        this.c = 0;
        return;
        f var10 = AuthorizationActivity.h(p1);
        int var11 = var10.X.ordinal();
        if (c0$c.a[var11] == 1) {
            // jump to target [offset 92]
        }
        if (c0$c.a[var11] == 2) {
            // jump to target [offset 63]
        }
        if (c0$c.a[var11] == 3) {
            // jump to target [offset 22]
        }
        if (c0$c.a[var11] == 4) {
            // jump to target [offset 4]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 143]
        }
        this.c.W(0, 0);
        this.c = 0;
        return;
        if (this.b == null || this.b == 0) {
            // jump to target [offset 26]
        }
        StringBuilder var33 = new StringBuilder(c0$c.a[var11]);
        StringBuilder var34 = var33.append(var10.q0);
        String var35 = var33.toString();
        this.b.c(i.Z0, "", 0, "", var35);
        if (this.c == null || this.c == 0) {
            // jump to target [offset 100]
        }
        this.c.W(0, 0);
        this.c = 0;
        return;
        if (this.b == null || this.b == 0) {
            // jump to target [offset 14]
        }
        this.b.c(i.Z0, "", 0, "", "Account access denied");
        if (this.c == null || this.c == 0) {
            // jump to target [offset 74]
        }
        this.c.W(0, 0);
        this.c = 0;
        return;
        int var53 = this.x();
        String var54 = String.valueOf(var10.Z, i.Z0);
        int var55 = this.w(var54);
        if (var55 < 0) {
            // jump to target [offset 3]
        }
        this.z(var55, var10);
        Looper var60 = Looper.getMainLooper();
        Handler var61 = new Handler(var60);
        c0$d$a var62 = new c0$d$a(this, var55);
        boolean var63 = var61.post(var62);
        return;
        var55.printStackTrace();
        if (this.b == null || this.b == 0) {
            // jump to target [offset 14]
        }
        this.b.c(i.Z0, "", 0, "", "Exception");
        if (this.c == null || this.c == 0) {
            // jump to target [offset 7]
        }
        this.c.W(0, 0);
        this.c = 0;
        return;
    }

    public void z(int p0, f p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("PCloudCloudPrefs", 0);
        int var2 = var1.getInt("count", 0);
        if (p0 < var2) {
            // jump to target [offset 3]
        }
        SharedPreferences$Editor var6 = var1.edit();
        String var7 = c0.q0(var1, this.f, p0);
        String var8 = String.valueOf(p1.Z, r12);
        c0.s0(var6, this.f, p0, p1.Y, var8, var7);
        String var10 = d.c(p0, "apihost_");
        SharedPreferences$Editor var11 = var6.putString(var10, p1.p0);
        String var12 = d.c(p0, "location_name_");
        String var13 = i.Z0.E(this.a);
        SharedPreferences$Editor var14 = var11.putString(var12, var13);
        if (1 == null || 1 == 0) {
            // jump to target [offset 36]
        }
        String var18 = d.c(p0, "created_");
        long var19 = System.currentTimeMillis();
        SharedPreferences$Editor var20 = var6.putLong(var18, var19, var8);
        StringBuilder var21 = new StringBuilder("sortindex_");
        StringBuilder var22 = var21.append(p0);
        String var23 = var21.toString();
        long var24 = System.currentTimeMillis();
        SharedPreferences$Editor var25 = var6.putLong(var23, var24, var8);
        if (1 == null || 1 == 0) {
            // jump to target [offset 7]
        }
        SharedPreferences$Editor var29 = var6.putInt("count", var23);
        var6.apply();
        return;
    }
}
