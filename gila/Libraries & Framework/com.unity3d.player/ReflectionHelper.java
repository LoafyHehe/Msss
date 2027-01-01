// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.ReflectionHelper (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

final class ReflectionHelper {

    protected static boolean LOG = false;
    protected static final boolean LOGV = false;
    private static final u[] a = null;
    private static long b = 0L;
    private static long c = 0L;
    private static boolean d = false;

    static long -$$Nest$sfgetb() {
        return ReflectionHelper.b;
    }

    static void -$$Nest$smnativeProxyFinalize(long p0) {
        ReflectionHelper.nativeProxyFinalize(p0);
        return;
    }

    static Object -$$Nest$smnativeProxyInvoke(long p0, String p1, Object[] p2) {
        Object var1 = ReflectionHelper.nativeProxyInvoke(p0, p1, p2);
        return var1;
    }

    static void -$$Nest$smnativeProxyJNIFreeGCHandle(long p0) {
        ReflectionHelper.nativeProxyJNIFreeGCHandle(p0);
        return;
    }

    static void -$$Nest$smnativeProxyLogJNIInvokeException(long p0) {
        ReflectionHelper.nativeProxyLogJNIInvokeException(p0);
        return;
    }

    static {
        ReflectionHelper.a = new u[4096];
        return;
    }

    private static float a(Class p0, Class p1) {
        boolean var1 = p0.equals(p1);
        if (var1) {
            return 1065353216;
        }
        boolean var2 = p0.isPrimitive();
        if (!var2) {
            boolean var3 = p1.isPrimitive();
            if (!var3) {
                Class var4 = p0.asSubclass(p1);
                if (var4 != null) {
                    return 1056964608;
                }
                Class var5 = p1.asSubclass(p0);
                if (var5 != null) {
                    return 1036831949;
                }
            }
        }
        return 0;
    }

    private static float a(Class p0, Class[] p1, Class[] p2) {
        if (p2.length == 0) {
            return 1036831949;
        }
        if (p1 != null) {
        }
        if ((p1.length + 1) != p2.length) {
            return 0;
        }
        if (p1 != null) {
            if (0 < p1.length) {
                float var1 = ReflectionHelper.a(p1[0], p2[0]);
                continue;
            }
        }
        float var2 = ReflectionHelper.a(p0, p2[(p2.length + -1)]);
        return (1065353216 * var2);
    }

    private static Class a(String p0, int[] p1) {
        int var1 = p0.length();
        if (p1[0] < var1) {
            p1[0] = (p1[0] + 1);
            char var2 = p0.charAt(p1[0]);
            if (var2 == 40) {
                continue;
            }
            if (var2 == 41) {
                continue;
            }
            if (var2 == 76) {
                int var3 = p0.indexOf(59, p1[0]);
                if (var3 != -1) {
                    String var4 = p0.substring(p1[0], var3);
                    p1[0] = (var3 + 1);
                    String var5 = var4.replace(47, 46);
                    Class var6 = Class.forName(var5);
                    return var6;
                    if (var2 == 90) {
                        return Boolean.TYPE;
                    }
                    if (var2 == 73) {
                        return Integer.TYPE;
                    }
                    if (var2 == 70) {
                        return Float.TYPE;
                    }
                    if (var2 == 86) {
                        return Void.TYPE;
                    }
                    if (var2 == 66) {
                        return Byte.TYPE;
                    }
                    if (var2 == 67) {
                        return Character.TYPE;
                    }
                    if (var2 == 83) {
                        return Short.TYPE;
                    }
                    if (var2 == 74) {
                        return Long.TYPE;
                    }
                    if (var2 == 68) {
                        return Double.TYPE;
                    }
                    if (var2 == 91) {
                        Class var7 = ReflectionHelper.a(p0, p1);
                        Object var8 = Array.newInstance(var7, 0);
                        Class var9 = var8.getClass();
                        return var9;
                    }
                    StringBuilder var10 = new StringBuilder("! parseType; ");
                    var10.append(var2);
                    var10.append(" is not known!");
                    String var11 = var10.toString();
                    t.Log(5, var11);
                }
            }
        }
        return null;
    }

    private static boolean a(u p0) {
        boolean var1 = p0.equals(ReflectionHelper.a[(p0.d & 4095)]);
        if (!var1) {
            return false;
        }
        p0.e = ReflectionHelper.a[(p0.d & 4095)].e;
        return true;
        throw var2;
    }

    private static Class[] a(String p0) {
        ArrayList var1 = new ArrayList();
        int var2 = p0.length();
        if (tmp[0] < var2) {
            Class var3 = ReflectionHelper.a(p0, tmp);
            if (var3 != null) {
                boolean var4 = var1.add(var3);
                continue;
            }
        }
        int var5 = var1.size();
        int var6 = var1.size();
        if (0 < var6) {
            Object var7 = var1.get(0);
            new Class[var5][0] = var7;
            continue;
        }
        return new Class[var5];
    }

    protected static boolean beginProxyCall(long p0) {
        if (Long.compare(p0, ReflectionHelper.b) == 0) {
            ReflectionHelper.c = (ReflectionHelper.c + 1L);
            return true;
        }
        return false;
        throw var1;
    }

    protected static Object createInvocationError(long p0, boolean p1) {
        v var1 = new v(p0, p1);
        return var1;
    }

    protected static void endProxyCall() {
        ReflectionHelper.c = (ReflectionHelper.c - 1L);
        if (Long.compare(0L, (ReflectionHelper.c - 1L)) == 0) {
            if (ReflectionHelper.d) {
                ReflectionHelper.class.notifyAll();
                return;
            }
        }
        return;
        throw var1;
    }

    protected static void endUnityLaunch() {
        ReflectionHelper.b = (ReflectionHelper.b + 1L);
        ReflectionHelper.d = true;
        if (Long.compare(ReflectionHelper.c, 0L) > 0) {
            ReflectionHelper.class.wait();
            continue;
            t.Log(6, "Interrupted while waiting for all proxies to exit.");
        }
        ReflectionHelper.d = false;
        return;
        throw var1;
    }

    protected static Constructor getConstructorID(Class p0, String p1) {
        u var1 = new u(p0, "", p1);
        boolean var2 = ReflectionHelper.a(var1);
        if (!(var2)) {
            Class[] var3 = ReflectionHelper.a(p1);
            Constructor[] var4 = p0.getConstructors();
            if (0 < var4.length) {
                Class[] var5 = var4[0].getParameterTypes();
                float var6 = ReflectionHelper.a(Void.TYPE, var5, var3);
                if (Float.compare(var6, 0) > 0) {
                    if (Float.compare(var6, 1065353216) != 0) {
                        continue;
                    }
                }
            }
            var1.e = null;
            ReflectionHelper.a[(var1.d & 4095)] = var1;
        }
        if (false) {
            return null;
        }
        StringBuilder var7 = new StringBuilder("<init>");
        var7.append(p1);
        var7.append(" in class ");
        String var8 = p0.getName();
        var7.append(var8);
        String var9 = var7.toString();
        NoSuchMethodError var10 = new NoSuchMethodError(var9);
        throw var10;
        throw var11;
    }

    protected static Field getFieldID(Class p0, String p1, String p2, boolean p3) {
        u var1 = new u(p0, p1, p2);
        boolean var2 = ReflectionHelper.a(var1);
        if (!(var2)) {
            Class[] var3 = ReflectionHelper.a(p2);
            if (p0 != null) {
                Field[] var4 = p0.getDeclaredFields();
                if (0 < var4.length) {
                    int var5 = var4[0].getModifiers();
                    boolean var6 = Modifier.isStatic(var5);
                    if (p3 == var6) {
                        String var7 = var4[0].getName();
                        int var8 = var7.compareTo(p1);
                        if (var8 == 0) {
                            Class var9 = var4[0].getType();
                            float var10 = ReflectionHelper.a(var9, null, var3);
                            if (Float.compare(var10, 0) > 0) {
                                if (Float.compare(var10, 1065353216) != 0) { break; }
                            }
                        }
                    }
                    continue;
                }
                if (Float.compare(0, 1065353216) != 0) {
                    boolean var11 = p0.isPrimitive();
                    if (!var11) {
                        boolean var12 = p0.isInterface();
                        if (!var12) {
                            boolean var13 = p0.equals(Object.class);
                            if (!var13) {
                                boolean var14 = p0.equals(Void.TYPE);
                                if (!var14) { break; }
                                Class var15 = p0.getSuperclass();
                                continue;
                            }
                        }
                    }
                }
            }
            var1.e = null;
            ReflectionHelper.a[(var1.d & 4095)] = var1;
        }
        if (true) {
            if (!(p3)) {
            }
            String var16 = p0.getName();
            StringBuilder var17 = new StringBuilder("no ");
            var17.append("non-static");
            var17.append(" field with name='");
            var17.append(p1);
            var17.append("' signature='");
            var17.append(p2);
            var17.append("' in class L");
            var17.append(var16);
            var17.append(";");
            String var18 = var17.toString();
            NoSuchFieldError var19 = new NoSuchFieldError(var18);
            throw var19;
        }
        return null;
        throw var20;
    }

    protected static String getFieldSignature(Field p0) {
        Class var1 = p0.getType();
        boolean var2 = var1.isPrimitive();
        if (var2) {
            String var3 = var1.getName();
            boolean var4 = "boolean".equals(var3);
            if (var4) {
                return "Z";
            }
            boolean var5 = "byte".equals(var3);
            if (var5) {
                return "B";
            }
            boolean var6 = "char".equals(var3);
            if (var6) {
                return "C";
            }
            boolean var7 = "double".equals(var3);
            if (var7) {
                return "D";
            }
            boolean var8 = "float".equals(var3);
            if (var8) {
                return "F";
            }
            boolean var9 = "int".equals(var3);
            if (var9) {
                return "I";
            }
            boolean var10 = "long".equals(var3);
            if (var10) {
                return "J";
            }
            boolean var11 = "short".equals(var3);
            if (var11) {
            }
            return "S";
        }
        boolean var12 = var1.isArray();
        if (var12) {
            String var13 = var1.getName();
            String var14 = var13.replace(46, 47);
            return var14;
        }
        StringBuilder var15 = new StringBuilder("L");
        String var16 = var1.getName();
        String var17 = var16.replace(46, 47);
        var15.append(var17);
        var15.append(";");
        String var18 = var15.toString();
        return var18;
    }

    protected static Method getMethodID(Class p0, String p1, String p2, boolean p3) {
        u var1 = new u(p0, p1, p2);
        boolean var2 = ReflectionHelper.a(var1);
        if (!(var2)) {
            Class[] var3 = ReflectionHelper.a(p2);
            if (p0 != null) {
                Method[] var4 = p0.getDeclaredMethods();
                if (0 < var4.length) {
                    int var5 = var4[0].getModifiers();
                    boolean var6 = Modifier.isStatic(var5);
                    if (p3 == var6) {
                        String var7 = var4[0].getName();
                        int var8 = var7.compareTo(p1);
                        if (var8 == 0) {
                            Class var9 = var4[0].getReturnType();
                            Class[] var10 = var4[0].getParameterTypes();
                            float var11 = ReflectionHelper.a(var9, var10, var3);
                            if (Float.compare(var11, 0) > 0) {
                                if (Float.compare(var11, 1065353216) != 0) { break; }
                            }
                        }
                    }
                    continue;
                }
                if (Float.compare(0, 1065353216) != 0) {
                    boolean var12 = p0.isPrimitive();
                    if (!var12) {
                        boolean var13 = p0.isInterface();
                        if (!var13) {
                            boolean var14 = p0.equals(Object.class);
                            if (!var14) {
                                boolean var15 = p0.equals(Void.TYPE);
                                if (!var15) { break; }
                                Class var16 = p0.getSuperclass();
                                continue;
                            }
                        }
                    }
                }
            }
            var1.e = null;
            ReflectionHelper.a[(var1.d & 4095)] = var1;
        }
        if (true) {
            if (!(p3)) {
            }
            String var17 = p0.getName();
            StringBuilder var18 = new StringBuilder("no ");
            var18.append("non-static");
            var18.append(" method with name='");
            var18.append(p1);
            var18.append("' signature='");
            var18.append(p2);
            var18.append("' in class L");
            var18.append(var17);
            var18.append(";");
            String var19 = var18.toString();
            NoSuchMethodError var20 = new NoSuchMethodError(var19);
            throw var20;
        }
        return null;
        throw var21;
    }

    private static void nativeProxyFinalize(long p0) /* native */;

    private static Object nativeProxyInvoke(long p0, String p1, Object[] p2) /* native */;

    private static void nativeProxyJNIFreeGCHandle(long p0) /* native */;

    private static void nativeProxyLogJNIInvokeException(long p0) /* native */;

    protected static Object newProxyInstance(UnityPlayer p0, long p1, Class p2) {
        new Class[1][0] = p2;
        Object var1 = ReflectionHelper.newProxyInstance(p0, p1, new Class[1]);
        return var1;
    }

    protected static Object newProxyInstance(UnityPlayer p0, long p1, Class[] p2) {
        ClassLoader var1 = ReflectionHelper.class.getClassLoader();
        t var2 = new t(p1, p0);
        Object var3 = Proxy.newProxyInstance(var1, p2, var2);
        return var3;
    }
}
