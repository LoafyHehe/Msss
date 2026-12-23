// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ka.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ka;

import java.util.Iterator;
import java.util.List;

public class a extends g implements Iterable {

    private final List Z;

    public a() {
        new g();
        new ArrayList();
        new g().Z = new ArrayList();
        return;
    }

    public a B(g p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 8]
        }
        boolean var4 = this.Z.add(p0);
        return this;
        g.i("value is null");
        return 0;
    }

    public a e() {
        return this;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 4]
        }
        return 1;
        if (1 != null && 1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Class var9 = this.getClass();
        Class var10 = 1.getClass();
        if (var9 == var10) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var15 = this.Z.equals(1.Z);
        return var15;
    }

    public int hashCode() {
        int var1 = this.Z.hashCode();
        return var1;
    }

    public Iterator iterator() {
        Iterator var1 = this.Z.iterator();
        new a$a(this, var1);
        return new a$a(this, var1);
    }

    public boolean l() {
        return 1;
    }

    public int size() {
        int var1 = this.Z.size();
        return var1;
    }

    public void z(h p0) {
        p0.c(this);
        return;
    }
}
