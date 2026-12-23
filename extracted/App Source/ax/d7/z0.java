// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.z0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import java.util.function.Predicate;

public final class z0 implements Predicate {

    public final x a;

    public z0(x p0) {
        new Object();
        new Object().a = p0;
        return;
    }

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
        boolean var1 = q1.p(this.a, p0);
        return var1;
    }
}
