// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.t (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class t implements InvocationHandler {

    public final w a;
    public final UnityPlayer b;
    public final long c;
    public final long d;

    public t(long p0, UnityPlayer p1) {
        this.d = p0;
        super();
        long var1 = ReflectionHelper.-$$Nest$sfgetb();
        w var2 = new w(var1, p0);
        this.a = var2;
        this.b = p1;
        this.c = var1;
        return;
    }

    public static Object a(Object p0, Method p1, Object[] p2, v p3) {
        if (p2 == null) {
        }
        Class var1 = p1.getDeclaringClass();
        new Class[2][0] = Class.class;
        new Class[2][1] = Integer.TYPE;
        Constructor var2 = MethodHandles$Lookup.class.getDeclaredConstructor(new Class[2]);
        var2.setAccessible(true);
        Integer var3 = Integer.valueOf(2);
        Object var4 = var2.newInstance(var3);
        MethodHandles$Lookup var5 = var4.in(var1);
        MethodHandle var6 = var5.unreflectSpecial(p1, var1);
        MethodHandle var7 = var6.bindTo(p0);
        Object var8 = var7.invokeWithArguments(new Object[0]);
        if (Long.compare(p3.a, 0L) != 0) {
            ReflectionHelper.-$$Nest$smnativeProxyJNIFreeGCHandle(p3.a);
        }
        return var8;
        t.Log(6, "Java interface default methods are only supported since Android Oreo");
        ReflectionHelper.-$$Nest$smnativeProxyLogJNIInvokeException(Long.compare(p3.a, 0L).a);
        Long.compare(p3.a, 0L).a = 0L;
        return null;
        if (Long.compare(Long.compare(p3.a, 0L).a, 0L) != 0) {
            ReflectionHelper.-$$Nest$smnativeProxyJNIFreeGCHandle(Long.compare(p3.a, 0L).a);
        }
        throw var9;
    }

    public void finalize() {
        this.b.invokeOnMainThread(this.a);
        super.finalize();
        return;
    }

    public final Object invoke(Object p0, Method p1, Object[] p2) {
        boolean var1 = ReflectionHelper.beginProxyCall(this.c);
        if (!var1) {
            t.Log(6, "Scripting proxy object was destroyed, because Unity player was unloaded.");
            return null;
        }
        String var2 = p1.getName();
        Object var3 = ReflectionHelper.-$$Nest$smnativeProxyInvoke(this.d, var2, p2);
        if ((var3 instanceof v)) {
            if (var3.b) {
                int var4 = p1.getModifiers();
                if ((var4 & 1024) == 0) {
                    Object var5 = t.a(p0, p1, p2, var3);
                    ReflectionHelper.endProxyCall();
                    return var5;
                }
            }
            ReflectionHelper.-$$Nest$smnativeProxyLogJNIInvokeException(var3.a);
            ReflectionHelper.endProxyCall();
            return null;
        }
        ReflectionHelper.endProxyCall();
        return var3;
        ReflectionHelper.endProxyCall();
        throw var6;
    }
}
