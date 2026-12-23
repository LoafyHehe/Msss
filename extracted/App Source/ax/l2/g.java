// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l2.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l2;

import android.text.Spannable;

public final class g {

    public static void a(Spannable p0, float p1, int p2, int p3, int p4) {
        Object[] var1 = p0.getSpans(p2, p3, RelativeSizeSpan.class);
        if (0 >= r1) {
            // jump to target [offset 29]
        }
        int var5 = p0.getSpanStart(var1[idx]);
        if (var5 > p2) {
            // jump to target [offset 15]
        }
        int var9 = p0.getSpanEnd(var1[idx]);
        if (var9 < p3) {
            // jump to target [offset 9]
        }
        float var13 = var1[idx].getSizeChange();
        g.c(p0, var1[idx], p2, p3, p4);
        new RelativeSizeSpan(var13);
        p0.setSpan(new RelativeSizeSpan(var13), p2, p3, p4);
        return;
    }

    public static void b(Spannable p0, Object p1, int p2, int p3, int p4) {
        Class var1 = p1.getClass();
        Object[] var2 = p0.getSpans(p2, p3, var1);
        if (0 >= r1) {
            // jump to target [offset 10]
        }
        g.c(p0, var2[idx], p2, p3, p4);
        p0.setSpan(p1, p2, p3, p4);
        return;
    }

    private static void c(Spannable p0, Object p1, int p2, int p3, int p4) {
        int var1 = p0.getSpanStart(p1);
        if (var1 != p2) {
            // jump to target [offset 17]
        }
        int var5 = p0.getSpanEnd(p1);
        if (var5 != p3) {
            // jump to target [offset 11]
        }
        int var9 = p0.getSpanFlags(p1);
        if (var9 != p4) {
            // jump to target [offset 5]
        }
        p0.removeSpan(p1);
        return;
    }
}
