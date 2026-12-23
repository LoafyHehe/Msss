// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.l4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;
import java.util.EnumMap;

public final class l4 {

    public static final l4 c;
    public final EnumMap a;
    public final int b;

    static {
        l4 var1 = new l4(100);
        l4.c = var1;
        return;
    }

    public l4(int p0) {
        super();
        EnumMap var1 = new EnumMap(k4.class);
        this.a = var1;
        Object var2 = var1.put(k4.X, i4.X);
        Object var3 = var1.put(k4.Y, i4.X);
        this.b = p0;
        return;
    }

    public l4(EnumMap p0, int p1) {
        super();
        EnumMap var1 = new EnumMap(k4.class);
        this.a = var1;
        var1.putAll(p0);
        this.b = p1;
        return;
    }

    public static String a(int p0) {
        if (p0 != -30) {
            if (p0 != -20) {
                if (p0 != -10) {
                    if (p0 != 0) {
                        if (p0 != 30) {
                            if (p0 != 90) {
                                if (p0 == 100) { break; }
                                return "OTHER";
                                return "UNKNOWN";
                            }
                            return "REMOTE_CONFIG";
                        }
                        return "1P_INIT";
                    }
                    return "1P_API";
                }
                return "MANIFEST";
            }
            return "API";
        }
        return "TCF";
    }

    public static l4 b(int p0, Bundle p1) {
        if (p1 == null) {
            l4 var1 = new l4(p0);
            return var1;
        }
        EnumMap var2 = new EnumMap(k4.class);
        if (0 < j4.X.q.length) {
            String var3 = p1.getString(j4.X.q[0].q);
            i4 var4 = l4.d(var3);
            Object var5 = var2.put(j4.X.q[0], var4);
            continue;
        }
        l4 var6 = new l4(var2, p0);
        return var6;
    }

    public static l4 c(int p0, String p1) {
        EnumMap var1 = new EnumMap(k4.class);
        if (0 < j4.X.q.length) {
            if (p1 == null) {
            } else {
            }
            int var2 = p1.length();
            if ((r5 + 0) < var2) {
                char var3 = p1.charAt((r5 + 0));
                i4 var4 = l4.e(var3);
                Object var5 = var1.put(j4.X.q[0], var4);
            } else {
                Object var6 = var1.put(j4.X.q[0], i4.X);
            }
            continue;
        }
        l4 var7 = new l4(var1, p0);
        return var7;
    }

    public static i4 d(String p0) {
        if (p0 == null) {
            return i4.X;
        }
        boolean var1 = p0.equals("granted");
        if (var1) {
            return i4.n0;
        }
        boolean var2 = p0.equals("denied");
        if (var2) {
            return i4.Z;
        }
        return i4.X;
    }

    public static i4 e(char p0) {
        if (p0 != 43) {
            if (p0 != 48) {
                if (p0 != 49) {
                    return i4.X;
                }
                return i4.n0;
            }
            return i4.Z;
        }
        return i4.Y;
    }

    public static char h(i4 p0) {
        if (p0 != null) {
            int var1 = p0.ordinal();
            if (var1 != 1) {
                if (var1 != 2) {
                    if (var1 != 3) {
                    } else {
                        return 49;
                        return 48;
                        return 43;
                    }
                }
            }
        }
        return 45;
    }

    public static boolean l(int p0, int p1) {
        if (p0 == -20) {
            if (p1 == -30) { break; }
        }
        if (-20 == -30) {
            if (p1 == -20) { break; }
        } else {
        }
        if (-20 == p1) {
        } else {
            if (-20 >= p1) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object p0) {
        if (!(p0 instanceof l4)) {
        } else {
            if (0 < j4.X.q.length) {
                Object var1 = this.a.get(j4.X.q[0]);
                Object var2 = p0.a.get(j4.X.q[0]);
                if (var1 != var2) {
                } else {
                    continue;
                    if (this.b == p0.b) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final String f() {
        StringBuilder var1 = new StringBuilder("G1");
        if (0 < j4.X.q.length) {
            Object var2 = this.a.get(j4.X.q[0]);
            if (var2 != null) {
                int var3 = var2.ordinal();
                if (var3 != 0) {
                    if (var3 != 1) {
                        if (var3 != 2) {
                            if (var3 == 3) { break; }
                        } else {
                        }
                    }
                }
            }
            var1.append(49);
            continue;
        }
        String var4 = var1.toString();
        return var4;
    }

    public final String g() {
        StringBuilder var1 = new StringBuilder("G1");
        if (0 < j4.X.q.length) {
            Object var2 = this.a.get(j4.X.q[0]);
            char var3 = l4.h(var2);
            var1.append(var3);
            continue;
        }
        String var4 = var1.toString();
        return var4;
    }

    public final int hashCode() {
        Collection var1 = this.a.values();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            int var5 = var4.hashCode();
            continue;
        }
        return (this.b * this.b);
    }

    public final boolean i(k4 p0) {
        Object var1 = this.a.get(p0);
        if (var1 == i4.Z) {
            return false;
        }
        return true;
    }

    public final l4 j(l4 p0) {
        EnumMap var1 = new EnumMap(k4.class);
        if (0 < j4.X.q.length) {
            Object var2 = this.a.get(j4.X.q[0]);
            Object var3 = p0.a.get(j4.X.q[0]);
            if (var2 == null) {
            } else {
                if (var3 == null) { break; }
                if (var2 == i4.X) {
                } else {
                    if (var3 == i4.X) { break; }
                    if (var2 != i4.Y) { break; }
                }
            }
            if (var3 != i4.Y) {
                if (var2 != i4.Z) {
                    if (var3 == i4.Z) {
                    } else {
                    }
                }
            }
            if (i4.Z != null) {
                Object var4 = var1.put(j4.X.q[0], i4.Z);
            }
            continue;
        }
        l4 var5 = new l4(var1, 100);
        return var5;
    }

    public final l4 k(l4 p0) {
        EnumMap var1 = new EnumMap(k4.class);
        if (0 < j4.X.q.length) {
            Object var2 = this.a.get(j4.X.q[0]);
            if (var2 == i4.X) {
                Object var3 = p0.a.get(j4.X.q[0]);
            }
            if (var3 != null) {
                Object var4 = var1.put(j4.X.q[0], var3);
            }
            continue;
        }
        l4 var5 = new l4(var1, this.b);
        return var5;
    }

    public final String toString() {
        StringBuilder var1 = new StringBuilder("source=");
        String var2 = l4.a(this.b);
        var1.append(var2);
        if (0 < j4.X.q.length) {
            var1.append(",");
            var1.append(j4.X.q[0].q);
            var1.append("=");
            Object var3 = this.a.get(j4.X.q[0]);
            if (var3 == null) {
            }
            var1.append(i4.X);
            continue;
        }
        String var4 = var1.toString();
        return var4;
    }
}
