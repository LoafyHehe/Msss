// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.activity.SettingsActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.os.Bundle;
import ax.m6.d;
import ax.q0.b;

public class SettingsActivity extends d {

    public SettingsActivity() {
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
        this.setTitle(2131952317);
        FragmentManager var1 = this.getSupportFragmentManager();
        Fragment var2 = var1.B(2131362349);
        if (var2 == null) {
            a var3 = new a(var1);
            k1 var4 = new k1();
            var3.g(2131362349, var4, null);
            int var5 = var3.i(false);
        }
        View var6 = this.findViewById(2131363058);
        SettingsActivity$a var7 = new SettingsActivity$a(this);
        var6.setNavigationOnClickListener(var7);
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
