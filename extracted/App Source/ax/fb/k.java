// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fb.k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fb;

import java.nio.ByteBuffer;

class k {

    private static int b = 11;
    private ByteBuffer a;

    public k(String p0, String p1) {
        new Object();
        Arrays.fill(new byte[k.b], 32);
        int var3 = p0.length();
        int var4 = Math.min(var3, 8);
        Charset var5 = Charset.forName("ASCII");
        byte[] var6 = p0.getBytes(var5);
        System.arraycopy(var6, 0, new byte[k.b], 0, var4);
        Charset var8 = Charset.forName("ASCII");
        byte[] var9 = p1.getBytes(var8);
        int var10 = p1.length();
        System.arraycopy(var9, 0, new byte[k.b], 8, var10);
        if (new byte[k.b][idx] != 229) {
            // jump to target [offset 5]
        }
        array[idx] = 5;
        ByteBuffer var16 = ByteBuffer.wrap(new byte[k.b]);
        new Object().a = var16;
        return;
    }

    private k(ByteBuffer p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public static k c(ByteBuffer p0) {
        ByteBuffer var1 = p0.get(new byte[k.b]);
        ByteBuffer var2 = ByteBuffer.wrap(new byte[k.b]);
        new k(var2);
        return new k(var2);
    }

    public byte a() {
        if (0 >= k.b) {
            // jump to target [offset 25]
        }
        if (k.b != 1) {
            // jump to target [offset 5]
        }
        byte var7 = this.a.get(0);
        return 0;
    }

    public String b() {
        if (0 >= 8) {
            // jump to target [offset 14]
        }
        byte var4 = this.a.get(0);
        array[idx] = var4;
        byte var6 = var4.get(0);
        if (var6 != 5) {
            // jump to target [offset 6]
        }
        array[idx] = 229;
        if (0 >= 3) {
            // jump to target [offset 18]
        }
        byte var14 = this.a.get(5);
        array[idx] = var14;
        new String(new char[8]);
        String var17 = new String(new char[8]).trim();
        new String(new char[3]);
        String var19 = new String(new char[3]).trim();
        boolean var20 = var19.isEmpty();
        if (var20 == null || var20 == 0) {
            // jump to target [offset 3]
        }
        return var17;
        String var25 = d.s(var17, ".", var19);
        return var25;
    }

    public void d(ByteBuffer p0) {
        byte[] var1 = this.a.array();
        ByteBuffer var2 = p0.put(var1, 0, k.b);
        return;
    }

    public boolean equals(Object p0) {
        if ((p0 instanceof k) != null && (p0 instanceof k) != 0) {
            // jump to target [offset 4]
        }
        return 0;
        byte[] var5 = this.a.array();
        byte[] var6 = 0.a.array();
        boolean var7 = Arrays.equals(var5, var6);
        return var7;
    }

    public String toString() {
        String var1 = this.b();
        return var1;
    }
}
