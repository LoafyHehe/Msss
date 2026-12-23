// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.MainActivity$j0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import ax.q7.o;
import java.util.concurrent.CountDownLatch;

public class MainActivity$j0 extends o {

    private MainActivity h;
    private boolean i;
    private boolean j;
    private CountDownLatch k;

    public MainActivity$j0(MainActivity p0) {
        super(o$e.Z);
        this.h = p0;
        CountDownLatch var3 = MainActivity.X0(p0);
        this.k = var3;
        return;
    }

    public Object g(Object[] p0) {
        Long var1 = this.w(p0);
        return var1;
    }

    public void q(Object p0) {
        this.x(p0);
        return;
    }

    public Long w(Long[] p0) {
        boolean var1 = l.v();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        b.d(this.h);
        boolean var6 = this.k.await(3000L, r2, TimeUnit.MILLISECONDS);
        Thread.sleep(100L, 3000L);
        boolean var8 = u.y();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 59]
        }
        boolean var12 = u.t(this.h);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 51]
        }
        boolean var16 = u.a(this.h);
        this.i = var16;
        if (var16 == null || var16 == 0) {
            // jump to target [offset 41]
        }
        boolean var21 = u.E(this.h);
        this.j = var21;
        if (var21 == null || var21 == 0) {
            // jump to target [offset 14]
        }
        boolean var26 = t.I();
        if (var26 != null && var26 != 0) {
            // jump to target [offset 25]
        }
        u.A(this.h);
        b var31 = c.h();
        b var32 = var31.f();
        b var33 = var32.b("WebView Locked detected!!");
        var33.h();
        boolean var35 = m.D();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 23]
        }
        boolean var39 = j.c(this.h);
        if (var39 == null || var39 == 0) {
            // jump to target [offset 15]
        }
        j.q(this.h, 0);
        v.d0(this.h, UsbAttachActivity.class, 0);
        Context var45 = this.h.getApplicationContext();
        o.f(var45);
        return 0;
    }

    public void x(Long p0) {
        boolean var1 = this.h.isFinishing();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        if (this.i == null || this.i == 0) {
            // jump to target [offset 16]
        }
        if (this.j == null || this.j == 0) {
            // jump to target [offset 7]
        }
        u.q(this.h);
        u.g(this.h);
        boolean var13 = l.w(this.h);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 7]
        }
        this.h.finish();
        return;
    }
}
