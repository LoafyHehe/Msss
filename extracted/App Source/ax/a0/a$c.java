// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a0.a$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a0;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public final class a$c implements Set {

    public final a q;

    public a$c(a p0) {
        super();
        this.q = p0;
        return;
    }

    public final boolean add(Object p0) {
        UnsupportedOperationException var1 = new UnsupportedOperationException();
        throw var1;
    }

    public final boolean addAll(Collection p0) {
        UnsupportedOperationException var1 = new UnsupportedOperationException();
        throw var1;
    }

    public final void clear() {
        this.q.clear();
        return;
    }

    public final boolean contains(Object p0) {
        boolean var1 = this.q.containsKey(p0);
        return var1;
    }

    public final boolean containsAll(Collection p0) {
        boolean var1 = this.q.l(p0);
        return var1;
    }

    public final boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        if ((p0 instanceof Set) == null || (p0 instanceof Set) == 0) {
            // jump to target [offset 20]
        }
        int var7 = p0.size();
        if (this.q.Y != var7) {
            // jump to target [offset 10]
        }
        boolean var11 = this.q.l(p0);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final int hashCode() {
        if (this.q.Y < 0) {
            // jump to target [offset 18]
        }
        Object var4 = this.q.g(this.q.Y);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 4]
        }
        int var8 = 0.hashCode();
        return 0;
    }

    public final boolean isEmpty() {
        boolean var1 = this.q.isEmpty();
        return var1;
    }

    public final Iterator iterator() {
        a$b var1 = new a$b(this.q);
        return var1;
    }

    public final boolean remove(Object p0) {
        int var1 = this.q.d(p0);
        if (var1 < 0) {
            // jump to target [offset 7]
        }
        Object var5 = this.q.i(var1);
        return 1;
        return 0;
    }

    public final boolean removeAll(Collection p0) {
        boolean var1 = this.q.m(p0);
        return var1;
    }

    public final boolean retainAll(Collection p0) {
        boolean var1 = this.q.n(p0);
        return var1;
    }

    public final int size() {
        return this.q.Y;
    }

    public final Object[] toArray() {
        if (0 >= this.q.Y) {
            // jump to target [offset 11]
        }
        Object var4 = this.q.g(0);
        new Object[this.q.Y][0] = var4;
        return new Object[this.q.Y];
    }

    public final Object[] toArray(Object[] p0) {
        if (r2 >= this.q.Y) {
            // jump to target [offset 16]
        }
        Class var4 = p0.getClass();
        Class var5 = var4.getComponentType();
        Object var6 = Array.newInstance(var5, this.q.Y);
        if (0 >= this.q.Y) {
            // jump to target [offset 11]
        }
        Object var10 = this.q.g(0);
        var6[0] = var10;
        if (this.q <= this.q.Y) {
            // jump to target [offset 5]
        }
        var6[this.q.Y] = 0;
        return var6;
    }
}
