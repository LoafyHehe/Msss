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
        var1.append(this.a);
        var1.append(46);
        var1.append(p0);
        var1.append(46);
        var1.append(p1);
        var1.append(46);
        var1.append(p2);
        String var2 = var1.toString();
        return var2;
    }

    public Map b(String p0) {
        int var1 = this.a.length();
        int var2 = p0.length();
        if (var1 <= var2) {
            String var3 = p0.substring(0, var1);
            boolean var4 = var3.equals(this.a);
            if (var4) {
                int var5 = p0.indexOf(46, (var1 + var1));
                if (var5 != -1) {
                    String var6 = p0.substring((var1 + var1), var5);
                    int var7 = p0.indexOf(46, (var5 + var5));
                    if (var7 != -1) {
                        String var8 = p0.substring((var5 + var5), var7);
                        String var9 = p0.substring((var7 + var7));
                        HashMap var10 = new HashMap();
                        Object var11 = var10.put("category", var6);
                        Object var12 = var10.put("variation", var8);
                        Object var13 = var10.put("seqNo", var9);
                        return var10;
                    }
                    a var14 = new a(p0);
                    throw var14;
                }
                a var15 = new a(p0);
                throw var15;
            }
            a var16 = new a(p0);
            throw var16;
        }
        a var17 = new a(p0);
        throw var17;
    }
}
