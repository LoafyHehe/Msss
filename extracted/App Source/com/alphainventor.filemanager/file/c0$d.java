// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        g1 var1 = new g1(i.Z0);
        this.f = var1;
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
        String var5 = d.q("email_", p0, var1, null);
        if (var4 >= 4) {
            if (var2 != null) {
                boolean var6 = v.j(var5, var3);
                if (var6) {
                } else {
                }
            }
        }
        boolean var7 = v.j(var2, var3);
        if (var7) {
            if (0 == 0) {
                return false;
            }
        }
        if (var4 >= 4) {
            a var8 = a.a();
            String var9 = var8.b(i.Z0);
            String var10 = this.f.e(var9, var2);
        }
        SharedPreferences$Editor var11 = var1.edit();
        StringBuilder var12 = new StringBuilder("email_");
        var12.append(p0);
        String var13 = var12.toString();
        SharedPreferences$Editor var14 = var11.putString(var13, var10);
        var14.apply();
        return true;
    }

    public void B(Activity p0, boolean p1) {
        g var1 = g.c(p0);
        String var2 = var1.a(i.Z0);
        a$b var3 = a.a();
        a$b var4 = var3.j(a$c.Y);
        a$b var5 = var4.h(var2);
        a$b var6 = var5.i(true);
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
        this.B(p0, true);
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
        var10.append(p0);
        String var11 = var10.toString();
        SharedPreferences$Editor var12 = var9.remove(var11);
        boolean var13 = var12.commit();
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
        s var8 = new s(i.Z0, p0, var5, var2, null, null, var6, r10, var7, r12, var2);
        return var8;
    }

    public List j() {
        ArrayList var1 = new ArrayList();
        SharedPreferences var2 = this.a.getSharedPreferences("PCloudCloudPrefs", 0);
        int var3 = var2.getInt("count", 0);
        if (0 < var3) {
            String var4 = d.q("accountid_", 0, var2, null);
            if (var4 != null) {
                s var5 = this.i(0);
                boolean var6 = var1.add(var5);
            }
            continue;
        }
        return var1;
    }

    public void l(int p0, String p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("PCloudCloudPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("location_name_");
        var3.append(p0);
        String var4 = var3.toString();
        SharedPreferences$Editor var5 = var2.putString(var4, p1);
        var2.apply();
        return;
    }

    public void o(int p0, long p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("PCloudCloudPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("sortindex_");
        var3.append(p0);
        String var4 = var3.toString();
        SharedPreferences$Editor var5 = var2.putLong(var4, p1, r6);
        var2.apply();
        return;
    }

    public void v(a p0, k p1) {
        p1.b(i.Z0);
        this.b = p1;
        this.B(p0, false);
        return;
    }

    public int w(String p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("PCloudCloudPrefs", 0);
        int var2 = var1.getInt("count", 0);
        if (0 < var2) {
            StringBuilder var3 = new StringBuilder("accountid_");
            var3.append(0);
            String var4 = var3.toString();
            boolean var5 = var1.contains(var4);
            if (var5) {
                boolean var6 = TextUtils.isEmpty(p0);
                if (!var6) {
                    String var7 = c0.r0(var1, this.f, 0);
                    boolean var8 = p0.equals(var7);
                    if (var8) {
                        return 0;
                    }
                }
            }
            continue;
        }
        return -1;
    }

    public int x() {
        SharedPreferences var1 = this.a.getSharedPreferences("PCloudCloudPrefs", 0);
        int var2 = var1.getInt("count", 0);
        return var2;
    }

    public void y(int p0, Intent p1) {
        if (p1 == null) {
            if (this.c == null) { break; }
            this.c.W(false, null);
            this.c = null;
            return;
        }
        f var1 = AuthorizationActivity.h(p1);
        int var2 = var1.X.ordinal();
        if (c0$c.a[var2] != 1) {
            if (c0$c.a[var2] != 2) {
                if (c0$c.a[var2] != 3) {
                    if (c0$c.a[var2] != 4) {
                    } else {
                        if (this.c != null) {
                            this.c.W(false, null);
                            this.c = null;
                            return;
                            continue;
                            if (this.b != null) {
                                StringBuilder var5 = new StringBuilder("Account access grant error:\n");
                                var5.append(var1.q0);
                                String var6 = var5.toString();
                                this.b.c(i.Z0, "", 0, "", var6);
                            }
                            if (this.c != null) {
                                this.c.W(false, null);
                                this.c = null;
                                return;
                                if (this.b == null) { break; }
                                this.b.c(i.Z0, "", 0, "", "Account access denied");
                                if (this.c == null) { break; }
                                this.c.W(false, null);
                                this.c = null;
                                return;
                                int var7 = this.x();
                                String var8 = String.valueOf(var1.Z, r4);
                                int var9 = this.w(var8);
                                if (var9 < 0) { break; }
                                this.z(var9, var1);
                                Looper var10 = Looper.getMainLooper();
                                Handler var11 = new Handler(var10);
                                c0$d$a var12 = new c0$d$a(this, var9);
                                boolean var13 = var11.post(var12);
                                return;
                                var3.printStackTrace();
                                if (this.b == null) { break; }
                                this.b.c(i.Z0, "", 0, "", "Exception");
                                if (this.c == null) { break; }
                                this.c.W(false, null);
                                this.c = null;
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    public void z(int p0, f p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("PCloudCloudPrefs", 0);
        int var2 = var1.getInt("count", 0);
        if (p0 >= var2) {
        }
        SharedPreferences$Editor var3 = var1.edit();
        String var4 = c0.q0(var1, this.f, p0);
        String var5 = String.valueOf(p1.Z, r12);
        c0.s0(var3, this.f, p0, p1.Y, var5, var4);
        String var6 = d.c(p0, "apihost_");
        SharedPreferences$Editor var7 = var3.putString(var6, p1.p0);
        String var8 = d.c(p0, "location_name_");
        String var9 = i.Z0.E(this.a);
        SharedPreferences$Editor var10 = var7.putString(var8, var9);
        if (1 != 0) {
            String var11 = d.c(p0, "created_");
            long var12 = System.currentTimeMillis();
            SharedPreferences$Editor var13 = var3.putLong(var11, var12, var5);
            StringBuilder var14 = new StringBuilder("sortindex_");
            var14.append(p0);
            String var15 = var14.toString();
            long var16 = System.currentTimeMillis();
            SharedPreferences$Editor var17 = var3.putLong(var15, var16, var5);
        }
        if (1 != 0) {
            SharedPreferences$Editor var18 = var3.putInt("count", (var15 + p0));
        }
        var3.apply();
        return;
    }
}
