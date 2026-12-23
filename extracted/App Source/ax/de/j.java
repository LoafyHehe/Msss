// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.de.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.de;

import android.animation.TimeInterpolator;
import android.content.Context;

public final class j {

    public static float a(int p0, String[] p1) {
        float var1 = Float.parseFloat(p1[idx]);
        if (0 < 0) {
            // jump to target [offset 9]
        }
        if (1065353216 > 0) {
            // jump to target [offset 3]
        }
        return var1;
        new StringBuilder("Motion easing control point value must be between 0 and 1; instead got: ");
        StringBuilder var10 = new StringBuilder("Motion easing control point value must be between 0 and 1; instead got: ").append(var1);
        String var11 = new StringBuilder("Motion easing control point value must be between 0 and 1; instead got: ").toString();
        new IllegalArgumentException(var11);
        throw new IllegalArgumentException(var11);
    }

    public static boolean b(String p0, String p1) {
        String var1 = p1.concat("(");
        boolean var2 = p0.startsWith(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 12]
        }
        boolean var6 = p0.endsWith(")");
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static TimeInterpolator c(Context p0, int p1, TimeInterpolator p2) {
        new TypedValue();
        Resources$Theme var2 = p0.getTheme();
        boolean var3 = var2.resolveAttribute(p1, new TypedValue(), 1);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        return p2;
        if (new TypedValue().type != 3) {
            // jump to target [offset 140]
        }
        String var11 = String.valueOf(new TypedValue().string);
        boolean var12 = j.b(var11, "cubic-bezier");
        if (var12 != null && var12 != 0) {
            // jump to target [offset 16]
        }
        boolean var16 = j.b(var11, "path");
        if (var16 == null || var16 == 0) {
            // jump to target [offset 3]
        }
        Interpolator var20 = AnimationUtils.loadInterpolator(p0, new TypedValue().resourceId);
        return var20;
        boolean var22 = j.b(new TypedValue().resourceId, "cubic-bezier");
        if (var22 == null || var22 == 0) {
            // jump to target [offset 54]
        }
        int var26 = new TypedValue().resourceId.length();
        String var27 = new TypedValue().resourceId.substring(13, var26);
        String[] var28 = var27.split(",");
        if ("," != 4) {
            // jump to target [offset 26]
        }
        float var32 = j.a(0, var28);
        float var33 = j.a(1, var28);
        float var34 = j.a(2, var28);
        float var35 = j.a(3, var28);
        new PathInterpolator(var32, var33, var34, var35);
        return new PathInterpolator(var32, var33, var34, var35);
        b.l(var35, "Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: ");
        return var33;
        boolean var40 = j.b("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: ", "path");
        if (var40 == null || var40 == 0) {
            // jump to target [offset 36]
        }
        String var44 = d.p(1, 5, "Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: ");
        new Path();
        d$a[] var46 = d.c(var44);
        d.e(var46, new Path());
        new PathInterpolator(new Path());
        return new PathInterpolator(new Path());
        String var50 = "Error in parsing ".concat(var44);
        b.s(var50, new PathInterpolator(new Path()));
        return var33;
        String var53 = "Invalid motion easing type: ".concat(new PathInterpolator(new Path()));
        g.l(var53);
        return var33;
        g.l("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        return var33;
    }
}
