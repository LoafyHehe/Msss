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
        this(0);
        return;
    }

    public s(int p0) {
        super();
        if (p0 == 0) {
        } else {
        }
        this.q = new int[p0];
        if (p0 == 0) {
        } else {
        }
        this.X = new Object[(p0 << p0)];
        return;
    }

    public s(s p0) {
        this(0);
        this.h(p0);
        return;
    }

    public final int a(Object p0) {
        if (p0 == null) {
            if (1 >= (this.Y * this.Y)) { break; }
            if (this.X[1] == null) {
                return (1 >> 1);
            }
            continue;
        }
        if (1 < (this.Y * this.Y)) {
            boolean var1 = p0.equals(this.X[1]);
            if (var1) {
                return (p0 >> 1);
            }
            continue;
        }
        return -1;
    }

    public final void b(int p0) {
        if (this.q.length < p0) {
            int[] var1 = Arrays.copyOf(this.q, p0);
            this.q = var1;
            Object[] var2 = Arrays.copyOf(this.X, (p0 * p0));
            this.X = var2;
        }
        if (this.Y == this.Y) {
            return;
        }
        ConcurrentModificationException var3 = new ConcurrentModificationException();
        throw var3;
    }

    public final int c(int p0, Object p1) {
        if (this.Y == 0) {
            return -1;
        }
        int var1 = a.a(this.Y, p0, this.q);
        if (var1 < 0) {
        } else {
            boolean var2 = j.a(p1, this.X[(r3 << var1)]);
            if (!var2) { break; }
        }
        return var1;
        if ((var2 + var1) < this.Y) {
            if (this.q[(var2 + var1)] == p0) {
                boolean var3 = j.a(p1, this.X[(r4 << (var2 + var1))]);
                if (var3) {
                    return (var2 + var1);
                }
                continue;
            }
        }
        if ((var1 + var1) >= 0) {
            if (this.q[(var1 + var1)] == p0) {
                boolean var4 = j.a(p1, this.X[((r3 << var1) << (var1 + var1))]);
                if (var4) {
                    return (var1 + var1);
                }
                continue;
            }
        }
        return (~(var2 + var1));
    }

    public final void clear() {
        if (this.Y > 0) {
            this.q = a.a;
            this.X = a.b;
            this.Y = 0;
        }
        if (0 <= 0) {
            return;
        }
        ConcurrentModificationException var1 = new ConcurrentModificationException();
        throw var1;
    }

    public boolean containsKey(Object p0) {
        int var1 = this.d(p0);
        if (var1 >= 0) {
            return true;
        }
        return false;
    }

    public boolean containsValue(Object p0) {
        int var1 = this.a(p0);
        if (var1 >= 0) {
            return true;
        }
        return false;
    }

    public final int d(Object p0) {
        if (p0 == null) {
            int var1 = this.f();
            return var1;
        }
        int var2 = p0.hashCode();
        int var3 = this.c(var2, p0);
        return var3;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if ((p0 instanceof s)) {
            if (this.Y != p0.Y) {
                return false;
            }
            if (0 < this.Y) {
                Object var1 = this.g(0);
                Object var2 = this.k(0);
                Object var3 = p0.get(var1);
                if (var2 == null) {
                    if (var3 == null) {
                        boolean var4 = p0.containsKey(var1);
                        if (var4) { break; }
                    }
                    return false;
                }
                boolean var5 = var2.equals(var3);
                if (!var5) {
                    return false;
                }
                continue;
            }
            return true;
        }
        if ((p0 instanceof Map)) {
            int var6 = p0.size();
            if (this.Y != var6) {
                return false;
            }
            if (0 < this.Y) {
                Object var7 = this.g(0);
                Object var8 = this.k(0);
                Object var9 = p0.get(var7);
                if (var8 == null) {
                    if (var9 == null) {
                        boolean var10 = p0.containsKey(var7);
                        if (var10) { break; }
                    }
                    return false;
                }
                boolean var11 = var8.equals(var9);
                if (!var11) {
                    return false;
                }
                continue;
            }
            return true;
        }
        return false;
    }

    public final int f() {
        if (this.Y == 0) {
            return -1;
        }
        int var1 = a.a(this.Y, 0, this.q);
        if (var1 < 0) {
        } else {
            if (this.X[(r3 << var1)] != null) { break; }
        }
        return var1;
        if ((this.X[(r3 << var1)] + var1) < this.Y) {
            if (this.q[(this.X[(r3 << var1)] + var1)] == 0) {
                if (this.X[(r4 << (this.X[(r3 << var1)] + var1))] == null) {
                    return (this.X[(r3 << var1)] + var1);
                }
                continue;
            }
        }
        if ((var1 + var1) >= 0) {
            if (this.q[(var1 + var1)] == 0) {
                if (this.X[((r3 << var1) << (var1 + var1))] == null) {
                    return (var1 + var1);
                }
                continue;
            }
        }
        return (~(this.X[(r3 << var1)] + var1));
    }

    public final Object g(int p0) {
        if (p0 >= 0) {
            if (p0 < this.Y) {
            }
        }
        if (1 != 0) {
            return this.X[(p0 << 1)];
        }
        String var1 = d.c(p0, "Expected index to be within 0..size()-1, but was ");
        g.l(var1);
        return null;
    }

    public Object get(Object p0) {
        int var1 = this.d(p0);
        if (var1 >= 0) {
            return this.X[((var1 << var1) + (var1 << var1))];
        }
        return null;
    }

    public final Object getOrDefault(Object p0, Object p1) {
        int var1 = this.d(p0);
        if (var1 >= 0) {
            return this.X[((var1 << var1) + (var1 << var1))];
        }
        return p1;
    }

    public final void h(s p0) {
        Class var1 = p0.getClass();
        this.b((this.Y + p0.Y));
        if (this.Y == 0) {
            if (p0.Y <= 0) { break; }
            o0.b(0, 0, p0.Y, p0.q, this.q);
            o0.d(p0.X, 0, this.X, 0, (this.q << p0.Y));
            this.Y = p0.Y;
            return;
        }
        if (0 < p0.Y) {
            Object var2 = p0.g(0);
            Object var3 = p0.k(0);
            Object var4 = this.put(var2, var3);
            continue;
        }
        return;
    }

    public final int hashCode() {
        if (0 < this.Y) {
            if (this.X[1] != null) {
                int var1 = this.X[1].hashCode();
            } else {
            }
            continue;
        }
        return 0;
    }

    public final Object i(int p0) {
        if (p0 >= 0) {
            if (p0 < this.Y) {
                if (this.Y <= 1) {
                    this.clear();
                    return this.X[(r4 + (r3 << p0))];
                }
                if (this.q.length > 8) {
                    if (this.Y < (this.q.length / this.q.length)) {
                        if (this.Y > 8) {
                        }
                        int[] var1 = Arrays.copyOf(this.q, (this.Y + (0 >> this.Y)));
                        this.q = var1;
                        Object[] var2 = Arrays.copyOf(this.X, ((this.q.length / this.q.length) << (this.Y + (0 >> this.Y))));
                        this.X = var2;
                        if (this.Y == this.Y) {
                            if (p0 > 0) {
                                o0.b(0, 0, p0, this.q, this.q);
                                o0.d(this.X, 0, this.X, 0, (r3 << p0));
                            }
                            if (p0 >= (r6 + this.Y)) { break; }
                            o0.b(p0, (0 + p0), this.Y, this.q, this.q);
                            o0.d(this.X, (r3 << p0), this.X, (this.q << (0 + p0)), (1 << this.Y));
                        } else {
                            ConcurrentModificationException var3 = new ConcurrentModificationException();
                            throw var3;
                            if (p0 < (r6 + this.Y)) {
                                o0.b(p0, (this.X + p0), this.Y, this.q, this.q);
                                o0.d(this.X, (r3 << p0), this.X, ((this.X + p0) << 1), (this.q << this.Y));
                            }
                            this.X[(((this.X + p0) << 1) << (r6 + this.Y))] = 0;
                            this.X[((((this.X + p0) << 1) << (r6 + this.Y)) + 1)] = 0;
                        }
                    }
                }
                if (this.Y == this.Y) {
                    this.Y = (r6 + this.Y);
                    return this.X[(r4 + (r3 << p0))];
                }
                ConcurrentModificationException var4 = new ConcurrentModificationException();
                throw var4;
            }
        }
        String var5 = d.c(p0, "Expected index to be within 0..size()-1, but was ");
        g.l(var5);
        return null;
    }

    public final boolean isEmpty() {
        if (this.Y <= 0) {
            return true;
        }
        return false;
    }

    public final Object j(int p0, Object p1) {
        if (p0 >= 0) {
            if (p0 < this.Y) {
            }
        }
        if (1 != 0) {
            this.X[((p0 << 1) + 1)] = p1;
            return this.X[((p0 << 1) + 1)];
        }
        String var1 = d.c(p0, "Expected index to be within 0..size()-1, but was ");
        g.l(var1);
        return null;
    }

    public final Object k(int p0) {
        if (p0 >= 0) {
            if (p0 < this.Y) {
            }
        }
        if (1 != 0) {
            return this.X[((p0 << 1) + 1)];
        }
        String var1 = d.c(p0, "Expected index to be within 0..size()-1, but was ");
        g.l(var1);
        return null;
    }

    public final Object put(Object p0, Object p1) {
        if (p0 != null) {
            int var1 = p0.hashCode();
        } else {
        }
        if (p0 != null) {
            int var2 = this.c(0, p0);
        } else {
            int var3 = this.f();
        }
        if (var3 >= 0) {
            this.X[((p0 << var3) + (p0 << var3))] = p1;
            return this.X[((p0 << var3) + (p0 << var3))];
        }
        if (this.Y >= this.q.length) {
            if (this.Y >= 8) {
            } else {
                if (this.Y >= 4) {
                } else {
                }
            }
            int[] var4 = Arrays.copyOf(this.q, 4);
            this.q = var4;
            Object[] var5 = Arrays.copyOf(this.X, (4 << 4));
            this.X = var5;
            if (this.Y == this.Y) {
            } else {
                ConcurrentModificationException var6 = new ConcurrentModificationException();
                throw var6;
            }
        }
        if ((~var3) < this.Y) {
            o0.b((this.q.length + (~var3)), (~var3), this.Y, this.q, this.q);
            o0.d(this.X, ((this.q.length + (~var3)) << (this.q.length + (~var3))), this.X, (r5 << (~var3)), (this.Y << this.Y));
        }
        if (this.Y == this.Y) {
            if ((~var3) < this.q.length) {
                this.q[(~var3)] = 0;
                this.X[(0 << (~var3))] = p0;
                this.X[((0 << (~var3)) + (0 << (~var3)))] = p1;
                this.Y = (this.Y + this.Y);
                return null;
            }
        }
        ConcurrentModificationException var7 = new ConcurrentModificationException();
        throw var7;
    }

    public final Object putIfAbsent(Object p0, Object p1) {
        Object var1 = this.get(p0);
        if (var1 == null) {
            Object var2 = this.put(p0, p1);
            return var2;
        }
        return var1;
    }

    public Object remove(Object p0) {
        int var1 = this.d(p0);
        if (var1 >= 0) {
            Object var2 = this.i(var1);
            return var2;
        }
        return null;
    }

    public final boolean remove(Object p0, Object p1) {
        int var1 = this.d(p0);
        if (var1 >= 0) {
            Object var2 = this.k(var1);
            boolean var3 = j.a(p1, var2);
            if (var3) {
                Object var4 = this.i(var1);
                return true;
            }
        }
        return false;
    }

    public final Object replace(Object p0, Object p1) {
        int var1 = this.d(p0);
        if (var1 >= 0) {
            Object var2 = this.j(var1, p1);
            return var2;
        }
        return null;
    }

    public final boolean replace(Object p0, Object p1, Object p2) {
        int var1 = this.d(p0);
        if (var1 >= 0) {
            Object var2 = this.k(var1);
            boolean var3 = j.a(p1, var2);
            if (var3) {
                Object var4 = this.j(var1, p2);
                return true;
            }
        }
        return false;
    }

    public final int size() {
        return this.Y;
    }

    public final String toString() {
        boolean var1 = this.isEmpty();
        if (var1) {
            return "{}";
        }
        StringBuilder var2 = new StringBuilder((this.Y * this.Y));
        var2.append(123);
        if (0 < this.Y) {
            if (0 > 0) {
                var2.append(", ");
            }
            Object var3 = this.g(0);
            if (var3 != var2) {
                var2.append(var3);
            } else {
                var2.append("(this Map)");
            }
            var2.append(61);
            Object var4 = this.k(0);
            if (var4 != var2) {
                var2.append(var4);
            } else {
                var2.append("(this Map)");
            }
            continue;
        }
        var2.append(125);
        String var5 = var2.toString();
        return var5;
    }
}
