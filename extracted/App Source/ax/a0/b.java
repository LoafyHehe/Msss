// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a0.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a0;

import ax.yp.b;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public final class b implements Collection, Set, b {

    public Object[] X;
    public int Y;
    public int[] q;

    public b(int p0) {
        new Object();
        new Object().q = a.a;
        new Object().X = a.b;
        if (p0 <= 0) {
            // jump to target [offset 10]
        }
        new Object().q = new int[p0];
        new Object().X = new Object[p0];
        return;
    }

    public b(Set p0) {
        new b(0);
        boolean var2 = new b(0).addAll(p0);
        return;
    }

    public final boolean add(Object p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 9]
        }
        int var4 = c.i(this, 0, 0);
        int var5 = p0.hashCode();
        int var6 = c.i(this, p0, var5);
        if (var6 < 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.Y < r5) {
            // jump to target [offset 51]
        }
        if (this.Y < 8) {
            // jump to target [offset 6]
        }
        if (this.Y < 4) {
            // jump to target [offset 3]
        }
        this.q = new int[4];
        this.X = new Object[4];
        if (this.Y != this.Y) {
            // jump to target [offset 18]
        }
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 3]
        }
        o0.e(0, this.Y, 6, this.q, new int[4]);
        o0.f(this.X, 0, this.X, this.Y, 6);
        new ConcurrentModificationException();
        throw new ConcurrentModificationException();
        if (var6 >= this.Y) {
            // jump to target [offset 14]
        }
        o0.b(this.X, var6, this.Y, this.q, this.q);
        o0.d(this.X, this.X, this.X, var6, this.Y);
        if (this.Y != this.Y) {
            // jump to target [offset 18]
        }
        if (var6 >= this.X) {
            // jump to target [offset 13]
        }
        array[idx] = var5;
        array[idx] = new ConcurrentModificationException();
        this.Y = this.Y;
        return 1;
        new ConcurrentModificationException();
        throw new ConcurrentModificationException();
    }

    public final boolean addAll(Collection p0) {
        Class var1 = p0.getClass();
        int var2 = p0.size();
        if (r3 >= var2) {
            // jump to target [offset 25]
        }
        this.q = new int[var2];
        this.X = new Object[var2];
        if (this.Y <= 0) {
            // jump to target [offset 13]
        }
        o0.e(0, this.Y, 6, this.q, new int[var2]);
        o0.f(this.X, 0, this.X, this.Y, 6);
        if (this.Y != this.Y) {
            // jump to target [offset 23]
        }
        Iterator var16 = p0.iterator();
        boolean var17 = var16.hasNext();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 12]
        }
        Object var21 = var16.next();
        boolean var22 = this.add(var21);
        return 0;
        new ConcurrentModificationException();
        throw new ConcurrentModificationException();
    }

    public final void clear() {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 13]
        }
        this.q = a.a;
        this.X = a.b;
        this.Y = 0;
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        return;
        new ConcurrentModificationException();
        throw new ConcurrentModificationException();
    }

    public final boolean contains(Object p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 8]
        }
        int var4 = c.i(this, 0, 0);
        int var5 = var4.hashCode();
        int var6 = c.i(this, var4, var5);
        if (var6 < 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final boolean containsAll(Collection p0) {
        Class var1 = p0.getClass();
        Iterator var2 = p0.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 14]
        }
        Object var7 = var2.next();
        boolean var8 = this.contains(var7);
        if (var8 != null && var8 != 0) {
            // jump to target [offset -14]
        }
        return 0;
        return 1;
    }

    public final boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof Set) == null || (p0 instanceof Set) == 0) {
            // jump to target [offset 37]
        }
        int var8 = p0.size();
        if (this.Y == var8) {
            // jump to target [offset 3]
        }
        return 0;
        if (0 >= this.Y) {
            // jump to target [offset 19]
        }
        boolean var16 = p0.contains(this.X[idx]);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }

    public final Object g(int p0) {
        if (this.Y > 1) {
            // jump to target [offset 6]
        }
        this.clear();
        return this.X[idx];
        if (r5 <= 8) {
            // jump to target [offset 48]
        }
        if (this.Y >= r5) {
            // jump to target [offset 43]
        }
        if (this.Y <= 8) {
            // jump to target [offset 6]
        }
        this.q = new int[8];
        this.X = new Object[8];
        if (p0 <= 0) {
            // jump to target [offset 12]
        }
        o0.e(0, p0, 6, this.q, new int[8]);
        o0.f(this.X, 0, this.X, p0, 6);
        if (p0 >= 1) {
            // jump to target [offset 32]
        }
        o0.b(p0, 0, this.Y, this.q, this.q);
        o0.d(this.X, p0, this.X, 0, this.Y);
        if (p0 >= 1) {
            // jump to target [offset 12]
        }
        o0.b(p0, this.X, this.Y, this.X, this.X);
        o0.d(this.X, p0, this.X, this.X, this.Y);
        array[idx] = 0;
        if (this.Y != this.Y) {
            // jump to target [offset 5]
        }
        this.Y = 1;
        return this.X[idx];
        new ConcurrentModificationException();
        throw new ConcurrentModificationException();
    }

    public final int hashCode() {
        if (0 >= this.Y) {
            // jump to target [offset 8]
        }
        return 0;
    }

    public final boolean isEmpty() {
        if (this.Y > 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final Iterator iterator() {
        new b$a(this);
        return new b$a(this);
    }

    public final boolean remove(Object p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 8]
        }
        int var4 = c.i(this, 0, 0);
        int var5 = var4.hashCode();
        int var6 = c.i(this, var4, var5);
        if (var6 < 0) {
            // jump to target [offset 7]
        }
        Object var10 = this.g(var6);
        return 1;
        return 0;
    }

    public final boolean removeAll(Collection p0) {
        Class var1 = p0.getClass();
        Iterator var2 = p0.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 12]
        }
        Object var7 = var2.next();
        boolean var8 = this.remove(var7);
        return 0;
    }

    public final boolean retainAll(Collection p0) {
        Class var1 = p0.getClass();
        if (-1 >= this.Y) {
            // jump to target [offset 19]
        }
        boolean var5 = p0.contains(this.X[idx]);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 6]
        }
        Object var9 = this.g(this.Y);
        return 1;
    }

    public final int size() {
        return this.Y;
    }

    public final Object[] toArray() {
        Object[] var1 = o0.g(this.X, 0, this.Y);
        return var1;
    }

    public final Object[] toArray(Object[] p0) {
        Class var1 = p0.getClass();
        if (r1 >= this.Y) {
            // jump to target [offset 17]
        }
        Class var5 = p0.getClass();
        Class var6 = var5.getComponentType();
        Object var7 = Array.newInstance(var6, this.Y);
        if (r1 <= this.Y) {
            // jump to target [offset 5]
        }
        array[idx] = 0;
        o0.d(this.X, 0, var7, 0, this.Y);
        return var7;
    }

    public final String toString() {
        boolean var1 = this.isEmpty();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        return "{}";
        new StringBuilder(this.Y);
        StringBuilder var7 = new StringBuilder(this.Y).append(123);
        if (0 >= this.Y) {
            // jump to target [offset 27]
        }
        if (0 <= 0) {
            // jump to target [offset 7]
        }
        StringBuilder var14 = new StringBuilder(this.Y).append(", ");
        if (this.X[idx] == this) {
            // jump to target [offset 6]
        }
        StringBuilder var18 = new StringBuilder(this.Y).append(this.X[idx]);
        StringBuilder var19 = new StringBuilder(this.Y).append("(this Set)");
        StringBuilder var20 = new StringBuilder(this.Y).append(125);
        String var21 = new StringBuilder(this.Y).toString();
        return var21;
    }
}
