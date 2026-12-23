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
        super();
        this.q = a.a;
        this.X = a.b;
        if (p0 > 0) {
            this.q = new int[p0];
            this.X = new Object[p0];
        }
        return;
    }

    public b(Set p0) {
        this(0);
        boolean var1 = this.addAll(p0);
        return;
    }

    public final boolean add(Object p0) {
        if (p0 == null) {
            int var1 = c.i(this, null, 0);
        } else {
            int var2 = p0.hashCode();
            int var3 = c.i(this, p0, var2);
        }
        if (var3 >= 0) {
            return false;
        }
        if (this.Y >= this.q.length) {
            if (this.Y >= 8) {
            } else {
                if (this.Y >= 4) {
                } else {
                }
            }
            this.q = new int[4];
            this.X = new Object[4];
            if (this.Y == this.Y) {
                if (new int[4].length == 0) {
                } else {
                    o0.e(0, this.q.length, 6, this.q, new int[4]);
                    o0.f(this.X, 0, this.X, this.X.length, 6);
                    ConcurrentModificationException var4 = new ConcurrentModificationException();
                    throw var4;
                }
            }
        }
        if ((~var3) < this.Y) {
            o0.b((this.q + (~var3)), (~var3), this.Y, this.q, this.q);
            o0.d(this.X, (this.q + (~var3)), this.X, (~var3), this.Y);
        }
        if (this.Y == this.Y) {
            if ((~var3) < this.q.length) {
                this.q[(~var3)] = var2;
                this.X[(~var3)] = p0;
                this.Y = (this.Y + 1);
                return true;
            }
        }
        ConcurrentModificationException var5 = new ConcurrentModificationException();
        throw var5;
    }

    public final boolean addAll(Collection p0) {
        Class var1 = p0.getClass();
        int var2 = p0.size();
        if (this.q.length < (var2 + this.Y)) {
            this.q = new int[(var2 + this.Y)];
            this.X = new Object[(var2 + this.Y)];
            if (this.Y > 0) {
                o0.e(0, this.Y, 6, this.q, new int[(var2 + this.Y)]);
                o0.f(this.X, 0, this.X, this.Y, 6);
            }
        }
        if (this.Y == this.Y) {
            Iterator var3 = p0.iterator();
            boolean var4 = var3.hasNext();
            if (var4) {
                Object var5 = var3.next();
                boolean var6 = this.add(var5);
                continue;
            }
            return false;
        }
        ConcurrentModificationException var7 = new ConcurrentModificationException();
        throw var7;
    }

    public final void clear() {
        if (this.Y != 0) {
            this.q = a.a;
            this.X = a.b;
            this.Y = 0;
        }
        if (0 == 0) {
            return;
        }
        ConcurrentModificationException var1 = new ConcurrentModificationException();
        throw var1;
    }

    public final boolean contains(Object p0) {
        if (p0 == null) {
            int var1 = c.i(this, null, 0);
        } else {
            int var2 = p0.hashCode();
            int var3 = c.i(this, p0, var2);
        }
        if (var3 >= 0) {
            return true;
        }
        return false;
    }

    public final boolean containsAll(Collection p0) {
        Class var1 = p0.getClass();
        Iterator var2 = p0.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            boolean var5 = this.contains(var4);
            if (var5) { continue; }
            return false;
        }
        return true;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if ((p0 instanceof Set)) {
            int var1 = p0.size();
            if (this.Y != var1) {
                return false;
            }
            if (0 < this.Y) {
                boolean var2 = p0.contains(this.X[0]);
                if (!var2) {
                    return false;
                }
                continue;
            }
            return true;
        }
        return false;
    }

    public final Object g(int p0) {
        if (this.Y <= 1) {
            this.clear();
            return this.X[p0];
        }
        if (this.q.length > 8) {
            if (this.Y < (this.q.length / this.q.length)) {
                if (this.Y > 8) {
                }
                this.q = new int[(this.Y + ((this.q.length / this.q.length) >> this.Y))];
                this.X = new Object[(this.Y + ((this.q.length / this.q.length) >> this.Y))];
                if (p0 > 0) {
                    o0.e(0, p0, 6, this.q, new int[(this.Y + ((this.q.length / this.q.length) >> this.Y))]);
                    o0.f(this.X, 0, this.X, p0, 6);
                }
                if (p0 >= (1 + this.Y)) { break; }
                o0.b(p0, (0 + p0), this.Y, this.q, this.q);
                o0.d(this.X, p0, this.X, (0 + p0), this.Y);
            } else {
                if (p0 < (1 + this.Y)) {
                    o0.b(p0, (this.X + p0), this.Y, this.q, this.q);
                    o0.d(this.X, p0, this.X, (this.X + p0), this.Y);
                }
                this.X[(1 + this.Y)] = 0;
            }
        }
        if (this.Y == this.Y) {
            this.Y = (1 + this.Y);
            return this.X[p0];
        }
        ConcurrentModificationException var1 = new ConcurrentModificationException();
        throw var1;
    }

    public final int hashCode() {
        if (0 < this.Y) {
            continue;
        }
        return 0;
    }

    public final boolean isEmpty() {
        if (this.Y <= 0) {
            return true;
        }
        return false;
    }

    public final Iterator iterator() {
        b$a var1 = new b$a(this);
        return var1;
    }

    public final boolean remove(Object p0) {
        if (p0 == null) {
            int var1 = c.i(this, null, 0);
        } else {
            int var2 = p0.hashCode();
            int var3 = c.i(this, p0, var2);
        }
        if (var3 >= 0) {
            Object var4 = this.g(var3);
            return true;
        }
        return false;
    }

    public final boolean removeAll(Collection p0) {
        Class var1 = p0.getClass();
        Iterator var2 = p0.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            boolean var5 = this.remove(var4);
            continue;
        }
        return false;
    }

    public final boolean retainAll(Collection p0) {
        Class var1 = p0.getClass();
        if (-1 < (this.Y - 1)) {
            boolean var2 = p0.contains(this.X[(this.Y - 1)]);
            if (!var2) {
                Object var3 = this.g((this.Y - 1));
            }
            continue;
        }
        return false;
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
        if (p0.length < this.Y) {
            Class var2 = p0.getClass();
            Class var3 = var2.getComponentType();
            Object var4 = Array.newInstance(var3, this.Y);
        } else {
            if (p0.length > this.Y) {
                p0[this.Y] = 0;
            }
        }
        o0.d(this.X, 0, p0, 0, this.Y);
        return p0;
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
            if (this.X[0] != this) {
                var2.append(this.X[0]);
            } else {
                var2.append("(this Set)");
            }
            continue;
        }
        var2.append(125);
        String var3 = var2.toString();
        return var3;
    }
}
