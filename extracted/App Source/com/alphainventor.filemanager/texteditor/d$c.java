// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.texteditor.d$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.texteditor;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;

final class d$c implements ActionMode$Callback {

    final d q;

    private d$c(d p0) {
        this.q = p0;
        super();
        return;
    }

    public d$c(d p0, d$a p1) {
        this(p0);
        return;
    }

    public boolean onActionItemClicked(ActionMode p0, MenuItem p1) {
        int var1 = p1.getGroupId();
        if (var1 != 1) {
            // jump to target [offset 18]
        }
        Intent var5 = p1.getIntent();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 12]
        }
        Intent var9 = p1.getIntent();
        d.S(this.q, var9);
        return 1;
        int var12 = var9.getItemId();
        if (var12 != 16908319) {
            // jump to target [offset 15]
        }
        b var16 = d.R(this.q);
        var16.T1();
        this.q.invalidate();
        return 1;
        if (var16 != 16908320) {
            // jump to target [offset 12]
        }
        b var23 = d.R(this.q);
        var23.V();
        if (var16 != 16908321) {
            // jump to target [offset 49]
        }
        b var28 = d.R(this.q);
        var28.N();
        b var30 = d.R(this.q);
        b var31 = d.R(this.q);
        l var32 = var31.getCursor();
        int var33 = var32.n();
        b var34 = d.R(this.q);
        l var35 = var34.getCursor();
        int var36 = var35.m();
        var30.Y1(var33, var36);
        if (var33 != 16908322) {
            // jump to target [offset 54]
        }
        b var41 = d.R(this.q);
        var41.G1();
        b var43 = d.R(this.q);
        b var44 = d.R(this.q);
        l var45 = var44.getCursor();
        int var46 = var45.n();
        b var47 = d.R(this.q);
        l var48 = var47.getCursor();
        int var49 = var48.m();
        var43.Y1(var46, var49);
        this.q.d();
        return 1;
        return 0;
    }

    public boolean onCreateActionMode(ActionMode p0, Menu p1) {
        boolean var1 = d.P(this.q);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        MenuItem var6 = p1.add(0, 16908320, 0, 17039363);
        var6.setShowAsAction(1);
        MenuItem var8 = p1.add(0, 16908321, 1, 17039361);
        var8.setShowAsAction(1);
        MenuItem var10 = p1.add(0, 16908322, 2, 17039371);
        var10.setShowAsAction(1);
        MenuItem var12 = p1.add(0, 16908319, 3, 17039373);
        var12.setShowAsAction(1);
        d.Q(this.q, p1);
        boolean var15 = this.onPrepareActionMode(p0, p1);
        return var15;
    }

    public void onDestroyActionMode(ActionMode p0) {
        ActionMode var1 = d.T(this.q);
        if (var1 != p0) {
            // jump to target [offset 8]
        }
        ActionMode var5 = d.U(this.q, 0);
        return;
    }

    public boolean onPrepareActionMode(ActionMode p0, Menu p1) {
        boolean var1 = d.P(this.q);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 6]
        }
        p0.finish();
        return 0;
        b var7 = d.R(this.q);
        l var8 = var7.getCursor();
        boolean var9 = var8.p();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 38]
        }
        b var13 = d.R(this.q);
        l var14 = var13.getCursor();
        int var15 = var14.l();
        b var16 = d.R(this.q);
        l var17 = var16.getCursor();
        int var18 = var17.g();
        if (var15 > 100000) {
            // jump to target [offset 4]
        }
        p1.setGroupVisible(1, 0);
        MenuItem var23 = p1.findItem(16908320);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 16]
        }
        b var27 = d.R(this.q);
        boolean var28 = var27.Y0();
        if (var28 == null || var28 == 0) {
            // jump to target [offset 4]
        }
        MenuItem var32 = var23.setVisible(0);
        MenuItem var33 = p1.findItem(16908321);
        MenuItem var34 = var33.setVisible(var9);
        MenuItem var35 = p1.findItem(16908322);
        b var36 = d.R(this.q);
        boolean var37 = var36.Y0();
        if (var37 == null || var37 == 0) {
            // jump to target [offset 16]
        }
        b var41 = d.R(this.q);
        boolean var42 = var41.E0();
        if (var42 == null || var42 == 0) {
            // jump to target [offset 4]
        }
        MenuItem var46 = var35.setVisible(0);
        MenuItem var47 = p1.findItem(16908319);
        b var48 = d.R(this.q);
        g var49 = var48.getText();
        int var50 = var49.length();
        if (var50 <= 0) {
            // jump to target [offset 3]
        }
        MenuItem var54 = var47.setVisible(1);
        return 1;
    }
}
