// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.d1$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import java.util.Random;

public class d1$a implements d1 {

    private final Random a;
    private final int[] b;
    private final int[] c;

    public d1$a(int p0) {
        Random var1 = new Random();
        this(p0, var1);
        return;
    }

    private d1$a(int p0, Random p1) {
        int[] var1 = d1$a.h(p0, p1);
        this(var1, p1);
        return;
    }

    private d1$a(int[] p0, Random p1) {
        super();
        this.b = p0;
        this.a = p1;
        this.c = new int[p1];
        if (0 >= r0) {
            // jump to target [offset 11]
        }
        this.c[p0[0]] = 0;
        return;
    }

    private static int[] h(int p0, Random p1) {
        if (0 >= p0) {
            // jump to target [offset 16]
        }
        int var4 = p1.nextInt(r2);
        new int[p0][0] = new int[p0][var4];
        new int[p0][var4] = 0;
        return new int[p0];
    }

    public d1 a(int p0, int p1) {
        if (0 >= r5) {
            // jump to target [offset 21]
        }
        if (this.b[0] < p0) {
            // jump to target [offset 7]
        }
        if (this.b[0] >= p1) {
            // jump to target [offset 5]
        }
        if (this.b[0] < p0) {
            // jump to target [offset 3]
        }
        new int[this.b][r5] = this.b[0];
        long var14 = this.a.nextLong();
        Random var15 = new Random(var14, 0);
        d1$a var16 = new d1$a(new int[this.b], var15);
        return var16;
    }

    public int b() {
        if (r1 <= 0) {
            // jump to target [offset 6]
        }
        return this.b[0];
        return -1;
    }

    public int c(int p0) {
        if (this.c[p0] < 0) {
            // jump to target [offset 7]
        }
        return this.b[this.c[p0]];
        return this.b;
    }

    public int d(int p0) {
        if (this.c[p0] >= r1) {
            // jump to target [offset 5]
        }
        return this.b[this.c[p0]];
        return -1;
    }

    public d1 e(int p0, int p1) {
        if (0 >= p1) {
            // jump to target [offset 32]
        }
        int var4 = this.a.nextInt(this.b);
        new int[p1][0] = var4;
        int var6 = this.a.nextInt(this.b);
        new int[p1][0] = new int[p1][var6];
        new int[p1][var6] = 0;
        Arrays.sort(new int[p1]);
        if (0 >= r7) {
            // jump to target [offset 31]
        }
        if (0 >= p1) {
            // jump to target [offset 14]
        }
        if (0 != new int[p1][0]) {
            // jump to target [offset 10]
        }
        new int[this.b][0] = new int[p1][0];
        new int[this.b][0] = this.b[0];
        if (this.b[0] < p0) {
            // jump to target [offset 5]
        }
        new int[this.b][0] = this.b[0];
        long var25 = this.a.nextLong();
        Random var26 = new Random(var25, new int[p1]);
        d1$a var27 = new d1$a(new int[this.b], var26);
        return var27;
    }

    public int f() {
        if (r1 <= 0) {
            // jump to target [offset 8]
        }
        return this.b[r1];
        return -1;
    }

    public d1 g() {
        long var1 = this.a.nextLong();
        Random var2 = new Random(var1, r3);
        d1$a var3 = new d1$a(0, var2);
        return var3;
    }

    public int getLength() {
        return this.b;
    }
}
