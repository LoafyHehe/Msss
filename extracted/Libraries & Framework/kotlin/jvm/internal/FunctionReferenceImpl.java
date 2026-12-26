// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: kotlin.jvm.internal.FunctionReferenceImpl (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package kotlin.jvm.internal;

import kotlin.reflect.KDeclarationContainer;

public class FunctionReferenceImpl extends FunctionReference {

    public FunctionReferenceImpl(int p0, Class p1, String p2, String p3, int p4) {
        super(p0, FunctionReferenceImpl.NO_RECEIVER, p1, p2, p3, p4);
        return;
    }

    public FunctionReferenceImpl(int p0, Object p1, Class p2, String p3, String p4, int p5) {
        super(p0, p1, p2, p3, p4, p5);
        return;
    }

    public FunctionReferenceImpl(int p0, KDeclarationContainer p1, String p2, String p3) {
        Class var1 = p1.getJClass();
        super(p0, FunctionReferenceImpl.NO_RECEIVER, var1, p2, p3, (!(p1 instanceof KClass)));
        return;
    }
}
