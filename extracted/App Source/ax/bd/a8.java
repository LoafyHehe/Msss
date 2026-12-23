// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.a8 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.SharedPreferences;
import ax.nf.x;
import ax.nf.y;
import ax.nf.z;
import ax.xc.u7;

public final class a8 {

    public static final x a;

    static {
        x var1 = x.G("Version", "GoogleConsent", "VendorConsent", "VendorLegitimateInterest", "gdprApplies", "EnableAdvertiserConsentMode", "PolicyVersion", "PurposeConsents", "PurposeOneTreatment", "Purpose1", "Purpose3", "Purpose4", tmp);
        a8.a = var1;
        return;
    }

    public static String a(SharedPreferences p0, String p1) {
        String var1 = p0.getString(p1, "");
        return var1;
        return "";
    }

    public static final boolean b(u7 p0, y p1, y p2, z p3, char[] p4, int p5, int p6, int p7, String p8, String p9, String p10, boolean p11, boolean p12) {
        int var1 = a8.c(p0);
        if (var1 <= 0) {
            // jump to target [offset 12]
        }
        if (p6 != 1) {
            // jump to target [offset 6]
        }
        if (p5 == 1) {
            // jump to target [offset 4]
        }
        array[idx] = 50;
        Object var12 = p2.getOrDefault(p0, v7.n0);
        if (var12 != v7.X) {
            // jump to target [offset 6]
        }
        if (51 != u7.X) {
            // jump to target [offset 27]
        }
        if (p7 != 1) {
            // jump to target [offset 23]
        }
        boolean var22 = p3.contains(p8);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 13]
        }
        if (var1 <= 0) {
            // jump to target [offset 10]
        }
        if (p4[idx] == 50) {
            // jump to target [offset 6]
        }
        array[idx] = 49;
        return 1;
        boolean var34 = p1.containsKey(49);
        if (var34 != null && var34 != 0) {
            // jump to target [offset 5]
        }
        Object var38 = p1.get(48);
        if (var38 != null && var38 != 0) {
            // jump to target [offset 3]
        }
        int var42 = var38.ordinal();
        if (var42 == null || var42 == 0) {
            // jump to target [offset 65]
        }
        if (var42 == 1) {
            // jump to target [offset 45]
        }
        if (var42 == 2) {
            // jump to target [offset 24]
        }
        if (var42 == 3) {
            // jump to target [offset 3]
        }
        Object var55 = p2.getOrDefault(48, v7.n0);
        if (var55 != v7.Y) {
            // jump to target [offset 7]
        }
        boolean var59 = a8.e(48, p4, p9, p11);
        return var59;
        boolean var61 = a8.f(var59, p4, p10, p12);
        return var61;
        Object var63 = p2.getOrDefault(var61, v7.n0);
        if (var63 != v7.Z) {
            // jump to target [offset 7]
        }
        boolean var67 = a8.f(var61, p4, p10, p12);
        return var67;
        boolean var69 = a8.e(var67, p4, p9, p11);
        return var69;
        Object var71 = p2.getOrDefault(var69, v7.n0);
        if (var71 != v7.Y) {
            // jump to target [offset 5]
        }
        boolean var75 = a8.f(56, p4, p10, p12);
        return var75;
        Object var77 = p2.getOrDefault(var75, v7.n0);
        if (var77 != v7.Z) {
            // jump to target [offset 13]
        }
        if (var1 <= 0) {
            // jump to target [offset 8]
        }
        if (p4[idx] == 50) {
            // jump to target [offset 4]
        }
        array[idx] = var75;
        return 0;
        boolean var89 = a8.e(0, p4, p9, p11);
        return var89;
    }

    public static final int c(u7 p0) {
        if (p0 != u7.X) {
            // jump to target [offset 4]
        }
        return 1;
        if (1 != u7.Z) {
            // jump to target [offset 4]
        }
        return 2;
        if (2 != u7.n0) {
            // jump to target [offset 4]
        }
        return 3;
        if (3 != u7.o0) {
            // jump to target [offset 4]
        }
        return 4;
        return -1;
    }

    public static final String d(u7 p0, String p1, String p2) {
        boolean var1 = TextUtils.isEmpty(p1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 27]
        }
        int var5 = p1.length();
        int var6 = p0.a();
        if (var5 < var6) {
            // jump to target [offset 17]
        }
        int var10 = p0.a();
        char var11 = p1.charAt(var10);
        String var12 = String.valueOf(var11);
        boolean var13 = TextUtils.isEmpty(p2);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 26]
        }
        int var17 = p2.length();
        int var18 = p0.a();
        if (var17 < var18) {
            // jump to target [offset 16]
        }
        int var22 = p0.a();
        char var23 = p2.charAt(var22);
        String var24 = String.valueOf(var23);
        String var25 = String.valueOf("0");
        String var26 = String.valueOf(var24);
        String var27 = var25.concat(var26);
        return var27;
    }

    public static final boolean e(u7 p0, char[] p1, String p2, boolean p3) {
        int var1 = a8.c(p0);
        if (p3 != null && p3 != 0) {
            // jump to target [offset 5]
        }
        int var5 = p2.length();
        int var6 = 52.a();
        if (var5 >= var6) {
            // jump to target [offset 13]
        }
        if (var1 <= 0) {
            // jump to target [offset 8]
        }
        if (p1[idx] == 50) {
            // jump to target [offset 4]
        }
        array[idx] = 48;
        return 0;
        int var18 = 48.a();
        char var19 = p1[idx].charAt(var18);
        if (var19 != 49) {
            // jump to target [offset 3]
        }
        if (var1 <= 0) {
            // jump to target [offset 13]
        }
        if (p1[idx] == 50) {
            // jump to target [offset 9]
        }
        if (var19 != 49) {
            // jump to target [offset 3]
        }
        array[idx] = 54;
        return 1;
    }

    public static final boolean f(u7 p0, char[] p1, String p2, boolean p3) {
        int var1 = a8.c(p0);
        if (p3 != null && p3 != 0) {
            // jump to target [offset 5]
        }
        int var5 = p2.length();
        int var6 = 53.a();
        if (var5 >= var6) {
            // jump to target [offset 13]
        }
        if (var1 <= 0) {
            // jump to target [offset 8]
        }
        if (p1[idx] == 50) {
            // jump to target [offset 4]
        }
        array[idx] = 48;
        return 0;
        int var18 = 48.a();
        char var19 = p1[idx].charAt(var18);
        if (var19 != 49) {
            // jump to target [offset 3]
        }
        if (var1 <= 0) {
            // jump to target [offset 13]
        }
        if (p1[idx] == 50) {
            // jump to target [offset 9]
        }
        if (var19 != 49) {
            // jump to target [offset 3]
        }
        array[idx] = 55;
        return 1;
    }
}
