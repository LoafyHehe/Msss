// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ka.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ka;

import java.util.Iterator;

class a$a implements Iterator {

    final a X;
    final Iterator q;

    public a$a(a p0, Iterator p1) {
        this.X = p0;
        this.q = p1;
        new Object();
        return;
    }

    public g a() {
        Object var1 = this.q.next();
        return var1;
    }

    public boolean hasNext() {
        boolean var1 = this.q.hasNext();
        return var1;
    }

    public Object next() {
        g var1 = this.a();
        return var1;
    }

    public void remove() {
        new UnsupportedOperationException();
        throw new UnsupportedOperationException();
    }
}
