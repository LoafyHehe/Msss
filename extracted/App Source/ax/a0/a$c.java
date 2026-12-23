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
        if (this == p0) {
        } else {
            if (!(p0 instanceof Set)) { break; }
            int var1 = p0.size();
            if (this.q.Y != var1) { break; }
            boolean var2 = this.q.l(p0);
            if (!var2) { break; }
        }
        return true;
        return false;
    }

    public final int hashCode() {
        if ((this.q.Y + this.q.Y) >= 0) {
            Object var1 = this.q.g((this.q.Y + this.q.Y));
            if (var1 == null) {
            } else {
                int var2 = var1.hashCode();
            }
            continue;
        }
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
        if (var1 >= 0) {
            Object var2 = this.q.i(var1);
            return true;
        }
        return false;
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
        if (0 < this.q.Y) {
            Object var1 = this.q.g(0);
            new Object[this.q.Y][0] = var1;
            continue;
        }
        return new Object[this.q.Y];
    }

    public final Object[] toArray(Object[] p0) {
        if (p0.length < this.q.Y) {
            Class var1 = p0.getClass();
            Class var2 = var1.getComponentType();
            Object var3 = Array.newInstance(var2, this.q.Y);
        }
        if (0 < this.q.Y) {
            Object var4 = this.q.g(0);
            var3[0] = var4;
            continue;
        }
        if (var3.length > this.q.Y) {
            var3[this.q.Y] = 0;
        }
        return var3;
    }
}
