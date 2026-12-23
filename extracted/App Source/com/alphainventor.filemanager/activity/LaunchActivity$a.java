// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (p0 != null) {
            p0.printStackTrace();
        }
        if ((p0 instanceof FileNotFoundException)) {
            Toast var2 = Toast.makeText(this.c, 2131952569, 1);
            var2.show();
        } else {
            Toast var3 = Toast.makeText(this.c, 2131951941, 1);
            var3.show();
        }
        this.c.finish();
        return;
    }

    public void b(File p0) {
        View var1 = LaunchActivity.I(this.c);
        var1.setVisibility(8);
        String var2 = p0.getAbsolutePath();
        if (this.a == c0.n0) {
            t var3 = t.z0(var2);
            Intent var4 = y.d(this.c, var3, false);
            Intent var5 = var4.putExtra("extra_temp_file_path", var2);
            Intent var6 = var4.putExtra("extra_temp_file_type", this.b);
            this.c.startActivity(var4);
        } else {
            if (this.a == c0.X) {
                w.h0(this.c, var2, this.b);
            } else {
                if (this.a == c0.q0) {
                    Intent var7 = y.h(this.c, var2);
                    this.c.startActivity(var7);
                } else {
                    b.f();
                    Toast var8 = Toast.makeText(this.c, 2131951941, 1);
                    var8.show();
                }
            }
        }
        this.c.finish();
        return;
    }
}
