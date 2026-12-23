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
        HashMap var2 = new HashMap();
        i.b = var2;
        return;
    }

    public static b a(Constructor p0, e p1) {
        new Object[1][0] = p1;
        Object var1 = p0.newInstance(new Object[1]);
        Class var2 = var1.getClass();
        return var1;
        g.j(var3);
        return null;
        g.j(var4);
        return null;
        g.j(var5);
        return null;
    }

    public static int b(Class p0) {
        Object var1 = i.a.get(p0);
        if (var1 != null) {
            int var2 = var1.intValue();
            return var2;
        }
        String var3 = p0.getCanonicalName();
        if (var3 == null) {
        } else {
            Package var4 = p0.getPackage();
            String var5 = p0.getCanonicalName();
            if (var4 != null) {
                String var6 = var4.getName();
            } else {
                Class var8 = "".getClass();
                int var9 = "".length();
                if (var9 == 0) {
                } else {
                    Class var10 = var5.getClass();
                    int var11 = "".length();
                    String var12 = var5.substring((var11 + 1));
                }
                Class var13 = var12.getClass();
                String var14 = i.B(var12, ".", "_");
                String var15 = var14.concat("_LifecycleAdapter");
                int var16 = "".length();
                if (var16 == 0) {
                } else {
                    StringBuilder var17 = new StringBuilder();
                    var17.append("");
                    var17.append(46);
                    var17.append(var15);
                    String var18 = var17.toString();
                }
                Class var19 = Class.forName(var18);
                new Class[1][0] = p0;
                Constructor var20 = var19.getDeclaredConstructor(new Class[1]);
                boolean var21 = var20.isAccessible();
                if (var21) { break; }
                var20.setAccessible(true);
                g.j(var7);
                return 0;
            }
            if (0 != 0) {
                List var22 = c.j(null);
                Object var23 = i.b.put(var7, var22);
            } else {
                Object var24 = a.c.b.get(var7);
                if (var24 != null) {
                    boolean var25 = var24.booleanValue();
                } else {
                    Method[] var26 = var7.getDeclaredMethods();
                    if (0 < var26.length) {
                        Annotation var27 = var26[0].getAnnotation(i.class);
                        if (var27 != null) {
                            a$a var28 = a.c.a(var7, var26);
                        } else {
                            continue;
                            Object var29 = a.c.b.put(var7, Boolean.FALSE);
                        }
                    }
                }
                if (0 != 0) {
                } else {
                    Class var30 = var7.getSuperclass();
                    if (var30 != null) {
                        boolean var31 = e.class.isAssignableFrom(var30);
                        if (var31) {
                            Class var32 = var30.getClass();
                            int var33 = i.b(var30);
                            if (var33 == 1) {
                            } else {
                                Object var34 = i.b.get(var30);
                                Class var35 = var34.getClass();
                                ArrayList var36 = new ArrayList(var34);
                                Class[] var37 = var7.getInterfaces();
                                Class var38 = var37.getClass();
                                if (0 >= var37.length) { break; }
                                if (var37[0] == null) { break; }
                                boolean var39 = e.class.isAssignableFrom(var37[0]);
                                if (!var39) { break; }
                                Class var40 = var37[0].getClass();
                                int var41 = i.b(var37[0]);
                                if (var41 != 1) { break; }
                                if (var36 != null) { break; }
                                ArrayList var42 = new ArrayList();
                                Object var43 = i.b.get(var37[0]);
                                Class var44 = var43.getClass();
                                boolean var45 = var42.addAll(var43);
                                continue;
                                if (var36 == null) { break; }
                                Object var46 = i.b.put(var7, var36);
                                continue;
                            }
                        }
                    }
                }
            }
        }
        Integer var47 = Integer.valueOf(1);
        Object var48 = i.a.put(p0, var47);
        return 1;
        IllegalArgumentException var50 = new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that ", var49);
        throw var50;
    }
}
