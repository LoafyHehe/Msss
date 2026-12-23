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
        new Object();
        new Object().Z = p0;
        new Object().q = p0.Y;
        new Object().X = -1;
        return;
    }

    public final boolean equals(Object p0) {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 46]
        }
        if ((p0 instanceof Map$Entry) != null && (p0 instanceof Map$Entry) != 0) {
            // jump to target [offset 3]
        }
        Object var7 = p0.getKey();
        Object var8 = this.Z.g(this.X);
        boolean var9 = j.a(var7, var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 20]
        }
        Object var13 = p0.getValue();
        Object var14 = this.Z.k(this.X);
        boolean var15 = j.a(var13, var14);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
        d.u("This container does not support retaining Map.Entry objects");
        return 0;
    }

    public final Object getKey() {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 11]
        }
        Object var4 = this.Z.g(this.X);
        return var4;
        d.u("This container does not support retaining Map.Entry objects");
        return 0;
    }

    public final Object getValue() {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 11]
        }
        Object var4 = this.Z.k(this.X);
        return var4;
        d.u("This container does not support retaining Map.Entry objects");
        return 0;
    }

    public final boolean hasNext() {
        if (this.X >= this.q) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final int hashCode() {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 33]
        }
        Object var4 = this.Z.g(this.X);
        Object var5 = this.Z.k(this.X);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 4]
        }
        int var9 = 0.hashCode();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        int var13 = var5.hashCode();
        return var9;
        d.u("This container does not support retaining Map.Entry objects");
        return var13;
    }

    public final Object next() {
        boolean var1 = this.hasNext();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        this.X = this.X;
        this.Y = 1;
        return this;
        u.q();
        return 0;
    }

    public final void remove() {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 25]
        }
        Object var4 = this.Z.i(this.X);
        this.X = this.X;
        this.q = this.q;
        this.Y = 0;
        return;
        u.k();
        return;
    }

    public final Object setValue(Object p0) {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 11]
        }
        Object var4 = this.Z.j(this.X, p0);
        return var4;
        d.u("This container does not support retaining Map.Entry objects");
        return 0;
    }

    public final String toString() {
        new StringBuilder();
        Object var2 = this.getKey();
        StringBuilder var3 = new StringBuilder().append(var2);
        StringBuilder var4 = new StringBuilder().append("=");
        Object var5 = this.getValue();
        StringBuilder var6 = new StringBuilder().append(var5);
        String var7 = new StringBuilder().toString();
        return var7;
    }
}
