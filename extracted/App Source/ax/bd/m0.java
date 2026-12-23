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
        m0 var1 = new m0(0);
        m0.X = var1;
        m0 var2 = new m0(1);
        m0.Y = var2;
        m0 var3 = new m0(2);
        m0.Z = var3;
        m0 var4 = new m0(3);
        m0.n0 = var4;
        m0 var5 = new m0(4);
        m0.o0 = var5;
        m0 var6 = new m0(5);
        m0.p0 = var6;
        m0 var7 = new m0(6);
        m0.q0 = var7;
        return;
    }

    public m0(byte p0) {
        this.q = p0;
        super();
        return;
    }

    public static void b(StringBuilder p0, Object p1, l p2) {
        if (p2 != null) {
            Object var1 = p2.invoke(p1);
            Appendable var2 = p0.append(var1);
            return;
        }
        if (p1 == null) {
        } else {
        }
        if ((p1 instanceof CharSequence)) {
            Appendable var3 = p0.append(p1);
            return;
        }
        if ((p1 instanceof Character)) {
            char var4 = p1.charValue();
            Appendable var5 = p0.append(var4);
            return;
        }
        String var6 = p1.toString();
        Appendable var7 = p0.append(var6);
        return;
    }

    public static float c(float p0, float p1, float p2) {
        if (r0 < 0) {
            return p1;
        }
        if (p1 > 0) {
            return p2;
        }
        return p0;
    }

    public static int d(int p0, int p1, int p2) {
        if (p0 < p1) {
            return p1;
        }
        if (p0 > p2) {
            return p2;
        }
        return p0;
    }

    public static void e(AnimatorSet p0, ArrayList p1) {
        int var1 = p1.size();
        if (0 < var1) {
            Object var2 = p1.get(0);
            long var3 = var2.getStartDelay();
            long var4 = var2.getDuration();
            long var5 = Math.max(0L, r2, (var4 + var3), r9);
            continue;
        }
        ValueAnimator var6 = ValueAnimator.ofInt(var5);
        Animator var7 = var6.setDuration(0L, r2);
        p1.add(0, var6);
        p0.playTogether(p1);
        return;
    }

    public static final List f(Cursor p0) {
        int var1 = p0.getColumnIndex("id");
        int var2 = p0.getColumnIndex("seq");
        int var3 = p0.getColumnIndex("from");
        int var4 = p0.getColumnIndex("to");
        b var5 = new b(null);
        boolean var6 = p0.moveToNext();
        if (var6) {
            int var7 = p0.getInt(var1);
            int var8 = p0.getInt(var2);
            String var9 = p0.getString(var3);
            Class var10 = var9.getClass();
            String var11 = p0.getString(var4);
            Class var12 = var11.getClass();
            b$c var13 = new b$c(var7, var8, var9, var11);
            boolean var14 = var5.add(var13);
            continue;
        }
        var5.l();
        var5.Y = true;
        if (var5.X > 0) {
        } else {
        }
        Class var15 = b.Z.getClass();
        int var16 = b.Z.g();
        if (var16 <= 1) {
            List var17 = p.H(b.Z);
            return var17;
        }
        Object[] var18 = b.Z.toArray(new Comparable[0]);
        if (var18.length > 1) {
            Arrays.sort(var18);
        }
        List var19 = Arrays.asList(var18);
        Class var20 = var19.getClass();
        return var19;
    }

    public static final b$d g(b p0, String p1, boolean p2) {
        String var1 = e.b("PRAGMA index_xinfo(`", p1, "`)");
        a var2 = new a(var1);
        Cursor var3 = p0.X(var2);
        int var4 = var3.getColumnIndex("seqno");
        int var5 = var3.getColumnIndex("cid");
        int var6 = var3.getColumnIndex("name");
        int var7 = var3.getColumnIndex("desc");
        if (var4 != -1) {
            if (var5 != -1) {
                if (var6 != -1) {
                    if (var7 == -1) {
                    } else {
                        TreeMap var8 = new TreeMap();
                        TreeMap var9 = new TreeMap();
                        boolean var10 = var3.moveToNext();
                        if (var10) {
                            int var11 = var3.getInt(var5);
                            if (var11 < 0) {
                                continue;
                            }
                            int var12 = var3.getInt(var4);
                            String var13 = var3.getString(var6);
                            int var14 = var3.getInt(var7);
                            if (var14 > 0) {
                            } else {
                                Integer var16 = Integer.valueOf(var12);
                                Class var17 = var13.getClass();
                                Object var18 = var8.put(var16, var13);
                                Integer var19 = Integer.valueOf(var12);
                                Object var20 = var9.put(var19, "ASC");
                                continue;
                                Collection var21 = var8.values();
                                Class var22 = var21.getClass();
                                List var23 = p.H(var21);
                                Collection var24 = var9.values();
                                Class var25 = var24.getClass();
                                List var26 = p.H(var24);
                                b$d var27 = new b$d(p1, p2, var23, var26);
                                var3.close();
                                return var27;
                                var3.close();
                                return null;
                            }
                        }
                    }
                }
            }
        }
        throw var15;
        c.f(var3, var15);
        throw var28;
    }

    public static final long h(long p0, long p1, String p2, long p3) {
        String var1 = System.getProperty(p2);
        if (var1 == null) {
            return p0;
        }
        f0.a(10);
        int var2 = var1.length();
        if (var2 == 0) {
        } else {
            char var3 = var1.charAt(0);
            if (var3 < 48) {
                if (var2 == 1) {
                } else {
                    if (var3 != 43) {
                        if (var3 != 45) {
                        } else {
                            if (1 < var2) {
                                char var4 = var1.charAt(1);
                                int var5 = Character.digit(var4, 10);
                                if (var5 >= 0) { break; }
                                if (r20 >= 0) { break; }
                                if (r20 != 0) { break; }
                                if (r20 >= 0) { break; }
                                if (var5 >= 0) { break; }
                                continue;
                            }
                            if (0 != 0) {
                                Long var6 = Long.valueOf(0L, r15);
                            } else {
                                Long var7 = Long.valueOf((-0L), var2);
                            }
                        }
                    }
                }
            }
        }
        if (var7 != null) {
            long var8 = var7.longValue();
            if (1 <= 0) {
                if (1 <= 0) {
                    return var8;
                }
            }
            StringBuilder var9 = new StringBuilder("System property '");
            var9.append(p2);
            var9.append("' should be in range ");
            var9.append(p1, r1);
            var9.append("..");
            var9.append(p3, r4);
            var9.append(", but is '");
            var9.append(var8, var1);
            var9.append(39);
            String var10 = var9.toString();
            String var11 = var10.toString();
            IllegalStateException var12 = new IllegalStateException(var11);
            throw var12;
        }
        StringBuilder var13 = new StringBuilder("System property '");
        var13.append(p2);
        var13.append("' has unrecognized value '");
        var13.append(var1);
        var13.append(39);
        String var14 = var13.toString();
        String var15 = var14.toString();
        IllegalStateException var16 = new IllegalStateException(var15);
        throw var16;
    }

    public static int i(int p0, int p1, String p2) {
        if ((p1 & p1) != 0) {
        } else {
        }
        long var1 = m0.h(r0, r1, 1L, r3, p2, r5, r6);
        return 2097150;
    }

    public static void j(Parcel p0, int p1, Bundle p2) {
        if (p2 == null) {
            return;
        }
        int var1 = m0.q(p0, p1);
        p0.writeBundle(p2);
        m0.s(p0, var1);
        return;
    }

    public static void k(Parcel p0, int p1, IBinder p2) {
        if (p2 == null) {
            return;
        }
        int var1 = m0.q(p0, p1);
        p0.writeStrongBinder(p2);
        m0.s(p0, var1);
        return;
    }

    public static void l(Parcel p0, int p1, Parcelable p2, int p3) {
        if (p2 == null) {
            return;
        }
        int var1 = m0.q(p0, p1);
        p2.writeToParcel(p0, p3);
        m0.s(p0, var1);
        return;
    }

    public static void m(Parcel p0, int p1, String p2) {
        if (p2 == null) {
            return;
        }
        int var1 = m0.q(p0, p1);
        p0.writeString(p2);
        m0.s(p0, var1);
        return;
    }

    public static void n(Parcel p0, List p1, int p2) {
        if (p1 == null) {
            return;
        }
        int var1 = m0.q(p0, p2);
        p0.writeStringList(p1);
        m0.s(p0, var1);
        return;
    }

    public static void o(Parcel p0, int p1, Parcelable[] p2, int p3) {
        if (p2 == null) {
            return;
        }
        int var1 = m0.q(p0, p1);
        p0.writeInt(p2.length);
        if (0 < p2.length) {
            if (p2[0] == null) {
                p0.writeInt(0);
            } else {
                int var2 = p0.dataPosition();
                p0.writeInt(1);
                int var3 = p0.dataPosition();
                p2[0].writeToParcel(p0, p3);
                int var4 = p0.dataPosition();
                p0.setDataPosition(var2);
                p0.writeInt((var4 - var3));
                p0.setDataPosition(var4);
            }
            continue;
        }
        m0.s(p0, var1);
        return;
    }

    public static void p(Parcel p0, List p1, int p2) {
        if (p1 == null) {
            return;
        }
        int var1 = m0.q(p0, p2);
        int var2 = p1.size();
        p0.writeInt(var2);
        if (0 < var2) {
            Object var3 = p1.get(0);
            if (var3 == null) {
                p0.writeInt(0);
            } else {
                int var4 = p0.dataPosition();
                p0.writeInt(1);
                int var5 = p0.dataPosition();
                var3.writeToParcel(p0, 0);
                int var6 = p0.dataPosition();
                p0.setDataPosition(var4);
                p0.writeInt((var6 - var5));
                p0.setDataPosition(var6);
            }
            continue;
        }
        m0.s(p0, var1);
        return;
    }

    public static int q(Parcel p0, int p1) {
        p0.writeInt((p1 | -65536));
        p0.writeInt(0);
        int var1 = p0.dataPosition();
        return var1;
    }

    public static String r(j8 p0) {
        int var1 = p0.h();
        StringBuilder var2 = new StringBuilder(var1);
        int var3 = p0.h();
        if (0 < var3) {
            byte var4 = p0.e(0);
            if (var4 != 34) {
                if (var4 != 39) {
                    if (var4 != 92) {
                        switch (var4) { /* cases omitted */ }
                        if (var4 >= 32) {
                            if (var4 <= 126) {
                                var2.append(var4);
                            } else {
                                var2.append(92);
                                var2.append((((92 >>> var4) & (92 >>> var4)) + ((92 >>> var4) & (92 >>> var4))));
                                var2.append(((((((92 >>> var4) & (92 >>> var4)) + ((92 >>> var4) & (92 >>> var4))) >>> var4) & ((((92 >>> var4) & (92 >>> var4)) + ((92 >>> var4) & (92 >>> var4))) >>> var4)) + (((((92 >>> var4) & (92 >>> var4)) + ((92 >>> var4) & (92 >>> var4))) >>> var4) & ((((92 >>> var4) & (92 >>> var4)) + ((92 >>> var4) & (92 >>> var4))) >>> var4))));
                                var2.append(((var4 & var4) + (var4 & var4)));
                                var2.append("\\r");
                                var2.append("\\f");
                                var2.append("\\v");
                                var2.append("\\n");
                                var2.append("\\t");
                                var2.append("\\b");
                                var2.append("\\a");
                                var2.append("\\\\");
                                var2.append("\\'");
                                var2.append("\\\"");
                            }
                        }
                    }
                }
            }
            continue;
        }
        String var5 = var2.toString();
        return var5;
    }

    public static void s(Parcel p0, int p1) {
        int var1 = p0.dataPosition();
        p0.setDataPosition((p1 + p1));
        p0.writeInt((var1 - p1));
        p0.setDataPosition(var1);
        return;
    }

    public static void t(Parcel p0, int p1, int p2) {
        p0.writeInt((p1 | (p2 << p2)));
        return;
    }

    public Object a() {
        switch (this.q) { /* cases omitted */ }
        gd var1 = fd.X.b();
        boolean var2 = var1.d();
        Boolean var3 = Boolean.valueOf(var2);
        return var3;
        Object var4 = jc.X.q.get();
        boolean var5 = var4.b();
        Boolean var6 = Boolean.valueOf(var5);
        return var6;
        rb var7 = qb.X.a();
        String var8 = var7.m0();
        return var8;
        dd var9 = cd.X.a();
        String var10 = var9.g();
        return var10;
        rb var11 = qb.X.a();
        long var12 = var11.i();
        Long var13 = Long.valueOf(var12, r1);
        return var13;
        rb var14 = qb.X.a();
        long var15 = var14.f0();
        Long var16 = Long.valueOf(var15, r1);
        return var16;
        rb var17 = qb.X.a();
        long var18 = var17.b();
        Long var19 = Long.valueOf(var18, r1);
        return var19;
    }
}
