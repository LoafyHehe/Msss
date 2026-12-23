// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.b2.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.b2;

import androidx.lifecycle.b;
import java.util.HashMap;

public final class i {

    public static final HashMap a;
    public static final HashMap b;

    static {
        HashMap var1 = new HashMap();
        i.a = var1;
        HashMap var3 = new HashMap();
        i.b = var3;
        return;
    }

    public static b a(Constructor p0, e p1) {
        new Object[1][0] = p1;
        Object var2 = p0.newInstance(new Object[1]);
        Class var3 = var2.getClass();
        return var2;
        g.j(var2);
        return 0;
        g.j(var2);
        return 0;
        g.j(var2);
        return 0;
    }

    public static int b(Class p0) {
        Object var1 = i.a.get(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        int var5 = var1.intValue();
        return var5;
        String var7 = var5.getCanonicalName();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 4]
        }
        Package var11 = var5.getPackage();
        String var12 = var5.getCanonicalName();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 11]
        }
        String var16 = var11.getName();
        Class var17 = "".getClass();
        int var18 = "".length();
        if (var18 != null && var18 != 0) {
            // jump to target [offset 3]
        }
        Class var22 = var12.getClass();
        int var23 = "".length();
        String var24 = var12.substring(var23);
        Class var25 = var24.getClass();
        String var26 = i.B(var24, ".", "_");
        String var27 = var26.concat("_LifecycleAdapter");
        int var28 = "".length();
        if (var28 != null && var28 != 0) {
            // jump to target [offset 3]
        }
        StringBuilder var32 = new StringBuilder();
        StringBuilder var33 = var32.append("");
        StringBuilder var34 = var32.append(46);
        StringBuilder var35 = var32.append(var27);
        String var36 = var32.toString();
        Class var37 = Class.forName(var36);
        new Class[1][0] = var5;
        Constructor var39 = var37.getDeclaredConstructor(new Class[1]);
        boolean var40 = var39.isAccessible();
        if (var40 != null && var40 != 0) {
            // jump to target [offset 11]
        }
        var39.setAccessible(1);
        g.j(var5);
        return 0;
        if (0 == null || 0 == 0) {
            // jump to target [offset 12]
        }
        List var50 = c.j(0);
        Object var51 = i.b.put(var5, var50);
        Object var52 = a.c.b.get(var5);
        if (var52 == null || var52 == 0) {
            // jump to target [offset 7]
        }
        boolean var56 = var52.booleanValue();
        Method[] var57 = var5.getDeclaredMethods();
        if (0 >= r9) {
            // jump to target [offset 22]
        }
        Annotation var61 = var57[0].getAnnotation(i.class);
        if (var61 == null || var61 == 0) {
            // jump to target [offset 7]
        }
        a$a var65 = var56.a(var5, var57);
        Object var66 = a.c.b.put(var5, Boolean.FALSE);
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        Class var70 = var5.getSuperclass();
        if (var70 == null || var70 == 0) {
            // jump to target [offset 32]
        }
        boolean var74 = e.class.isAssignableFrom(var70);
        if (var74 == null || var74 == 0) {
            // jump to target [offset 26]
        }
        Class var78 = var70.getClass();
        int var79 = i.b(var70);
        if (var79 != 2) {
            // jump to target [offset 3]
        }
        Object var83 = i.b.get(var70);
        Class var84 = var83.getClass();
        ArrayList var85 = new ArrayList(var83);
        Class[] var86 = var5.getInterfaces();
        Class var87 = var86.getClass();
        if (var50 >= var74) {
            // jump to target [offset 44]
        }
        if (var86[var50] == null || var86[var50] == 0) {
            // jump to target [offset 37]
        }
        boolean var94 = e.class.isAssignableFrom(var86[var50]);
        if (var94 == null || var94 == 0) {
            // jump to target [offset 31]
        }
        Class var98 = var86[var50].getClass();
        int var99 = i.b(var86[var50]);
        if (var99 != 2) {
            // jump to target [offset 3]
        }
        if (var85 != null && var85 != 0) {
            // jump to target [offset 7]
        }
        ArrayList var106 = new ArrayList();
        Object var107 = i.b.get(var86[var50]);
        Class var108 = var107.getClass();
        boolean var109 = var106.addAll(var107);
        if (var106 == null || var106 == 0) {
            // jump to target [offset 7]
        }
        Object var113 = i.b.put(var5, var106);
        Integer var114 = Integer.valueOf(2);
        Object var115 = i.a.put(var5, var114);
        return 2;
        IllegalArgumentException var117 = new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that ", var5);
        throw var117;
    }
}
