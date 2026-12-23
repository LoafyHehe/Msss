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
        new Object();
        new Object().q = p0;
        return;
    }

    public abstract Object a(int p0);

    public abstract void b(int p0);

    public final boolean hasNext() {
        if (this.X >= this.q) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final Object next() {
        boolean var1 = this.hasNext();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 17]
        }
        Object var5 = this.a(this.X);
        this.X = this.X;
        this.Y = 1;
        return var5;
        u.q();
        return 0;
    }

    public final void remove() {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 21]
        }
        this.X = this.X;
        this.b(this.X);
        this.q = this.q;
        this.Y = 0;
        return;
        d.u("Call next() before removing an element.");
        return;
    }
}
