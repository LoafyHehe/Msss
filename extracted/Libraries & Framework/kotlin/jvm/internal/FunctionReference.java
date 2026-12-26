// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: kotlin.jvm.internal.FunctionReference (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package kotlin.jvm.internal;

import kotlin.reflect.KCallable;
import kotlin.reflect.KFunction;

public class FunctionReference extends CallableReference implements FunctionBase, KFunction {

    private final int arity;
    private final int flags;

    public FunctionReference(int p0) {
        this(p0, FunctionReference.NO_RECEIVER, null, null, null, 0);
        return;
    }

    public FunctionReference(int p0, Object p1) {
        this(p0, p1, null, null, null, 0);
        return;
    }

    public FunctionReference(int p0, Object p1, Class p2, String p3, String p4, int p5) {
        if ((p5 & 1) != 1) {
        }
        super(p1, p2, p3, p4, false);
        this.arity = p0;
        this.flags = (p5 >> 1);
        return;
    }

    protected KCallable computeReflected() {
        KFunction var1 = Reflection.function(this);
        return var1;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return true;
        }
        if ((p0 instanceof FunctionReference)) {
            String var1 = this.getName();
            String var2 = p0.getName();
            boolean var3 = var1.equals(var2);
            if (var3) {
                String var4 = this.getSignature();
                String var5 = p0.getSignature();
                boolean var6 = var4.equals(var5);
                if (var6) {
                    if (this.flags == p0.flags) {
                        if (this.arity == p0.arity) {
                            Object var7 = this.getBoundReceiver();
                            Object var8 = p0.getBoundReceiver();
                            boolean var9 = Intrinsics.areEqual(var7, var8);
                            if (var9) {
                                KDeclarationContainer var10 = this.getOwner();
                                KDeclarationContainer var11 = p0.getOwner();
                                boolean var12 = Intrinsics.areEqual(var10, var11);
                                if (!var12) { break; }
                            }
                        }
                    }
                }
            }
            return false;
        }
        if ((p0 instanceof KFunction)) {
            KCallable var13 = this.compute();
            boolean var14 = p0.equals(var13);
            return var14;
        }
        return false;
    }

    public int getArity() {
        return this.arity;
    }

    protected KCallable getReflected() {
        KFunction var1 = this.getReflected();
        return var1;
    }

    protected KFunction getReflected() {
        KCallable var1 = super.getReflected();
        return var1;
    }

    public int hashCode() {
        KDeclarationContainer var1 = this.getOwner();
        if (var1 != null) {
            KDeclarationContainer var2 = this.getOwner();
            int var3 = var2.hashCode();
        }
        String var4 = this.getName();
        int var5 = var4.hashCode();
        String var6 = this.getSignature();
        int var7 = var6.hashCode();
        return ((((var3 * 31) + var5) * 31) + var7);
    }

    public boolean isExternal() {
        KFunction var1 = this.getReflected();
        boolean var2 = var1.isExternal();
        return var2;
    }

    public boolean isInfix() {
        KFunction var1 = this.getReflected();
        boolean var2 = var1.isInfix();
        return var2;
    }

    public boolean isInline() {
        KFunction var1 = this.getReflected();
        boolean var2 = var1.isInline();
        return var2;
    }

    public boolean isOperator() {
        KFunction var1 = this.getReflected();
        boolean var2 = var1.isOperator();
        return var2;
    }

    public boolean isSuspend() {
        KFunction var1 = this.getReflected();
        boolean var2 = var1.isSuspend();
        return var2;
    }

    public String toString() {
        KCallable var1 = this.compute();
        if (var1 != this) {
            String var2 = var1.toString();
            return var2;
        }
        String var3 = this.getName();
        boolean var4 = "<init>".equals(var3);
        if (!(var4)) {
            StringBuilder var5 = new StringBuilder("function ");
            String var6 = this.getName();
            var5.append(var6);
            var5.append(" (Kotlin reflection is not available)");
            String var7 = var5.toString();
        }
        return var7;
    }
}
