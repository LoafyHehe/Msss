// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a0.a$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a0;

import java.util.Collection;
import java.util.Iterator;

public final class a$e implements Collection {

    public final a q;

    public a$e(a p0) {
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
        int var1 = this.q.a(p0);
        if (var1 >= 0) {
            return true;
        }
        return false;
    }

    public final boolean containsAll(Collection p0) {
        Iterator var1 = p0.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            boolean var4 = this.contains(var3);
            if (var4) { continue; }
            return false;
        }
        return true;
    }

    public final boolean isEmpty() {
        boolean var1 = this.q.isEmpty();
        return var1;
    }

    public final Iterator iterator() {
        a$f var1 = new a$f(this.q);
        return var1;
    }

    public final boolean remove(Object p0) {
        int var1 = this.q.a(p0);
        if (var1 >= 0) {
            Object var2 = this.q.i(var1);
            return true;
        }
        return false;
    }

    public final boolean removeAll(Collection p0) {
        if (0 < this.q.Y) {
            Object var1 = this.q.k(0);
            boolean var2 = p0.contains(var1);
            if (var2) {
                Object var3 = this.q.i(0);
            }
            continue;
        }
        return false;
    }

    public final boolean retainAll(Collection p0) {
        if (0 < this.q.Y) {
            Object var1 = this.q.k(0);
            boolean var2 = p0.contains(var1);
            if (!var2) {
                Object var3 = this.q.i(0);
            }
            continue;
        }
        return false;
    }

    public final int size() {
        return this.q.Y;
    }

    public final Object[] toArray() {
        if (0 < this.q.Y) {
            Object var1 = this.q.k(0);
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
            Object var4 = this.q.k(0);
            var3[0] = var4;
            continue;
        }
        if (var3.length > this.q.Y) {
            var3[this.q.Y] = 0;
        }
        return var3;
    }
}
