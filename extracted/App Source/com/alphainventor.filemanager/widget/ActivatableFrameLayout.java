// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.widget.ActivatableFrameLayout (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;

public class ActivatableFrameLayout extends FrameLayout {

    private ActivatableFrameLayout$a q;

    public ActivatableFrameLayout(Context p0, AttributeSet p1) {
        super(p0, p1);
        return;
    }

    public void setActivated(boolean p0) {
        super.setActivated(p0);
        if (this.q == null || this.q == 0) {
            // jump to target [offset 5]
        }
        this.q.a(p0);
        return;
    }

    public void setOnActivatedListener(ActivatableFrameLayout$a p0) {
        this.q = p0;
        return;
    }
}
