// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

public final class b {

    public static final b g;
    private static final b$a h;
    private static final String i;
    private static final String j;
    private static final String k;
    private static final String l;
    public final Object a;
    public final int b;
    public final long c;
    public final long d;
    public final int e;
    private final b$a[] f;

    static {
        new b(0, new b$a[0], 0L, r4, -9223372036854775807L, r6, 0);
        b.g = new b(0, new b$a[0], 0L, r4, -9223372036854775807L, r6, 0);
        new b$a(0L, new b$a[0]);
        b$a var4 = new b$a(0L, new b$a[0]).h(0);
        b.h = var4;
        String var6 = l0.G0(1);
        b.i = var6;
        String var8 = l0.G0(2);
        b.j = var8;
        String var10 = l0.G0(3);
        b.k = var10;
        String var12 = l0.G0(4);
        b.l = var12;
        return;
    }

    private b(Object p0, b$a[] p1, long p2, long p3, int p4) {
        new Object();
        new Object().a = p0;
        new Object().c = p2;
        new Object().d = p3;
        new Object().b = p0;
        new Object().f = p1;
        new Object().e = p4;
        return;
    }

    private boolean e(long p0, long p1, int p2) {
        if (r3 != null && r3 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        b$a var5 = this.a(p2);
        if (r6 != null && r6 != 0) {
            // jump to target [offset 24]
        }
        if (var5.a == null || var5.a == 0) {
            // jump to target [offset 14]
        }
        boolean var12 = var5.f();
        if (var12 != null && var12 != 0) {
            // jump to target [offset 8]
        }
        if (var12 >= 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        if (p1 >= 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public b$a a(int p0) {
        if (p0 >= this.e) {
            // jump to target [offset 5]
        }
        return b.h;
        return this.f[idx];
    }

    public int b(long p0, long p1) {
        if (r3 == null || r3 == 0) {
            // jump to target [offset 72]
        }
        if (r5 == null || r5 == 0) {
            // jump to target [offset 7]
        }
        if (-9223372036854775807L < 0) {
            // jump to target [offset 3]
        }
        if (this.e >= this.b) {
            // jump to target [offset 35]
        }
        b$a var13 = this.a(this.e);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 12]
        }
        b$a var17 = this.a(this.e);
        if (var17 <= 0) {
            // jump to target [offset 12]
        }
        b$a var21 = this.a(this.e);
        boolean var22 = var21.g();
        if (var22 != null && var22 != 0) {
            // jump to target [offset 5]
        }
        if (this.e >= this.b) {
            // jump to target [offset 15]
        }
        if (r5 == null || r5 == 0) {
            // jump to target [offset 12]
        }
        b$a var32 = this.a(this.e);
        if (-9223372036854775808L > 0) {
            // jump to target [offset 3]
        }
        return this.e;
        return -1;
    }

    public int c(long p0, long p1) {
        boolean var1 = this.d(this.b);
        if (this.b < 0) {
            // jump to target [offset 16]
        }
        boolean var5 = this.e(p0, r3, p1, r5, this.b);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 7]
        }
        if (this.b < 0) {
            // jump to target [offset 13]
        }
        b$a var12 = this.a(this.b);
        boolean var13 = var12.e();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        return this.b;
        return -1;
    }

    public boolean d(int p0) {
        if (p0 != this.b) {
            // jump to target [offset 13]
        }
        b$a var4 = this.a(p0);
        boolean var5 = var4.f();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 62]
        }
        Class var8 = p0.getClass();
        if (b.class == var8) {
            // jump to target [offset 3]
        }
        boolean var12 = Objects.equals(this.a, p0.a);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 41]
        }
        if (this.b != p0.b) {
            // jump to target [offset 35]
        }
        if (r6 != null && r6 != 0) {
            // jump to target [offset 27]
        }
        if (r6 != null && r6 != 0) {
            // jump to target [offset 19]
        }
        if (this.e != p0.e) {
            // jump to target [offset 13]
        }
        boolean var28 = Arrays.equals(this.f, p0.f);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        if (this.a != null && this.a != 0) {
            // jump to target [offset 4]
        }
        int var4 = 0.hashCode();
        int var5 = Arrays.hashCode(this.f);
        return var5;
    }

    public String toString() {
        new StringBuilder("AdPlaybackState(adsId=");
        StringBuilder var2 = new StringBuilder("AdPlaybackState(adsId=").append(this.a);
        StringBuilder var3 = new StringBuilder("AdPlaybackState(adsId=").append(", adResumePositionUs=");
        StringBuilder var4 = new StringBuilder("AdPlaybackState(adsId=").append(this.c, r2);
        StringBuilder var5 = new StringBuilder("AdPlaybackState(adsId=").append(", adGroups=[");
        if (0 >= this.f) {
            // jump to target [offset 148]
        }
        StringBuilder var9 = new StringBuilder("AdPlaybackState(adsId=").append("adGroup(timeUs=");
        StringBuilder var10 = new StringBuilder("AdPlaybackState(adsId=").append(this.f[idx].a, r6);
        StringBuilder var11 = new StringBuilder("AdPlaybackState(adsId=").append(", ads=[");
        if (0 >= this.f[idx].f) {
            // jump to target [offset 100]
        }
        StringBuilder var15 = new StringBuilder("AdPlaybackState(adsId=").append("ad(state=");
        if (this.f[idx].f[idx] == null || this.f[idx].f[idx] == 0) {
            // jump to target [offset 43]
        }
        if (this.f[idx].f[idx] == 1) {
            // jump to target [offset 35]
        }
        if (this.f[idx].f[idx] == 2) {
            // jump to target [offset 26]
        }
        if (this.f[idx].f[idx] == 3) {
            // jump to target [offset 17]
        }
        if (this.f[idx].f[idx] == 4) {
            // jump to target [offset 8]
        }
        StringBuilder var31 = new StringBuilder("AdPlaybackState(adsId=").append(63);
        StringBuilder var32 = new StringBuilder("AdPlaybackState(adsId=").append(33);
        StringBuilder var33 = new StringBuilder("AdPlaybackState(adsId=").append(80);
        StringBuilder var34 = new StringBuilder("AdPlaybackState(adsId=").append(83);
        StringBuilder var35 = new StringBuilder("AdPlaybackState(adsId=").append(82);
        StringBuilder var36 = new StringBuilder("AdPlaybackState(adsId=").append(95);
        StringBuilder var37 = new StringBuilder("AdPlaybackState(adsId=").append(", durationUs=");
        StringBuilder var38 = new StringBuilder("AdPlaybackState(adsId=").append(this.f[idx].g[idx], r9);
        StringBuilder var39 = new StringBuilder("AdPlaybackState(adsId=").append(41);
        if (0 >= this.f[idx].f) {
            // jump to target [offset 5]
        }
        StringBuilder var43 = new StringBuilder("AdPlaybackState(adsId=").append(", ");
        StringBuilder var44 = new StringBuilder("AdPlaybackState(adsId=").append("])");
        if (0 >= this.f) {
            // jump to target [offset 5]
        }
        StringBuilder var48 = new StringBuilder("AdPlaybackState(adsId=").append(", ");
        StringBuilder var49 = new StringBuilder("AdPlaybackState(adsId=").append("])");
        String var50 = new StringBuilder("AdPlaybackState(adsId=").toString();
        return var50;
    }
}
