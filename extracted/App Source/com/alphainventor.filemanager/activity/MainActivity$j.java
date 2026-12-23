// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        return;
        this.a.v2();
        Context var4 = this.a.getApplicationContext();
        d$f var5 = d.u0(var4);
        var5.p(this.a, this.a.N1);
        return;
        this.a.v2();
        Context var9 = this.a.getApplicationContext();
        b0$a var10 = b0.Z0(var9);
        var10.q(this.a);
        return;
        this.a.v2();
        Context var14 = this.a.getApplicationContext();
        x$c var15 = x.k1(var14);
        var15.s(this.a);
        return;
        this.a.v2();
        Context var19 = this.a.getApplicationContext();
        c0$d var20 = c0.A0(var19);
        var20.v(this.a, this.a.N1);
        return;
        this.a.v2();
        Context var24 = this.a.getApplicationContext();
        m0$e var25 = m0.A0(var24);
        var25.p(this.a, this.a.N1);
        return;
        this.a.v2();
        Context var29 = this.a.getApplicationContext();
        OneDriveFileHelper$j var30 = OneDriveFileHelper.M0(var29);
        var30.p(this.a, this.a.N1);
        return;
        int var33 = f.d.b(this.a, g.a);
        if (var33 != null && var33 != 0) {
            // jump to target [offset 31]
        }
        Context var37 = this.a.getApplicationContext();
        m$c var38 = m.I0(var37);
        Intent var39 = var38.s(0);
        w.t0(this.a, var39, 1);
        return;
        Toast var42 = Toast.makeText(this.a, 2131951934, 1);
        var42.show();
        return;
        AlertDialog var45 = var42.c(this.a, 2131951934, 10002, 0);
        var45.show();
        return;
        this.a.v2();
        Context var49 = this.a.getApplicationContext();
        g$a var50 = g.A0(var49);
        var50.p(this.a, this.a.N1);
        return;
        x var53 = new x();
        Bundle var54 = new Bundle();
        var54.putInt(0, 10002);
        int var56 = l0.A0();
        var54.putInt(this.a.N1, var56);
        var54.putSerializable(this.a, i.S0);
        var53.x2(var54);
        boolean var60 = this.a.F(var53, "webdav", 10002);
        return;
        x var62 = new x();
        Bundle var63 = new Bundle();
        var63.putInt(var56, 10002);
        int var65 = f0.G0();
        var63.putInt("webdav", var65);
        var63.putSerializable(this.a, i.Q0);
        var62.x2(var63);
        boolean var69 = this.a.F(var62, "sftp", 10002);
        return;
        x var71 = new x();
        Bundle var72 = new Bundle();
        var72.putInt(var65, 10002);
        int var74 = l.A0();
        var72.putInt("sftp", var74);
        var72.putSerializable(this.a, i.P0);
        var71.x2(var72);
        boolean var78 = this.a.F(var71, "ftp", 10002);
        return;
        x var80 = new x();
        Bundle var81 = new Bundle();
        var81.putInt(var74, 10002);
        var81.putInt("ftp", 0);
        var81.putSerializable(this.a, i.R0);
        var80.x2(var81);
        boolean var86 = this.a.F(var80, "smb", 10002);
        return;
        i var88 = new i();
        boolean var89 = this.a.F(var88, "chooseSmb", 10002);
        return;
    }
}
