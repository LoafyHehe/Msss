// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: kotlin.jvm.internal.CallableReference (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package kotlin.jvm.internal;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.reflect.KCallable;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KType;
import kotlin.reflect.KVisibility;

public abstract class CallableReference implements KCallable, Serializable {

    public static final Object NO_RECEIVER;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private KCallable reflected;
    private final String signature;

    static {
        CallableReference$NoReceiver var1 = CallableReference$NoReceiver.access$000();
        CallableReference.NO_RECEIVER = var1;
        return;
    }

    public CallableReference() {
        this(CallableReference.NO_RECEIVER);
        return;
    }

    protected CallableReference(Object p0) {
        this(p0, null, null, null, false);
        return;
    }

    protected CallableReference(Object p0, Class p1, String p2, String p3, boolean p4) {
        super();
        this.receiver = p0;
        this.owner = p1;
        this.name = p2;
        this.signature = p3;
        this.isTopLevel = p4;
        return;
    }

    public Object call(Object[] p0) {
        KCallable var1 = this.getReflected();
        Object var2 = var1.call(p0);
        return var2;
    }

    public Object callBy(Map p0) {
        KCallable var1 = this.getReflected();
        Object var2 = var1.callBy(p0);
        return var2;
    }

    public KCallable compute() {
        if (this.reflected == null) {
            KCallable var1 = this.computeReflected();
            this.reflected = var1;
        }
        return var1;
    }

    protected abstract KCallable computeReflected();

    public List getAnnotations() {
        KCallable var1 = this.getReflected();
        List var2 = var1.getAnnotations();
        return var2;
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public KDeclarationContainer getOwner() {
        if (this.owner != null) {
            if (this.isTopLevel) {
                KDeclarationContainer var1 = Reflection.getOrCreateKotlinPackage(this.owner);
            } else {
                KClass var2 = Reflection.getOrCreateKotlinClass(this.owner);
            }
        }
        return var2;
    }

    public List getParameters() {
        KCallable var1 = this.getReflected();
        List var2 = var1.getParameters();
        return var2;
    }

    protected KCallable getReflected() {
        KCallable var1 = this.compute();
        if (var1 != this) {
            return var1;
        }
        KotlinReflectionNotSupportedError var2 = new KotlinReflectionNotSupportedError();
        throw var2;
    }

    public KType getReturnType() {
        KCallable var1 = this.getReflected();
        KType var2 = var1.getReturnType();
        return var2;
    }

    public String getSignature() {
        return this.signature;
    }

    public List getTypeParameters() {
        KCallable var1 = this.getReflected();
        List var2 = var1.getTypeParameters();
        return var2;
    }

    public KVisibility getVisibility() {
        KCallable var1 = this.getReflected();
        KVisibility var2 = var1.getVisibility();
        return var2;
    }

    public boolean isAbstract() {
        KCallable var1 = this.getReflected();
        boolean var2 = var1.isAbstract();
        return var2;
    }

    public boolean isFinal() {
        KCallable var1 = this.getReflected();
        boolean var2 = var1.isFinal();
        return var2;
    }

    public boolean isOpen() {
        KCallable var1 = this.getReflected();
        boolean var2 = var1.isOpen();
        return var2;
    }

    public boolean isSuspend() {
        KCallable var1 = this.getReflected();
        boolean var2 = var1.isSuspend();
        return var2;
    }
}
