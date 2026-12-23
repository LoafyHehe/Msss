// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.x8 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;
import ax.fd.c;
import ax.fd.e;
import ax.fd.f;
import ax.hc.i;
import ax.sc.b;
import ax.sc.f;

public final class x8 implements i9, f, e, c, i {

    public final Object q;

    public x8() {
        new Object();
        new CountDownLatch(1);
        new Object().q = new CountDownLatch(1);
        return;
    }

    public x8(b p0, f p1) {
        new Object();
        new Object().q = p1;
        return;
    }

    public x8(Object p0) {
        this.q = p0;
        new Object();
        return;
    }

    public void accept(Object p0, Object p1) {
        IInterface var1 = p0.w();
        new k4(p1);
        Parcel var3 = Parcel.obtain();
        var3.writeInterfaceToken(var1.f);
        var3.writeStrongBinder(new k4(p1));
        var3.writeInt(1);
        this.q.writeToParcel(var3, 0);
        var1.r(var3, 2);
        return;
    }

    public void b(Object p0) {
        this.q.countDown();
        return;
    }

    public void c() {
        this.q.countDown();
        return;
    }

    public void e(Exception p0) {
        this.q.countDown();
        return;
    }

    public void k(String p0, String p1, Bundle p2) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 19]
        }
        if (this.q.u0 == null || this.q.u0 == 0) {
            // jump to target [offset 14]
        }
        d3.m(this.q.u0.o0);
        this.q.u0.o0.o0.b(p1, "AppId not known when logging event");
        return;
        z2 var11 = this.q.c();
        new v8(this, this.q.u0.o0.o0, p1, "AppId not known when logging event");
        var11.r(new v8(this, this.q.u0.o0.o0, p1, "AppId not known when logging event"));
        return;
    }
}
