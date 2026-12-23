// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e4.n (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e4;

import java.util.UUID;

public final class n {

    public static byte[] a(UUID p0, byte[] p1) {
        byte[] var1 = n.b(p0, 0, p1);
        return var1;
    }

    public static byte[] b(UUID p0, UUID[] p1, byte[] p2) {
        if (p2 == null || p2 == 0) {
            // jump to target [offset 4]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 8]
        }
        ByteBuffer var7 = ByteBuffer.allocate(0);
        ByteBuffer var8 = var7.putInt(0);
        ByteBuffer var9 = var7.putInt(1886614376);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 5]
        }
        ByteBuffer var13 = var7.putInt(0);
        long var14 = p0.getMostSignificantBits();
        ByteBuffer var15 = var7.putLong(var14, r4);
        long var16 = p0.getLeastSignificantBits();
        ByteBuffer var17 = var7.putLong(var16, r4);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 29]
        }
        ByteBuffer var21 = var7.putInt(p0);
        if (0 >= p0) {
            // jump to target [offset 21]
        }
        long var25 = p1[idx].getMostSignificantBits();
        ByteBuffer var26 = var7.putLong(var25, r5);
        long var27 = p1[idx].getLeastSignificantBits();
        ByteBuffer var28 = var7.putLong(var27, var25);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 13]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 10]
        }
        ByteBuffer var35 = var7.putInt(p0);
        ByteBuffer var36 = var7.put(p2);
        ByteBuffer var37 = var7.putInt(0);
        byte[] var38 = var7.array();
        return var38;
    }

    public static boolean c(byte[] p0) {
        n$a var1 = n.d(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static n$a d(byte[] p0) {
        new a0(p0);
        int var2 = new a0(p0).j();
        if (var2 >= 32) {
            // jump to target [offset 3]
        }
        return 0;
        new a0(p0).b0(0);
        int var8 = new a0(p0).a();
        int var9 = new a0(p0).v();
        if (var9 == var8) {
            // jump to target [offset 28]
        }
        new StringBuilder("Advertised atom size (");
        StringBuilder var14 = new StringBuilder("Advertised atom size (").append(var9);
        StringBuilder var15 = new StringBuilder("Advertised atom size (").append(") does not match buffer size: ");
        StringBuilder var16 = new StringBuilder("Advertised atom size (").append(var8);
        String var17 = new StringBuilder("Advertised atom size (").toString();
        s.h("PsshAtomUtil", var17);
        return 0;
        int var20 = ") does not match buffer size: ".v();
        if (var20 == 1886614376) {
            // jump to target [offset 8]
        }
        a.k("Atom type is not pssh: ", var20, "PsshAtomUtil");
        return 0;
        int var26 = ") does not match buffer size: ".v();
        int var27 = b.q(var26);
        if (var27 <= 1) {
            // jump to target [offset 8]
        }
        a.k("Unsupported pssh version: ", var27, "PsshAtomUtil");
        return 0;
        long var33 = ") does not match buffer size: ".F();
        long var34 = ") does not match buffer size: ".F();
        new UUID(var33, r7, var34, r9);
        if (var27 != 1) {
            // jump to target [offset 29]
        }
        int var39 = ") does not match buffer size: ".Q();
        if (0 >= var39) {
            // jump to target [offset 21]
        }
        long var43 = ") does not match buffer size: ".F();
        long var44 = ") does not match buffer size: ".F();
        new UUID(var43, r10, var44, r12);
        array[idx] = new UUID(var43, r10, var44, r12);
        int var47 = ") does not match buffer size: ".Q();
        int var48 = ") does not match buffer size: ".a();
        if (var47 == var48) {
            // jump to target [offset 28]
        }
        new StringBuilder("Atom data size (");
        StringBuilder var53 = new StringBuilder("Atom data size (").append(var47);
        StringBuilder var54 = new StringBuilder("Atom data size (").append(") does not match the bytes left: ");
        StringBuilder var55 = new StringBuilder("Atom data size (").append(var48);
        String var56 = new StringBuilder("Atom data size (").toString();
        s.h("PsshAtomUtil", var56);
        return 0;
        ") does not match the bytes left: ".q(new byte[var47], var56, var47);
        new n$a(new UUID(var33, r7, var34, r9), var27, new byte[var47], 0);
        return new n$a(new UUID(var33, r7, var34, r9), var27, new byte[var47], 0);
    }

    public static byte[] e(byte[] p0, UUID p1) {
        n$a var1 = n.d(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = p1.equals(var1.a);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 37]
        }
        new StringBuilder("UUID mismatch. Expected: ");
        StringBuilder var11 = new StringBuilder("UUID mismatch. Expected: ").append(p1);
        StringBuilder var12 = new StringBuilder("UUID mismatch. Expected: ").append(", got: ");
        StringBuilder var13 = new StringBuilder("UUID mismatch. Expected: ").append(var1.a);
        StringBuilder var14 = new StringBuilder("UUID mismatch. Expected: ").append(".");
        String var15 = new StringBuilder("UUID mismatch. Expected: ").toString();
        s.h("PsshAtomUtil", var15);
        return 0;
        return var15.c;
    }

    public static UUID f(byte[] p0) {
        n$a var1 = n.d(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        return 0.a;
    }

    public static int g(byte[] p0) {
        n$a var1 = n.d(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return -1;
        return -1.b;
    }
}
