// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (var1 == 1) {
            Intent var2 = p1.getIntent();
            if (var2 != null) {
                Intent var3 = p1.getIntent();
                d.S(this.q, var3);
                return true;
            }
        }
        int var4 = p1.getItemId();
        if (var4 == 16908319) {
            b var5 = d.R(this.q);
            var5.T1();
            p0.invalidate();
            return true;
        }
        if (var4 == 16908320) {
            b var6 = d.R(this.q);
            var6.V();
        } else {
            if (var4 == 16908321) {
                b var7 = d.R(this.q);
                var7.N();
                b var8 = d.R(this.q);
                b var9 = d.R(this.q);
                l var10 = var9.getCursor();
                int var11 = var10.n();
                b var12 = d.R(this.q);
                l var13 = var12.getCursor();
                int var14 = var13.m();
                var8.Y1(var11, var14);
            } else {
                if (var4 != 16908322) { break; }
                b var15 = d.R(this.q);
                var15.G1();
                b var16 = d.R(this.q);
                b var17 = d.R(this.q);
                l var18 = var17.getCursor();
                int var19 = var18.n();
                b var20 = d.R(this.q);
                l var21 = var20.getCursor();
                int var22 = var21.m();
                var16.Y1(var19, var22);
            }
        }
        this.q.d();
        return true;
        return false;
    }

    public boolean onCreateActionMode(ActionMode p0, Menu p1) {
        boolean var1 = d.P(this.q);
        if (!var1) {
            return false;
        }
        MenuItem var2 = p1.add(0, 16908320, 0, 17039363);
        var2.setShowAsAction(1);
        MenuItem var3 = p1.add(0, 16908321, 1, 17039361);
        var3.setShowAsAction(1);
        MenuItem var4 = p1.add(0, 16908322, 2, 17039371);
        var4.setShowAsAction(1);
        MenuItem var5 = p1.add(0, 16908319, 3, 17039373);
        var5.setShowAsAction(1);
        d.Q(this.q, p1);
        boolean var6 = this.onPrepareActionMode(p0, p1);
        return var6;
    }

    public void onDestroyActionMode(ActionMode p0) {
        ActionMode var1 = d.T(this.q);
        if (var1 == p0) {
            ActionMode var2 = d.U(this.q, null);
        }
        return;
    }

    public boolean onPrepareActionMode(ActionMode p0, Menu p1) {
        boolean var1 = d.P(this.q);
        if (!var1) {
            p0.finish();
            return false;
        }
        b var2 = d.R(this.q);
        l var3 = var2.getCursor();
        boolean var4 = var3.p();
        if (var4) {
            b var5 = d.R(this.q);
            l var6 = var5.getCursor();
            int var7 = var6.l();
            b var8 = d.R(this.q);
            l var9 = var8.getCursor();
            int var10 = var9.g();
            if ((var7 - var10) <= 100000) {
            } else {
            }
        }
        p1.setGroupVisible(1, false);
        MenuItem var11 = p1.findItem(16908320);
        if (var4) {
            b var12 = d.R(this.q);
            boolean var13 = var12.Y0();
            if (var13) {
            } else {
            }
        }
        MenuItem var14 = var11.setVisible(false);
        MenuItem var15 = p1.findItem(16908321);
        MenuItem var16 = var15.setVisible(var4);
        MenuItem var17 = p1.findItem(16908322);
        b var18 = d.R(this.q);
        boolean var19 = var18.Y0();
        if (var19) {
            b var20 = d.R(this.q);
            boolean var21 = var20.E0();
            if (var21) {
            } else {
            }
        }
        MenuItem var22 = var17.setVisible(false);
        MenuItem var23 = p1.findItem(16908319);
        b var24 = d.R(this.q);
        g var25 = var24.getText();
        int var26 = var25.length();
        if (var26 > 0) {
        }
        MenuItem var27 = var23.setVisible(true);
        return true;
    }
}
