// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.d$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;
import ax.c7.k;
import ax.u6.s;
import com.alphainventor.filemanager.activity.a;
import java.util.List;

public class d$f extends j0 {

    Context a;

    public d$f(Context p0) {
        super();
        this.a = p0;
        return;
    }

    public void c(int p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("BoxCloudPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        SharedPreferences$Editor var3 = c.o("accountid_", p0, var2);
        SharedPreferences$Editor var4 = c.o("email_", p0, var3);
        SharedPreferences$Editor var5 = c.o("display_name_", p0, var4);
        SharedPreferences$Editor var6 = c.o("location_name_", p0, var5);
        SharedPreferences$Editor var7 = c.o("created_", p0, var6);
        StringBuilder var8 = new StringBuilder("sortindex_");
        var8.append(p0);
        String var9 = var8.toString();
        SharedPreferences$Editor var10 = var7.remove(var9);
        boolean var11 = var10.commit();
        return;
    }

    public s i(int p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("BoxCloudPrefs", 0);
        String var2 = d.q("email_", p0, var1, null);
        String var3 = d.c(p0, "location_name_");
        String var4 = i.a1.E(this.a);
        String var5 = var1.getString(var3, var4);
        long var6 = l.k("created_", p0, var1, 0L, r7);
        long var7 = l.k("sortindex_", p0, var1, 0L, r7);
        s var8 = new s(i.a1, p0, var5, var2, null, null, var6, var6, var7, r10, var2);
        return var8;
    }

    public List j() {
        ArrayList var1 = new ArrayList();
        SharedPreferences var2 = this.a.getSharedPreferences("BoxCloudPrefs", 0);
        int var3 = var2.getInt("count", 0);
        if (0 < var3) {
            String var4 = d.q("email_", 0, var2, null);
            if (var4 != null) {
                s var5 = this.i(0);
                boolean var6 = var1.add(var5);
            }
            continue;
        }
        return var1;
    }

    public void l(int p0, String p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("BoxCloudPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("location_name_");
        var3.append(p0);
        String var4 = var3.toString();
        SharedPreferences$Editor var5 = var2.putString(var4, p1);
        boolean var6 = var2.commit();
        return;
    }

    public void o(int p0, long p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("BoxCloudPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("sortindex_");
        var3.append(p0);
        String var4 = var3.toString();
        SharedPreferences$Editor var5 = var2.putLong(var4, p1, r6);
        var2.apply();
        return;
    }

    public void p(a p0, k p1) {
        p1.b(i.a1);
        d.p0(p0);
        BoxSession var1 = new BoxSession(p0, null);
        d$f$a var2 = new d$f$a(this, p1);
        var1.R(var2);
        h var3 = var1.k(p0);
        return;
    }

    public int q(String p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("BoxCloudPrefs", 0);
        int var2 = var1.getInt("count", 0);
        if (0 < var2) {
            StringBuilder var3 = new StringBuilder("accountid_");
            var3.append(0);
            String var4 = var3.toString();
            boolean var5 = var1.contains(var4);
            if (var5) {
                boolean var6 = TextUtils.isEmpty(p0);
                if (!var6) {
                    StringBuilder var7 = new StringBuilder("accountid_");
                    var7.append(0);
                    String var8 = var7.toString();
                    String var9 = var1.getString(var8, null);
                    boolean var10 = p0.equals(var9);
                    if (var10) {
                        return 0;
                    }
                }
            }
            continue;
        }
        return -1;
    }

    public int r() {
        SharedPreferences var1 = this.a.getSharedPreferences("BoxCloudPrefs", 0);
        int var2 = var1.getInt("count", 0);
        return var2;
    }

    public void s(int p0, BoxAuthentication$BoxAuthenticationInfo p1) {
        BoxUser var1 = p1.K();
        String var2 = var1.I();
        String var3 = var1.G();
        String var4 = var1.J();
        SharedPreferences var5 = this.a.getSharedPreferences("BoxCloudPrefs", 0);
        int var6 = var5.getInt("count", 0);
        if (p0 >= var6) {
        }
        SharedPreferences$Editor var7 = var5.edit();
        StringBuilder var8 = new StringBuilder("accountid_");
        var8.append(p0);
        String var9 = var8.toString();
        SharedPreferences$Editor var10 = var7.putString(var9, var3);
        StringBuilder var11 = new StringBuilder("display_name_");
        var11.append(p0);
        String var12 = var11.toString();
        SharedPreferences$Editor var13 = var10.putString(var12, var2);
        StringBuilder var14 = new StringBuilder("email_");
        var14.append(p0);
        String var15 = var14.toString();
        SharedPreferences$Editor var16 = var13.putString(var15, var4);
        String var17 = d.c(p0, "location_name_");
        String var18 = i.a1.E(this.a);
        SharedPreferences$Editor var19 = var16.putString(var17, var18);
        if (1 != 0) {
            String var20 = d.c(p0, "created_");
            long var21 = System.currentTimeMillis();
            SharedPreferences$Editor var22 = var7.putLong(var20, var21, var18);
            StringBuilder var23 = new StringBuilder("sortindex_");
            var23.append(p0);
            String var24 = var23.toString();
            long var25 = System.currentTimeMillis();
            SharedPreferences$Editor var26 = var7.putLong(var24, var25, var18);
        }
        if (1 != 0) {
            SharedPreferences$Editor var27 = var7.putInt("count", (p0 + 1));
        }
        boolean var28 = var7.commit();
        return;
    }
}
