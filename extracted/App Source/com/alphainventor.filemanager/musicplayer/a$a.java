// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return 0;
        if (this.h == null || this.h == 0) {
            // jump to target [offset 9]
        }
        Bitmap var9 = a.t(this.i, this.j);
        return var9;
        Bitmap var11 = a.u(this.i, this.j);
        return var11;
    }

    public void x(Bitmap p0) {
        o var1 = a.a(this.l);
        if (var1 != this) {
            // jump to target [offset 22]
        }
        boolean var5 = this.isCancelled();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        o var9 = a.b(this.l, 0);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 7]
        }
        this.k.accept(p0);
        return;
    }
}
