// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g9.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g9;

import android.graphics.Bitmap;
import java.util.Collection;
import java.util.List;
import java.util.Queue;

public final class i {

    private static final char[] a;
    private static final char[] b;

    static {
        i.a = new char[16];
        i.b = new char[64];
        return;
    }

    public static void a() {
        boolean var1 = i.o();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        g.l("You must call this method on a background thread");
        return;
    }

    public static void b() {
        boolean var1 = i.p();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        g.l("You must call this method on the main thread");
        return;
    }

    public static boolean c(Object p0, Object p1) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 8]
        }
        if (p1 != null && p1 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
        boolean var9 = 0.equals(p1);
        return var9;
    }

    private static String d(byte[] p0, char[] p1) {
        if (0 >= r1) {
            // jump to target [offset 27]
        }
        array[idx] = i.a[idx];
        array[idx] = i.a[idx];
        new String(p1);
        return new String(p1);
    }

    public static Queue e(int p0) {
        new ArrayDeque(p0);
        return new ArrayDeque(p0);
    }

    public static int f(int p0, int p1, Bitmap$Config p2) {
        int var1 = i.h(p2);
        return p0;
    }

    public static int g(Bitmap p0) {
        boolean var1 = p0.isRecycled();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 18]
        }
        int var5 = p0.getAllocationByteCount();
        return var5;
        int var7 = var5.getHeight();
        int var8 = var5.getRowBytes();
        return var8;
        new StringBuilder("Cannot obtain size for recycled Bitmap: ");
        StringBuilder var11 = new StringBuilder("Cannot obtain size for recycled Bitmap: ").append(var8);
        int var12 = var8.getWidth();
        int var13 = var8.getHeight();
        Bitmap$Config var14 = var8.getConfig();
        StringBuilder var15 = new StringBuilder("Cannot obtain size for recycled Bitmap: ").append("[");
        StringBuilder var16 = new StringBuilder("Cannot obtain size for recycled Bitmap: ").append(var12);
        StringBuilder var17 = new StringBuilder("Cannot obtain size for recycled Bitmap: ").append("x");
        StringBuilder var18 = new StringBuilder("Cannot obtain size for recycled Bitmap: ").append(var13);
        StringBuilder var19 = new StringBuilder("Cannot obtain size for recycled Bitmap: ").append("] ");
        StringBuilder var20 = new StringBuilder("Cannot obtain size for recycled Bitmap: ").append(var14);
        String var21 = new StringBuilder("Cannot obtain size for recycled Bitmap: ").toString();
        new IllegalStateException(var21);
        throw new IllegalStateException(var21);
    }

    private static int h(Bitmap$Config p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        int var4 = Bitmap$Config.ARGB_8888.ordinal();
        if (i$a.a[idx] == 1) {
            // jump to target [offset 10]
        }
        if (i$a.a[idx] == 2) {
            // jump to target [offset 7]
        }
        if (i$a.a[idx] == 3) {
            // jump to target [offset 4]
        }
        return 4;
        return 2;
    }

    public static List i(Collection p0) {
        int var1 = p0.size();
        new ArrayList(var1);
        Iterator var3 = p0.iterator();
        boolean var4 = var3.hasNext();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 10]
        }
        Object var8 = var3.next();
        boolean var9 = new ArrayList(var1).add(var8);
        return new ArrayList(var1);
    }

    public static int j(float p0) {
        int var1 = i.k(p0, 17);
        return var1;
    }

    public static int k(float p0, int p1) {
        int var1 = Float.floatToIntBits(p0);
        int var2 = i.l(var1, p1);
        return var2;
    }

    public static int l(int p0, int p1) {
        return p1;
    }

    public static int m(Object p0, int p1) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        int var4 = 0.hashCode();
        int var5 = i.l(var4, p1);
        return var5;
    }

    public static int n(boolean p0, int p1) {
        int var1 = i.l(p0, p1);
        return var1;
    }

    public static boolean o() {
        boolean var1 = i.p();
        return var1;
    }

    public static boolean p() {
        Looper var1 = Looper.myLooper();
        Looper var2 = Looper.getMainLooper();
        if (var1 != var2) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private static boolean q(int p0) {
        if (p0 > 0) {
            // jump to target [offset 9]
        }
        if (p0 != -2147483648) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static boolean r(int p0, int p1) {
        boolean var1 = i.q(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 10]
        }
        boolean var5 = i.q(p1);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static String s(byte[] p0) {
        String var1 = i.d(p0, i.b);
        return var1;
        throw var1;
    }
}
