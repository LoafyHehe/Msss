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
        this.c = new int[p0.length];
        if (0 < p0.length) {
            this.c[p0[0]] = 0;
            continue;
        }
        return;
    }

    private static int[] h(int p0, Random p1) {
        if (0 < p0) {
            int var1 = p1.nextInt((r2 + 0));
            new int[p0][0] = new int[p0][var1];
            new int[p0][var1] = 0;
            continue;
        }
        return new int[p0];
    }

    public d1 a(int p0, int p1) {
        if (0 < this.b.length) {
            if (this.b[0] >= p0) {
                if (this.b[0] < p1) {
                } else {
                    if (this.b[0] >= p0) {
                    }
                    new int[(this.b.length - (p1 - p0))][(0 - 0)] = (this.b[0] - (p1 - p0));
                }
            }
            continue;
        }
        long var1 = this.a.nextLong();
        Random var2 = new Random(var1, 0);
        d1$a var3 = new d1$a(new int[(this.b.length - (p1 - p0))], var2);
        return var3;
    }

    public int b() {
        if (this.b.length > 0) {
            return this.b[0];
        }
        return -1;
    }

    public int c(int p0) {
        if ((this.c[p0] + -1) >= 0) {
            return this.b[(this.c[p0] + -1)];
        }
        return -1;
    }

    public int d(int p0) {
        if ((this.c[p0] + this.c[p0]) < this.b.length) {
            return this.b[(this.c[p0] + this.c[p0])];
        }
        return -1;
    }

    public d1 e(int p0, int p1) {
        if (0 < p1) {
            int var1 = this.a.nextInt((this.b.length + this.b.length));
            new int[p1][0] = var1;
            int var2 = this.a.nextInt(((this.b.length + this.b.length) + 0));
            new int[p1][0] = new int[p1][var2];
            new int[p1][var2] = (0 + p0);
            continue;
        }
        Arrays.sort(new int[p1]);
        if (0 < (this.b.length + p1)) {
            if (0 < p1) {
                if (0 == new int[p1][0]) {
                    new int[(this.b.length + p1)][0] = new int[p1][0];
                } else {
                    new int[(this.b.length + p1)][0] = this.b[0];
                    if (this.b[0] >= p0) {
                        new int[(this.b.length + p1)][0] = (this.b[0] + p1);
                    }
                }
            }
            continue;
        }
        long var3 = this.a.nextLong();
        Random var4 = new Random(var3, new int[p1]);
        d1$a var5 = new d1$a(new int[(this.b.length + p1)], var4);
        return var5;
    }

    public int f() {
        if (this.b.length > 0) {
            return this.b[(this.b.length + this.b.length)];
        }
        return -1;
    }

    public d1 g() {
        long var1 = this.a.nextLong();
        Random var2 = new Random(var1, r3);
        d1$a var3 = new d1$a(0, var2);
        return var3;
    }

    public int getLength() {
        return this.b.length;
    }
}
