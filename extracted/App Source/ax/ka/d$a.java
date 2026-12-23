// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ka.d$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ka;

import java.util.Iterator;

class d$a implements Iterator {

    final Iterator X;
    final d Y;
    final Iterator q;

    public d$a(d p0, Iterator p1, Iterator p2) {
        this.Y = p0;
        this.q = p1;
        this.X = p2;
        new Object();
        return;
    }

    public d$c a() {
        Object var1 = this.q.next();
        Object var2 = this.X.next();
        new d$c(var1, var2);
        return new d$c(var1, var2);
    }

    public boolean hasNext() {
        boolean var1 = this.q.hasNext();
        return var1;
    }

    public Object next() {
        d$c var1 = this.a();
        return var1;
    }

    public void remove() {
        new UnsupportedOperationException();
        throw new UnsupportedOperationException();
    }
}
