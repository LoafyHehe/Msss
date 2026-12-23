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
        if (var1 > 0) {
            if (p6 == 1) {
                if (p5 == 1) { break; }
            }
            p4[var1] = 50;
        }
        Object var2 = p2.getOrDefault(p0, v7.n0);
        if (var2 == v7.X) {
        } else {
            if (p0 == u7.X) {
                if (p7 == 1) {
                    boolean var3 = p3.contains(p8);
                    if (var3) {
                        if (var1 > 0) {
                            if (p4[var1] != 50) {
                                p4[var1] = 49;
                            }
                        }
                        return true;
                    }
                }
            }
            boolean var4 = p1.containsKey(p0);
            if (!var4) {
            } else {
                Object var5 = p1.get(p0);
                if (var5 == null) {
                    continue;
                }
                int var6 = var5.ordinal();
                if (var6 != 0) {
                    if (var6 != 1) {
                        if (var6 != 2) {
                            if (var6 != 3) {
                                continue;
                            }
                            Object var7 = p2.getOrDefault(p0, v7.n0);
                            if (var7 == v7.Y) {
                                boolean var8 = a8.e(p0, p4, p9, p11);
                                return var8;
                            }
                            boolean var9 = a8.f(p0, p4, p10, p12);
                            return var9;
                        }
                        Object var10 = p2.getOrDefault(p0, v7.n0);
                        if (var10 == v7.Z) {
                            boolean var11 = a8.f(p0, p4, p10, p12);
                            return var11;
                        }
                        boolean var12 = a8.e(p0, p4, p9, p11);
                        return var12;
                    }
                    Object var13 = p2.getOrDefault(p0, v7.n0);
                    if (var13 == v7.Y) {
                    } else {
                        boolean var14 = a8.f(p0, p4, p10, p12);
                        return var14;
                        Object var15 = p2.getOrDefault(p0, v7.n0);
                        if (var15 != v7.Z) { break; }
                        continue;
                    }
                }
            }
        }
        if (var1 > 0) {
            if (p4[var1] != 50) {
                p4[var1] = 51;
            }
        }
        return false;
        boolean var16 = a8.e(p0, p4, p9, p11);
        return var16;
    }

    public static final int c(u7 p0) {
        if (p0 == u7.X) {
            return 1;
        }
        if (p0 == u7.Z) {
            return 2;
        }
        if (p0 == u7.n0) {
            return 3;
        }
        if (p0 == u7.o0) {
            return 4;
        }
        return -1;
    }

    public static final String d(u7 p0, String p1, String p2) {
        boolean var1 = TextUtils.isEmpty(p1);
        if (!var1) {
            int var2 = p1.length();
            int var3 = p0.a();
            if (var2 >= var3) {
                int var4 = p0.a();
                char var5 = p1.charAt((var4 + var4));
                String var6 = String.valueOf(var5);
            } else {
            }
        }
        boolean var7 = TextUtils.isEmpty(p2);
        if (!var7) {
            int var8 = p2.length();
            int var9 = p0.a();
            if (var8 >= var9) {
                int var10 = p0.a();
                char var11 = p2.charAt((var10 + var10));
                String var12 = String.valueOf(var11);
            }
        }
        String var13 = String.valueOf("0");
        String var14 = String.valueOf(var12);
        String var15 = var13.concat(var14);
        return var15;
    }

    public static final boolean e(u7 p0, char[] p1, String p2, boolean p3) {
        int var1 = a8.c(p0);
        if (!p3) {
        } else {
            int var2 = p2.length();
            int var3 = p0.a();
            if (var2 >= var3) { break; }
        }
        if (var1 > 0) {
            if (p1[var1] != 50) {
                p1[var1] = 48;
            }
        }
        return false;
        int var4 = p0.a();
        char var5 = p2.charAt((var4 + var4));
        if (var5 == 49) {
        }
        if (var1 > 0) {
            if (p1[var1] != 50) {
                if (var5 == 49) {
                } else {
                }
                p1[var1] = 54;
            }
        }
        return true;
    }

    public static final boolean f(u7 p0, char[] p1, String p2, boolean p3) {
        int var1 = a8.c(p0);
        if (!p3) {
        } else {
            int var2 = p2.length();
            int var3 = p0.a();
            if (var2 >= var3) { break; }
        }
        if (var1 > 0) {
            if (p1[var1] != 50) {
                p1[var1] = 48;
            }
        }
        return false;
        int var4 = p0.a();
        char var5 = p2.charAt((var4 + var4));
        if (var5 == 49) {
        }
        if (var1 > 0) {
            if (p1[var1] != 50) {
                if (var5 == 49) {
                } else {
                }
                p1[var1] = 55;
            }
        }
        return true;
    }
}
