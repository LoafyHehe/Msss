// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.xc.h3;
import ax.xc.m3;
import java.math.BigDecimal;

public abstract class c {

    public final String a;
    public final int b;
    public Boolean c;
    public Boolean d;
    public Long e;
    public Long f;

    public c(String p0, int p1) {
        super();
        this.a = p0;
        this.b = p1;
        return;
    }

    public static Boolean d(Boolean p0, boolean p1) {
        if (p0 == null) {
            return null;
        }
        boolean var1 = p0.booleanValue();
        if (var1 != p1) {
        } else {
        }
        Boolean var2 = Boolean.valueOf(false);
        return var2;
    }

    public static Boolean e(String p0, m3 p1, w1 p2) {
        k.g(p1);
        if (p0 == null) {
        } else {
            boolean var1 = p1.q();
            if (var1) {
                int var2 = p1.y();
                if (var2 != 1) {
                    int var3 = p1.y();
                    if (var3 == 7) {
                        int var4 = p1.w();
                        if (var4 == 0) { break; }
                    } else {
                        boolean var5 = p1.r();
                        if (!var5) {
                        } else {
                            int var6 = p1.y();
                            boolean var7 = p1.u();
                            if (!var7) {
                                if (var6 == 2) { break; }
                                if (var6 != 7) { break; }
                                String var8 = p1.s();
                                String var9 = var8.toUpperCase(Locale.ENGLISH);
                            } else {
                                String var10 = p1.s();
                            }
                            int var11 = p1.w();
                            if (var11 == 0) {
                            } else {
                                m9 var12 = p1.v();
                                if (var7) { break; }
                                int var13 = var12.size();
                                ArrayList var14 = new ArrayList(var13);
                                Iterator var15 = var12.iterator();
                                boolean var16 = var15.hasNext();
                                if (!var16) { break; }
                                Object var17 = var15.next();
                                String var18 = var17.toUpperCase(Locale.ENGLISH);
                                boolean var19 = var14.add(var18);
                                continue;
                                List var20 = DesugarCollections.unmodifiableList(var14);
                            }
                            if (var6 == 2) {
                            } else {
                            }
                            if (var6 == 7) {
                                if (var20 == null) { break; }
                                boolean var21 = var20.isEmpty();
                                if (var21) { break; }
                            } else {
                                if (var10 != null) { break; }
                            }
                            if (!var7) {
                                if (var6 == 2) { break; }
                                String var22 = p0.toUpperCase(Locale.ENGLISH);
                            }
                            switch ((var6 + var6)) { /* cases omitted */ }
                            if (var20 == null) {
                            } else {
                                boolean var23 = var20.contains(var22);
                                Boolean var24 = Boolean.valueOf(var23);
                                return var24;
                                boolean var25 = var24.equals(var10);
                                Boolean var26 = Boolean.valueOf(var25);
                                return var26;
                                boolean var27 = var26.contains(var10);
                                Boolean var28 = Boolean.valueOf(var27);
                                return var28;
                                boolean var29 = var28.endsWith(var10);
                                Boolean var30 = Boolean.valueOf(var29);
                                return var30;
                                boolean var31 = var30.startsWith(var10);
                                Boolean var32 = Boolean.valueOf(var31);
                                return var32;
                                if (0 != 0) { break; }
                                if (1 == var7) { break; }
                                Pattern var33 = Pattern.compile(null, 0);
                                Matcher var34 = var33.matcher(var32);
                                boolean var35 = var34.matches();
                                Boolean var36 = Boolean.valueOf(var35);
                                return var36;
                                if (p2 == null) { break; }
                                p2.r0.b(null, "Invalid regular expression in REGEXP audience filter. expression");
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static Boolean f(BigDecimal p0, h3 p1, double p2) {
        k.g(p1);
        boolean var1 = p1.q();
        if (var1) {
            int var2 = p1.A();
            if (var2 == 1) {
            } else {
                int var3 = p1.A();
                if (var3 == 5) {
                    boolean var4 = p1.v();
                    if (!var4) { break; }
                    boolean var5 = p1.x();
                    if (!var5) { break; }
                } else {
                    boolean var6 = p1.t();
                    if (!var6) {
                    } else {
                        int var7 = p1.A();
                        int var8 = p1.A();
                        if (var8 == 5) {
                            String var9 = p1.w();
                            boolean var10 = e9.J(var9);
                            if (!var10) { break; }
                            String var11 = p1.y();
                            boolean var12 = e9.J(var11);
                            if (!var12) {
                            } else {
                                String var13 = p1.w();
                                BigDecimal var14 = new BigDecimal(var13);
                                String var15 = p1.y();
                                BigDecimal var16 = new BigDecimal(var15);
                                String var17 = p1.u();
                                boolean var18 = e9.J(var17);
                                if (var18) { break; }
                                String var19 = p1.u();
                                BigDecimal var20 = new BigDecimal(var19);
                                if (var7 != 5) { break; }
                                if (0 == 0) { break; }
                                if (var20 != null) { break; }
                                if ((var7 + var7) == 1) { break; }
                                if ((var7 + var7) == 2) { break; }
                                if ((var7 + var7) == 3) { break; }
                                if ((var7 + var7) == 4) { break; }
                                if (0 == 0) { break; }
                                int var21 = p0.compareTo(null);
                                if (var21 < 0) { break; }
                                int var22 = p0.compareTo(null);
                                if (var22 > 0) { break; }
                                Boolean var23 = Boolean.valueOf(false);
                                return var23;
                                if (var20 != null) { break; }
                                if (0 == 0) { break; }
                                BigDecimal var24 = new BigDecimal(p2, r11);
                                BigDecimal var25 = new BigDecimal(2);
                                BigDecimal var26 = var24.multiply(var25);
                                BigDecimal var27 = var20.subtract(var26);
                                int var28 = p0.compareTo(var27);
                                if (var28 <= 0) { break; }
                                BigDecimal var29 = new BigDecimal(p2, r11);
                                BigDecimal var30 = new BigDecimal(2);
                                BigDecimal var31 = var29.multiply(var30);
                                BigDecimal var32 = var20.add(var31);
                                int var33 = p0.compareTo(var32);
                                if (var33 >= 0) { break; }
                                Boolean var34 = Boolean.valueOf(false);
                                return var34;
                                int var35 = p0.compareTo(var20);
                                if (var35 != 0) { break; }
                                Boolean var36 = Boolean.valueOf(false);
                                return var36;
                                if (var20 != null) { break; }
                                int var37 = p0.compareTo(var20);
                                if (var37 <= 0) { break; }
                                Boolean var38 = Boolean.valueOf(false);
                                return var38;
                                if (var20 != null) { break; }
                                int var39 = p0.compareTo(var20);
                                if (var39 >= 0) { break; }
                                Boolean var40 = Boolean.valueOf(false);
                                return var40;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public abstract int a();

    public boolean b() {
        return false;
    }

    public boolean c() {
        return false;
    }
}
