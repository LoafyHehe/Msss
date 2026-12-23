// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i0.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i0;

import android.content.Context;
import android.content.res.XmlResourceParser;
import java.util.ArrayList;

public final class a$a {

    public final int a;
    public final ArrayList b;
    public final int c;

    public a$a(Context p0, XmlResourceParser p1) {
        new Object();
        new ArrayList();
        new Object().b = new ArrayList();
        new Object().c = -1;
        AttributeSet var5 = Xml.asAttributeSet(p1);
        TypedArray var6 = p0.obtainStyledAttributes(var5, d.j);
        int var7 = var6.getIndexCount();
        if (0 >= var7) {
            // jump to target [offset 73]
        }
        int var11 = var6.getIndex(0);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 11]
        }
        int var15 = var6.getResourceId(var11, new Object().a);
        new Object().a = var15;
        if (var15 != 1) {
            // jump to target [offset 52]
        }
        int var20 = var6.getResourceId(var15, new Object().c);
        new Object().c = var20;
        Resources var22 = p0.getResources();
        String var23 = var22.getResourceTypeName(var20);
        Resources var24 = p0.getResources();
        String var25 = var24.getResourceName(var20);
        boolean var26 = "layout".equals(var23);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 21]
        }
        new d();
        LayoutInflater var31 = LayoutInflater.from(p0);
        View var32 = var31.inflate(var20, 0);
        new d().b(var32);
        var6.recycle();
        return;
    }
}
