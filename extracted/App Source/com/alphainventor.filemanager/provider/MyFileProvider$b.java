// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        boolean var1 = v.H();
        this.k = var1;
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
        if (var1 == null) {
            return null;
        }
        k var2 = z.e(var1);
        boolean var3 = var2.a();
        if (!var3) {
            if (!this.k) {
                boolean var4 = var2.i(0L, r4);
            } else {
                b var5 = c.h();
                b var6 = var5.f();
                b var7 = var6.b("PROXY FILE OPERATOR NOT CONNECTED");
                var7.h();
            }
            if (0 == 0) {
                return null;
            }
        }
        var2.n0();
        j var8 = var2.A(this.h.d);
        var2.k0(false);
        return var8;
        var2.k0(false);
        throw var9;
        return null;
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
