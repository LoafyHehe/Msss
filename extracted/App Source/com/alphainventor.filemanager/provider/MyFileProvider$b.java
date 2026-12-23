// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.provider.MyFileProvider$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.provider;

import ax.q7.o;
import com.alphainventor.filemanager.file.j;
import java.util.concurrent.CountDownLatch;

class MyFileProvider$b extends o {

    MyFileProvider$c h;
    CountDownLatch i;
    j j;
    boolean k;

    public MyFileProvider$b(MyFileProvider$c p0, CountDownLatch p1) {
        super(o$e.Y);
        boolean var2 = v.H();
        this.k = var2;
        this.h = p0;
        this.i = p1;
        return;
    }

    public Object g(Object[] p0) {
        j var1 = this.w(p0);
        return var1;
    }

    public void o() {
        this.i.countDown();
        return;
    }

    public void q(Object p0) {
        this.y(p0);
        return;
    }

    public j w(Void[] p0) {
        o0 var1 = this.h.e();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        k var6 = z.e(var1);
        boolean var7 = var6.a();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 34]
        }
        if (this.k != null && this.k != 0) {
            // jump to target [offset 9]
        }
        boolean var14 = var6.i(0L, r4);
        b var15 = c.h();
        b var16 = var15.f();
        b var17 = var16.b("PROXY FILE OPERATOR NOT CONNECTED");
        var17.h();
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        var6.n0();
        j var24 = var6.A(this.h.d);
        var6.k0(0);
        return var24;
        var6.k0(0);
        throw var24;
        return 0;
    }

    public j x() {
        return this.j;
    }

    public void y(j p0) {
        this.j = p0;
        this.i.countDown();
        return;
    }
}
