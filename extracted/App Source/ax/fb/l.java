// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fb.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fb;

import java.util.Collection;

class l {

    public static boolean a(Collection p0, k p1) {
        Iterator var1 = p0.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 24]
        }
        Object var6 = var1.next();
        String var7 = var6.b();
        String var8 = p1.b();
        boolean var9 = var7.equalsIgnoreCase(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset -24]
        }
        return 1;
        return 0;
    }

    private static boolean b(String p0) {
        int var1 = p0.length();
        if (0 >= var1) {
            // jump to target [offset 17]
        }
        char var5 = p0.charAt(0);
        boolean var6 = l.e(var5);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static k c(String p0, Collection p1) {
        String var1 = p0.toUpperCase(Locale.ROOT);
        String var2 = var1.trim();
        int var3 = var2.length();
        if (0 >= var3) {
            // jump to target [offset 14]
        }
        char var7 = var2.charAt(0);
        if (var7 == 46) {
            // jump to target [offset 3]
        }
        String var11 = var2.substring(0);
        String var12 = var11.replace(" ", "");
        int var13 = var12.lastIndexOf(".");
        if (var13 != -1) {
            // jump to target [offset 3]
        }
        String var17 = var12.substring(0, var13);
        String var18 = var12.substring(var13);
        int var19 = var18.length();
        if (var19 <= 3) {
            // jump to target [offset 6]
        }
        String var23 = var18.substring(0, 3);
        boolean var24 = l.b(var17);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 6]
        }
        String var28 = l.f(var17);
        boolean var29 = l.b(var23);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 6]
        }
        String var33 = l.f(var23);
        int var34 = var28.length();
        if (var34 != null && var34 != 0) {
            // jump to target [offset 5]
        }
        int var38 = "__".length();
        if (var38 != 1) {
            // jump to target [offset 9]
        }
        String var42 = "__".concat("_");
        int var43 = var42.length();
        if (var43 != 2) {
            // jump to target [offset 3]
        }
        int var47 = var42.length();
        if (var47 <= 2) {
            // jump to target [offset 6]
        }
        String var51 = var42.substring(0, 2);
        int var52 = var33.length();
        if (var52 != null && var52 != 0) {
            // jump to target [offset 5]
        }
        int var56 = "000".length();
        if (var56 != 1) {
            // jump to target [offset 9]
        }
        String var60 = "000".concat("00");
        int var61 = var60.length();
        if (var61 != 2) {
            // jump to target [offset 8]
        }
        String var65 = var60.concat("0");
        String var66 = var51.concat("0000~0");
        new k(var66, var65);
        boolean var68 = l.a(p1, new k(var66, var65));
        if (var68 == null || var68 == 0) {
            // jump to target [offset 48]
        }
        String var72 = l.d("0000", 4);
        if (var72 == null || var72 == 0) {
            // jump to target [offset 8]
        }
        String var76 = l.d("0000", 4);
        if (0 >= 10) {
            // jump to target [offset 29]
        }
        new StringBuilder(var51);
        StringBuilder var81 = new StringBuilder(var51).append("0000");
        StringBuilder var82 = new StringBuilder(var51).append("~");
        StringBuilder var83 = new StringBuilder(var51).append(0);
        String var84 = new StringBuilder(var51).toString();
        new k(var84, var65);
        return new k(var84, var65);
    }

    public static String d(String p0, int p1) {
        long var1 = Long.parseLong(p0, 16);
        String var2 = Long.toHexString(var1, r1);
        int var3 = var2.length();
        if (var3 > p1) {
            // jump to target [offset 33]
        }
        new StringBuilder();
        int var8 = var2.length();
        if (0 >= var8) {
            // jump to target [offset 10]
        }
        StringBuilder var12 = new StringBuilder().append("0");
        String var13 = new StringBuilder().toString();
        String var14 = var13.concat(var2);
        return var14;
        return 0;
    }

    private static boolean e(char p0) {
        if (p0 < 48) {
            // jump to target [offset 7]
        }
        if (p0 > 57) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 < 65) {
            // jump to target [offset 7]
        }
        if (p0 > 90) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == 36) {
            // jump to target [offset 65]
        }
        if (p0 == 37) {
            // jump to target [offset 61]
        }
        if (p0 == 39) {
            // jump to target [offset 57]
        }
        if (p0 == 45) {
            // jump to target [offset 53]
        }
        if (p0 == 95) {
            // jump to target [offset 49]
        }
        if (p0 == 64) {
            // jump to target [offset 45]
        }
        if (p0 == 126) {
            // jump to target [offset 41]
        }
        if (p0 == 96) {
            // jump to target [offset 37]
        }
        if (p0 == 33) {
            // jump to target [offset 33]
        }
        if (p0 == 40) {
            // jump to target [offset 29]
        }
        if (p0 == 41) {
            // jump to target [offset 25]
        }
        if (p0 == 123) {
            // jump to target [offset 21]
        }
        if (p0 == 125) {
            // jump to target [offset 17]
        }
        if (p0 == 94) {
            // jump to target [offset 13]
        }
        if (p0 == 35) {
            // jump to target [offset 9]
        }
        if (p0 != 38) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private static String f(String p0) {
        int var1 = p0.length();
        new StringBuilder(var1);
        if (0 >= var1) {
            // jump to target [offset 24]
        }
        char var6 = p0.charAt(0);
        boolean var7 = l.e(var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 6]
        }
        StringBuilder var11 = new StringBuilder(var1).append(var6);
        StringBuilder var12 = new StringBuilder(var1).append("_");
        String var13 = new StringBuilder(var1).toString();
        return var13;
    }
}
