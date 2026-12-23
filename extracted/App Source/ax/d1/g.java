// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d1.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d1;

import android.widget.TextView;
import ax.u.z;
import ax.w0.c;

public final class g {

    public static c$a a(z p0) {
        if (Build$VERSION.SDK_INT < 28) {
            // jump to target [offset 12]
        }
        PrecomputedText$Params var4 = g$c.c(p0);
        new c$a(var4);
        return new c$a(var4);
        TextPaint var7 = var4.getPaint();
        new TextPaint(var7);
        if (new c$a(var4) < 23) {
            // jump to target [offset 5]
        }
        if (new c$a(var4) < 23) {
            // jump to target [offset 10]
        }
        int var15 = g$a.a(var4);
        int var16 = g$a.d(var4);
        TransformationMethod var17 = var4.getTransformationMethod();
        if ((var17 instanceof PasswordTransformationMethod) == null || (var17 instanceof PasswordTransformationMethod) == 0) {
            // jump to target [offset 5]
        }
        if (new c$a(var4) < 28) {
            // jump to target [offset 45]
        }
        int var24 = var4.getInputType();
        if (var24 != 3) {
            // jump to target [offset 36]
        }
        Locale var28 = var4.getTextLocale();
        DecimalFormatSymbols var29 = g$b.a(var28);
        String[] var30 = g$c.b(var29);
        int var31 = var30[idx].codePointAt(0);
        byte var32 = Character.getDirectionality(var31);
        if (var32 == 1) {
            // jump to target [offset 9]
        }
        if (var32 != 2) {
            // jump to target [offset 3]
        }
        int var39 = var32.getLayoutDirection();
        if (var39 != 1) {
            // jump to target [offset 3]
        }
        int var43 = var32.getTextDirection();
        if (1 == null || 1 == 0) {
            // jump to target [offset 19]
        }
        new c$a(new TextPaint(var7), TextDirectionHeuristics.ANYRTL_LTR, var15, var16);
        return new c$a(new TextPaint(var7), TextDirectionHeuristics.ANYRTL_LTR, var15, var16);
    }

    public static void b(TextView p0, int p1) {
        t0.d(p1);
        if (Build$VERSION.SDK_INT < 28) {
            // jump to target [offset 6]
        }
        g$c.d(p0, p1);
        return;
        TextPaint var7 = p0.getPaint();
        Paint$FontMetricsInt var8 = var7.getFontMetricsInt();
        boolean var9 = p0.getIncludeFontPadding();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 5]
        }
        int var13 = Math.abs(var8.top.ascent);
        if (p1 <= var13) {
            // jump to target [offset 18]
        }
        int var17 = p0.getPaddingLeft();
        int var18 = p0.getPaddingRight();
        int var19 = p0.getPaddingBottom();
        p0.setPadding(var17, p1, var18, var19);
        return;
    }

    public static void c(TextView p0, int p1) {
        t0.d(p1);
        TextPaint var2 = p0.getPaint();
        Paint$FontMetricsInt var3 = var2.getFontMetricsInt();
        boolean var4 = p0.getIncludeFontPadding();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 5]
        }
        int var8 = Math.abs(var3.bottom.descent);
        if (p1 <= var8) {
            // jump to target [offset 18]
        }
        int var12 = p0.getPaddingLeft();
        int var13 = p0.getPaddingTop();
        int var14 = p0.getPaddingRight();
        p0.setPadding(var12, var13, var14, p1);
        return;
    }

    public static void d(TextView p0, int p1) {
        t0.d(p1);
        TextPaint var2 = p0.getPaint();
        int var3 = var2.getFontMetricsInt(0);
        if (p1 == var3) {
            // jump to target [offset 9]
        }
        p0.setLineSpacing(p1, 1065353216);
        return;
    }

    public static void e(z p0, c p1) {
        if (Build$VERSION.SDK_INT < 29) {
            // jump to target [offset 13]
        }
        Class var4 = p1.getClass();
        CharSequence var5 = g$c.a(0);
        p0.setText(var5);
        return;
        c$a var8 = g.a(p0);
        Class var9 = var5.getClass();
        boolean var10 = var8.a(0);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 6]
        }
        p0.setText(var5);
        return;
        g.l("Given text can not be applied to TextView.");
        return;
    }

    public static void f(TextView p0, int p1) {
        if (Build$VERSION.SDK_INT < 23) {
            // jump to target [offset 6]
        }
        p0.setTextAppearance(p1);
        return;
        Context var6 = p0.getContext();
        p0.setTextAppearance(var6, p1);
        return;
    }

    public static ActionMode$Callback g(ActionMode$Callback p0) {
        if ((p0 instanceof g$e) == null || (p0 instanceof g$e) == 0) {
            // jump to target [offset 12]
        }
        if (Build$VERSION.SDK_INT < 26) {
            // jump to target [offset 6]
        }
        return p0.q;
    }

    public static ActionMode$Callback h(ActionMode$Callback p0, TextView p1) {
        if (Build$VERSION.SDK_INT < 26) {
            // jump to target [offset 19]
        }
        if (Build$VERSION.SDK_INT > 27) {
            // jump to target [offset 15]
        }
        if ((p0 instanceof g$e) != null && (p0 instanceof g$e) != 0) {
            // jump to target [offset 11]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        new g$e(p0, p1);
        return new g$e(p0, p1);
        return p0;
    }
}
