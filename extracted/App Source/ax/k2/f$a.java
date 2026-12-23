// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k2.f$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k2;

import ax.j2.s;

public final class f$a {

    public static final f$a e;
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    static {
        new f$a(-1, -1, -1);
        f$a.e = new f$a(-1, -1, -1);
        return;
    }

    public f$a(int p0, int p1, int p2) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        boolean var5 = l0.L0(p2);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 7]
        }
        int var9 = l0.m0(p2, p1);
        new Object().d = -1;
        return;
    }

    public f$a(s p0) {
        new f$a(p0.H, p0.G, p0.I);
        return;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof f$a) != null && (p0 instanceof f$a) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.a != p0.a) {
            // jump to target [offset 15]
        }
        if (this.b != p0.b) {
            // jump to target [offset 9]
        }
        if (this.c != p0.c) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        Integer var1 = Integer.valueOf(this.a);
        Integer var2 = Integer.valueOf(this.b);
        Integer var3 = Integer.valueOf(this.c);
        array[idx] = var1;
        array[idx] = var2;
        array[idx] = var3;
        int var7 = Objects.hash(new Object[3]);
        return var7;
    }

    public String toString() {
        new StringBuilder("AudioFormat[sampleRate=");
        StringBuilder var2 = new StringBuilder("AudioFormat[sampleRate=").append(this.a);
        StringBuilder var3 = new StringBuilder("AudioFormat[sampleRate=").append(", channelCount=");
        StringBuilder var4 = new StringBuilder("AudioFormat[sampleRate=").append(this.b);
        StringBuilder var5 = new StringBuilder("AudioFormat[sampleRate=").append(", encoding=");
        StringBuilder var6 = new StringBuilder("AudioFormat[sampleRate=").append(this.c);
        StringBuilder var7 = new StringBuilder("AudioFormat[sampleRate=").append(93);
        String var8 = new StringBuilder("AudioFormat[sampleRate=").toString();
        return var8;
    }
}
