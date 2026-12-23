// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        var14.append(p0);
        String var15 = var14.toString();
        SharedPreferences$Editor var16 = var13.remove(var15);
        boolean var17 = var16.commit();
        return;
    }

    public s i(int p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("DropboxPrefs", 0);
        String var2 = d.q("app_name_", p0, var1, null);
        g1 var3 = new g1(i.V0);
        String var4 = g.n0(var1, var3, p0);
        boolean var5 = TextUtils.isEmpty(var4);
        if (var5) {
        } else {
        }
        String var6 = d.c(p0, "location_name_");
        String var7 = i.V0.E(this.a);
        String var8 = var1.getString(var6, var7);
        long var9 = l.k("created_", p0, var1, 0L, r7);
        long var10 = l.k("sortindex_", p0, var1, 0L, r7);
        s var11 = new s(i.V0, p0, var8, var4, null, null, var9, var9, var10, r10, var4);
        return var11;
    }

    public List j() {
        ArrayList var1 = new ArrayList();
        SharedPreferences var2 = this.a.getSharedPreferences("DropboxPrefs", 0);
        int var3 = var2.getInt("count", 0);
        if (0 < var3) {
            String var4 = d.q("credential_", 0, var2, null);
            String var5 = d.q("access_token_", 0, var2, null);
            if (var4 == null) {
                if (var5 == null) { break; }
            }
            s var6 = this.i(0);
            boolean var7 = var1.add(var6);
            continue;
        }
        return var1;
    }

    public void l(int p0, String p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("DropboxPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("location_name_");
        var3.append(p0);
        String var4 = var3.toString();
        SharedPreferences$Editor var5 = var2.putString(var4, p1);
        boolean var6 = var2.commit();
        return;
    }

    public void o(int p0, long p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("DropboxPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("sortindex_");
        var3.append(p0);
        String var4 = var3.toString();
        SharedPreferences$Editor var5 = var2.putLong(var4, p1, r6);
        var2.apply();
        return;
    }

    public void p(Activity p0, k p1) {
        WeakReference var1 = new WeakReference(p1);
        this.d = var1;
        p1.b(i.V0);
        boolean var2 = g.r0(p0);
        this.b = var2;
        if (!var2) {
            p1.c(i.V0, null, 0, null, null);
        }
        return;
    }

    public void q(Activity p0, k p1, int p2, boolean p3) {
        this.w(p2, p3);
        if (p1 != null) {
            p1.a(i.V0, p2);
        }
        return;
    }

    public int r(String p0, String p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("DropboxPrefs", 0);
        int var2 = var1.getInt("count", 0);
        g1 var3 = new g1(i.V0);
        if (0 < var2) {
            StringBuilder var4 = new StringBuilder("app_accountid_");
            var4.append(0);
            String var5 = var4.toString();
            boolean var6 = var1.contains(var5);
            if (var6) {
                boolean var7 = TextUtils.isEmpty(p0);
                if (var7) { break; }
                String var8 = g.s0(var1, var3, 0);
                boolean var9 = p0.equals(var8);
                if (!var9) { break; }
            } else {
                StringBuilder var10 = new StringBuilder("app_name_");
                var10.append(0);
                String var11 = var10.toString();
                boolean var12 = var1.contains(var11);
                if (!var12) { break; }
                boolean var13 = TextUtils.isEmpty(p1);
                if (var13) { break; }
                StringBuilder var14 = new StringBuilder("app_name_");
                var14.append(0);
                String var15 = var14.toString();
                String var16 = var1.getString(var15, null);
                boolean var17 = p1.equals(var16);
                if (!var17) { break; }
            }
            return 0;
            continue;
        }
        return -1;
    }

    public int s() {
        SharedPreferences var1 = this.a.getSharedPreferences("DropboxPrefs", 0);
        int var2 = var1.getInt("count", 0);
        return var2;
    }

    public void t(Activity p0) {
        if (this.b) {
            if (this.c != null) {
                o$f var1 = this.c.m();
                boolean var2 = var1.equals(o$f.Y);
                if (!var2) { break; }
            }
            Object var3 = this.d.get();
            if (var3 != null) {
                a var4 = a.a();
                if (var4 != null) {
                    g$b var5 = new g$b(p0, var3, var4);
                    this.c = var5;
                    o var6 = var5.i(new Void[0]);
                } else {
                    var3.c(i.V0, null, 0, null, null);
                }
            }
            this.b = false;
        }
        return;
    }

    public void u(int p0, a p1) {
        g1 var1 = new g1(i.V0);
        SharedPreferences var2 = this.a.getSharedPreferences("DropboxPrefs", 0);
        SharedPreferences$Editor var3 = var2.edit();
        int var4 = i.d("version_", p0, var2, 0);
        if (var4 < 3) {
            StringBuilder var5 = new StringBuilder("version_");
            var5.append(p0);
            String var6 = var5.toString();
            SharedPreferences$Editor var7 = var3.putInt(var6, 3);
        }
        String var8 = d.c(p0, "credential_");
        a var9 = a.a();
        String var10 = var9.b(i.V0);
        String var11 = p1.toString();
        String var12 = var1.e(var10, var11);
        SharedPreferences$Editor var13 = var3.putString(var8, var12);
        boolean var14 = var3.commit();
        return;
    }

    public void v(int p0, String p1, String p2, String p3, String p4, String p5, a p6) {
        SharedPreferences var1 = this.a.getSharedPreferences("DropboxPrefs", 0);
        int var2 = var1.getInt("count", 0);
        if (p0 >= var2) {
        }
        g1 var3 = new g1(i.V0);
        SharedPreferences$Editor var4 = var1.edit();
        a var5 = a.a();
        String var6 = var5.b(i.V0);
        StringBuilder var7 = new StringBuilder("version_");
        var7.append(p0);
        String var8 = var7.toString();
        SharedPreferences$Editor var9 = var4.putInt(var8, 4);
        String var10 = d.c(p0, "app_accountid_");
        String var11 = var3.e(var6, p1);
        SharedPreferences$Editor var12 = var9.putString(var10, var11);
        StringBuilder var13 = new StringBuilder("app_name_");
        var13.append(p0);
        String var14 = var13.toString();
        SharedPreferences$Editor var15 = var12.putString(var14, p2);
        String var16 = d.c(p0, "access_token_");
        String var17 = var3.e(var6, p5);
        SharedPreferences$Editor var18 = var15.putString(var16, var17);
        String var19 = d.c(p0, "app_email_");
        String var20 = var3.e(var6, p3);
        SharedPreferences$Editor var21 = var18.putString(var19, var20);
        StringBuilder var22 = new StringBuilder("app_rootspaceid_");
        var22.append(p0);
        String var23 = var22.toString();
        SharedPreferences$Editor var24 = var21.putString(var23, p4);
        String var25 = d.c(p0, "location_name_");
        String var26 = i.V0.E(this.a);
        SharedPreferences$Editor var27 = var24.putString(var25, var26);
        if (p6 != null) {
            String var28 = d.c(p0, "credential_");
            a var29 = a.a();
            String var30 = var29.b(i.V0);
            String var31 = p6.toString();
            String var32 = var3.e(var30, var31);
            SharedPreferences$Editor var33 = var4.putString(var28, var32);
        } else {
            StringBuilder var34 = new StringBuilder("credential_");
            var34.append(p0);
            String var35 = var34.toString();
            SharedPreferences$Editor var36 = var4.putString(var35, null);
        }
        if (1 != 0) {
            String var37 = d.c(p0, "created_");
            long var38 = System.currentTimeMillis();
            SharedPreferences$Editor var39 = var4.putLong(var37, var38, var26);
            StringBuilder var40 = new StringBuilder("sortindex_");
            var40.append(p0);
            String var41 = var40.toString();
            long var42 = System.currentTimeMillis();
            SharedPreferences$Editor var43 = var4.putLong(var41, var42, var26);
        }
        if (1 != 0) {
            SharedPreferences$Editor var44 = var4.putInt("count", (p0 + 1));
        }
        boolean var45 = var4.commit();
        return;
    }

    public void w(int p0, boolean p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("DropboxPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("app_userootspace_");
        var3.append(p0);
        String var4 = var3.toString();
        SharedPreferences$Editor var5 = var2.putBoolean(var4, p1);
        boolean var6 = var2.commit();
        return;
    }
}
