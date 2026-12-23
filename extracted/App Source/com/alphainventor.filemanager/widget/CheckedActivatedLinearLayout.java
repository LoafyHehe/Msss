// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.widget.CheckedActivatedLinearLayout (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;

public class CheckedActivatedLinearLayout extends LinearLayout {

    private static final int[] q;

    static {
        CheckedActivatedLinearLayout.q = tmp;
        return;
    }

    public CheckedActivatedLinearLayout(Context p0, AttributeSet p1) {
        super(p0, p1);
        return;
    }

    public int[] onCreateDrawableState(int p0) {
        int[] var1 = super.onCreateDrawableState((p0 + p0));
        if (0 < var1.length) {
            if (var1[0] == 16843518) {
                int[] var2 = View.mergeDrawableStates(var1, CheckedActivatedLinearLayout.q);
            }
            continue;
        }
        return var1;
    }
}
