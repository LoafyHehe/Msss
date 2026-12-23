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
        new Random();
        new d1$a(p0, new Random());
        return;
    }

    private d1$a(int p0, Random p1) {
        int[] var1 = d1$a.h(p0, p1);
        new d1$a(var1, p1);
        return;
    }

    private d1$a(int[] p0, Random p1) {
        new Object();
        new Object().b = p0;
        new Object().a = p1;
        new Object().c = new int[p1];
        if (0 >= r0) {
            // jump to target [offset 11]
        }
        array[idx] = 0;
        return;
    }

    private static int[] h(int p0, Random p1) {
        if (0 >= p0) {
            // jump to target [offset 16]
        }
        int var4 = p1.nextInt(r2);
        array[idx] = new int[p0][idx];
        array[idx] = 0;
        return new int[p0];
    }

    public d1 a(int p0, int p1) {
        if (0 >= r5) {
            // jump to target [offset 21]
        }
        if (this.b[idx] < p0) {
            // jump to target [offset 7]
        }
        if (this.b[idx] >= p1) {
            // jump to target [offset 5]
        }
        if (this.b[idx] < p0) {
            // jump to target [offset 3]
        }
        array[idx] = this.b[idx];
        long var14 = this.a.nextLong();
        new Random(var14, 0);
        new d1$a(new int[this.b], new Random(var14, 0));
        return new d1$a(new int[this.b], new Random(var14, 0));
    }

    public int b() {
        if (r1 <= 0) {
            // jump to target [offset 6]
        }
        return this.b[idx];
        return -1;
    }

    public int c(int p0) {
        if (this.c[idx] < 0) {
            // jump to target [offset 7]
        }
        return this.b[idx];
        return this.b;
    }

    public int d(int p0) {
        if (this.c[idx] >= r1) {
            // jump to target [offset 5]
        }
        return this.b[idx];
        return -1;
    }

    public d1 e(int p0, int p1) {
        if (0 >= p1) {
            // jump to target [offset 32]
        }
        int var4 = this.a.nextInt(this.b);
        array[idx] = var4;
        int var6 = this.a.nextInt(this.b);
        array[idx] = new int[p1][idx];
        array[idx] = 0;
        Arrays.sort(new int[p1]);
        if (0 >= r7) {
            // jump to target [offset 31]
        }
        if (0 >= p1) {
            // jump to target [offset 14]
        }
        if (0 != new int[p1][idx]) {
            // jump to target [offset 10]
        }
        array[idx] = new int[p1][idx];
        array[idx] = this.b[idx];
        if (this.b[idx] < p0) {
            // jump to target [offset 5]
        }
        array[idx] = this.b[idx];
        long var25 = this.a.nextLong();
        new Random(var25, new int[p1]);
        new d1$a(new int[this.b], new Random(var25, new int[p1]));
        return new d1$a(new int[this.b], new Random(var25, new int[p1]));
    }

    public int f() {
        if (r1 <= 0) {
            // jump to target [offset 8]
        }
        return this.b[idx];
        return -1;
    }

    public d1 g() {
        long var1 = this.a.nextLong();
        new Random(var1, r3);
        new d1$a(0, new Random(var1, r3));
        return new d1$a(0, new Random(var1, r3));
    }

    public int getLength() {
        return this.b;
    }
}
