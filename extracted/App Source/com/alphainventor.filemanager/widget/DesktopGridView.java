// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.widget.DesktopGridView (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.GridView;

public class DesktopGridView extends GridView {

    public DesktopGridView(Context p0, AttributeSet p1) {
        super(p0, p1);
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
}
