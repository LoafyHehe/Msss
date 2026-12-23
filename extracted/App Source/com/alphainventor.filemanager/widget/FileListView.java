// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        this.q = true;
        return;
    }

    public void onInitializeAccessibilityNodeInfoForItem(View p0, int p1, AccessibilityNodeInfo p2) {
        super.onInitializeAccessibilityNodeInfoForItem(p0, p1, p2);
        boolean var1 = p2.isSelected();
        if (var1) {
            p2.setSelected(false);
        }
        boolean var2 = p2.removeAction(AccessibilityNodeInfo$AccessibilityAction.ACTION_CLEAR_SELECTION);
        boolean var3 = p2.removeAction(AccessibilityNodeInfo$AccessibilityAction.ACTION_SELECT);
        return;
    }

    public boolean onTouchEvent(MotionEvent p0) {
        int var1 = p0.getAction();
        if (this.q) {
            int var2 = p0.getAction();
            if (var2 != 0) {
                if (var2 != 1) {
                    if (var2 != 2) {
                    } else {
                        return true;
                        this.q = false;
                        return true;
                        this.q = false;
                    }
                }
            }
        }
        boolean var3 = super.onTouchEvent(p0);
        return var3;
        return false;
    }
}
