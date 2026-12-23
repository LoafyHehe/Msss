// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a0.s (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a0;

public class s {

    public Object[] X;
    public int Y;
    public int[] q;

    public s() {
        new s(0);
        return;
    }

    public s(int p0) {
        new Object();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 5]
        }
        new Object().q = new int[p0];
        if (p0 != null && p0 != 0) {
            // jump to target [offset 5]
        }
        new Object().X = new Object[a.b];
        return;
    }

    public s(s p0) {
        new s(0);
        new s(0).h(p0);
        return;
    }

    public final int a(Object p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 14]
        }
        if (1 >= this.Y) {
            // jump to target [offset 28]
        }
        if (this.X[idx] != null && this.X[idx] != 0) {
            // jump to target [offset 4]
        }
        return 1;
        if (1 >= this.Y) {
            // jump to target [offset 16]
        }
        boolean var14 = 1.equals(this.X[idx]);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 5]
        }
        return 1;
        return -1;
    }

    public final void b(int p0) {
        if (r2 >= p0) {
            // jump to target [offset 18]
        }
        int[] var4 = Arrays.copyOf(this.q, p0);
        this.q = var4;
        Object[] var6 = Arrays.copyOf(this.X, p0);
        this.X = var6;
        if (this.Y != this.Y) {
            // jump to target [offset 3]
        }
        return;
        new ConcurrentModificationException();
        throw new ConcurrentModificationException();
    }

    public final int c(int p0, Object p1) {
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 4]
        }
        return -1;
        int var5 = a.a(this.Y, -1, this.q);
        if (var5 >= 0) {
            // jump to target [offset 3]
        }
        boolean var9 = j.a(p1, this.X[idx]);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        return var5;
        if (var9 >= this.Y) {
            // jump to target [offset 24]
        }
        if (this.q[idx] != -1) {
            // jump to target [offset 18]
        }
        boolean var20 = j.a(p1, this.X[idx]);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 3]
        }
        return var9;
        if (var5 < 0) {
            // jump to target [offset 24]
        }
        if (this.q[idx] != -1) {
            // jump to target [offset 18]
        }
        boolean var31 = j.a(p1, this.X[idx]);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 3]
        }
        return var5;
        return -1;
    }

    public final void clear() {
        if (this.Y <= 0) {
            // jump to target [offset 13]
        }
        this.q = a.a;
        this.X = a.b;
        this.Y = 0;
        if (0 > 0) {
            // jump to target [offset 3]
        }
        return;
        new ConcurrentModificationException();
        throw new ConcurrentModificationException();
    }

    public boolean containsKey(Object p0) {
        int var1 = this.d(p0);
        if (var1 < 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean containsValue(Object p0) {
        int var1 = this.a(p0);
        if (var1 < 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final int d(Object p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 7]
        }
        int var4 = this.f();
        return var4;
        int var6 = var4.hashCode();
        int var7 = this.c(var6, var4);
        return var7;
    }

    public final boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof s) == null || (p0 instanceof s) == 0) {
            // jump to target [offset 51]
        }
        if (this.Y == p0.Y) {
            // jump to target [offset 3]
        }
        return 0;
        if (0 >= this.Y) {
            // jump to target [offset 35]
        }
        Object var15 = this.g(0);
        Object var16 = this.k(0);
        Object var17 = p0.get(var15);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 11]
        }
        if (var17 != null && var17 != 0) {
            // jump to target [offset 8]
        }
        boolean var24 = p0.containsKey(var15);
        if (var24 != null && var24 != 0) {
            // jump to target [offset 10]
        }
        return 0;
        boolean var29 = var16.equals(var17);
        if (var29 != null && var29 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        if ((p0 instanceof Map) == null || (p0 instanceof Map) == 0) {
            // jump to target [offset 59]
        }
        int var38 = p0.size();
        if (this.Y == var38) {
            // jump to target [offset 3]
        }
        return 0;
        if (0 >= this.Y) {
            // jump to target [offset 41]
        }
        Object var46 = this.g(0);
        Object var47 = this.k(0);
        Object var48 = p0.get(var46);
        if (var47 != null && var47 != 0) {
            // jump to target [offset 14]
        }
        if (var48 != null && var48 != 0) {
            // jump to target [offset 11]
        }
        boolean var55 = p0.containsKey(var46);
        if (var55 != null && var55 != 0) {
            // jump to target [offset 10]
        }
        return 0;
        boolean var60 = p0.equals(var48);
        if (var60 != null && var60 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }

    public final int f() {
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 4]
        }
        return -1;
        int var5 = a.a(-1, 0, this.q);
        if (var5 >= 0) {
            // jump to target [offset 3]
        }
        if (this.X[idx] != null && this.X[idx] != 0) {
            // jump to target [offset 3]
        }
        return var5;
        if (this.X[idx] >= -1) {
            // jump to target [offset 20]
        }
        if (this.q[idx] != null && this.q[idx] != 0) {
            // jump to target [offset 14]
        }
        if (this.X[idx] != null && this.X[idx] != 0) {
            // jump to target [offset 3]
        }
        return this.X[idx];
        if (var5 < 0) {
            // jump to target [offset 20]
        }
        if (this.q[idx] != null && this.q[idx] != 0) {
            // jump to target [offset 14]
        }
        if (this.X[idx] != null && this.X[idx] != 0) {
            // jump to target [offset 3]
        }
        return var5;
        return this.X[idx];
    }

    public final Object g(int p0) {
        if (p0 < 0) {
            // jump to target [offset 7]
        }
        if (p0 >= this.Y) {
            // jump to target [offset 3]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 8]
        }
        return this.X[idx];
        String var11 = d.c(this.X[idx], "Expected index to be within 0..size()-1, but was ");
        g.l(var11);
        return 0;
    }

    public Object get(Object p0) {
        int var1 = this.d(p0);
        if (var1 < 0) {
            // jump to target [offset 11]
        }
        return this.X[idx];
        return 0;
    }

    public final Object getOrDefault(Object p0, Object p1) {
        int var1 = this.d(p0);
        if (var1 < 0) {
            // jump to target [offset 11]
        }
        return this.X[idx];
        return this.X;
    }

    public final void h(s p0) {
        Class var1 = p0.getClass();
        this.b(this.Y);
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 23]
        }
        if (p0.Y <= 0) {
            // jump to target [offset 37]
        }
        o0.b(0, 0, p0.Y, p0.q, this.q);
        o0.d(p0.X, 0, this.X, 0, this.q);
        this.Y = p0.Y;
        return;
        if (0 >= p0.Y) {
            // jump to target [offset 16]
        }
        Object var16 = p0.X.g(0);
        Object var17 = p0.X.k(0);
        Object var18 = this.put(var16, var17);
        return;
    }

    public final int hashCode() {
        if (0 >= this.Y) {
            // jump to target [offset 21]
        }
        if (this.X[idx] == null || this.X[idx] == 0) {
            // jump to target [offset 7]
        }
        int var7 = this.X[idx].hashCode();
        return 0;
    }

    public final Object i(int p0) {
        if (p0 < 0) {
            // jump to target [offset 136]
        }
        if (p0 >= this.Y) {
            // jump to target [offset 132]
        }
        if (this.Y > 1) {
            // jump to target [offset 6]
        }
        this.clear();
        return this.X[idx];
        if (r8 <= 8) {
            // jump to target [offset 71]
        }
        if (this.Y >= r8) {
            // jump to target [offset 66]
        }
        if (this.Y <= 8) {
            // jump to target [offset 6]
        }
        int[] var21 = Arrays.copyOf(this.q, 8);
        this.q = var21;
        Object[] var23 = Arrays.copyOf(this.X, r8);
        this.X = var23;
        if (this.Y != this.Y) {
            // jump to target [offset 34]
        }
        if (p0 <= 0) {
            // jump to target [offset 13]
        }
        o0.b(0, 0, p0, this.q, this.q);
        o0.d(this.X, 0, this.X, 0, r3);
        if (p0 >= r6) {
            // jump to target [offset 49]
        }
        o0.b(p0, 0, this.Y, this.q, this.q);
        o0.d(this.X, r3, this.X, this.q, 1);
        new ConcurrentModificationException();
        throw new ConcurrentModificationException();
        if (new ConcurrentModificationException() >= r6) {
            // jump to target [offset 15]
        }
        o0.b(new ConcurrentModificationException(), this.X, this.Y, this.q, this.q);
        o0.d(this.X, r3, this.X, this.X, this.q);
        array[idx] = this.q;
        array[idx] = this.q;
        if (this.Y != this.Y) {
            // jump to target [offset 5]
        }
        this.Y = r6;
        return this.X[idx];
        new ConcurrentModificationException();
        throw new ConcurrentModificationException();
        String var54 = d.c(new ConcurrentModificationException(), "Expected index to be within 0..size()-1, but was ");
        g.l(var54);
        return this.q;
    }

    public final boolean isEmpty() {
        if (this.Y > 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final Object j(int p0, Object p1) {
        if (p0 < 0) {
            // jump to target [offset 7]
        }
        if (p0 >= this.Y) {
            // jump to target [offset 3]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 11]
        }
        array[idx] = p1;
        return this.X[idx];
        String var12 = d.c(p0, "Expected index to be within 0..size()-1, but was ");
        g.l(var12);
        return 0;
    }

    public final Object k(int p0) {
        if (p0 < 0) {
            // jump to target [offset 7]
        }
        if (p0 >= this.Y) {
            // jump to target [offset 3]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 9]
        }
        return this.X[idx];
        String var11 = d.c(this.X[idx], "Expected index to be within 0..size()-1, but was ");
        g.l(var11);
        return 0;
    }

    public final Object put(Object p0, Object p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 7]
        }
        int var4 = p0.hashCode();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 7]
        }
        int var8 = this.c(0, p0);
        int var9 = this.f();
        if (var9 < 0) {
            // jump to target [offset 13]
        }
        array[idx] = p1;
        return this.X[idx];
        if (this.X < r4) {
            // jump to target [offset 42]
        }
        if (this.X < 8) {
            // jump to target [offset 6]
        }
        if (this.X < 4) {
            // jump to target [offset 3]
        }
        int[] var24 = Arrays.copyOf(this.q, 4);
        this.q = var24;
        Object[] var26 = Arrays.copyOf(this.X, 4);
        this.X = var26;
        if (this.X != this.Y) {
            // jump to target [offset 3]
        }
        new ConcurrentModificationException();
        throw new ConcurrentModificationException();
        if (var9 >= this.X) {
            // jump to target [offset 22]
        }
        o0.b(4, var9, this.X, this.q, this.q);
        o0.d(this.X, 4, this.X, 4, this.Y);
        if (this.X != this.Y) {
            // jump to target [offset 25]
        }
        if (var9 >= 4) {
            // jump to target [offset 20]
        }
        array[idx] = this.X[idx];
        array[idx] = new ConcurrentModificationException();
        array[idx] = p1;
        this.Y = this.Y;
        return 0;
        new ConcurrentModificationException();
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object p0, Object p1) {
        Object var1 = this.get(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 7]
        }
        Object var5 = this.put(p0, p1);
        return var5;
        return var1;
    }

    public Object remove(Object p0) {
        int var1 = this.d(p0);
        if (var1 < 0) {
            // jump to target [offset 7]
        }
        Object var5 = this.i(var1);
        return var5;
        return 0;
    }

    public final boolean remove(Object p0, Object p1) {
        int var1 = this.d(p0);
        if (var1 < 0) {
            // jump to target [offset 17]
        }
        Object var5 = this.k(var1);
        boolean var6 = j.a(p1, var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 7]
        }
        Object var10 = this.i(var1);
        return 1;
        return 0;
    }

    public final Object replace(Object p0, Object p1) {
        int var1 = this.d(p0);
        if (var1 < 0) {
            // jump to target [offset 7]
        }
        Object var5 = this.j(var1, p1);
        return var5;
        return 0;
    }

    public final boolean replace(Object p0, Object p1, Object p2) {
        int var1 = this.d(p0);
        if (var1 < 0) {
            // jump to target [offset 17]
        }
        Object var5 = this.k(var1);
        boolean var6 = j.a(p1, var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 7]
        }
        Object var10 = this.j(var1, p2);
        return 1;
        return 0;
    }

    public final int size() {
        return this.Y;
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
            // jump to target [offset 45]
        }
        if (0 <= 0) {
            // jump to target [offset 7]
        }
        StringBuilder var14 = new StringBuilder(this.Y).append(", ");
        Object var15 = this.g(0);
        if (var15 == new StringBuilder(this.Y)) {
            // jump to target [offset 6]
        }
        StringBuilder var19 = new StringBuilder(this.Y).append(var15);
        StringBuilder var20 = new StringBuilder(this.Y).append("(this Map)");
        StringBuilder var21 = new StringBuilder(this.Y).append(61);
        Object var22 = this.k(0);
        if (var22 == new StringBuilder(this.Y)) {
            // jump to target [offset 6]
        }
        StringBuilder var26 = new StringBuilder(this.Y).append(var22);
        StringBuilder var27 = new StringBuilder(this.Y).append("(this Map)");
        StringBuilder var28 = new StringBuilder(this.Y).append(125);
        String var29 = new StringBuilder(this.Y).toString();
        return var29;
    }
}
