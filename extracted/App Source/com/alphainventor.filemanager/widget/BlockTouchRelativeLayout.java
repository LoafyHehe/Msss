// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.widget.BlockTouchRelativeLayout (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;

public class BlockTouchRelativeLayout extends RelativeLayout {

    public BlockTouchRelativeLayout(Context p0, AttributeSet p1) {
        super(p0, p1);
        return;
    }

    public boolean isClickable() {
        return false;
    }

    public boolean onTouchEvent(MotionEvent p0) {
        int var1 = p0.getAction();
        if (var1 == 0) {
            return true;
        }
        boolean var2 = super.onTouchEvent(p0);
        return var2;
    }

    public void setOnClickListener(View$OnClickListener p0) {
        b.g("Set click listener on block touch view");
        super.setOnClickListener(p0);
        return;
    }
}
