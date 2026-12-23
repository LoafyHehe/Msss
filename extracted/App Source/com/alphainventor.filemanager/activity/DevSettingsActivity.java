// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.activity.DevSettingsActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.os.Bundle;
import ax.m6.d;
import ax.q0.b;

public class DevSettingsActivity extends d {

    public DevSettingsActivity() {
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
        this.setTitle(2131951806);
        FragmentManager var1 = this.getFragmentManager();
        b var2 = new b();
        FragmentTransaction var3 = var1.beginTransaction();
        FragmentTransaction var4 = var3.replace(2131362349, var2);
        int var5 = var3.commit();
        return;
    }
}
