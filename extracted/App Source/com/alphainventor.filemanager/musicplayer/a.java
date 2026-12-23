// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.musicplayer.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.musicplayer;

import android.content.Context;
import ax.q7.o;
import java.util.function.Consumer;

final class a {

    private o a;

    public a() {
        super();
        return;
    }

    public static o a(a p0) {
        return p0.a;
    }

    public static o b(a p0, o p1) {
        p0.a = p1;
        return p1;
    }

    public void c() {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 9]
        }
        boolean var4 = this.a.f(1);
        this.a = 0;
        return;
    }

    public void d(Context p0, String p1, boolean p2, Consumer p3) {
        this.c();
        boolean var2 = d.h(p1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        return;
        Context var7 = p0.getApplicationContext();
        a$a var8 = new a$a(this, o$e.p0, p2, var7, p1, p3);
        this.a = var8;
        o var10 = var8.i(new Void[0]);
        return;
    }
}
