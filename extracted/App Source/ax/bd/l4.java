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
        EnumMap var2 = new EnumMap(k4.class);
        this.a = var2;
        Object var4 = var2.put(k4.X, i4.X);
        Object var5 = var2.put(k4.Y, i4.X);
        this.b = p0;
        return;
    }

    public l4(EnumMap p0, int p1) {
        super();
        EnumMap var2 = new EnumMap(k4.class);
        this.a = var2;
        var2.putAll(p0);
        this.b = p1;
        return;
    }

    public static String a(int p0) {
        if (p0 == -30) {
            // jump to target [offset 45]
        }
        if (p0 == -20) {
            // jump to target [offset 38]
        }
        if (p0 == -10) {
            // jump to target [offset 31]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 26]
        }
        if (p0 == 30) {
            // jump to target [offset 19]
        }
        if (p0 == 90) {
            // jump to target [offset 12]
        }
        if (p0 == 100) {
            // jump to target [offset 5]
        }
        return "OTHER";
        return "UNKNOWN";
        return "REMOTE_CONFIG";
        return "1P_INIT";
        return "1P_API";
        return "MANIFEST";
        return "API";
        return "TCF";
    }

    public static l4 b(int p0, Bundle p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 8]
        }
        l4 var4 = new l4(p0);
        return var4;
        EnumMap var6 = new EnumMap(k4.class);
        if (0 >= r2) {
            // jump to target [offset 20]
        }
        String var10 = var4.getString(j4.X.q[0].q);
        i4 var11 = l4.d(var10);
        Object var12 = var6.put(j4.X.q[0], var11);
        l4 var13 = new l4(var6, p0);
        return var13;
    }

    public static l4 c(int p0, String p1) {
        EnumMap var1 = new EnumMap(k4.class);
        if (0 >= r3) {
            // jump to target [offset 38]
        }
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        int var8 = p1.length();
        if (r5 >= var8) {
            // jump to target [offset 14]
        }
        char var12 = p1.charAt(r5);
        i4 var13 = l4.e(var12);
        Object var14 = var1.put(j4.X.q[0], var13);
        Object var15 = var1.put(j4.X.q[0], i4.X);
        l4 var16 = new l4(var1, p0);
        return var16;
    }

    public static i4 d(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return i4.X;
        boolean var5 = p0.equals("granted");
        if (var5 == null || var5 == 0) {
            // jump to target [offset 5]
        }
        return i4.n0;
        boolean var10 = i4.n0.equals("denied");
        if (var10 == null || var10 == 0) {
            // jump to target [offset 5]
        }
        return i4.Z;
        return i4.X;
    }

    public static i4 e(char p0) {
        if (p0 == 43) {
            // jump to target [offset 19]
        }
        if (p0 == 48) {
            // jump to target [offset 12]
        }
        if (p0 == 49) {
            // jump to target [offset 5]
        }
        return i4.X;
        return i4.n0;
        return i4.Z;
        return i4.Y;
    }

    public static char h(i4 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 25]
        }
        int var4 = p0.ordinal();
        if (var4 == 1) {
            // jump to target [offset 15]
        }
        if (var4 == 2) {
            // jump to target [offset 9]
        }
        if (var4 == 3) {
            // jump to target [offset 3]
        }
        return 49;
        return 48;
        return 43;
        return 45;
    }

    public static boolean l(int p0, int p1) {
        if (p0 != -20) {
            // jump to target [offset 6]
        }
        if (p1 == -30) {
            // jump to target [offset 17]
        }
        if (-20 != -30) {
            // jump to target [offset 5]
        }
        if (p1 == -20) {
            // jump to target [offset 11]
        }
        if (-20 != p1) {
            // jump to target [offset 3]
        }
        if (-20 < p1) {
            // jump to target [offset 4]
        }
        return 0;
        return 1;
    }

    public final boolean equals(Object p0) {
        if ((p0 instanceof l4) != null && (p0 instanceof l4) != 0) {
            // jump to target [offset 3]
        }
        if (0 >= r2) {
            // jump to target [offset 22]
        }
        Object var7 = this.a.get(j4.X.q[0]);
        Object var8 = p0.a.get(j4.X.q[0]);
        if (var7 == var8) {
            // jump to target [offset 3]
        }
        if (this.b != p0.b) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final String f() {
        StringBuilder var1 = new StringBuilder("G1");
        if (0 >= r2) {
            // jump to target [offset 43]
        }
        Object var5 = this.a.get(j4.X.q[0]);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 23]
        }
        int var9 = var5.ordinal();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 17]
        }
        if (var9 == 1) {
            // jump to target [offset 12]
        }
        if (var9 == 2) {
            // jump to target [offset 6]
        }
        if (var9 == 3) {
            // jump to target [offset 6]
        }
        StringBuilder var22 = var1.append(49);
        String var23 = var1.toString();
        return var23;
    }

    public final String g() {
        StringBuilder var1 = new StringBuilder("G1");
        if (0 >= r2) {
            // jump to target [offset 22]
        }
        Object var5 = this.a.get(j4.X.q[0]);
        char var6 = l4.h(var5);
        StringBuilder var7 = var1.append(var6);
        String var8 = var1.toString();
        return var8;
    }

    public final int hashCode() {
        Collection var1 = this.a.values();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 16]
        }
        Object var7 = var2.next();
        int var8 = var7.hashCode();
        return this.b;
    }

    public final boolean i(k4 p0) {
        Object var1 = this.a.get(p0);
        if (var1 != i4.Z) {
            // jump to target [offset 4]
        }
        return 0;
        return 1;
    }

    public final l4 j(l4 p0) {
        EnumMap var1 = new EnumMap(k4.class);
        if (0 >= r2) {
            // jump to target [offset 59]
        }
        Object var5 = this.a.get(j4.X.q[0]);
        Object var6 = p0.a.get(j4.X.q[0]);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        if (var6 == null || var6 == 0) {
            // jump to target [offset 28]
        }
        if (var5 != i4.X) {
            // jump to target [offset 3]
        }
        if (var6 == i4.X) {
            // jump to target [offset 21]
        }
        if (var5 != i4.Y) {
            // jump to target [offset 4]
        }
        if (var6 == i4.Y) {
            // jump to target [offset 13]
        }
        if (var6 == i4.Z) {
            // jump to target [offset 8]
        }
        if (var6 != i4.Z) {
            // jump to target [offset 3]
        }
        if (i4.Z == null || i4.Z == 0) {
            // jump to target [offset 5]
        }
        Object var34 = var1.put(j4.X.q[0], i4.Z);
        l4 var35 = new l4(var1, 100);
        return var35;
    }

    public final l4 k(l4 p0) {
        EnumMap var1 = new EnumMap(k4.class);
        if (0 >= r2) {
            // jump to target [offset 32]
        }
        Object var5 = this.a.get(j4.X.q[0]);
        if (var5 != i4.X) {
            // jump to target [offset 10]
        }
        Object var9 = p0.a.get(j4.X.q[0]);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 5]
        }
        Object var13 = var1.put(j4.X.q[0], var9);
        l4 var14 = new l4(var1, this.b);
        return var14;
    }

    public final String toString() {
        StringBuilder var1 = new StringBuilder("source=");
        String var2 = l4.a(this.b);
        StringBuilder var3 = var1.append(var2);
        if (0 >= r2) {
            // jump to target [offset 37]
        }
        StringBuilder var7 = var1.append(",");
        StringBuilder var8 = var1.append(j4.X.q[0].q);
        StringBuilder var9 = var1.append("=");
        Object var10 = this.a.get(j4.X.q[0]);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 4]
        }
        StringBuilder var14 = var1.append(i4.X);
        String var15 = var1.toString();
        return var15;
    }
}
