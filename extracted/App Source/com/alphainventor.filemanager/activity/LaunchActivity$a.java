// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.LaunchActivity$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import ax.x6.c0;
import java.io.File;

class LaunchActivity$a implements h$a {

    final c0 a;
    final String b;
    final LaunchActivity c;

    public LaunchActivity$a(LaunchActivity p0, c0 p1, String p2) {
        this.a = p1;
        this.b = p2;
        this.c = p0;
        super();
        return;
    }

    public void a(Throwable p0) {
        View var1 = LaunchActivity.I(this.c);
        var1.setVisibility(8);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        p0.printStackTrace();
        if ((p0 instanceof FileNotFoundException) == null || (p0 instanceof FileNotFoundException) == 0) {
            // jump to target [offset 13]
        }
        Toast var10 = Toast.makeText(this.c, 2131952569, 1);
        var10.show();
        Toast var12 = Toast.makeText(this.c, 2131951941, 1);
        var12.show();
        this.c.finish();
        return;
    }

    public void b(File p0) {
        View var1 = LaunchActivity.I(this.c);
        var1.setVisibility(8);
        String var3 = p0.getAbsolutePath();
        if (this.a != c0.n0) {
            // jump to target [offset 31]
        }
        t var7 = t.z0(var3);
        Intent var8 = y.d(this.c, var7, 0);
        Intent var9 = var8.putExtra("extra_temp_file_path", var3);
        Intent var10 = var8.putExtra("extra_temp_file_type", this.b);
        this.c.startActivity(var8);
        if (var8 != c0.X) {
            // jump to target [offset 10]
        }
        w.h0(this.c, this.c, this.b);
        if (this.c != c0.q0) {
            // jump to target [offset 14]
        }
        Intent var19 = y.h(this.c, this.c);
        this.c.startActivity(var19);
        b.f();
        Toast var22 = Toast.makeText(this.c, 2131951941, 1);
        var22.show();
        this.c.finish();
        return;
    }
}
