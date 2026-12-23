// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        return 0;
    }

    public void onApplyWindowsInsets(b p0, boolean p1) {
        return;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        this.setContentView(2131558437);
        this.onSetContentView(1);
        this.setTitle(2131952317);
        FragmentManager var5 = this.getSupportFragmentManager();
        Fragment var6 = var5.B(2131362349);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 20]
        }
        a var10 = new a(var5);
        k1 var11 = new k1();
        var10.g(2131362349, var11, 0);
        int var13 = var10.i(0);
        View var14 = this.findViewById(2131363058);
        SettingsActivity$a var15 = new SettingsActivity$a(this);
        var14.setNavigationOnClickListener(var15);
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
