// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.RadioGroupPreference (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RadioGroup;
import androidx.preference.Preference;
import ax.v4.h;

public class RadioGroupPreference extends Preference {

    private RadioGroup Z0;
    private RadioGroupPreference$a a1;

    public RadioGroupPreference(Context p0, AttributeSet p1) {
        super(p0, p1);
        return;
    }

    public RadioGroup L0() {
        return this.Z0;
    }

    public void M0(RadioGroupPreference$a p0) {
        this.a1 = p0;
        return;
    }

    public void U(h p0) {
        super.U(p0);
        View var2 = p0.N(2131362786);
        this.Z0 = var2;
        if (this.a1 == null || this.a1 == 0) {
            // jump to target [offset 5]
        }
        this.a1.a(p0);
        return;
    }
}
