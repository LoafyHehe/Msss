// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        return false;
    }

    public void onApplyWindowsInsets(b p0, boolean p1) {
        return;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        this.setContentView(2131558437);
        this.onSetContentView(true);
        this.setTitle(2131952613);
        FragmentManager var1 = this.getSupportFragmentManager();
        Fragment var2 = var1.B(2131362349);
        if (var2 == null) {
            FragmentManager var3 = this.getSupportFragmentManager();
            Class var4 = var3.getClass();
            a var5 = new a(var3);
            q var6 = new q();
            var5.g(2131362349, var6, null);
            int var7 = var5.i(false);
        }
        return;
    }

    public void onStart() {
        super.onStart();
        a var1 = a.i();
        Class var2 = this.getClass();
        String var3 = var2.getSimpleName();
        var1.q(var3);
        return;
    }

    public void onStop() {
        super.onStop();
        return;
    }
}
