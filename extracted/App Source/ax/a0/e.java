// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a0.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a0;

import ax.yp.a;
import java.util.Iterator;

public abstract class e implements Iterator, a {

    public int X;
    public boolean Y;
    public int q;

    public e(int p0) {
        super();
        this.q = p0;
        return;
    }

    public abstract Object a(int p0);

    public abstract void b(int p0);

    public final boolean hasNext() {
        if (this.X < this.q) {
            return true;
        }
        return false;
    }

    public final Object next() {
        boolean var1 = this.hasNext();
        if (var1) {
            Object var2 = this.a(this.X);
            this.X = (this.X + 1);
            this.Y = true;
            return var2;
        }
        u.q();
        return null;
    }

    public final void remove() {
        if (this.Y) {
            this.X = (this.X + this.X);
            this.b((this.X + this.X));
            this.q = (this.q + this.q);
            this.Y = false;
            return;
        }
        d.u("Call next() before removing an element.");
        return;
    }
}
