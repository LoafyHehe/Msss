// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.widget.BlockTouchFrameLayout (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;

public class BlockTouchFrameLayout extends FrameLayout {

    public BlockTouchFrameLayout(Context p0, AttributeSet p1) {
        super(p0, p1);
        return;
    }

    public boolean isClickable() {
        return 0;
    }

    public boolean onTouchEvent(MotionEvent p0) {
        int var1 = p0.getAction();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        boolean var6 = super.onTouchEvent(1);
        return var6;
    }

    public void setOnClickListener(View$OnClickListener p0) {
        b.g("Set click listener on block touch view");
        super.setOnClickListener(p0);
        return;
    }
}
