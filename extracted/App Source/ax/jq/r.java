// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.jq.r (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.jq;

import android.content.Context;
import ax.pp.c;
import ax.xc.d0;
import ax.xc.p;
import ax.xc.u3;

public final class r implements b, d0 {

    public final Object X;
    public final Object q;

    public r(Object p0, Object p1) {
        this.q = p0;
        this.X = p1;
        new Object();
        return;
    }

    public static r b(Context p0) {
        File var1 = p0.getFilesDir();
        new File(var1, "generatefid.lock");
        new RandomAccessFile(new File(var1, "generatefid.lock"), "rw");
        FileChannel var4 = e.m(new RandomAccessFile(new File(var1, "generatefid.lock"), "rw"));
        FileLock var5 = var4.lock();
        new r(var4, var5);
        return new r(var4, var5);
        int var8 = Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", new r(var4, var5));
        if (0 == null || 0 == 0) {
            // jump to target [offset 7]
        }
        0.release();
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.close();
        return 0;
    }

    public u3 a(p p0) {
        u3 var1 = this.q.c();
        var1.f(this.X, p0);
        Object var3 = var1.d.put(this.X, Boolean.TRUE);
        return var1;
    }

    public void d() {
        this.X.release();
        this.q.close();
        return;
        int var4 = Log.e("CrossProcessLock", "encountered error while releasing, ignoring", this.q);
        return;
    }

    public Object e(c p0, c p1) {
        if ((p1 instanceof q) == null || (p1 instanceof q) == 0) {
            // jump to target [offset 17]
        }
        if (r3 == null || r3 == 0) {
            // jump to target [offset 6]
        }
        p1.n0 = p1.n0;
        new q(this, p1);
        if (new q(this, p1).n0 == null || new q(this, p1).n0 == 0) {
            // jump to target [offset 19]
        }
        if (new q(this, p1).n0 != 1) {
            // jump to target [offset 10]
        }
        i.b(new q(this, p1).Z);
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b(new q(this, p1).Z);
        new t(this.X, 0);
        new q(this, p1).p0 = new t(this.X, 0);
        new q(this, p1).n0 = 1;
        Object var22 = this.q.e(new t(this.X, 0), new q(this, p1));
        if (var22 != a.q) {
            // jump to target [offset 9]
        }
        return a.q;
        if (a.q.q != new t(this.X, 0)) {
            // jump to target [offset 5]
        }
        return m.a;
        throw a.q;
    }
}
