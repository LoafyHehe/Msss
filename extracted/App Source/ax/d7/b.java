// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import java.io.File;
import java.io.Reader;
import java.io.Writer;
import java.util.List;

public final class b {

    private static void a(String p0) {
        int var1 = p0.indexOf(10);
        if (var1 < 0) {
            int var2 = p0.indexOf(13);
            if (var2 < 0) {
                return;
            }
        }
        e.g("Invalid playlist line");
        return;
    }

    public static List b(Reader p0, File p1, x$a p2) {
        BufferedReader var1 = new BufferedReader(p0);
        ArrayList var2 = new ArrayList();
        String var3 = var1.readLine();
        if (var3 != null) {
            if (1 != 0) {
                boolean var4 = var3.startsWith("﻿");
                if (var4) {
                    String var5 = var3.substring(1);
                }
            }
            boolean var6 = var5.startsWith("#EXTINF:");
            if (var6) {
                int var7 = var5.indexOf(44);
                if (var7 >= 0) {
                    String var8 = var5.substring((0 + var7));
                    String var9 = var5.substring(8, var7);
                    double var10 = Double.parseDouble(var9);
                    boolean var11 = Double.isNaN(var10, r9);
                    if (!var11) {
                        boolean var12 = Double.isInfinite(var10, r9);
                        if (!var12) {
                            if (var12 < 0) {
                            } else {
                                long var13 = Math.round((var10 * 4652007308841189376L), r9);
                            }
                        }
                    }
                }
                continue;
            }
            boolean var14 = var5.startsWith("#FM-CONNECTION:");
            if (var14) {
                String var15 = var5.substring(15);
                continue;
            }
            boolean var16 = var5.startsWith("#FM-MODIFIED:");
            if (var16) {
                String var17 = var5.substring(13);
                long var18 = Long.parseLong(var17);
                continue;
                continue;
            }
            boolean var19 = var5.isEmpty();
            if (var19) { continue; }
            boolean var20 = var5.startsWith("#");
            if (var20) { continue; }
            if (0 == 0) {
            } else {
                continue;
            }
            x var21 = x.a(p1, p2, var5, var5, -1L, r13, 0, -1L, r16);
            if (var21 != null) {
                boolean var22 = var2.add(var21);
            }
            continue;
        }
        return var2;
    }

    public static b$b c(Reader p0) {
        BufferedReader var1 = new BufferedReader(p0);
        String var2 = var1.readLine();
        if (var2 != null) {
            boolean var3 = var2.startsWith("﻿");
            if (var3) {
                String var4 = var2.substring(1);
            }
            boolean var5 = "#FM-PLAYLIST".equals(var4);
            if (var5) {
                continue;
            }
            boolean var6 = var4.startsWith("#FM-PLAYLIST:");
            if (var6) {
                String var7 = var4.substring(13);
                boolean var8 = var7.isEmpty();
                if (var8) {
                } else {
                }
                continue;
            }
            boolean var9 = var4.startsWith("#PLAYLIST:");
            if (var9) {
                String var10 = var4.substring(10);
                continue;
            }
            boolean var11 = var4.startsWith("#EXTINF:");
            if (!var11) {
                boolean var12 = var4.isEmpty();
                if (var12) { continue; }
                boolean var13 = var4.startsWith("#");
                if (var13) { continue; }
            }
        }
        b$b var14 = new b$b(null, null, false, null);
        return var14;
    }

    public static String d(File p0, File p1) {
        String var1 = p0.getCanonicalPath();
        String var2 = p1.getCanonicalPath();
        boolean var3 = var1.endsWith(File.separator);
        if (var3) {
        } else {
            String var4 = e.a(var1, File.separator);
        }
        boolean var5 = var2.startsWith(var4);
        if (!var5) {
            return null;
        }
        int var6 = var4.length();
        String var7 = var2.substring(var6);
        boolean var8 = var7.isEmpty();
        if (var8) {
            return null;
        }
        int var9 = var7.indexOf(47);
        int var10 = var7.indexOf(58);
        boolean var11 = var7.startsWith("#");
        if (!var11) {
            if (var10 >= 0) {
                if (var9 < 0) { break; }
                if (var10 < var9) {
                } else {
                    return var7;
                }
            }
        }
        String var12 = "./".concat(var7);
        return var12;
    }

    private static String e(String p0) {
        if (p0 == null) {
            return "";
        }
        String var1 = p0.replace(13, 32);
        String var2 = var1.replace(10, 32);
        return var2;
    }

    public static void f(Writer p0, List p1, b$b p2, File p3) {
        p0.write("#EXTM3U\n");
        if (p2 != null) {
            if (p2.a != null) {
                StringBuilder var1 = new StringBuilder("#PLAYLIST:");
                String var2 = b.e(p2.a);
                var1.append(var2);
                var1.append("\n");
                String var3 = var1.toString();
                p0.write(var3);
            }
        }
        p0.write("#FM-PLAYLIST");
        if (p2 != null) {
            if (p2.b != null) {
                boolean var4 = p2.b.isEmpty();
                if (!var4) {
                    b.a(p2.b);
                    StringBuilder var5 = new StringBuilder(":");
                    var5.append(p2.b);
                    String var6 = var5.toString();
                    p0.write(var6);
                }
            }
        }
        p0.write("\n");
        Iterator var7 = p1.iterator();
        boolean var8 = var7.hasNext();
        if (var8) {
            Object var9 = var7.next();
            String var10 = var9.f.toString();
            b.a(var10);
            i var11 = var9.f.c();
            boolean var12 = i.b0(var11);
            if (var12) {
                String var13 = var9.f.f();
                if (var13 != null) {
                    boolean var14 = var13.startsWith("/");
                    if (var14) {
                        if (p3 == null) { break; }
                        File var15 = new File(var13);
                        String var16 = b.d(p3, var15);
                        if (var16 == null) { break; }
                    } else {
                        e.g("Invalid playlist path");
                        return;
                    }
                }
            }
            b.a(var10);
            StringBuilder var17 = new StringBuilder("#EXTINF:");
            if (r7 < 0) {
                String var18 = Long.toString(-1L, r4);
            } else {
                String var19 = Double.toString((var9.c / 4652007308841189376L), r4);
            }
            var17.append(var19);
            var17.append(",");
            String var20 = b.e(var9.b);
            var17.append(var20);
            var17.append("\n");
            String var21 = var17.toString();
            p0.write(var21);
            if (var9.d != null) {
                b.a(var9.d);
                StringBuilder var22 = new StringBuilder("#FM-CONNECTION:");
                var22.append(var9.d);
                var22.append("\n");
                String var23 = var22.toString();
                p0.write(var23);
            }
            if (var23 >= 0) {
                StringBuilder var24 = new StringBuilder("#FM-MODIFIED:");
                var24.append(var9.e, r4);
                var24.append("\n");
                String var25 = var24.toString();
                p0.write(var25);
            }
            StringBuilder var26 = new StringBuilder();
            var26.append(var10);
            var26.append("\n");
            String var27 = var26.toString();
            p0.write(var27);
            continue;
        }
        return;
    }
}
