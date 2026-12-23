// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.b$h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

class b$h implements b$g {

    private int a;
    private int b;
    private boolean c;
    private boolean d;
    private String e;

    public b$h(int p0, int p1, boolean p2, boolean p3, String p4) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        new Object().e = p4;
        return;
    }

    public boolean a(b$q p0, g$l0 p1) {
        if (this.d == null || this.d == 0) {
            // jump to target [offset 11]
        }
        if (this.e != null && this.e != 0) {
            // jump to target [offset 7]
        }
        String var7 = p1.o();
        if (p1.b == null || p1.b == 0) {
            // jump to target [offset 44]
        }
        List var11 = p1.b.b();
        Iterator var12 = var11.iterator();
        boolean var13 = var12.hasNext();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 30]
        }
        Object var17 = var12.next();
        if (var17 != p1) {
            // jump to target [offset 3]
        }
        if (this.e == null || this.e == 0) {
            // jump to target [offset 12]
        }
        String var24 = var17.o();
        boolean var25 = var24.equals(this.e);
        if (var25 == null || var25 == 0) {
            // jump to target [offset -27]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 4]
        }
        if (this.a != null && this.a != 0) {
            // jump to target [offset 6]
        }
        if (0 != this.b) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        if (var12 != null && var12 != 0) {
            // jump to target [offset 26]
        }
        int var43 = Integer.signum(this.a);
        if (var43 == null || var43 == 0) {
            // jump to target [offset 17]
        }
        int var47 = Integer.signum(0);
        int var48 = Integer.signum(this.a);
        if (var47 != var48) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public String toString() {
        if (this.c == null || this.c == 0) {
            // jump to target [offset 5]
        }
        if (this.d == null || this.d == 0) {
            // jump to target [offset 32]
        }
        Integer var7 = Integer.valueOf(this.a);
        Integer var8 = Integer.valueOf(this.b);
        array[idx] = "last-";
        array[idx] = var7;
        array[idx] = var8;
        array[idx] = this.e;
        String var13 = String.format("nth-%schild(%dn%+d of type <%s>)", new Object[4]);
        return var13;
        Integer var15 = Integer.valueOf(var8);
        Integer var16 = Integer.valueOf(this.b);
        array[idx] = var13;
        array[idx] = var15;
        array[idx] = var16;
        String var20 = String.format("nth-%schild(%dn%+d)", new Object[3]);
        return var20;
    }
}
