// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.musicplayer.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.musicplayer;

import android.content.Context;
import android.graphics.Bitmap;
import ax.q7.o;
import java.util.function.Consumer;

class a$a extends o {

    final boolean h;
    final Context i;
    final String j;
    final Consumer k;
    final a l;

    public a$a(a p0, o$e p1, boolean p2, Context p3, String p4, Consumer p5) {
        this.h = p2;
        this.i = p3;
        this.j = p4;
        this.k = p5;
        this.l = p0;
        super(p1);
        return;
    }

    public Object g(Object[] p0) {
        Bitmap var1 = this.w(p0);
        return var1;
    }

    public void q(Object p0) {
        this.x(p0);
        return;
    }

    public Bitmap w(Void[] p0) {
        boolean var1 = this.isCancelled();
        if (var1) {
            return null;
        }
        if (this.h) {
            Bitmap var2 = a.t(this.i, this.j);
            return var2;
        }
        Bitmap var3 = a.u(this.i, this.j);
        return var3;
    }

    public void x(Bitmap p0) {
        o var1 = a.a(this.l);
        if (var1 == this) {
            boolean var2 = this.isCancelled();
            if (var2) {
            } else {
                o var3 = a.b(this.l, null);
                if (p0 != null) {
                    this.k.accept(p0);
                }
            }
        }
        return;
    }
}
