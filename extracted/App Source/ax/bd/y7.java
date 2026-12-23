// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.y7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;
import java.util.HashMap;
import java.util.Map;

public final class y7 {

    public final HashMap a;

    public y7(Map p0) {
        new Object();
        new HashMap();
        new Object().a = new HashMap();
        new HashMap().putAll(p0);
        return;
    }

    public final String a() {
        new StringBuilder();
        int var2 = a8.a.size();
        if (0 >= var2) {
            // jump to target [offset 48]
        }
        Object var6 = a8.a.get(0);
        boolean var7 = this.a.containsKey(var6);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        int var11 = new StringBuilder().length();
        if (var11 <= 0) {
            // jump to target [offset 7]
        }
        StringBuilder var15 = new StringBuilder().append(";");
        StringBuilder var16 = new StringBuilder().append(var6);
        StringBuilder var17 = new StringBuilder().append("=");
        Object var18 = this.a.get(var6);
        StringBuilder var19 = new StringBuilder().append(var18);
        String var20 = new StringBuilder().toString();
        return var20;
    }

    public final Bundle b() {
        Object var1 = a1.a1.a(0);
        boolean var2 = var1.booleanValue();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 23]
        }
        Object var6 = this.a.get("gdprApplies");
        boolean var7 = "1".equals(var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 182]
        }
        Object var11 = this.a.get("EnableAdvertiserConsentMode");
        boolean var12 = "1".equals(var11);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 172]
        }
        Object var16 = this.a.get("GoogleConsent");
        boolean var17 = "1".equals(var16);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 159]
        }
        Object var21 = this.a.get("gdprApplies");
        boolean var22 = "1".equals(var21);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 149]
        }
        Object var26 = this.a.get("EnableAdvertiserConsentMode");
        boolean var27 = "1".equals(var26);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 139]
        }
        Object var31 = a1.a1.a(0);
        boolean var32 = var31.booleanValue();
        if (var32 == null || var32 == 0) {
            // jump to target [offset 122]
        }
        Object var36 = this.a.get("Version");
        if (var36 != null && var36 != 0) {
            // jump to target [offset 7]
        }
        Bundle var40 = this.d();
        return var40;
        int var42 = this.e();
        if (var42 >= 0) {
            // jump to target [offset 4]
        }
        new Bundle();
        Object var47 = this.a.get("AuthorizePurpose1");
        boolean var48 = Objects.equals(var47, "1");
        if (1 == var48) {
            // jump to target [offset 4]
        }
        new Bundle().putString("ad_storage", "granted");
        Object var53 = this.a.get("AuthorizePurpose3");
        boolean var54 = Objects.equals(var53, "1");
        if (var54 == null || var54 == 0) {
            // jump to target [offset 16]
        }
        Object var58 = this.a.get("AuthorizePurpose4");
        boolean var59 = Objects.equals(var58, "1");
        if (var59 == null || var59 == 0) {
            // jump to target [offset 4]
        }
        new Bundle().putString("ad_personalization", "denied");
        int var64 = this.e();
        if (var64 < 4) {
            // jump to target [offset 31]
        }
        Object var68 = this.a.get("AuthorizePurpose1");
        boolean var69 = Objects.equals(var68, "1");
        if (var69 == null || var69 == 0) {
            // jump to target [offset 15]
        }
        Object var73 = this.a.get("AuthorizePurpose7");
        boolean var74 = Objects.equals(var73, "1");
        if (var74 == null || var74 == 0) {
            // jump to target [offset 3]
        }
        new Bundle().putString("ad_user_data", "denied");
        return new Bundle();
        Bundle var80 = this.d();
        return var80;
        return Bundle.EMPTY;
    }

    public final String c() {
        new StringBuilder("1");
        Object var2 = this.a.get("CmpSdkID");
        boolean var3 = TextUtils.isEmpty(var2);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 8]
        }
        int var7 = Integer.parseInt(var2);
        if (var7 < 0) {
            // jump to target [offset 24]
        }
        if (var7 > 4095) {
            // jump to target [offset 20]
        }
        char var14 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(4095);
        StringBuilder var15 = new StringBuilder("1").append(var14);
        char var16 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(var7);
        StringBuilder var17 = new StringBuilder("1").append(var16);
        StringBuilder var18 = new StringBuilder("1").append("00");
        int var19 = this.e();
        if (var19 < 0) {
            // jump to target [offset 12]
        }
        if (var19 > 63) {
            // jump to target [offset 10]
        }
        char var26 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(var19);
        StringBuilder var27 = new StringBuilder("1").append(var26);
        StringBuilder var28 = new StringBuilder("1").append("0");
        Object var29 = this.a.get("gdprApplies");
        boolean var30 = "1".equals(var29);
        if (1 == var30) {
            // jump to target [offset 4]
        }
        Object var34 = this.a.get("EnableAdvertiserConsentMode");
        boolean var35 = "1".equals(var34);
        if (var35 == null || var35 == 0) {
            // jump to target [offset 4]
        }
        char var39 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt("1");
        StringBuilder var40 = new StringBuilder("1").append(var39);
        String var41 = new StringBuilder("1").toString();
        return var41;
    }

    public final Bundle d() {
        Object var1 = this.a.get("GoogleConsent");
        boolean var2 = "1".equals(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 4]
        }
        int var6 = this.e();
        if (var6 < 0) {
            // jump to target [offset 105]
        }
        Object var10 = this.a.get("PurposeConsents");
        boolean var11 = TextUtils.isEmpty(var10);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 91]
        }
        new Bundle();
        int var16 = var10.length();
        if (var16 <= 0) {
            // jump to target [offset 16]
        }
        char var20 = var10.charAt(0);
        if (var20 != 49) {
            // jump to target [offset 4]
        }
        new Bundle().putString("ad_storage", "denied");
        int var25 = var10.length();
        if (var25 <= 3) {
            // jump to target [offset 23]
        }
        char var29 = var10.charAt(2);
        if (var29 != 49) {
            // jump to target [offset 10]
        }
        char var33 = var10.charAt(3);
        if (var33 != 49) {
            // jump to target [offset 4]
        }
        new Bundle().putString("ad_personalization", "denied");
        int var38 = var10.length();
        if (var38 <= 6) {
            // jump to target [offset 23]
        }
        if (var6 < 4) {
            // jump to target [offset 20]
        }
        char var45 = var10.charAt(0);
        if (var45 != 49) {
            // jump to target [offset 9]
        }
        char var49 = var10.charAt(6);
        if (var49 != 49) {
            // jump to target [offset 3]
        }
        new Bundle().putString("ad_user_data", "granted");
        return new Bundle();
        return Bundle.EMPTY;
    }

    public final int e() {
        Object var1 = this.a.get("PolicyVersion");
        boolean var2 = TextUtils.isEmpty(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 7]
        }
        int var6 = Integer.parseInt(var1);
        return var6;
        return -1;
    }

    public final boolean equals(Object p0) {
        if ((p0 instanceof y7) != null && (p0 instanceof y7) != 0) {
            // jump to target [offset 4]
        }
        return 0;
        String var5 = this.a();
        String var6 = 0.a();
        boolean var7 = var5.equalsIgnoreCase(var6);
        return var7;
    }

    public final int hashCode() {
        String var1 = this.a();
        int var2 = var1.hashCode();
        return var2;
    }

    public final String toString() {
        String var1 = this.a();
        return var1;
    }
}
