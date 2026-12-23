// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i0.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i0;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import androidx.constraintlayout.widget.ConstraintLayout;

public final class a {

    public final SparseArray a;
    public final SparseArray b;

    public a(Context p0, ConstraintLayout p1, int p2) {
        new Object();
        new SparseArray();
        new Object().a = new SparseArray();
        new SparseArray();
        new Object().b = new SparseArray();
        Resources var6 = p0.getResources();
        XmlResourceParser var7 = var6.getXml(p2);
        int var8 = var7.getEventType();
        if (var8 == 1) {
            // jump to target [offset 103]
        }
        if (var8 == null || var8 == 0) {
            // jump to target [offset 86]
        }
        if (var8 == 2) {
            // jump to target [offset 3]
        }
        String var18 = var7.getName();
        int var19 = var18.hashCode();
        boolean var20 = var18.equals("Variant");
        if (var20 == null || var20 == 0) {
            // jump to target [offset 65]
        }
        new a$b(p0, var7);
        if (0 == null || 0 == 0) {
            // jump to target [offset 58]
        }
        boolean var28 = 0.b.add(new a$b(p0, var7));
        boolean var29 = new a$b(p0, var7).equals("StateSet");
        boolean var30 = var29.equals("State");
        if (var30 == null || var30 == 0) {
            // jump to target [offset 30]
        }
        new a$a(p0, var7);
        new Object().a.put(new a$a(p0, var7).a, new a$a(p0, var7));
        boolean var36 = new Object().a.equals("ConstraintSet");
        if (var36 == null || var36 == 0) {
            // jump to target [offset 9]
        }
        new Object().a(p0, var7);
        String var41 = var7.getName();
        int var42 = var7.next();
        p0.printStackTrace();
        p0.printStackTrace();
        return;
    }

    public final void a(Context p0, XmlResourceParser p1) {
        new d();
        int var2 = p1.getAttributeCount();
        if (0 >= var2) {
            // jump to target [offset 529]
        }
        String var6 = p1.getAttributeName(0);
        String var7 = p1.getAttributeValue(0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 515]
        }
        if (var7 != null && var7 != 0) {
            // jump to target [offset 4]
        }
        boolean var14 = "id".equals(var6);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 503]
        }
        boolean var18 = var7.contains("/");
        if (var18 == null || var18 == 0) {
            // jump to target [offset 26]
        }
        int var22 = var7.indexOf(47);
        String var23 = var7.substring(var22);
        Resources var24 = p0.getResources();
        String var25 = p0.getPackageName();
        int var26 = var24.getIdentifier(var23, "id", var25);
        if (-1 != -1) {
            // jump to target [offset 24]
        }
        int var30 = var7.length();
        if (var30 <= 1) {
            // jump to target [offset 11]
        }
        String var34 = var7.substring(1);
        int var35 = Integer.parseInt(var34);
        int var36 = Log.e("ConstraintLayoutStates", "error in parsing id");
        int var37 = p1.getEventType();
        if (var37 == 1) {
            // jump to target [offset 430]
        }
        if (var37 == null || var37 == 0) {
            // jump to target [offset 412]
        }
        if (var37 == 2) {
            // jump to target [offset 82]
        }
        if (var37 == 3) {
            // jump to target [offset 4]
        }
        String var50 = p1.getName();
        String var51 = var50.toLowerCase(Locale.ROOT);
        int var52 = var51.hashCode();
        boolean var53 = var51.equals("constraintset");
        if (var53 == null || var53 == 0) {
            // jump to target [offset 380]
        }
        boolean var57 = var53.equals("constraintoverride");
        if (var57 == null || var57 == 0) {
            // jump to target [offset 364]
        }
        boolean var61 = var57.equals("constraint");
        if (var61 == null || var61 == 0) {
            // jump to target [offset 355]
        }
        boolean var65 = var61.equals("guideline");
        if (var65 == null || var65 == 0) {
            // jump to target [offset 346]
        }
        Integer var69 = Integer.valueOf(0.a);
        Object var70 = new d().b.put(var69, 0);
        String var71 = p1.getName();
        int var72 = var71.hashCode();
        boolean var73 = var71.equals("Constraint");
        if (var73 == null || var73 == 0) {
            // jump to target [offset 309]
        }
        AttributeSet var77 = Xml.asAttributeSet(p1);
        d$a var78 = d.d(p0, var77, 0);
        boolean var79 = var77.equals("CustomAttribute");
        if (var79 == null || var79 == 0) {
            // jump to target [offset 291]
        }
        boolean var83 = var79.equals("Barrier");
        if (var83 == null || var83 == 0) {
            // jump to target [offset 282]
        }
        AttributeSet var87 = Xml.asAttributeSet(p1);
        d$a var88 = d.d(p0, var87, 0);
        var88.d.h0 = 1;
        boolean var90 = var88.d.equals("CustomMethod");
        if (var90 == null || var90 == 0) {
            // jump to target [offset 260]
        }
        if (var88 == null || var88 == 0) {
            // jump to target [offset 9]
        }
        b.a(p0, p1, var88.f);
        new StringBuilder();
        StringBuilder var99 = new StringBuilder().append("XML parser error must be within a Constraint ");
        int var100 = p1.getLineNumber();
        StringBuilder var101 = new StringBuilder().append(var100);
        String var102 = new StringBuilder().toString();
        new RuntimeException(var102);
        throw new RuntimeException(var102);
        boolean var105 = var88.f.equals("Guideline");
        if (var105 == null || var105 == 0) {
            // jump to target [offset 218]
        }
        AttributeSet var109 = Xml.asAttributeSet(var102);
        d$a var110 = d.d(new RuntimeException(var102), var109, new StringBuilder());
        var110.d.a = 1;
        boolean var112 = var110.d.equals("Transform");
        if (var112 == null || var112 == 0) {
            // jump to target [offset 196]
        }
        if (var110 == null || var110 == 0) {
            // jump to target [offset 13]
        }
        AttributeSet var119 = Xml.asAttributeSet(var102);
        var110.e.a(new RuntimeException(var102), var119);
        // ... (100 additional opcodes)
    }
}
