// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a7.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a7;

import java.util.Map;

public class a {

    private final String a;

    public a(String p0) {
        super();
        this.a = p0;
        return;
    }

    public String a(String p0, String p1, String p2) {
        StringBuilder var1 = new StringBuilder();
        StringBuilder var2 = var1.append(this.a);
        StringBuilder var3 = var1.append(46);
        StringBuilder var4 = var1.append(p0);
        StringBuilder var5 = var1.append(46);
        StringBuilder var6 = var1.append(p1);
        StringBuilder var7 = var1.append(46);
        StringBuilder var8 = var1.append(p2);
        String var9 = var1.toString();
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
        HashMap var22 = new HashMap();
        Object var23 = var22.put("category", var15);
        Object var24 = var22.put("variation", var20);
        Object var25 = var22.put("seqNo", var21);
        return var22;
        a var27 = new a(var21);
        throw var27;
        a var29 = new a(var21);
        throw var29;
        a var31 = new a(var21);
        throw var31;
        a var33 = new a(var21);
        throw var33;
    }
}
