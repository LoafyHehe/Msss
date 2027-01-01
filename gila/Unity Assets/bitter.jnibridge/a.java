// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: bitter.jnibridge.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package bitter.jnibridge;

public final class a implements InvocationHandler {

    public final Object[] a;
    public long b;

    public a(long p0) {
        super();
        this.a = new Object[0];
        this.b = p0;
        return;
    }

    public static Object a(Object p0, Method p1, Object[] p2) {
        if (p2 == null) {
        }
        Class var1 = p1.getDeclaringClass();
        MethodHandles$Lookup var2 = MethodHandles.lookup();
        String var3 = p1.getName();
        Class var4 = p1.getReturnType();
        Class[] var5 = p1.getParameterTypes();
        MethodType var6 = MethodType.methodType(var4, var5);
        Class var7 = p0.getClass();
        MethodHandle var8 = var2.findSpecial(var1, var3, var6, var7);
        MethodHandle var9 = var8.bindTo(p0);
        Object var10 = var9.invokeWithArguments(new Object[0]);
        return var10;
        StringBuilder var12 = new StringBuilder("JNIBridge error calling default method: ");
        String var13 = var11.getMessage();
        var12.append(var13);
        String var14 = var12.toString();
        System.err.println(var14);
        return null;
    }

    public final Object invoke(Object p0, Method p1, Object[] p2) {
        if (Long.compare(this.b, 0L) == 0) {
            return null;
        }
        Class var1 = p1.getDeclaringClass();
        Object var2 = JNIBridge.invoke(this.b, var1, p1, p2);
        return var2;
        boolean var4 = p1.isDefault();
        if (var4) {
            Object var5 = a.a(p0, p1, p2);
            return var5;
        }
        System.err.println("JNIBridge error: Java interface default methods are only supported since Android Oreo");
        throw var3;
        throw var6;
    }
}
