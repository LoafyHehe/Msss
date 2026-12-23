// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        b.f(this, 1);
        super.onCreate(p0);
        this.setContentView(2131558439);
        View var4 = this.findViewById(2131362773);
        this.q = var4;
        Intent var6 = this.getIntent();
        String var7 = var6.getAction();
        Uri var8 = var6.getData();
        boolean var9 = "android.intent.action.VIEW".equals(var7);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 16]
        }
        if (var8 == null || var8 == 0) {
            // jump to target [offset 14]
        }
        SplitApkInstallerActivity$a var16 = new SplitApkInstallerActivity$a(this, this, var8);
        o var17 = var16.h(new String[0]);
        return;
        Toast var19 = Toast.makeText(this, 2131951934, var16);
        var19.show();
        this.finish();
        return;
    }
}
