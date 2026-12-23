// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.texteditor.d$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.texteditor;

import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import ax.eo.b;

final class d$b extends ActionMode$Callback2 {

    private final ActionMode$Callback X;
    private final b q;

    private d$b(b p0, ActionMode$Callback p1) {
        super();
        this.q = p0;
        this.X = p1;
        return;
    }

    public static ActionMode a(b p0, ActionMode$Callback p1) {
        d$b var1 = new d$b(p0, p1);
        ActionMode var2 = p0.startActionMode(var1, 1);
        return var2;
    }

    public static void b(ActionMode p0) {
        p0.invalidateContentRect();
        return;
    }

    public boolean onActionItemClicked(ActionMode p0, MenuItem p1) {
        boolean var1 = this.X.onActionItemClicked(p0, p1);
        return var1;
    }

    public boolean onCreateActionMode(ActionMode p0, Menu p1) {
        boolean var1 = this.X.onCreateActionMode(p0, p1);
        return var1;
    }

    public void onDestroyActionMode(ActionMode p0) {
        this.X.onDestroyActionMode(p0);
        return;
    }

    public void onGetContentRect(ActionMode p0, View p1, Rect p2) {
        l var1 = this.q.getCursor();
        boolean var2 = var1.p();
        if (var2) {
            d$a var3 = this.q.getLeftHandleDescriptor();
        } else {
            d$a var4 = this.q.getInsertHandleDescriptor();
            continue;
        }
        int var5 = this.q.getWidth();
        float var6 = var3.a.centerX();
        int var7 = Math.min(var5, var6);
        int var8 = Math.max(0, var7);
        int var9 = this.q.getHeight();
        int var10 = Math.min(var9, var3.a.top);
        int var11 = Math.max(1, var10);
        int var12 = this.q.getRowHeight();
        int var13 = Math.max(0, (var11 - var12));
        p2.set(var8, var13, ((var11 - var12) + var8), var11);
        return;
    }

    public boolean onPrepareActionMode(ActionMode p0, Menu p1) {
        boolean var1 = this.X.onPrepareActionMode(p0, p1);
        return var1;
    }
}
