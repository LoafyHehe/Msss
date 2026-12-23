// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.g$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import ax.c7.k;
import ax.q9.a;
import ax.u6.s;
import java.util.List;

public class g$a extends j0 {

    Context a;
    boolean b;
    g$b c;
    WeakReference d;

    public g$a(Context p0) {
        super();
        this.a = p0;
        return;
    }

    public void c(int p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("DropboxPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        SharedPreferences$Editor var3 = c.o("version_", p0, var2);
        SharedPreferences$Editor var4 = c.o("app_userid_", p0, var3);
        SharedPreferences$Editor var5 = c.o("app_accountid_", p0, var4);
        SharedPreferences$Editor var6 = c.o("access_token_", p0, var5);
        SharedPreferences$Editor var7 = c.o("credential_", p0, var6);
        SharedPreferences$Editor var8 = c.o("app_name_", p0, var7);
        SharedPreferences$Editor var9 = c.o("location_name_", p0, var8);
        SharedPreferences$Editor var10 = c.o("app_email_", p0, var9);
        SharedPreferences$Editor var11 = c.o("app_rootspaceid_", p0, var10);
        SharedPreferences$Editor var12 = c.o("app_userootspace_", p0, var11);
        SharedPreferences$Editor var13 = c.o("created_", p0, var12);
        StringBuilder var14 = new StringBuilder("sortindex_");
        StringBuilder var15 = var14.append(p0);
        String var16 = var14.toString();
        SharedPreferences$Editor var17 = var13.remove(var16);
        boolean var18 = var17.commit();
        return;
    }

    public s i(int p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("DropboxPrefs", 0);
        String var2 = d.q("app_name_", p0, var1, 0);
        g1 var3 = new g1(i.V0);
        String var4 = g.n0(var1, var3, p0);
        boolean var5 = TextUtils.isEmpty(var4);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        String var9 = d.c(p0, "location_name_");
        String var10 = i.V0.E(this.a);
        String var11 = var1.getString(var9, var10);
        long var12 = l.k("created_", p0, var1, 0L, r7);
        long var13 = l.k("sortindex_", p0, var1, 0L, r7);
        s var14 = new s(i.V0, p0, var11, var4, 0, 0, var12, var12, var13, r10, var4);
        return var14;
    }

    public List j() {
        ArrayList var1 = new ArrayList();
        SharedPreferences var2 = this.a.getSharedPreferences("DropboxPrefs", 0);
        int var3 = var2.getInt("count", 0);
        if (0 >= var3) {
            // jump to target [offset 29]
        }
        String var7 = d.q("credential_", 0, var2, 0);
        String var8 = d.q("access_token_", 0, var2, 0);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 4]
        }
        if (var8 == null || var8 == 0) {
            // jump to target [offset 9]
        }
        s var15 = this.i(0);
        boolean var16 = var1.add(var15);
        return var1;
    }

    public void l(int p0, String p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("DropboxPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("location_name_");
        StringBuilder var4 = var3.append(p0);
        String var5 = var3.toString();
        SharedPreferences$Editor var6 = var2.putString(var5, p1);
        boolean var7 = var2.commit();
        return;
    }

    public void o(int p0, long p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("DropboxPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("sortindex_");
        StringBuilder var4 = var3.append(p0);
        String var5 = var3.toString();
        SharedPreferences$Editor var6 = var2.putLong(var5, p1, r6);
        var2.apply();
        return;
    }

    public void p(Activity p0, k p1) {
        WeakReference var1 = new WeakReference(p1);
        this.d = var1;
        p1.b(i.V0);
        boolean var4 = g.r0(p0);
        this.b = var4;
        if (var4 != null && var4 != 0) {
            // jump to target [offset 10]
        }
        p1.c(i.V0, 0, 0, 0, 0);
        return;
    }

    public void q(Activity p0, k p1, int p2, boolean p3) {
        this.w(p2, p3);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 7]
        }
        p1.a(i.V0, p2);
        return;
    }

    public int r(String p0, String p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("DropboxPrefs", 0);
        int var2 = var1.getInt("count", 0);
        g1 var3 = new g1(i.V0);
        if (0 >= var2) {
            // jump to target [offset 92]
        }
        StringBuilder var7 = new StringBuilder("app_accountid_");
        StringBuilder var8 = var7.append(0);
        String var9 = var7.toString();
        boolean var10 = var1.contains(var9);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 19]
        }
        boolean var14 = TextUtils.isEmpty(p0);
        if (var14 != null && var14 != 0) {
            // jump to target [offset 63]
        }
        String var18 = g.s0(var1, var3, 0);
        boolean var19 = p0.equals(var18);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 53]
        }
        StringBuilder var23 = new StringBuilder("app_name_");
        StringBuilder var24 = var23.append(0);
        String var25 = var23.toString();
        boolean var26 = var1.contains(var25);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 32]
        }
        boolean var30 = TextUtils.isEmpty(p1);
        if (var30 != null && var30 != 0) {
            // jump to target [offset 26]
        }
        StringBuilder var34 = new StringBuilder("app_name_");
        StringBuilder var35 = var34.append(0);
        String var36 = var34.toString();
        String var37 = var1.getString(var36, 0);
        boolean var38 = p1.equals(var37);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return -1;
    }

    public int s() {
        SharedPreferences var1 = this.a.getSharedPreferences("DropboxPrefs", 0);
        int var2 = var1.getInt("count", 0);
        return var2;
    }

    public void t(Activity p0) {
        if (this.b == null || this.b == 0) {
            // jump to target [offset 60]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 14]
        }
        o$f var7 = this.c.m();
        boolean var8 = var7.equals(o$f.Y);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 44]
        }
        Object var12 = this.d.get();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 30]
        }
        a var16 = a.a();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 15]
        }
        g$b var20 = new g$b(p0, var12, var16);
        this.c = var20;
        o var22 = var20.i(new Void[0]);
        var12.c(i.V0, 0, 0, 0, 0);
        this.b = 0;
        return;
    }

    public void u(int p0, a p1) {
        g1 var1 = new g1(i.V0);
        SharedPreferences var2 = this.a.getSharedPreferences("DropboxPrefs", 0);
        SharedPreferences$Editor var3 = var2.edit();
        int var4 = i.d("version_", p0, var2, 0);
        if (var4 >= 3) {
            // jump to target [offset 17]
        }
        StringBuilder var8 = new StringBuilder("version_");
        StringBuilder var9 = var8.append(p0);
        String var10 = var8.toString();
        SharedPreferences$Editor var11 = var3.putInt(var10, 3);
        String var12 = d.c(p0, "credential_");
        a var13 = a.a();
        String var14 = var13.b(i.V0);
        String var15 = p1.toString();
        String var16 = var1.e(var14, var15);
        SharedPreferences$Editor var17 = var3.putString(var12, var16);
        boolean var18 = var3.commit();
        return;
    }

    public void v(int p0, String p1, String p2, String p3, String p4, String p5, a p6) {
        SharedPreferences var1 = this.a.getSharedPreferences("DropboxPrefs", 0);
        int var2 = var1.getInt("count", 0);
        if (p0 < var2) {
            // jump to target [offset 3]
        }
        g1 var6 = new g1(i.V0);
        SharedPreferences$Editor var7 = var1.edit();
        a var8 = a.a();
        String var9 = var8.b(i.V0);
        StringBuilder var10 = new StringBuilder("version_");
        StringBuilder var11 = var10.append(p0);
        String var12 = var10.toString();
        SharedPreferences$Editor var13 = var7.putInt(var12, 4);
        String var14 = d.c(p0, "app_accountid_");
        String var15 = var6.e(var9, p1);
        SharedPreferences$Editor var16 = var13.putString(var14, var15);
        StringBuilder var17 = new StringBuilder("app_name_");
        StringBuilder var18 = var17.append(p0);
        String var19 = var17.toString();
        SharedPreferences$Editor var20 = var16.putString(var19, p2);
        String var21 = d.c(p0, "access_token_");
        String var22 = var6.e(var9, p5);
        SharedPreferences$Editor var23 = var20.putString(var21, var22);
        String var24 = d.c(p0, "app_email_");
        String var25 = var6.e(var9, p3);
        SharedPreferences$Editor var26 = var23.putString(var24, var25);
        StringBuilder var27 = new StringBuilder("app_rootspaceid_");
        StringBuilder var28 = var27.append(p0);
        String var29 = var27.toString();
        SharedPreferences$Editor var30 = var26.putString(var29, p4);
        String var31 = d.c(p0, "location_name_");
        String var32 = i.V0.E(this.a);
        SharedPreferences$Editor var33 = var30.putString(var31, var32);
        if (p6 == null || p6 == 0) {
            // jump to target [offset 26]
        }
        String var37 = d.c(p0, "credential_");
        a var38 = a.a();
        String var39 = var38.b(i.V0);
        String var40 = p6.toString();
        String var41 = var6.e(var39, var40);
        SharedPreferences$Editor var42 = var7.putString(var37, var41);
        StringBuilder var43 = new StringBuilder(var37);
        StringBuilder var44 = var43.append(p0);
        String var45 = var43.toString();
        SharedPreferences$Editor var46 = var7.putString(var45, 0);
        if (1 == null || 1 == 0) {
            // jump to target [offset 36]
        }
        String var50 = d.c(p0, "created_");
        long var51 = System.currentTimeMillis();
        SharedPreferences$Editor var52 = var7.putLong(var50, var51, var40);
        StringBuilder var53 = new StringBuilder("sortindex_");
        StringBuilder var54 = var53.append(p0);
        String var55 = var53.toString();
        long var56 = System.currentTimeMillis();
        SharedPreferences$Editor var57 = var7.putLong(var55, var56, var40);
        if (1 == null || 1 == 0) {
            // jump to target [offset 6]
        }
        SharedPreferences$Editor var61 = var7.putInt("count", p0);
        boolean var62 = var7.commit();
        return;
    }

    public void w(int p0, boolean p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("DropboxPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("app_userootspace_");
        StringBuilder var4 = var3.append(p0);
        String var5 = var3.toString();
        SharedPreferences$Editor var6 = var2.putBoolean(var5, p1);
        boolean var7 = var2.commit();
        return;
    }
}
