// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a0.a$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a0;

import java.util.Iterator;

public final class a$d implements Iterator, Map$Entry {

    public int X;
    public boolean Y;
    public final a Z;
    public int q;

    public a$d(a p0) {
        super();
        this.Z = p0;
        this.q = (p0.Y + p0.Y);
        this.X = -1;
        return;
    }

    public final boolean equals(Object p0) {
        if (this.Y) {
            if (!(p0 instanceof Map$Entry)) {
            } else {
                Object var1 = p0.getKey();
                Object var2 = this.Z.g(this.X);
                boolean var3 = j.a(var1, var2);
                if (var3) {
                    Object var4 = p0.getValue();
                    Object var5 = this.Z.k(this.X);
                    boolean var6 = j.a(var4, var5);
                    if (var6) {
                        return true;
                    }
                }
            }
            return false;
        }
        d.u("This container does not support retaining Map.Entry objects");
        return false;
    }

    public final Object getKey() {
        if (this.Y) {
            Object var1 = this.Z.g(this.X);
            return var1;
        }
        d.u("This container does not support retaining Map.Entry objects");
        return null;
    }

    public final Object getValue() {
        if (this.Y) {
            Object var1 = this.Z.k(this.X);
            return var1;
        }
        d.u("This container does not support retaining Map.Entry objects");
        return null;
    }

    public final boolean hasNext() {
        if (this.X < this.q) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (this.Y) {
            Object var1 = this.Z.g(this.X);
            Object var2 = this.Z.k(this.X);
            if (var1 == null) {
            } else {
                int var3 = var1.hashCode();
            }
            if (var2 == null) {
            } else {
                int var4 = var2.hashCode();
            }
            return (var3 ^ var4);
        }
        d.u("This container does not support retaining Map.Entry objects");
        return 0;
    }

    public final Object next() {
        boolean var1 = this.hasNext();
        if (var1) {
            this.X = (this.X + 1);
            this.Y = true;
            return this;
        }
        u.q();
        return null;
    }

    public final void remove() {
        if (this.Y) {
            Object var1 = this.Z.i(this.X);
            this.X = (this.X + this.X);
            this.q = (this.q + this.q);
            this.Y = false;
            return;
        }
        u.k();
        return;
    }

    public final Object setValue(Object p0) {
        if (this.Y) {
            Object var1 = this.Z.j(this.X, p0);
            return var1;
        }
        d.u("This container does not support retaining Map.Entry objects");
        return null;
    }

    public final String toString() {
        StringBuilder var1 = new StringBuilder();
        Object var2 = this.getKey();
        var1.append(var2);
        var1.append("=");
        Object var3 = this.getValue();
        var1.append(var3);
        String var4 = var1.toString();
        return var4;
    }
}
