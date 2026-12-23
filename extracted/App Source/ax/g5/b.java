// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g5.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g5;

import ax.j5.b;
import java.util.AbstractSet;
import java.util.Map;
import java.util.Set;

public final class b {

    public final String a;
    public final Map b;
    public final Set c;
    public final Set d;

    public b(String p0, Map p1, AbstractSet p2, AbstractSet p3) {
        Class var1 = p2.getClass();
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        return;
    }

    public static final b a(b p0, String p1) {
        String var1 = e.b("PRAGMA table_info(`", p1, "`)");
        new a(var1);
        Cursor var3 = p0.X(new a(var1));
        int var4 = var3.getColumnCount();
        if (var4 > 0) {
            // jump to target [offset 12]
        }
        var3.close();
        int var9 = var3.getColumnIndex("name");
        int var10 = var3.getColumnIndex("type");
        int var11 = var3.getColumnIndex("notnull");
        int var12 = var3.getColumnIndex("pk");
        int var13 = var3.getColumnIndex("dflt_value");
        new c();
        boolean var15 = var3.moveToNext();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 48]
        }
        String var19 = var3.getString(var9);
        String var20 = var3.getString(var10);
        int var21 = var3.getInt(var11);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 5]
        }
        int var25 = var3.getInt(var12);
        String var26 = var3.getString(var13);
        Class var27 = var19.getClass();
        Class var28 = var20.getClass();
        new b$a(var25, var19, var20, var26, 0, 2);
        Object var30 = new c().put(var19, new b$a(var25, var19, var20, var26, 0, 2));
        new c().b();
        new c().v0 = 1;
        if (new c().r0 <= 0) {
            // jump to target [offset 4]
        }
        Class var36 = c.w0.getClass();
        var3.close();
        String var38 = e.b("PRAGMA foreign_key_list(`", p0, "`)");
        new a(var38);
        Cursor var40 = p0.X(new a(var38));
        int var41 = var40.getColumnIndex("id");
        int var42 = var40.getColumnIndex("seq");
        int var43 = var40.getColumnIndex("table");
        int var44 = var40.getColumnIndex("on_delete");
        int var45 = var40.getColumnIndex("on_update");
        List var46 = m0.f(var40);
        boolean var47 = var40.moveToPosition(-1);
        new g();
        boolean var49 = var40.moveToNext();
        if (var49 == null || var49 == 0) {
            // jump to target [offset 146]
        }
        int var53 = var40.getInt(var42);
        if (var53 == null || var53 == 0) {
            // jump to target [offset 3]
        }
        int var57 = var40.getInt(var41);
        new ArrayList();
        new ArrayList();
        new ArrayList();
        Iterator var61 = var46.iterator();
        boolean var62 = var61.hasNext();
        if (var62 == null || var62 == 0) {
            // jump to target [offset 29]
        }
        Object var66 = var61.next();
        if (var66.q != var57) {
            // jump to target [offset 5]
        }
        boolean var70 = new ArrayList().add(var66);
        int var71 = new ArrayList().size();
        if (0 >= var71) {
            // jump to target [offset 25]
        }
        Object var75 = new ArrayList().get(0);
        boolean var76 = new ArrayList().add(var75.Y);
        boolean var77 = new ArrayList().add(var75.Z);
        String var78 = var40.getString(var43);
        Class var79 = var78.getClass();
        String var80 = var40.getString(var44);
        Class var81 = var80.getClass();
        String var82 = var40.getString(var45);
        Class var83 = var82.getClass();
        new b$b(var78, var80, var82, new ArrayList(), new ArrayList());
        boolean var85 = new g().add(new b$b(var78, var80, var82, new ArrayList(), new ArrayList()));
        g var86 = i.a(new g());
        var40.close();
        new StringBuilder("PRAGMA index_list(`");
        StringBuilder var89 = new StringBuilder("PRAGMA index_list(`").append(p0);
        StringBuilder var90 = new StringBuilder("PRAGMA index_list(`").append("`)");
        String var91 = new StringBuilder("PRAGMA index_list(`").toString();
        new a(var91);
        Cursor var93 = p0.X(new a(var91));
        int var94 = var93.getColumnIndex("name");
        int var95 = var93.getColumnIndex("origin");
        int var96 = var93.getColumnIndex("unique");
        if (var94 == -1) {
            // jump to target [offset 73]
        }
        if (var95 == -1) {
            // jump to target [offset 71]
        }
        if (var96 != -1) {
            // jump to target [offset 3]
        }
        new g();
        boolean var107 = var93.moveToNext();
        if (var107 == null || var107 == 0) {
            // jump to target [offset 49]
        }
        String var111 = var93.getString(var95);
        boolean var112 = "c".equals(var111);
        if (var112 != null && var112 != 0) {
            // jump to target [offset 3]
        }
        String var116 = var93.getString(var94);
        int var117 = var93.getInt(var96);
        if (var117 != 1) {
            // jump to target [offset 4]
        }
        // ... (34 additional opcodes)
    }

    public final boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        if ((p0 instanceof b) != null && (p0 instanceof b) != 0) {
            // jump to target [offset 3]
        }
        boolean var7 = this.a.equals(p0.a);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        boolean var11 = this.b.equals(p0.b);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        boolean var15 = this.c.equals(p0.c);
        if (var15 != null && var15 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        if (this.d == null || this.d == 0) {
            // jump to target [offset 12]
        }
        if (0.d != null && 0.d != 0) {
            // jump to target [offset 3]
        }
        boolean var26 = this.d.equals(0.d);
        return var26;
        return 1;
    }

    public final int hashCode() {
        int var1 = this.a.hashCode();
        int var2 = this.b.hashCode();
        int var3 = this.c.hashCode();
        return var3;
    }

    public final String toString() {
        new StringBuilder("TableInfo{name='");
        StringBuilder var2 = new StringBuilder("TableInfo{name='").append(this.a);
        StringBuilder var3 = new StringBuilder("TableInfo{name='").append("', columns=");
        StringBuilder var4 = new StringBuilder("TableInfo{name='").append(this.b);
        StringBuilder var5 = new StringBuilder("TableInfo{name='").append(", foreignKeys=");
        StringBuilder var6 = new StringBuilder("TableInfo{name='").append(this.c);
        StringBuilder var7 = new StringBuilder("TableInfo{name='").append(", indices=");
        StringBuilder var8 = new StringBuilder("TableInfo{name='").append(this.d);
        StringBuilder var9 = new StringBuilder("TableInfo{name='").append(125);
        String var10 = new StringBuilder("TableInfo{name='").toString();
        return var10;
    }
}
