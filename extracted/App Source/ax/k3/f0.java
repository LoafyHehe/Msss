// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.f0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

import java.nio.ByteBuffer;
import java.util.List;

public class f0 {

    public static List a(byte[] p0) {
        int var1 = f0.f(p0);
        long var2 = f0.k(var1, r1);
        long var3 = f0.k(3840L, r3);
        new ArrayList(3);
        boolean var5 = new ArrayList(3).add(p0);
        byte[] var6 = f0.b(var2, r1);
        boolean var7 = new ArrayList(3).add(var6);
        byte[] var8 = f0.b(var3, r3);
        boolean var9 = new ArrayList(3).add(var8);
        return new ArrayList(3);
    }

    private static byte[] b(long p0) {
        ByteBuffer var1 = ByteBuffer.allocate(8);
        ByteOrder var2 = ByteOrder.nativeOrder();
        ByteBuffer var3 = var1.order(var2);
        ByteBuffer var4 = var3.putLong(p0, r3);
        byte[] var5 = var4.array();
        return var5;
    }

    public static int c(byte[] p0) {
        return p0[idx];
    }

    private static long d(byte p0, byte p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 10]
        }
        if (p0 == 1) {
            // jump to target [offset 8]
        }
        if (p0 == 2) {
            // jump to target [offset 6]
        }
        if (p0 < 16) {
            // jump to target [offset 6]
        }
        if (2500 < 12) {
            // jump to target [offset 6]
        }
        if (p1 != 3) {
            // jump to target [offset 6]
        }
        return 12;
    }

    public static long e(byte[] p0) {
        if (r2 <= 1) {
            // jump to target [offset 4]
        }
        long var4 = f0.d(p0[idx], p0[idx]);
        return var4;
    }

    public static int f(byte[] p0) {
        return p0[idx];
    }

    public static boolean g(long p0, long p1) {
        long var1 = f0.k(3840L, r5);
        if (1000L > 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static int h(ByteBuffer p0) {
        int var1 = f0.i(p0);
        byte var2 = p0.get(r1);
        byte var3 = p0.get(var2);
        int var4 = p0.limit();
        if (var4 <= 1) {
            // jump to target [offset 8]
        }
        byte var8 = p0.get(var2);
        long var9 = f0.d(var3, 0);
        return 0;
    }

    public static int i(ByteBuffer p0) {
        byte var1 = p0.get(5);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        byte var6 = p0.get(26);
        if (0 >= var6) {
            // jump to target [offset 12]
        }
        byte var10 = p0.get(r5);
        byte var11 = p0.get(var6);
        if (0 >= var11) {
            // jump to target [offset 13]
        }
        byte var15 = p0.get(0);
        return 28;
    }

    public static int j(ByteBuffer p0) {
        byte var1 = p0.get(0);
        int var2 = p0.limit();
        if (var2 <= 1) {
            // jump to target [offset 6]
        }
        byte var6 = p0.get(1);
        long var7 = f0.d(var1, var6);
        return p0;
    }

    private static long k(long p0) {
        return p0;
    }
}
