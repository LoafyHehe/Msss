// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        CountDownLatch var1 = MainActivity.X0(p0);
        this.k = var1;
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
        if (var1) {
            b.d(this.h);
        }
        boolean var2 = this.k.await(3000L, r2, TimeUnit.MILLISECONDS);
        Thread.sleep(100L, 3000L);
        boolean var3 = u.y();
        if (!var3) {
            boolean var4 = u.t(this.h);
            if (!var4) {
                boolean var5 = u.a(this.h);
                this.i = var5;
                if (var5) {
                    boolean var6 = u.E(this.h);
                    this.j = var6;
                    if (var6) {
                        boolean var7 = t.I();
                        if (var7) { break; }
                        u.A(this.h);
                    } else {
                        b var8 = c.h();
                        b var9 = var8.f();
                        b var10 = var9.b("WebView Locked detected!!");
                        var10.h();
                    }
                }
            }
        }
        boolean var11 = m.D();
        if (var11) {
            boolean var12 = j.c(this.h);
            if (var12) {
                j.q(this.h, false);
                v.d0(this.h, UsbAttachActivity.class, false);
            }
        }
        Context var13 = this.h.getApplicationContext();
        o.f(var13);
        return null;
    }

    public void x(Long p0) {
        boolean var1 = this.h.isFinishing();
        if (var1) {
        } else {
            if (this.i) {
                if (this.j) {
                    u.q(this.h);
                }
                u.g(this.h);
            }
            boolean var2 = l.w(this.h);
            if (var2) {
                this.h.finish();
            }
        }
        return;
    }
}
