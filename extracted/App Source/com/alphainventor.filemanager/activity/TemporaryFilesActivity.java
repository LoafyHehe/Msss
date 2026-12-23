// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.TemporaryFilesActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.os.Bundle;
import ax.m6.d;
import ax.q0.b;

public class TemporaryFilesActivity extends d {

    public TemporaryFilesActivity() {
        super();
        return;
    }

    public boolean isContentClipToPadding(boolean p0) {
        return 0;
    }

    public void onApplyWindowsInsets(b p0, boolean p1) {
        return;
    }

    public void onCreate(Bundle p0) {
        b.f(this, 1);
        super.onCreate(p0);
        this.setContentView(2131558437);
        this.onSetContentView(1);
        this.setTitle(2131952685);
        FragmentManager var6 = this.getSupportFragmentManager();
        Fragment var7 = var6.B(2131362349);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 20]
        }
        a var11 = new a(var6);
        q1 var12 = new q1();
        var11.g(2131362349, var12, 0);
        int var14 = var11.i(0);
        View var15 = this.findViewById(2131363058);
        TemporaryFilesActivity$a var16 = new TemporaryFilesActivity$a(this);
        var15.setNavigationOnClickListener(var16);
        return;
    }

    public void onStart() {
        super.onStart();
        a var2 = a.i();
        Class var3 = this.getClass();
        String var4 = var3.getSimpleName();
        var2.q(var4);
        return;
    }
}
