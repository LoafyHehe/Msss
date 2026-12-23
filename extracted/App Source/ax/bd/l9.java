// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.l9 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Parcel;
import ax.jc.a;
import java.util.ArrayList;
import java.util.List;

public final class l9 extends a {

    public static final Parcelable$Creator CREATOR;
    public final List A0;
    public final String B0;
    public final String C0;
    public final String D0;
    public final boolean E0;
    public final long F0;
    public final int G0;
    public final String H0;
    public final int I0;
    public final long J0;
    public final String K0;
    public final String L0;
    public final long M0;
    public final int N0;
    public final String X;
    public final String Y;
    public final String Z;
    public final long n0;
    public final long o0;
    public final String p0;
    public final String q;
    public final boolean q0;
    public final boolean r0;
    public final long s0;
    public final String t0;
    public final long u0;
    public final int v0;
    public final boolean w0;
    public final boolean x0;
    public final Boolean y0;
    public final long z0;

    static {
        Object var1 = new Object();
        l9.CREATOR = var1;
        return;
    }

    public l9(String p0, String p1, String p2, long p3, String p4, long p5, long p6, String p7, boolean p8, boolean p9, String p10, long p11, int p12, boolean p13, boolean p14, Boolean p15, long p16, List p17, String p18, String p19, String p20, boolean p21, long p22, int p23, String p24, int p25, long p26, String p27, String p28, long p29, int p30) {
        super();
        k.d(p0);
        this.q = p0;
        boolean var4 = TextUtils.isEmpty(p1);
        if (1 != var4) {
            // jump to target [offset 3]
        }
        this.X = 0;
        this.Y = p2;
        this.s0 = p3;
        this.Z = p4;
        this.n0 = p5;
        this.o0 = p6;
        this.p0 = p7;
        this.q0 = p8;
        this.r0 = p9;
        this.t0 = p10;
        this.u0 = p11;
        this.v0 = p12;
        this.w0 = p13;
        this.x0 = p14;
        this.y0 = p15;
        this.z0 = p16;
        this.A0 = p17;
        this.B0 = p18;
        this.C0 = p19;
        this.D0 = p20;
        this.E0 = p21;
        this.F0 = p22;
        this.G0 = p23;
        this.H0 = p24;
        this.I0 = p25;
        this.J0 = p26;
        this.K0 = p27;
        this.L0 = p28;
        this.M0 = p29;
        this.N0 = p30;
        return;
    }

    public l9(String p0, String p1, String p2, String p3, long p4, long p5, String p6, boolean p7, boolean p8, long p9, String p10, long p11, int p12, boolean p13, boolean p14, Boolean p15, long p16, ArrayList p17, String p18, String p19, String p20, boolean p21, long p22, int p23, String p24, int p25, long p26, String p27, String p28, long p29, int p30) {
        super();
        this.q = p0;
        this.X = p1;
        this.Y = p2;
        this.s0 = p9;
        this.Z = p3;
        this.n0 = p4;
        this.o0 = p5;
        this.p0 = p6;
        this.q0 = p7;
        this.r0 = p8;
        this.t0 = p10;
        this.u0 = p11;
        this.v0 = p12;
        this.w0 = p13;
        this.x0 = p14;
        this.y0 = p15;
        this.z0 = p16;
        this.A0 = p17;
        this.B0 = p18;
        this.C0 = p19;
        this.D0 = p20;
        this.E0 = p21;
        this.F0 = p22;
        this.G0 = p23;
        this.H0 = p24;
        this.I0 = p25;
        this.J0 = p26;
        this.K0 = p27;
        this.L0 = p28;
        this.M0 = p29;
        this.N0 = p30;
        return;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        m0.m(p0, 2, this.q);
        m0.m(p0, 3, this.X);
        m0.m(p0, 4, this.Y);
        m0.m(p0, 5, this.Z);
        m0.t(p0, 6, 8);
        p0.writeLong(this.n0, r4);
        m0.t(p0, 7, 8);
        p0.writeLong(this.o0, r4);
        m0.m(p0, 8, this.p0);
        m0.t(p0, 9, 4);
        p0.writeInt(this.q0);
        m0.t(p0, 10, 4);
        p0.writeInt(this.r0);
        m0.t(p0, 11, 8);
        p0.writeLong(this.s0, r4);
        m0.m(p0, 12, this.t0);
        m0.t(p0, 14, 8);
        p0.writeLong(this.u0, r4);
        m0.t(p0, 15, 4);
        p0.writeInt(this.v0);
        m0.t(p0, 16, 4);
        p0.writeInt(this.w0);
        m0.t(p0, 18, 4);
        p0.writeInt(this.x0);
        if (this.y0 != null && this.y0 != 0) {
            // jump to target [offset 3]
        }
        m0.t(p0, 21, 4);
        boolean var30 = this.y0.booleanValue();
        p0.writeInt(var30);
        m0.t(p0, 22, 8);
        p0.writeLong(this.z0, r4);
        m0.n(p0, this.A0, 23);
        m0.m(p0, 25, this.B0);
        m0.m(p0, 26, this.C0);
        m0.m(p0, 27, this.D0);
        m0.t(p0, 28, 4);
        p0.writeInt(this.E0);
        m0.t(p0, 29, 8);
        p0.writeLong(this.F0, r4);
        m0.t(p0, 30, 4);
        p0.writeInt(this.G0);
        m0.m(p0, 31, this.H0);
        m0.t(p0, 32, 4);
        p0.writeInt(this.I0);
        m0.t(p0, 34, 8);
        p0.writeLong(this.J0, r4);
        m0.m(p0, 35, this.K0);
        m0.m(p0, 36, this.L0);
        m0.t(p0, 37, 8);
        p0.writeLong(this.M0, this.L0);
        m0.t(p0, 38, 4);
        p0.writeInt(this.N0);
        m0.s(p0, var1);
        return;
    }
}
