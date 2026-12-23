// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.user.BroadcastPreference (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.user;

import android.content.Context;
import android.preference.Preference;
import android.util.AttributeSet;

public class BroadcastPreference extends Preference implements Preference$OnPreferenceClickListener {

    public BroadcastPreference(Context p0, AttributeSet p1) {
        super(p0, p1);
        this.setOnPreferenceClickListener(this);
        return;
    }

    public boolean onPreferenceClick(Preference p0) {
        Context var1 = this.getContext();
        Intent var2 = this.getIntent();
        var1.sendBroadcast(var2);
        return true;
    }
}
