// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i0.a$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i0;

import android.content.Context;
import android.content.res.XmlResourceParser;

public final class a$b {

    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final int e;

    public a$b(Context p0, XmlResourceParser p1) {
        new Object();
        new Object().a = 2143289344;
        new Object().b = 2143289344;
        new Object().c = 2143289344;
        new Object().d = 2143289344;
        new Object().e = -1;
        AttributeSet var7 = Xml.asAttributeSet(p1);
        TypedArray var8 = p0.obtainStyledAttributes(var7, d.l);
        int var9 = var8.getIndexCount();
        if (0 >= var9) {
            // jump to target [offset 117]
        }
        int var13 = var8.getIndex(0);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 53]
        }
        int var17 = var8.getResourceId(var13, new Object().e);
        new Object().e = var17;
        Resources var19 = p0.getResources();
        String var20 = var19.getResourceTypeName(var17);
        Resources var21 = p0.getResources();
        String var22 = var21.getResourceName(var17);
        boolean var23 = "layout".equals(var20);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 77]
        }
        new d();
        LayoutInflater var28 = LayoutInflater.from(p0);
        View var29 = var28.inflate(var17, 0);
        new d().b(var29);
        if (var29 != 1) {
            // jump to target [offset 11]
        }
        float var34 = var8.getDimension(var29, new Object().d);
        new Object().d = var34;
        if (var34 != 2) {
            // jump to target [offset 11]
        }
        float var39 = var8.getDimension(var34, new Object().b);
        new Object().b = var39;
        if (var39 != 3) {
            // jump to target [offset 11]
        }
        float var44 = var8.getDimension(var39, new Object().c);
        new Object().c = var44;
        if (var44 != 4) {
            // jump to target [offset 11]
        }
        float var49 = var8.getDimension(var44, new Object().a);
        new Object().a = var49;
        int var51 = Log.v("ConstraintLayoutStates", "Unknown tag");
        var8.recycle();
        return;
    }
}
