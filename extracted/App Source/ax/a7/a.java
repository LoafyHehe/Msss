// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a7.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a7;

import java.util.Map;

public class a {

    private final String a;

    public a(String p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public String a(String p0, String p1, String p2) {
        new StringBuilder();
        StringBuilder var2 = new StringBuilder().append(this.a);
        StringBuilder var3 = new StringBuilder().append(46);
        StringBuilder var4 = new StringBuilder().append(p0);
        StringBuilder var5 = new StringBuilder().append(46);
        StringBuilder var6 = new StringBuilder().append(p1);
        StringBuilder var7 = new StringBuilder().append(46);
        StringBuilder var8 = new StringBuilder().append(p2);
        String var9 = new StringBuilder().toString();
        return var9;
    }

    public Map b(String p0) {
        int var1 = this.a.length();
        int var2 = p0.length();
        if (var1 > var2) {
            // jump to target [offset 87]
        }
        String var6 = p0.substring(0, var1);
        boolean var7 = var6.equals(this.a);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 68]
        }
        int var11 = p0.indexOf(46, var1);
        if (var11 == -1) {
            // jump to target [offset 51]
        }
        String var15 = p0.substring(var1, var11);
        int var16 = p0.indexOf(46, var11);
        if (var16 == -1) {
            // jump to target [offset 33]
        }
        String var20 = p0.substring(var11, var16);
        String var21 = p0.substring(var16);
        new HashMap();
        Object var23 = new HashMap().put("category", var15);
        Object var24 = new HashMap().put("variation", var20);
        Object var25 = new HashMap().put("seqNo", var21);
        return new HashMap();
        new a(var21);
        throw new a(var21);
        new a(var21);
        throw new a(var21);
        new a(var21);
        throw new a(var21);
        new a(var21);
        throw new a(var21);
    }
}
