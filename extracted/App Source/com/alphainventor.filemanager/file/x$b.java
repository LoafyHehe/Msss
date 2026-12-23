// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.x$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import ax.q7.o;
import ax.y6.t0;

class x$b extends o {

    Context h;
    c$a i;
    String j;
    String k;
    String l;
    x m;
    int n;
    t0 o;
    Activity p;
    String q;
    boolean r;
    boolean s;
    Exception t;

    public x$b(Context p0, Activity p1, Fragment p2, x p3, int p4, c$a p5) {
        super(o$e.X);
        this.h = p0;
        this.p = p1;
        this.m = p3;
        this.i = p5;
        this.n = p4;
        this.o = p2;
        SharedPreferences var1 = p0.getSharedPreferences("NextCloudPrefs", 0);
        g1 var2 = new g1(i.b1);
        int var3 = i.d("version_", p4, var1, 0);
        String var4 = d.q("access_token_", p4, var1, "");
        if (var3 == 0) {
            this.q = var4;
        } else {
            int var5 = x.a1(var3);
            a var6 = a.a();
            String var7 = var6.b(i.b1);
            String var8 = var2.a(var5, var7, var4);
            this.q = var8;
        }
        String var9 = x.Z0(var1, var2, p4);
        this.j = var9;
        if (var9 == null) {
            this.j = "";
        }
        StringBuilder var10 = new StringBuilder("ignorecert_");
        var10.append(p4);
        String var11 = var10.toString();
        boolean var12 = var1.getBoolean(var11, false);
        this.r = var12;
        String var13 = d.q("server_address_", p4, var1, "");
        this.l = var13;
        String var14 = x.b1(var1, var2, p4);
        this.k = var14;
        if (var14 == null) {
            this.k = "";
        }
        if (var3 < 4) {
            if (var3 != 0) {
                boolean var15 = v.j(var4, this.q);
                if (var15) { break; }
            }
            a var16 = a.a();
            String var17 = var16.b(i.b1);
            SharedPreferences$Editor var18 = var1.edit();
            StringBuilder var19 = new StringBuilder("version_");
            var19.append(p4);
            String var20 = var19.toString();
            SharedPreferences$Editor var21 = var18.putInt(var20, 4);
            String var22 = d.c(p4, "access_token_");
            String var23 = var2.e(var17, this.q);
            SharedPreferences$Editor var24 = var21.putString(var22, var23);
            String var25 = d.c(p4, "login_name_");
            String var26 = var2.e(var17, this.j);
            SharedPreferences$Editor var27 = var24.putString(var25, var26);
            String var28 = d.c(p4, "user_name_");
            String var29 = var2.e(var17, this.k);
            SharedPreferences$Editor var30 = var27.putString(var28, var29);
            var30.apply();
        }
        return;
    }

    public Object g(Object[] p0) {
        Boolean var1 = this.w(p0);
        return var1;
    }

    public void q(Object p0) {
        this.x(p0);
        return;
    }

    public void r() {
        if (this.i != null) {
            this.i.H();
        }
        return;
    }

    public Boolean w(Object[] p0) {
        l0.O0(this.h);
        a var1 = b.b(ServerType.TYPE_NEXTCLOUD, this.j, this.q, this.r, 15000L, r6);
        String var2 = x.c1(var1, this.l);
        boolean var3 = TextUtils.isEmpty(this.k);
        if (var3) {
            n var4 = new n();
            i var5 = var4.a(var2);
            l var6 = var5.h();
            i var7 = var6.s("ocs");
            l var8 = var7.h();
            i var9 = var8.s("data");
            l var10 = var9.h();
            i var11 = var10.s("id");
            o var12 = var11.i();
            String var13 = var12.j();
            if (var13 != null) {
                this.k = var13;
                SharedPreferences var14 = this.h.getSharedPreferences("NextCloudPrefs", 0);
                g1 var15 = new g1(i.b1);
                SharedPreferences$Editor var16 = var14.edit();
                StringBuilder var17 = new StringBuilder("user_name_");
                var17.append(this.n);
                String var18 = var17.toString();
                a var19 = a.a();
                String var20 = var19.b(i.b1);
                String var21 = var15.e(var20, this.k);
                SharedPreferences$Editor var22 = var16.putString(var18, var21);
                var22.apply();
            } else {
                b var24 = c.h();
                b var25 = var24.f();
                b var26 = var25.b("INVALID NEXT JSON FORMAT");
                var26.h();
                this.k = this.j;
            }
            var23.printStackTrace();
            this.k = this.j;
        } else {
            String var30 = x.d1(this.l, this.k);
            if (this.m != null) {
                Uri var31 = Uri.parse(var30);
                String var32 = var31.getPath();
                this.m.W0(var30, var32);
                this.m.U0(var1);
                x.e1(this.m, this.l);
                this.m.V0(ServerType.TYPE_NEXTCLOUD);
            }
            return Boolean.TRUE;
            this.t = var27;
            return Boolean.FALSE;
            this.t = var28;
            var28.printStackTrace();
            return Boolean.FALSE;
        }
        this.t = var29;
        int var33 = var29.b();
        if (var33 == 401) {
            this.s = true;
        }
        var29.printStackTrace();
        return Boolean.FALSE;
    }

    public void x(Boolean p0) {
        if (this.s) {
            if (this.m != null) {
                if (this.p != null) {
                    this.m.v1(this.p, this.o, this.l, this.n, this.i);
                    return;
                }
            }
            this.i.W(false, this.t);
            return;
        }
        if (this.i != null) {
            boolean var1 = p0.booleanValue();
            this.i.W(var1, this.t);
        }
        return;
    }
}
