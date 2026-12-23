// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.m0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.animation.AnimatorSet;
import android.database.Cursor;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import ax.j5.b;
import ax.wp.l;
import ax.xc.j8;
import java.util.ArrayList;
import java.util.List;

public class m0 implements l0 {

    public static final m0 X;
    public static final m0 Y;
    public static final m0 Z;
    public static final m0 n0;
    public static final m0 o0;
    public static final m0 p0;
    public static final m0 q0;
    public final byte q;

    static {
        new m0(0);
        m0.X = new m0(0);
        new m0(1);
        m0.Y = new m0(1);
        new m0(2);
        m0.Z = new m0(2);
        new m0(3);
        m0.n0 = new m0(3);
        new m0(4);
        m0.o0 = new m0(4);
        new m0(5);
        m0.p0 = new m0(5);
        new m0(6);
        m0.q0 = new m0(6);
        return;
    }

    public m0(byte p0) {
        this.q = p0;
        new Object();
        return;
    }

    public static void b(StringBuilder p0, Object p1, l p2) {
        if (p2 == null || p2 == 0) {
            // jump to target [offset 12]
        }
        Object var4 = p2.invoke(p1);
        Appendable var5 = p0.append(var4);
        return;
        if (var4 != null && var4 != 0) {
            // jump to target [offset 4]
        }
        if ((var4 instanceof CharSequence) == null || (var4 instanceof CharSequence) == 0) {
            // jump to target [offset 8]
        }
        Appendable var13 = p0.append(var4);
        return;
        if ((var4 instanceof Character) == null || (var4 instanceof Character) == 0) {
            // jump to target [offset 12]
        }
        char var18 = var4.charValue();
        Appendable var19 = p0.append(var18);
        return;
        String var21 = var18.toString();
        Appendable var22 = p0.append(var21);
        return;
    }

    public static float c(float p0, float p1, float p2) {
        if (r0 >= 0) {
            // jump to target [offset 3]
        }
        return p1;
        if (p1 <= 0) {
            // jump to target [offset 3]
        }
        return p2;
        return p0;
    }

    public static int d(int p0, int p1, int p2) {
        if (p0 >= p1) {
            // jump to target [offset 3]
        }
        return p1;
        if (p0 <= p2) {
            // jump to target [offset 3]
        }
        return p2;
        return p0;
    }

    public static void e(AnimatorSet p0, ArrayList p1) {
        int var1 = p1.size();
        if (0 >= var1) {
            // jump to target [offset 24]
        }
        Object var5 = p1.get(0);
        long var6 = var5.getStartDelay();
        long var7 = var5.getDuration();
        long var8 = Math.max(0L, r2, var7, r9);
        ValueAnimator var9 = ValueAnimator.ofInt(var8);
        Animator var10 = var9.setDuration(var8, r2);
        p1.add(0, var9);
        p0.playTogether(p1);
        return;
    }

    public static final List f(Cursor p0) {
        int var1 = p0.getColumnIndex("id");
        int var2 = p0.getColumnIndex("seq");
        int var3 = p0.getColumnIndex("from");
        int var4 = p0.getColumnIndex("to");
        new b(0);
        boolean var6 = p0.moveToNext();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 33]
        }
        int var10 = p0.getInt(var1);
        int var11 = p0.getInt(var2);
        String var12 = p0.getString(var3);
        Class var13 = var12.getClass();
        String var14 = p0.getString(var4);
        Class var15 = var14.getClass();
        new b$c(var10, var11, var12, var14);
        boolean var17 = new b(0).add(new b$c(var10, var11, var12, var14));
        new b(0).l();
        new b(0).Y = 1;
        if (new b(0).X <= 0) {
            // jump to target [offset 3]
        }
        Class var23 = b.Z.getClass();
        int var24 = b.Z.g();
        if (var24 > 1) {
            // jump to target [offset 7]
        }
        List var28 = p.H(b.Z);
        return var28;
        Object[] var30 = b.Z.toArray(new Comparable[0]);
        if (var3 <= var28) {
            // jump to target [offset 5]
        }
        Arrays.sort(var30);
        List var35 = Arrays.asList(var30);
        Class var36 = var35.getClass();
        return var35;
    }

    public static final b$d g(b p0, String p1, boolean p2) {
        String var1 = e.b("PRAGMA index_xinfo(`", p1, "`)");
        new a(var1);
        Cursor var3 = p0.X(new a(var1));
        int var4 = var3.getColumnIndex("seqno");
        int var5 = var3.getColumnIndex("cid");
        int var6 = var3.getColumnIndex("name");
        int var7 = var3.getColumnIndex("desc");
        if (var4 == -1) {
            // jump to target [offset 102]
        }
        if (var5 == -1) {
            // jump to target [offset 100]
        }
        if (var6 == -1) {
            // jump to target [offset 98]
        }
        if (var7 != -1) {
            // jump to target [offset 3]
        }
        new TreeMap();
        new TreeMap();
        boolean var22 = var3.moveToNext();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 48]
        }
        int var26 = var3.getInt(var5);
        if (var26 >= 0) {
            // jump to target [offset 3]
        }
        int var30 = var3.getInt(var4);
        String var31 = var3.getString(var6);
        int var32 = var3.getInt(var7);
        if (var32 <= 0) {
            // jump to target [offset 7]
        }
        Integer var36 = Integer.valueOf(var30);
        Class var37 = var31.getClass();
        Object var38 = new TreeMap().put(var36, var31);
        Integer var39 = Integer.valueOf(var30);
        Object var40 = new TreeMap().put(var39, "ASC");
        Collection var41 = new TreeMap().values();
        Class var42 = var41.getClass();
        List var43 = p.H(var41);
        Collection var44 = new TreeMap().values();
        Class var45 = var44.getClass();
        List var46 = p.H(var44);
        new b$d(p1, p2, var43, var46);
        var3.close();
        return new b$d(p1, p2, var43, var46);
        var3.close();
        return 0;
        throw p1;
        c.f(0, p1);
        throw p2;
    }

    public static final long h(long p0, long p1, String p2, long p3) {
        String var1 = System.getProperty(p2);
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        return p0;
        f0.a(10);
        int var7 = 0.length();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 4]
        }
        char var11 = 0.charAt(0);
        if (var11 >= 48) {
            // jump to target [offset 20]
        }
        if (var7 != 1) {
            // jump to target [offset 3]
        }
        if (var11 == 43) {
            // jump to target [offset 11]
        }
        if (var11 == 45) {
            // jump to target [offset 3]
        }
        if (1 >= var7) {
            // jump to target [offset 50]
        }
        char var27 = 0.charAt(1);
        int var28 = Character.digit(var27, 10);
        if (var28 >= 0) {
            // jump to target [offset 3]
        }
        if (r20 >= 0) {
            // jump to target [offset 13]
        }
        if (r20 != null && r20 != 0) {
            // jump to target [offset 41]
        }
        if (r20 >= 0) {
            // jump to target [offset 3]
        }
        if (var28 >= 0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 7]
        }
        Long var47 = Long.valueOf(0L, r15);
        Long var48 = Long.valueOf(10, var7);
        if (var48 == null || var48 == 0) {
            // jump to target [offset 64]
        }
        long var52 = var48.longValue();
        if (1 > 0) {
            // jump to target [offset 7]
        }
        if (1 > 0) {
            // jump to target [offset 3]
        }
        return var52;
        new StringBuilder("System property '");
        StringBuilder var61 = new StringBuilder("System property '").append(p2);
        StringBuilder var62 = new StringBuilder("System property '").append("' should be in range ");
        StringBuilder var63 = new StringBuilder("System property '").append(p1, r1);
        StringBuilder var64 = new StringBuilder("System property '").append("..");
        StringBuilder var65 = new StringBuilder("System property '").append(p3, r4);
        StringBuilder var66 = new StringBuilder("System property '").append(", but is '");
        StringBuilder var67 = new StringBuilder("System property '").append(var52, 0);
        StringBuilder var68 = new StringBuilder("System property '").append(39);
        String var69 = new StringBuilder("System property '").toString();
        String var70 = var69.toString();
        new IllegalStateException(var70);
        throw new IllegalStateException(var70);
        new StringBuilder("System property '");
        StringBuilder var74 = new StringBuilder("System property '").append("' should be in range ");
        StringBuilder var75 = new StringBuilder("System property '").append("' has unrecognized value '");
        StringBuilder var76 = new StringBuilder("System property '").append(0);
        StringBuilder var77 = new StringBuilder("System property '").append(39);
        String var78 = new StringBuilder("System property '").toString();
        String var79 = var78.toString();
        new IllegalStateException(var79);
        throw new IllegalStateException(var79);
    }

    public static int i(int p0, int p1, String p2) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 6]
        }
        long var4 = m0.h(r0, r1, 1L, r3, p2, r5, r6);
        return 2097150;
    }

    public static void j(Parcel p0, int p1, Bundle p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 3]
        }
        return;
        int var5 = m0.q(p0, p1);
        p0.writeBundle(p2);
        m0.s(p0, var5);
        return;
    }

    public static void k(Parcel p0, int p1, IBinder p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 3]
        }
        return;
        int var5 = m0.q(p0, p1);
        p0.writeStrongBinder(p2);
        m0.s(p0, var5);
        return;
    }

    public static void l(Parcel p0, int p1, Parcelable p2, int p3) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 3]
        }
        return;
        int var5 = m0.q(p0, p1);
        p2.writeToParcel(p0, p3);
        m0.s(p0, var5);
        return;
    }

    public static void m(Parcel p0, int p1, String p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 3]
        }
        return;
        int var5 = m0.q(p0, p1);
        p0.writeString(p2);
        m0.s(p0, var5);
        return;
    }

    public static void n(Parcel p0, List p1, int p2) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 3]
        }
        return;
        int var5 = m0.q(p0, p2);
        p0.writeStringList(p1);
        m0.s(p0, var5);
        return;
    }

    public static void o(Parcel p0, int p1, Parcelable[] p2, int p3) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 3]
        }
        return;
        int var5 = m0.q(p0, p1);
        p0.writeInt(r0);
        if (0 >= r0) {
            // jump to target [offset 43]
        }
        if (p2[idx] != null && p2[idx] != 0) {
            // jump to target [offset 6]
        }
        p0.writeInt(0);
        int var14 = p0.dataPosition();
        p0.writeInt(1);
        int var16 = p0.dataPosition();
        p2[idx].writeToParcel(p0, p3);
        int var18 = p0.dataPosition();
        p0.setDataPosition(var14);
        p0.writeInt(var14);
        p0.setDataPosition(var18);
        m0.s(p0, var5);
        return;
    }

    public static void p(Parcel p0, List p1, int p2) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 3]
        }
        return;
        int var5 = m0.q(p0, p2);
        int var6 = p1.size();
        p0.writeInt(var6);
        if (0 >= var6) {
            // jump to target [offset 47]
        }
        Object var11 = p1.get(0);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 6]
        }
        p0.writeInt(0);
        int var16 = p0.dataPosition();
        p0.writeInt(1);
        int var18 = p0.dataPosition();
        var11.writeToParcel(p0, 0);
        int var20 = p0.dataPosition();
        p0.setDataPosition(var16);
        p0.writeInt(var16);
        p0.setDataPosition(var20);
        m0.s(p0, var5);
        return;
    }

    public static int q(Parcel p0, int p1) {
        p0.writeInt(p1);
        p0.writeInt(0);
        int var3 = p0.dataPosition();
        return var3;
    }

    public static String r(j8 p0) {
        int var1 = p0.h();
        new StringBuilder(var1);
        int var3 = p0.h();
        if (0 >= var3) {
            // jump to target [offset 129]
        }
        byte var7 = p0.e(0);
        if (var7 == 34) {
            // jump to target [offset 112]
        }
        if (var7 == 39) {
            // jump to target [offset 102]
        }
        if (var7 == 92) {
            // jump to target [offset 92]
        }
        if (var7 < 32) {
            // jump to target [offset 11]
        }
        if (var7 > 126) {
            // jump to target [offset 7]
        }
        StringBuilder var23 = new StringBuilder(var1).append(var7);
        StringBuilder var24 = new StringBuilder(var1).append(92);
        StringBuilder var25 = new StringBuilder(var1).append(92);
        StringBuilder var26 = new StringBuilder(var1).append(92);
        StringBuilder var27 = new StringBuilder(var1).append(var7);
        StringBuilder var28 = new StringBuilder(var1).append("\\r");
        StringBuilder var29 = new StringBuilder(var1).append("\\f");
        StringBuilder var30 = new StringBuilder(var1).append("\\v");
        StringBuilder var31 = new StringBuilder(var1).append("\\n");
        StringBuilder var32 = new StringBuilder(var1).append("\\t");
        StringBuilder var33 = new StringBuilder(var1).append("\\b");
        StringBuilder var34 = new StringBuilder(var1).append("\\a");
        StringBuilder var35 = new StringBuilder(var1).append("\\\\");
        StringBuilder var36 = new StringBuilder(var1).append("\\'");
        StringBuilder var37 = new StringBuilder(var1).append("\\\"");
        String var38 = new StringBuilder(var1).toString();
        return var38;
    }

    public static void s(Parcel p0, int p1) {
        int var1 = p0.dataPosition();
        p0.setDataPosition(p1);
        p0.writeInt(r1);
        p0.setDataPosition(var1);
        return;
    }

    public static void t(Parcel p0, int p1, int p2) {
        p0.writeInt(p1);
        return;
    }

    public Object a() {
        gd var1 = fd.X.b();
        boolean var2 = var1.d();
        Boolean var3 = Boolean.valueOf(var2);
        return var3;
        Object var5 = jc.X.q.get();
        boolean var6 = var5.b();
        Boolean var7 = Boolean.valueOf(var6);
        return var7;
        rb var9 = qb.X.a();
        String var10 = var9.m0();
        return var10;
        dd var12 = cd.X.a();
        String var13 = var12.g();
        return var13;
        rb var15 = qb.X.a();
        long var16 = var15.i();
        Long var17 = Long.valueOf(var16, r1);
        return var17;
        rb var19 = qb.X.a();
        long var20 = var19.f0();
        Long var21 = Long.valueOf(var20, r1);
        return var21;
        rb var23 = qb.X.a();
        long var24 = var23.b();
        Long var25 = Long.valueOf(var24, r1);
        return var25;
    }
}
