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
        if (var1 < 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final boolean containsAll(Collection p0) {
        Iterator var1 = p0.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 14]
        }
        Object var6 = var1.next();
        boolean var7 = this.contains(var6);
        if (var7 != null && var7 != 0) {
            // jump to target [offset -14]
        }
        return 0;
        return 1;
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
        if (var1 < 0) {
            // jump to target [offset 7]
        }
        Object var5 = this.q.i(var1);
        return 1;
        return 0;
    }

    public final boolean removeAll(Collection p0) {
        if (0 >= this.q.Y) {
            // jump to target [offset 23]
        }
        Object var4 = this.q.k(0);
        boolean var5 = p0.contains(var4);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 10]
        }
        Object var9 = this.q.i(0);
        return 1;
    }

    public final boolean retainAll(Collection p0) {
        if (0 >= this.q.Y) {
            // jump to target [offset 23]
        }
        Object var4 = this.q.k(0);
        boolean var5 = p0.contains(var4);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 10]
        }
        Object var9 = this.q.i(0);
        return 1;
    }

    public final int size() {
        return this.q.Y;
    }

    public final Object[] toArray() {
        if (0 >= this.q.Y) {
            // jump to target [offset 11]
        }
        Object var4 = this.q.k(0);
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
        Object var10 = this.q.k(0);
        var6[0] = var10;
        if (this.q <= this.q.Y) {
            // jump to target [offset 5]
        }
        var6[this.q.Y] = 0;
        return var6;
    }
}
