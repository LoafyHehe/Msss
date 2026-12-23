// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.z (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

import ax.j2.y;
import java.util.regex.Pattern;

public final class z {

    private static final Pattern c;
    public int a;
    public int b;

    static {
        Pattern var1 = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
        z.c = var1;
        return;
    }

    public z() {
        new Object();
        new Object().a = -1;
        new Object().b = -1;
        return;
    }

    private boolean b(String p0) {
        Matcher var1 = z.c.matcher(p0);
        boolean var2 = var1.find();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 43]
        }
        String var6 = var1.group(1);
        Object var7 = l0.i(var6);
        int var8 = Integer.parseInt(var7, 16);
        String var9 = var1.group(2);
        Object var10 = l0.i(var9);
        int var11 = Integer.parseInt(var10, 16);
        if (var8 > 0) {
            // jump to target [offset 4]
        }
        if (var11 <= 0) {
            // jump to target [offset 7]
        }
        this.a = var8;
        this.b = var11;
        return 1;
        return 0;
    }

    public boolean a() {
        if (this.a == -1) {
            // jump to target [offset 8]
        }
        if (this.b == -1) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean c(y p0) {
        int var1 = p0.e();
        if (0 >= var1) {
            // jump to target [offset 68]
        }
        y$a var5 = p0.d(0);
        if ((var5 instanceof e) == null || (var5 instanceof e) == 0) {
            // jump to target [offset 21]
        }
        boolean var9 = "iTunSMPB".equals(var5.c);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 44]
        }
        boolean var13 = this.b(var5.d);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 36]
        }
        return 1;
        if ((var13 instanceof j) == null || (var13 instanceof j) == 0) {
            // jump to target [offset 31]
        }
        boolean var21 = "com.apple.iTunes".equals(var13.b);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 19]
        }
        boolean var25 = "iTunSMPB".equals(var13.c);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 11]
        }
        boolean var29 = this.b(var13.d);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }
}
