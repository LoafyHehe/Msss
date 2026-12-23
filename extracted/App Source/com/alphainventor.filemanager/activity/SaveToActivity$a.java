// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.SaveToActivity$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import ax.q7.o;

class SaveToActivity$a extends o {

    Intent h;
    Context i;
    Uri j;
    final SaveToActivity k;

    public SaveToActivity$a(SaveToActivity p0, Context p1, Intent p2, Uri p3) {
        this.k = p0;
        super(o$e.Y);
        this.i = p1;
        this.h = p2;
        this.j = p3;
        return;
    }

    public Object g(Object[] p0) {
        Boolean var1 = this.w(p0);
        return var1;
    }

    public void q(Object p0) {
        this.x(p0);
        return;
    }

    public void r() {
        if (this.k.q == null || this.k.q == 0) {
            // jump to target [offset 6]
        }
        this.k.q.setVisibility(0);
        return;
    }

    public Boolean w(Void[] p0) {
        List var1 = f.b(this.k, this.h, this.j);
        int var2 = var1.size();
        if (var2 <= 0) {
            // jump to target [offset 12]
        }
        c var6 = c.r();
        var6.o(var1);
        return Boolean.TRUE;
        return Boolean.FALSE;
    }

    public void x(Boolean p0) {
        boolean var1 = this.k.isFinishing();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 66]
        }
        boolean var5 = this.k.isDestroyed();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        if (this.k.q == null || this.k.q == 0) {
            // jump to target [offset 7]
        }
        this.k.q.setVisibility(8);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 38]
        }
        boolean var16 = p0.booleanValue();
        if (var16 != null && var16 != 0) {
            // jump to target [offset 13]
        }
        Toast var20 = Toast.makeText(this.i, 2131951941, 1);
        var20.show();
        w.e0(this.i);
        Toast var23 = Toast.makeText(this.i, 2131951934, 1);
        var23.show();
        this.k.finish();
        return;
        boolean var27 = Boolean.TRUE.equals(this.k);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 9]
        }
        c var31 = c.r();
        var31.m();
        return;
    }
}
