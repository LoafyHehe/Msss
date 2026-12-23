// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.eb.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.eb;

public abstract class a implements e {

    private static final String q = "a";

    public a() {
        new Object();
        return;
    }

    private e a(String p0) {
        e[] var1 = this.u0();
        if (0 >= r1) {
            // jump to target [offset 18]
        }
        String var5 = var1[idx].getName();
        boolean var6 = var5.equalsIgnoreCase(p0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        return var1[idx];
        return 0;
    }

    public String B() {
        e var1 = this.getParent();
        boolean var2 = var1.e0();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 19]
        }
        new StringBuilder("/");
        String var7 = this.getName();
        StringBuilder var8 = new StringBuilder("/").append(var7);
        String var9 = new StringBuilder("/").toString();
        return var9;
        new StringBuilder();
        e var12 = this.getParent();
        String var13 = var12.B();
        StringBuilder var14 = new StringBuilder().append(var13);
        StringBuilder var15 = new StringBuilder().append(var7);
        String var16 = this.getName();
        StringBuilder var17 = new StringBuilder().append(var16);
        String var18 = new StringBuilder().toString();
        return var18;
    }

    public e C0(String p0) {
        new StringBuilder("search file: ");
        StringBuilder var2 = new StringBuilder("search file: ").append(p0);
        String var3 = new StringBuilder("search file: ").toString();
        int var4 = Log.d(a.q, var3);
        boolean var5 = this.e0();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 9]
        }
        boolean var9 = p0.equals("/");
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        return this;
        boolean var14 = this.e0();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 12]
        }
        boolean var18 = p0.startsWith("/");
        if (var18 == null || var18 == 0) {
            // jump to target [offset 6]
        }
        String var22 = p0.substring(1);
        boolean var23 = var22.endsWith("/");
        if (var23 == null || var23 == 0) {
            // jump to target [offset 6]
        }
        String var27 = d.p(1, 0, var22);
        int var28 = var27.indexOf("/");
        if (var28 >= 0) {
            // jump to target [offset 16]
        }
        String var32 = "search entry: ".concat(var27);
        int var33 = Log.d(a.q, var32);
        e var34 = this.a(var27);
        return var34;
        String var36 = var34.substring("/");
        String var37 = var34.substring(0, var32);
        new StringBuilder("search recursively ");
        StringBuilder var39 = new StringBuilder("search recursively ").append(var36);
        StringBuilder var40 = new StringBuilder("search recursively ").append(" in ");
        StringBuilder var41 = new StringBuilder("search recursively ").append(var37);
        String var42 = new StringBuilder("search recursively ").toString();
        int var43 = Log.d(a.q, var42);
        e var44 = this.a(var37);
        if (var44 == null || var44 == 0) {
            // jump to target [offset 22]
        }
        boolean var48 = var44.isDirectory();
        if (var48 == null || var48 == 0) {
            // jump to target [offset 16]
        }
        String var52 = "found directory ".concat(var37);
        int var53 = Log.d(a.q, var52);
        e var54 = var44.C0(var36);
        return var54;
        String var56 = "not found ".concat(var54);
        int var57 = Log.d(a.q, var56);
        return 0;
    }

    public boolean equals(Object p0) {
        if ((p0 instanceof e) == null || (p0 instanceof e) == 0) {
            // jump to target [offset 20]
        }
        String var4 = this.B();
        String var5 = p0.B();
        boolean var6 = var4.equals(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        String var1 = this.B();
        int var2 = var1.hashCode();
        return var2;
    }

    public String toString() {
        String var1 = this.getName();
        return var1;
    }
}
