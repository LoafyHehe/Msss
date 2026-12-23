// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c0.a$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c0;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class a$e extends a$a {

    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public a$e(AtomicReferenceFieldUpdater p0, AtomicReferenceFieldUpdater p1, AtomicReferenceFieldUpdater p2, AtomicReferenceFieldUpdater p3, AtomicReferenceFieldUpdater p4) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        new Object().e = p4;
        return;
    }

    public final boolean a(a p0, a$d p1, a$d p2) {
        boolean var1 = this.d.compareAndSet(p0, p1, p2);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        Object var6 = this.d.get(1);
        if (var6 == p1) {
            // jump to target [offset -14]
        }
        return 0;
    }

    public final boolean b(a p0, Object p1, Object p2) {
        boolean var1 = this.e.compareAndSet(p0, p1, p2);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        Object var6 = this.e.get(1);
        if (var6 == p1) {
            // jump to target [offset -14]
        }
        return 0;
    }

    public final boolean c(a p0, a$h p1, a$h p2) {
        boolean var1 = this.c.compareAndSet(p0, p1, p2);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        Object var6 = this.c.get(1);
        if (var6 == p1) {
            // jump to target [offset -14]
        }
        return 0;
    }

    public final void d(a$h p0, a$h p1) {
        this.b.lazySet(p0, p1);
        return;
    }

    public final void e(a$h p0, Thread p1) {
        this.a.lazySet(p0, p1);
        return;
    }
}
