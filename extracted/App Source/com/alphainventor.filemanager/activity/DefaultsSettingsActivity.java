// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.DefaultsSettingsActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.os.Bundle;
import ax.m6.d;
import ax.q0.b;

public class DefaultsSettingsActivity extends d {

    public DefaultsSettingsActivity() {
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
        super.onCreate(p0);
        this.setContentView(2131558437);
        this.onSetContentView(1);
        this.setTitle(2131952613);
        FragmentManager var5 = this.getSupportFragmentManager();
        Fragment var6 = var5.B(2131362349);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 27]
        }
        FragmentManager var10 = this.getSupportFragmentManager();
        Class var11 = var10.getClass();
        a var12 = new a(var10);
        q var13 = new q();
        var12.g(2131362349, var13, 0);
        int var15 = var12.i(0);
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

    public void onStop() {
        super.onStop();
        return;
    }
}
