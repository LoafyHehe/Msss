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
        super();
        HashMap var1 = new HashMap();
        this.a = var1;
        var1.putAll(p0);
        return;
    }

    public final String a() {
        StringBuilder var1 = new StringBuilder();
        int var2 = a8.a.size();
        if (0 < var2) {
            Object var3 = a8.a.get(0);
            boolean var4 = this.a.containsKey(var3);
            if (!var4) {
            } else {
                int var5 = var1.length();
                if (var5 > 0) {
                    var1.append(";");
                }
                var1.append(var3);
                var1.append("=");
                Object var6 = this.a.get(var3);
                var1.append(var6);
            }
            continue;
        }
        String var7 = var1.toString();
        return var7;
    }

    public final Bundle b() {
        Object var1 = a1.a1.a(null);
        boolean var2 = var1.booleanValue();
        if (var2) {
            Object var3 = this.a.get("gdprApplies");
            boolean var4 = "1".equals(var3);
            if (!var4) { break; }
            Object var5 = this.a.get("EnableAdvertiserConsentMode");
            boolean var6 = "1".equals(var5);
            if (!var6) { break; }
        } else {
            Object var7 = this.a.get("GoogleConsent");
            boolean var8 = "1".equals(var7);
            if (!var8) { break; }
            Object var9 = this.a.get("gdprApplies");
            boolean var10 = "1".equals(var9);
            if (!var10) { break; }
            Object var11 = this.a.get("EnableAdvertiserConsentMode");
            boolean var12 = "1".equals(var11);
            if (!var12) { break; }
        }
        Object var13 = a1.a1.a(null);
        boolean var14 = var13.booleanValue();
        if (var14) {
            Object var15 = this.a.get("Version");
            if (var15 == null) {
                Bundle var16 = this.d();
                return var16;
            }
            int var17 = this.e();
            if (var17 < 0) {
            } else {
                Bundle var18 = new Bundle();
                Object var19 = this.a.get("AuthorizePurpose1");
                boolean var20 = Objects.equals(var19, "1");
                if (1 != var20) {
                } else {
                }
                var18.putString("ad_storage", "granted");
                Object var21 = this.a.get("AuthorizePurpose3");
                boolean var22 = Objects.equals(var21, "1");
                if (var22) {
                    Object var23 = this.a.get("AuthorizePurpose4");
                    boolean var24 = Objects.equals(var23, "1");
                    if (var24) {
                    } else {
                    }
                }
                var18.putString("ad_personalization", "denied");
                int var25 = this.e();
                if (var25 >= 4) {
                    Object var26 = this.a.get("AuthorizePurpose1");
                    boolean var27 = Objects.equals(var26, "1");
                    if (var27) {
                        Object var28 = this.a.get("AuthorizePurpose7");
                        boolean var29 = Objects.equals(var28, "1");
                        if (var29) {
                        } else {
                        }
                    }
                    var18.putString("ad_user_data", "denied");
                }
                return var18;
                Bundle var30 = this.d();
                return var30;
            }
        }
        return Bundle.EMPTY;
    }

    public final String c() {
        StringBuilder var1 = new StringBuilder("1");
        Object var2 = this.a.get("CmpSdkID");
        boolean var3 = TextUtils.isEmpty(var2);
        if (!var3) {
            int var4 = Integer.parseInt(var2);
        }
        if (-1 >= 0) {
            if (-1 <= 4095) {
                char var5 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt((4095 >> -1));
                var1.append(var5);
                char var6 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt((-1 & 63));
                var1.append(var6);
            } else {
                var1.append("00");
            }
        }
        int var7 = this.e();
        if (var7 >= 0) {
            if (var7 <= 63) {
                char var8 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(var7);
                var1.append(var8);
            } else {
                var1.append("0");
            }
        }
        Object var9 = this.a.get("gdprApplies");
        boolean var10 = "1".equals(var9);
        if (1 != var10) {
        } else {
        }
        Object var11 = this.a.get("EnableAdvertiserConsentMode");
        boolean var12 = "1".equals(var11);
        if (var12) {
        }
        char var13 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt((("1" | 2) | 2));
        var1.append(var13);
        String var14 = var1.toString();
        return var14;
    }

    public final Bundle d() {
        Object var1 = this.a.get("GoogleConsent");
        boolean var2 = "1".equals(var1);
        if (!var2) {
        } else {
            int var3 = this.e();
            if (var3 >= 0) {
                Object var4 = this.a.get("PurposeConsents");
                boolean var5 = TextUtils.isEmpty(var4);
                if (!var5) {
                    Bundle var6 = new Bundle();
                    int var7 = var4.length();
                    if (var7 > 0) {
                        char var8 = var4.charAt(0);
                        if (var8 == 49) {
                        } else {
                        }
                        var6.putString("ad_storage", "denied");
                    }
                    int var9 = var4.length();
                    if (var9 > 3) {
                        char var10 = var4.charAt(2);
                        if (var10 == 49) {
                            char var11 = var4.charAt(3);
                            if (var11 == 49) {
                            } else {
                            }
                        }
                        var6.putString("ad_personalization", "denied");
                    }
                    int var12 = var4.length();
                    if (var12 > 6) {
                        if (var3 >= 4) {
                            char var13 = var4.charAt(0);
                            if (var13 == 49) {
                                char var14 = var4.charAt(6);
                                if (var14 != 49) { break; }
                            }
                            var6.putString("ad_user_data", "granted");
                        }
                    }
                    return var6;
                }
            }
        }
        return Bundle.EMPTY;
    }

    public final int e() {
        Object var1 = this.a.get("PolicyVersion");
        boolean var2 = TextUtils.isEmpty(var1);
        if (!var2) {
            int var3 = Integer.parseInt(var1);
            return var3;
        }
        return -1;
    }

    public final boolean equals(Object p0) {
        if (!(p0 instanceof y7)) {
            return false;
        }
        String var1 = this.a();
        String var2 = p0.a();
        boolean var3 = var1.equalsIgnoreCase(var2);
        return var3;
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
