// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a0.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a0;

import java.util.AbstractSet;
import java.util.Iterator;

public final class a$a extends AbstractSet {

    public final a q;

    public a$a(a p0) {
        this.q = p0;
        new AbstractSet();
        return;
    }

    public final Iterator iterator() {
        new a$d(this.q);
        return new a$d(this.q);
    }

    public final int size() {
        return this.q.Y;
    }
}
