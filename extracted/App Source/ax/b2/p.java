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
        array[idx] = Application.class;
        array[idx] = m.class;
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
        Class[] var7 = var2[idx].getParameterTypes();
        Class var8 = var7.getClass();
        List var9 = i.o(var7);
        boolean var10 = p1.equals(var9);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 3]
        }
        return var2[idx];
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
        new StringBuilder("Class ");
        StringBuilder var26 = new StringBuilder("Class ").append(var24);
        StringBuilder var27 = new StringBuilder("Class ").append(" must have parameters in the proper order: ");
        StringBuilder var28 = new StringBuilder("Class ").append(p1);
        String var29 = new StringBuilder("Class ").toString();
        new UnsupportedOperationException(var29);
        throw new UnsupportedOperationException(var29);
        return 0;
    }

    public static final q b(Class p0, Constructor p1, Object[] p2) {
        Object[] var1 = Arrays.copyOf(p2, r1);
        Object var2 = p1.newInstance(var1);
        return var2;
        new StringBuilder("An exception happened in constructor of ");
        StringBuilder var5 = new StringBuilder("An exception happened in constructor of ").append(p0);
        String var6 = new StringBuilder("An exception happened in constructor of ").toString();
        Throwable var7 = var2.getCause();
        b.s(var6, var7);
        return 0;
        new StringBuilder("A ");
        StringBuilder var11 = new StringBuilder("A ").append(var6);
        StringBuilder var12 = new StringBuilder("A ").append(" cannot be instantiated.");
        String var13 = new StringBuilder("A ").toString();
        new RuntimeException(var13, var7);
        throw new RuntimeException(var13, var7);
        d.h("Failed to access ", var13, var7);
        return new StringBuilder("A ");
    }
}
