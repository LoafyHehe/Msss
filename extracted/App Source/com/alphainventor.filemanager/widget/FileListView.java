// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.widget.FileListView (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ListView;
import ax.t7.q;

public class FileListView extends ListView implements q {

    private boolean q;

    public FileListView(Context p0, AttributeSet p1) {
        super(p0, p1);
        return;
    }

    public void a() {
        this.q = 1;
        return;
    }

    public void onInitializeAccessibilityNodeInfoForItem(View p0, int p1, AccessibilityNodeInfo p2) {
        super.onInitializeAccessibilityNodeInfoForItem(p0, p1, p2);
        boolean var2 = p2.isSelected();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 6]
        }
        p2.setSelected(0);
        boolean var7 = p2.removeAction(AccessibilityNodeInfo$AccessibilityAction.ACTION_CLEAR_SELECTION);
        boolean var8 = p2.removeAction(AccessibilityNodeInfo$AccessibilityAction.ACTION_SELECT);
        return;
    }

    public boolean onTouchEvent(MotionEvent p0) {
        int var1 = p0.getAction();
        if (this.q == null || this.q == 0) {
            // jump to target [offset 21]
        }
        int var5 = p0.getAction();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 13]
        }
        if (var5 == 1) {
            // jump to target [offset 7]
        }
        if (var5 == 2) {
            // jump to target [offset 3]
        }
        return 1;
        this.q = 0;
        return 1;
        this.q = 0;
        boolean var19 = super.onTouchEvent(p0);
        return var19;
        return 0;
    }
}
