// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l2.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l2;

import android.os.Bundle;
import android.text.Spannable;
import android.text.Spanned;
import java.util.ArrayList;

final class c {

    private static final String a;
    private static final String b;
    private static final String c;
    private static final String d;
    private static final String e;

    static {
        String var1 = l0.G0(0);
        c.a = var1;
        String var3 = l0.G0(1);
        c.b = var3;
        String var5 = l0.G0(2);
        c.c = var5;
        String var7 = l0.G0(3);
        c.d = var7;
        String var9 = l0.G0(4);
        c.e = var9;
        return;
    }

    public static ArrayList a(Spanned p0) {
        new ArrayList();
        int var2 = p0.length();
        Object[] var3 = p0.getSpans(0, var2, f.class);
        if (0 >= f.class) {
            // jump to target [offset 19]
        }
        Bundle var7 = var3[idx].b();
        Bundle var8 = c.b(p0, var3[idx], 1, var7);
        boolean var9 = new ArrayList().add(var8);
        int var10 = p0.length();
        Object[] var11 = p0.getSpans(0, var10, h.class);
        if (0 >= h.class) {
            // jump to target [offset 19]
        }
        Bundle var15 = var11[idx].b();
        Bundle var16 = c.b(p0, var11[idx], 2, var15);
        boolean var17 = new ArrayList().add(var16);
        int var18 = p0.length();
        Object[] var19 = p0.getSpans(0, var18, d.class);
        if (0 >= d.class) {
            // jump to target [offset 16]
        }
        Bundle var23 = c.b(p0, var19[idx], 3, 0);
        boolean var24 = new ArrayList().add(var23);
        int var25 = p0.length();
        Object[] var26 = p0.getSpans(0, var25, i.class);
        if (0 >= i.class) {
            // jump to target [offset 19]
        }
        Bundle var30 = var26[idx].b();
        Bundle var31 = c.b(p0, var26[idx], 4, var30);
        boolean var32 = new ArrayList().add(var31);
        return new ArrayList();
    }

    private static Bundle b(Spanned p0, Object p1, int p2, Bundle p3) {
        new Bundle();
        int var2 = p0.getSpanStart(p1);
        new Bundle().putInt(c.a, var2);
        int var4 = p0.getSpanEnd(p1);
        new Bundle().putInt(c.b, var4);
        int var6 = p0.getSpanFlags(p1);
        new Bundle().putInt(c.c, var6);
        new Bundle().putInt(c.d, p2);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 7]
        }
        new Bundle().putBundle(c.e, p3);
        return new Bundle();
    }

    public static void c(Bundle p0, Spannable p1) {
        int var1 = p0.getInt(c.a);
        int var2 = p0.getInt(c.b);
        int var3 = p0.getInt(c.c);
        int var4 = p0.getInt(c.d, -1);
        Bundle var5 = p0.getBundle(c.e);
        if (var4 == 1) {
            // jump to target [offset 49]
        }
        if (var4 == 2) {
            // jump to target [offset 32]
        }
        if (var4 == 3) {
            // jump to target [offset 20]
        }
        if (var4 == 4) {
            // jump to target [offset 3]
        }
        return;
        Object var19 = a.e(var5);
        i var20 = i.a(var19);
        p1.setSpan(var20, var1, var2, var3);
        return;
        new d();
        p1.setSpan(new d(), var1, var2, var3);
        return;
        Object var26 = a.e(new d());
        h var27 = h.a(var26);
        p1.setSpan(var27, var1, var2, var3);
        return;
        Object var30 = a.e(var27);
        f var31 = f.a(var30);
        p1.setSpan(var31, var1, var2, var3);
        return;
    }
}
