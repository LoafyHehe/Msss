// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ib.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ib;

import ax.gb.b;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

public class a implements b {

    private static Map b;
    private static final String c;
    private List a;

    static {
        new a$a();
        a.b = new a$a();
        String var3 = a.class.getSimpleName();
        a.c = var3;
        return;
    }

    private a() {
        new Object();
        new ArrayList();
        new Object().a = new ArrayList();
        return;
    }

    public static a b(ByteBuffer p0) {
        new a();
        ByteBuffer var2 = p0.order(ByteOrder.LITTLE_ENDIAN);
        int var3 = p0.limit();
        if (var3 < 512) {
            // jump to target [offset 132]
        }
        byte var7 = p0.get(510);
        if (var7 != 85) {
            // jump to target [offset 114]
        }
        byte var11 = p0.get(511);
        if (var11 == -86) {
            // jump to target [offset 3]
        }
        if (0 >= 4) {
            // jump to target [offset 98]
        }
        byte var18 = p0.get(0);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 3]
        }
        if (var18 == 5) {
            // jump to target [offset 74]
        }
        if (var18 != 15) {
            // jump to target [offset 3]
        }
        Integer var28 = Integer.valueOf(r5);
        Object var29 = a.b.get(var28);
        if (var29 != null && var29 != 0) {
            // jump to target [offset 26]
        }
        new StringBuilder("Unknown partition type");
        StringBuilder var34 = new StringBuilder("Unknown partition type").append(var18);
        String var35 = new StringBuilder("Unknown partition type").toString();
        int var36 = Log.d(a.c, var35);
        Integer var37 = Integer.valueOf(-1);
        int var38 = var37.intValue();
        int var39 = p0.getInt(new StringBuilder("Unknown partition type"));
        int var40 = p0.getInt(4);
        new c(var38, var39, var40);
        boolean var42 = new a().a.add(new c(var38, var39, var40));
        int var43 = Log.w(a.c, "extended partitions are currently unsupported!");
        return new a();
        int var45 = Log.i(a.c, "not a valid mbr partition table!");
        return "extended partitions are currently unsupported!";
        e.g("Size mismatch!");
        return "extended partitions are currently unsupported!";
    }

    public List a() {
        return this.a;
    }
}
