// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        int[] var1 = super.onCreateDrawableState(p0);
        if (0 >= r1) {
            // jump to target [offset 17]
        }
        if (var1[0] != 16843518) {
            // jump to target [offset 7]
        }
        int[] var8 = View.mergeDrawableStates(var1, CheckedActivatedLinearLayout.q);
        return var1;
    }
}
