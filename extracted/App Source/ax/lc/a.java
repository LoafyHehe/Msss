// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.lc.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.lc;

public final class a {

    public final String a;
    public final String b;
    public final int c;

    public a(String p0, String[] p1) {
        if (r0 != null && r0 != 0) {
            // jump to target [offset 5]
        }
        new StringBuilder();
        StringBuilder var5 = new StringBuilder().append(91);
        if (0 >= r0) {
            // jump to target [offset 21]
        }
        int var9 = new StringBuilder().length();
        if (var9 <= 1) {
            // jump to target [offset 7]
        }
        StringBuilder var13 = new StringBuilder().append(",");
        StringBuilder var14 = new StringBuilder().append(""[idx]);
        StringBuilder var15 = new StringBuilder().append("] ");
        String var16 = new StringBuilder().toString();
        new Object();
        new Object().b = var16;
        new Object().a = p0;
        int var20 = p0.length();
        Integer var21 = Integer.valueOf(23);
        array[idx] = p0;
        array[idx] = var21;
        if (var20 > 23) {
            // jump to target [offset 3]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 19]
        }
        if (2 > 7) {
            // jump to target [offset 13]
        }
        boolean var33 = Log.isLoggable(new Object().a, 2);
        if (var33 != null && var33 != 0) {
            // jump to target [offset 5]
        }
        new Object().c = 2;
        return;
        String var39 = String.format("tag \"%s\" is longer than the %d character maximum", new Object[2]);
        new IllegalArgumentException(var39);
        throw new IllegalArgumentException(var39);
    }

    public final String a(String p0, Object[] p1) {
        if (r0 <= 0) {
            // jump to target [offset 8]
        }
        String var4 = String.format(Locale.US, p0, p1);
        String var5 = this.b.concat(var4);
        return var5;
    }

    public final void b(String p0, Object[] p1) {
        String var1 = this.a(p0, p1);
        int var2 = Log.w(this.a, var1);
        return;
    }
}
