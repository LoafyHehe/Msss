// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: bitter.jnibridge.JNIBridge (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package bitter.jnibridge;

public class JNIBridge {

    public JNIBridge() {
        super();
        return;
    }

    static void disableInterfaceProxy(Object p0) {
        if (p0 != null) {
            InvocationHandler var1 = Proxy.getInvocationHandler(p0);
            var1.b = 0L;
            return;
            throw var2;
        }
        return;
    }

    static Object invoke(long p0, Class p1, Method p2, Object[] p3) /* native */;

    static Object newInterfaceProxy(long p0, Class[] p1) {
        ClassLoader var1 = JNIBridge.class.getClassLoader();
        a var2 = new a(p0);
        Object var3 = Proxy.newProxyInstance(var1, p1, var2);
        return var3;
    }
}
