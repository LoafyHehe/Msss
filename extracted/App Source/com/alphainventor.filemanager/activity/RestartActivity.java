// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (var3 != null) {
            Intent var4 = var3.addFlags(268468224);
            this.startActivity(var3);
        }
        this.finish();
        Process.killProcess(p0);
        return;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        Intent var1 = this.getIntent();
        int var2 = var1.getIntExtra("pid", -1);
        int var3 = Process.myPid();
        if (var2 > 0) {
            if (var2 != var3) {
                Process.killProcess(var2);
            }
        }
        Looper var4 = Looper.getMainLooper();
        Handler var5 = new Handler(var4);
        e var6 = new e(this, var3);
        boolean var7 = var5.postDelayed(var6, 150L, r3);
        return;
    }
}
