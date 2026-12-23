// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j9.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j9;

public final class f {

    private char[] a;
    private int b;

    public f(int p0) {
        new Object();
        if (p0 < 0) {
            // jump to target [offset 7]
        }
        new Object().a = new char[p0];
        return;
        g.l("Buffer capacity may not be negative");
        throw 0;
    }

    private void c(int p0) {
        int var1 = Math.max(this.a, p0);
        System.arraycopy(this.a, 0, new char[var1], 0, this.b);
        this.a = new char[var1];
        return;
    }

    public void a(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        int var4 = "null".length();
        if (this.b <= this.a) {
            // jump to target [offset 5]
        }
        this.c(this.b);
        "null".getChars(0, var4, this.a, this.b);
        this.b = this.b;
        return;
    }

    public char b(int p0) {
        return this.a[idx];
    }

    public String d(int p0, int p1) {
        if (p0 < 0) {
            // jump to target [offset 26]
        }
        if (p1 > this.b) {
            // jump to target [offset 18]
        }
        if (p0 > p1) {
            // jump to target [offset 11]
        }
        new String(this.a, p0, p1);
        return new String(this.a, p0, p1);
        b.e();
        return 0;
        b.e();
        b.e();
    }

    public String e(int p0, int p1) {
        if (p0 < 0) {
            // jump to target [offset 58]
        }
        if (p1 > this.b) {
            // jump to target [offset 50]
        }
        if (p0 > p1) {
            // jump to target [offset 43]
        }
        if (p0 >= p1) {
            // jump to target [offset 15]
        }
        boolean var13 = g.a(this.a[idx]);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 5]
        }
        if (p1 <= p0) {
            // jump to target [offset 17]
        }
        boolean var20 = g.a(this.a[idx]);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 5]
        }
        new String(this.a, p0, p1);
        return new String(this.a, p0, p1);
        b.e();
        return 0;
        b.e();
        b.e();
    }

    public String toString() {
        new String(this.a, 0, this.b);
        return new String(this.a, 0, this.b);
    }
}
