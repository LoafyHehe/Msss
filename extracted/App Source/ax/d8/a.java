// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d8.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d8;

import com.box.androidsdk.content.utils.FastDateFormat;
import java.util.Date;
import java.util.TimeZone;

public final class a {

    private static final ThreadLocal a;
    private static final FastDateFormat b;
    private static ConcurrentHashMap c;

    static {
        new a$a();
        a.a = new a$a();
        FastDateFormat var3 = FastDateFormat.f("yyyy-MM-dd'T'HH:mm:ssZ");
        a.b = var3;
        new ConcurrentHashMap(10);
        a.c = new ConcurrentHashMap(10);
        return;
    }

    public static String a(Date p0) {
        String var1 = a.b.b(p0);
        String var2 = var1.substring(0, 22);
        new StringBuilder(var2);
        StringBuilder var4 = new StringBuilder(var2).append(":");
        String var5 = var1.substring(22);
        StringBuilder var6 = new StringBuilder(var2).append(var5);
        String var7 = new StringBuilder(var2).toString();
        return var7;
    }

    private static TimeZone b(String p0) {
        Object var1 = a.c.get(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return var1;
        boolean var6 = p0.equals("Z");
        if (var6 == null || var6 == 0) {
            // jump to target [offset 14]
        }
        TimeZone var10 = DesugarTimeZone.getTimeZone("UTC");
        Object var11 = a.c.put(p0, var10);
        return var10;
        char var13 = p0.charAt(0);
        if (var13 != 43) {
            // jump to target [offset 3]
        }
        String var17 = p0.substring(1, 3);
        int var18 = Integer.parseInt(var17);
        String var19 = p0.substring(4);
        int var20 = Integer.parseInt(var19);
        if (var18 >= 0) {
            // jump to target [offset 6]
        }
        new SimpleTimeZone(3600000, p0);
        Object var25 = a.c.put(p0, new SimpleTimeZone(3600000, p0));
        return new SimpleTimeZone(3600000, p0);
    }

    public static Date c(String p0) {
        String var1 = p0.substring(0, 4);
        int var2 = Integer.parseInt(var1);
        String var3 = p0.substring(5, 7);
        int var4 = Integer.parseInt(var3);
        String var5 = p0.substring(8, 10);
        int var6 = Integer.parseInt(var5);
        String var7 = p0.substring(11, 13);
        int var8 = Integer.parseInt(var7);
        String var9 = p0.substring(14, 16);
        int var10 = Integer.parseInt(var9);
        String var11 = p0.substring(17, 19);
        int var12 = Integer.parseInt(var11);
        String var13 = p0.substring(19);
        TimeZone var14 = a.b(var13);
        Calendar var15 = Calendar.getInstance(var14);
        var15.set(14, 0);
        var15.set(var2, r4, var6, var8, var10, var12);
        Date var18 = var15.getTime();
        return var18;
    }
}
