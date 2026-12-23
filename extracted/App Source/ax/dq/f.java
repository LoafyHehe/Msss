// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.dq.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.dq;

import ax.np.d;
import ax.np.f;
import ax.y0.r0;
import ax.yp.a;
import java.util.Iterator;

public final class f extends g implements Iterator, d, a {

    public Object X;
    public Iterator Y;
    public d Z;
    public byte q;

    public final f a() {
        return g.q;
    }

    public final void b(Object p0, r0 p1) {
        this.X = p0;
        this.q = 3;
        this.Z = p1;
        return;
    }

    public final Object c(Iterator p0, r0 p1) {
        boolean var1 = p0.hasNext();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 5]
        }
        return m.a;
        this.Y = m.a;
        this.q = 2;
        this.Z = p1;
        return a.q;
    }

    public final RuntimeException d() {
        if (this.q == 4) {
            // jump to target [offset 35]
        }
        if (this.q == 5) {
            // jump to target [offset 24]
        }
        new StringBuilder("Unexpected state of the iterator: ");
        StringBuilder var8 = new StringBuilder("Unexpected state of the iterator: ").append(this.q);
        String var9 = new StringBuilder("Unexpected state of the iterator: ").toString();
        new IllegalStateException(var9);
        return new IllegalStateException(var9);
        new IllegalStateException("Iterator has failed.");
        return new IllegalStateException("Iterator has failed.");
        new NoSuchElementException();
        return new NoSuchElementException();
    }

    public final void f(Object p0) {
        i.b(p0);
        this.q = 4;
        return;
    }

    public final boolean hasNext() {
        if (this.q == null || this.q == 0) {
            // jump to target [offset 38]
        }
        if (this.q == 1) {
            // jump to target [offset 18]
        }
        if (this.q == 2) {
            // jump to target [offset 15]
        }
        if (this.q == 3) {
            // jump to target [offset 12]
        }
        if (this.q != 4) {
            // jump to target [offset 4]
        }
        return 0;
        RuntimeException var17 = this.d();
        throw var17;
        return 1;
        Class var20 = this.Y.getClass();
        boolean var21 = this.Y.hasNext();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 5]
        }
        this.q = 2;
        return 1;
        this.Y = 4;
        this.q = 5;
        Class var29 = this.Z.getClass();
        this.Z = 4;
        this.Z.f(m.a);
    }

    public final Object next() {
        if (this.q == null || this.q == 0) {
            // jump to target [offset 36]
        }
        if (this.q == 1) {
            // jump to target [offset 33]
        }
        if (this.q == 2) {
            // jump to target [offset 18]
        }
        if (this.q != 3) {
            // jump to target [offset 10]
        }
        this.q = 0;
        this.X = 0;
        return this.X;
        RuntimeException var16 = this.d();
        throw var16;
        this.q = 3;
        Class var19 = this.Y.getClass();
        Object var20 = this.Y.next();
        return var20;
        boolean var22 = this.hasNext();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 7]
        }
        Object var26 = this.next();
        return var26;
        u.q();
        return 0;
    }

    public final void remove() {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
