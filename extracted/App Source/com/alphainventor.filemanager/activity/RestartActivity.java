// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.RestartActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.os.Bundle;
import ax.n.e;

public class RestartActivity extends e {

    public RestartActivity() {
        super();
        return;
    }

    public static void I(RestartActivity p0, int p1) {
        p0.J(p1);
        return;
    }

    private void J(int p0) {
        PackageManager var1 = this.getPackageManager();
        String var2 = this.getPackageName();
        Intent var3 = var1.getLaunchIntentForPackage(var2);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 11]
        }
        Intent var7 = var3.addFlags(268468224);
        this.startActivity(var3);
        this.finish();
        Process.killProcess(p0);
        return;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        Intent var2 = this.getIntent();
        int var3 = var2.getIntExtra("pid", -1);
        int var4 = Process.myPid();
        if (var3 <= 0) {
            // jump to target [offset 7]
        }
        if (var3 == var4) {
            // jump to target [offset 5]
        }
        Process.killProcess(var3);
        Looper var12 = Looper.getMainLooper();
        Handler var13 = new Handler(var12);
        e var14 = new e(this, var4);
        boolean var15 = var13.postDelayed(var14, 150L, r3);
        return;
    }
}
