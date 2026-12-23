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
        List var3 = j.q(new Class[2]);
        p.a = var3;
        List var5 = c.j(m.class);
        p.b = var5;
        return;
    }

    public static final Constructor a(Class p0, List p1) {
        Class var1 = p1.getClass();
        Constructor[] var2 = p0.getConstructors();
        Class var3 = var2.getClass();
        if (0 >= r1) {
            // jump to target [offset 74]
        }
        Class[] var7 = var2[0].getParameterTypes();
        Class var8 = var7.getClass();
        List var9 = i.o(var7);
        boolean var10 = p1.equals(var9);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 3]
        }
        return var2[0];
        int var15 = p1.size();
        int var16 = var9.size();
        if (var15 != var16) {
            // jump to target [offset 41]
        }
        boolean var20 = var9.containsAll(p1);
        if (var20 != null && var20 != 0) {
            // jump to target [offset 3]
        }
        String var24 = p0.getSimpleName();
        StringBuilder var25 = new StringBuilder("Class ");
        StringBuilder var26 = var25.append(var24);
        StringBuilder var27 = var25.append(" must have parameters in the proper order: ");
        StringBuilder var28 = var25.append(p1);
        String var29 = var25.toString();
        UnsupportedOperationException var30 = new UnsupportedOperationException(var29);
        throw var30;
        return 0;
    }

    public static final q b(Class p0, Constructor p1, Object[] p2) {
        Object[] var1 = Arrays.copyOf(p2, r1);
        Object var2 = p1.newInstance(var1);
        return var2;
        StringBuilder var4 = new StringBuilder("An exception happened in constructor of ");
        StringBuilder var5 = var4.append(p0);
        String var6 = var4.toString();
        Throwable var7 = var2.getCause();
        b.s(var6, var7);
        return 0;
        StringBuilder var10 = new StringBuilder("A ");
        StringBuilder var11 = var10.append(var6);
        StringBuilder var12 = var10.append(" cannot be instantiated.");
        String var13 = var10.toString();
        RuntimeException var14 = new RuntimeException(var13, var7);
        throw var14;
        d.h("Failed to access ", var13, var7);
        return var10;
    }
}
