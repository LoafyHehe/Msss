// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.e0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.Iterator;

public final class e0 implements Iterator {

    public final Iterator q;

    public e0(f0 p0) {
        new Object();
        Set var2 = p0.q.keySet();
        Iterator var3 = var2.iterator();
        new Object().q = var3;
        return;
    }

    public final boolean hasNext() {
        boolean var1 = this.q.hasNext();
        return var1;
    }

    public final Object next() {
        Object var1 = this.q.next();
        return var1;
    }

    public final void remove() {
        new UnsupportedOperationException("Remove not supported");
        throw new UnsupportedOperationException("Remove not supported");
    }
}
