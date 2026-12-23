// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (this.a != null) {
            boolean var1 = this.a.f(true);
            this.a = null;
        }
        return;
    }

    public void d(Context p0, String p1, boolean p2, Consumer p3) {
        this.c();
        boolean var1 = d.h(p1);
        if (!var1) {
            return;
        }
        Context var2 = p0.getApplicationContext();
        a$a var3 = new a$a(this, o$e.p0, p2, var2, p1, p3);
        this.a = var3;
        o var4 = var3.i(new Void[0]);
        return;
    }
}
