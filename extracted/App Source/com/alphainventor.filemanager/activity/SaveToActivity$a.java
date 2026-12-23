// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (this.k.q != null) {
            this.k.q.setVisibility(0);
        }
        return;
    }

    public Boolean w(Void[] p0) {
        List var1 = f.b(this.k, this.h, this.j);
        int var2 = var1.size();
        if (var2 > 0) {
            c var3 = c.r();
            var3.o(var1);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public void x(Boolean p0) {
        boolean var1 = this.k.isFinishing();
        if (!var1) {
            boolean var2 = this.k.isDestroyed();
            if (var2) {
            } else {
                if (this.k.q != null) {
                    this.k.q.setVisibility(8);
                }
                if (p0 != null) {
                    boolean var3 = p0.booleanValue();
                    if (!var3) {
                        Toast var4 = Toast.makeText(this.i, 2131951941, 1);
                        var4.show();
                    } else {
                        w.e0(this.i);
                        Toast var5 = Toast.makeText(this.i, 2131951934, 1);
                        var5.show();
                    }
                }
                this.k.finish();
                return;
            }
        }
        boolean var6 = Boolean.TRUE.equals(p0);
        if (var6) {
            c var7 = c.r();
            var7.m();
        }
        return;
    }
}
