// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        return 0;
    }

    public void onApplyWindowsInsets(b p0, boolean p1) {
        return;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        this.setContentView(2131558437);
        this.onSetContentView(1);
        this.setTitle(2131951806);
        FragmentManager var5 = this.getFragmentManager();
        b var6 = new b();
        FragmentTransaction var7 = var5.beginTransaction();
        FragmentTransaction var8 = var7.replace(2131362349, var6);
        int var9 = var7.commit();
        return;
    }
}
