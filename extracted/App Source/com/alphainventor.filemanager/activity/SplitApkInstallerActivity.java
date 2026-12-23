// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.activity.SplitApkInstallerActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.os.Bundle;
import android.view.View;
import ax.n.e;

public class SplitApkInstallerActivity extends e {

    View q;

    public SplitApkInstallerActivity() {
        super();
        return;
    }

    public void onCreate(Bundle p0) {
        b.f(this, true);
        super.onCreate(p0);
        this.setContentView(2131558439);
        View var1 = this.findViewById(2131362773);
        this.q = var1;
        Intent var2 = this.getIntent();
        String var3 = var2.getAction();
        Uri var4 = var2.getData();
        boolean var5 = "android.intent.action.VIEW".equals(var3);
        if (var5) {
            if (var4 != null) {
                SplitApkInstallerActivity$a var6 = new SplitApkInstallerActivity$a(this, this, var4);
                o var7 = var6.h(new String[0]);
                return;
            }
        }
        Toast var8 = Toast.makeText(this, 2131951934, 1);
        var8.show();
        this.finish();
        return;
    }
}
