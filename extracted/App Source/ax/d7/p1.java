// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.p1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import java.util.function.Predicate;

public final class p1 implements Predicate {

    public Predicate and(Predicate p0) {
        Predicate var1 = Predicate$-CC.$default$and(this, p0);
        return var1;
    }

    public Predicate negate() {
        Predicate var1 = Predicate$-CC.$default$negate(this);
        return var1;
    }

    public Predicate or(Predicate p0) {
        Predicate var1 = Predicate$-CC.$default$or(this, p0);
        return var1;
    }

    public final boolean test(Object p0) {
        boolean var1 = q1.v(p0);
        return var1;
    }
}
