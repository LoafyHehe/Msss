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
        if (Build$VERSION.SDK_INT >= 28) {
            PrecomputedText$Params var1 = g$c.c(p0);
            c$a var2 = new c$a(var1);
            return var2;
        }
        TextPaint var3 = p0.getPaint();
        TextPaint var4 = new TextPaint(var3);
        if (Build$VERSION.SDK_INT >= 23) {
        } else {
        }
        if (Build$VERSION.SDK_INT >= 23) {
            int var5 = g$a.a(p0);
            int var6 = g$a.d(p0);
        }
        TransformationMethod var7 = p0.getTransformationMethod();
        if ((var7 instanceof PasswordTransformationMethod)) {
        } else {
            if (Build$VERSION.SDK_INT >= 28) {
                int var8 = p0.getInputType();
                if ((var8 & var8) == 3) {
                    Locale var9 = p0.getTextLocale();
                    DecimalFormatSymbols var10 = g$b.a(var9);
                    String[] var11 = g$c.b(var10);
                    int var12 = var11[0].codePointAt(0);
                    byte var13 = Character.getDirectionality(var12);
                    if (var13 != 1) {
                        if (var13 == 2) {
                        } else {
                        }
                    }
                } else {
                    int var14 = p0.getLayoutDirection();
                    if (var14 == 1) {
                    }
                    int var15 = p0.getTextDirection();
                    switch (var15) { /* cases omitted */ }
                    if (1 != 0) {
                    }
                }
            }
        }
        c$a var16 = new c$a(var4, TextDirectionHeuristics.LTR, var5, var6);
        return var16;
    }

    public static void b(TextView p0, int p1) {
        t0.d(p1);
        if (Build$VERSION.SDK_INT >= 28) {
            g$c.d(p0, p1);
            return;
        }
        TextPaint var1 = p0.getPaint();
        Paint$FontMetricsInt var2 = var1.getFontMetricsInt();
        boolean var3 = p0.getIncludeFontPadding();
        if (var3) {
        } else {
        }
        int var4 = Math.abs(var2.ascent);
        if (p1 > var4) {
            int var5 = p0.getPaddingLeft();
            int var6 = p0.getPaddingRight();
            int var7 = p0.getPaddingBottom();
            p0.setPadding(var5, (p1 + var2.ascent), var6, var7);
        }
        return;
    }

    public static void c(TextView p0, int p1) {
        t0.d(p1);
        TextPaint var1 = p0.getPaint();
        Paint$FontMetricsInt var2 = var1.getFontMetricsInt();
        boolean var3 = p0.getIncludeFontPadding();
        if (var3) {
        } else {
        }
        int var4 = Math.abs(var2.descent);
        if (p1 > var4) {
            int var5 = p0.getPaddingLeft();
            int var6 = p0.getPaddingTop();
            int var7 = p0.getPaddingRight();
            p0.setPadding(var5, var6, var7, (p1 - var2.descent));
        }
        return;
    }

    public static void d(TextView p0, int p1) {
        t0.d(p1);
        TextPaint var1 = p0.getPaint();
        int var2 = var1.getFontMetricsInt(null);
        if (p1 != var2) {
            p0.setLineSpacing((p1 - var2), 1065353216);
        }
        return;
    }

    public static void e(z p0, c p1) {
        if (Build$VERSION.SDK_INT >= 29) {
            Class var1 = p1.getClass();
            CharSequence var2 = g$c.a(null);
            p0.setText(var2);
            return;
        }
        c$a var3 = g.a(p0);
        Class var4 = p1.getClass();
        boolean var5 = var3.a(null);
        if (var5) {
            p0.setText(p1);
            return;
        }
        g.l("Given text can not be applied to TextView.");
        return;
    }

    public static void f(TextView p0, int p1) {
        if (Build$VERSION.SDK_INT >= 23) {
            p0.setTextAppearance(p1);
            return;
        }
        Context var1 = p0.getContext();
        p0.setTextAppearance(var1, p1);
        return;
    }

    public static ActionMode$Callback g(ActionMode$Callback p0) {
        if ((p0 instanceof g$e)) {
            if (Build$VERSION.SDK_INT >= 26) {
            }
        }
        return p0.q;
    }

    public static ActionMode$Callback h(ActionMode$Callback p0, TextView p1) {
        if (Build$VERSION.SDK_INT >= 26) {
            if (Build$VERSION.SDK_INT <= 27) {
                if (!(p0 instanceof g$e)) {
                    if (p0 == null) {
                    } else {
                        g$e var1 = new g$e(p0, p1);
                        return var1;
                    }
                }
            }
        }
        return p0;
    }
}
