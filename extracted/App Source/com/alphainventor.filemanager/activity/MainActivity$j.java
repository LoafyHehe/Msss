// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.activity.MainActivity$j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import ax.c7.b;
import ax.l6.i;

class MainActivity$j implements b {

    final MainActivity a;

    public MainActivity$j(MainActivity p0) {
        this.a = p0;
        super();
        return;
    }

    public void a(i p0, Object p1) {
        int var1 = p0.ordinal();
        switch (MainActivity$a0.a[var1]) { /* cases omitted */ }
        return;
        this.a.v2();
        Context var2 = this.a.getApplicationContext();
        d$f var3 = d.u0(var2);
        var3.p(this.a, this.a.N1);
        return;
        this.a.v2();
        Context var4 = this.a.getApplicationContext();
        b0$a var5 = b0.Z0(var4);
        var5.q(this.a);
        return;
        this.a.v2();
        Context var6 = this.a.getApplicationContext();
        x$c var7 = x.k1(var6);
        var7.s(this.a);
        return;
        this.a.v2();
        Context var8 = this.a.getApplicationContext();
        c0$d var9 = c0.A0(var8);
        var9.v(this.a, this.a.N1);
        return;
        this.a.v2();
        Context var10 = this.a.getApplicationContext();
        m0$e var11 = m0.A0(var10);
        var11.p(this.a, this.a.N1);
        return;
        this.a.v2();
        Context var12 = this.a.getApplicationContext();
        OneDriveFileHelper$j var13 = OneDriveFileHelper.M0(var12);
        var13.p(this.a, this.a.N1);
        return;
        int var14 = f.d.b(this.a, g.a);
        if (var14 == 0) {
            Context var15 = this.a.getApplicationContext();
            m$c var16 = m.I0(var15);
            Intent var17 = var16.s(null);
            w.t0(this.a, var17, 1);
            return;
            Toast var18 = Toast.makeText(this.a, 2131951934, 1);
            var18.show();
            return;
        }
        AlertDialog var19 = f.d.c(this.a, var14, 10002, null);
        var19.show();
        return;
        this.a.v2();
        Context var20 = this.a.getApplicationContext();
        g$a var21 = g.A0(var20);
        var21.p(this.a, this.a.N1);
        return;
        x var22 = new x();
        Bundle var23 = new Bundle();
        var23.putInt(null, 10002);
        int var24 = l0.A0();
        var23.putInt(this.a.N1, var24);
        var23.putSerializable(this.a, i.S0);
        var22.x2(var23);
        boolean var25 = this.a.F(var22, "webdav", 10002);
        return;
        x var26 = new x();
        Bundle var27 = new Bundle();
        var27.putInt(var24, 10002);
        int var28 = f0.G0();
        var27.putInt("webdav", var28);
        var27.putSerializable(this.a, i.Q0);
        var26.x2(var27);
        boolean var29 = this.a.F(var26, "sftp", 10002);
        return;
        x var30 = new x();
        Bundle var31 = new Bundle();
        var31.putInt(var28, 10002);
        int var32 = l.A0();
        var31.putInt("sftp", var32);
        var31.putSerializable(this.a, i.P0);
        var30.x2(var31);
        boolean var33 = this.a.F(var30, "ftp", 10002);
        return;
        x var34 = new x();
        Bundle var35 = new Bundle();
        var35.putInt(var32, 10002);
        var35.putInt("ftp", 0);
        var35.putSerializable(this.a, i.R0);
        var34.x2(var35);
        boolean var36 = this.a.F(var34, "smb", 10002);
        return;
        i var37 = new i();
        boolean var38 = this.a.F(var37, "chooseSmb", 10002);
        return;
    }
}
