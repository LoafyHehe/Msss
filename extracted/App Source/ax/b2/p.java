// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.b2.p (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.b2;

import java.util.List;

public final class p {

    public static final List a;
    public static final List b;

    static {
        new Class[2][0] = Application.class;
        new Class[2][1] = m.class;
        List var1 = j.q(new Class[2]);
        p.a = var1;
        List var2 = c.j(m.class);
        p.b = var2;
        return;
    }

    public static final Constructor a(Class p0, List p1) {
        Class var1 = p1.getClass();
        Constructor[] var2 = p0.getConstructors();
        Class var3 = var2.getClass();
        if (0 < var2.length) {
            Class[] var4 = var2[0].getParameterTypes();
            Class var5 = var4.getClass();
            List var6 = i.o(var4);
            boolean var7 = p1.equals(var6);
            if (var7) {
                return var2[0];
            }
            int var8 = p1.size();
            int var9 = var6.size();
            if (var8 == var9) {
                boolean var10 = var6.containsAll(p1);
                if (!var10) {
                } else {
                    String var11 = p0.getSimpleName();
                    StringBuilder var12 = new StringBuilder("Class ");
                    var12.append(var11);
                    var12.append(" must have parameters in the proper order: ");
                    var12.append(p1);
                    String var13 = var12.toString();
                    UnsupportedOperationException var14 = new UnsupportedOperationException(var13);
                    throw var14;
                }
            }
            continue;
        }
        return null;
    }

    public static final q b(Class p0, Constructor p1, Object[] p2) {
        Object[] var1 = Arrays.copyOf(p2, p2.length);
        Object var2 = p1.newInstance(var1);
        return var2;
        StringBuilder var6 = new StringBuilder("An exception happened in constructor of ");
        var6.append(p0);
        String var7 = var6.toString();
        Throwable var8 = var3.getCause();
        b.s(var7, var8);
        return null;
        StringBuilder var9 = new StringBuilder("A ");
        var9.append(p0);
        var9.append(" cannot be instantiated.");
        String var10 = var9.toString();
        RuntimeException var11 = new RuntimeException(var10, var4);
        throw var11;
        d.h("Failed to access ", p0, var5);
        return null;
    }
}
