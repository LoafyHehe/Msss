// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e4.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e4;

import ax.j2.s;
import java.util.List;

final class j {

    public static String a(s p0) {
        boolean var1 = z.s(p0.o);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        return "video/mp4";
        boolean var6 = z.o("video/mp4");
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        return "audio/mp4";
        boolean var11 = z.q("audio/mp4");
        if (var11 == null || var11 == 0) {
            // jump to target [offset 22]
        }
        boolean var15 = Objects.equals("audio/mp4", "image/heic");
        if (var15 == null || var15 == 0) {
            // jump to target [offset 5]
        }
        return "image/heif";
        boolean var20 = Objects.equals("image/heif", "image/avif");
        if (var20 == null || var20 == 0) {
            // jump to target [offset 3]
        }
        return "image/avif";
        return "application/mp4";
    }

    public static String b(List p0) {
        Iterator var1 = p0.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 58]
        }
        Object var6 = var1.next();
        boolean var7 = z.s(var6.a.g.o);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 5]
        }
        return "video/mp4";
        boolean var12 = z.o(var6.a.g.o);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 4]
        }
        boolean var16 = z.q(var6.a.g.o);
        if (var16 == null || var16 == 0) {
            // jump to target [offset -39]
        }
        boolean var20 = Objects.equals(var6.a.g.o, "image/heic");
        if (var20 == null || var20 == 0) {
            // jump to target [offset 5]
        }
        boolean var24 = Objects.equals(var6.a.g.o, "image/avif");
        if (var24 == null || var24 == 0) {
            // jump to target [offset -58]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 5]
        }
        return "audio/mp4";
        if ("image/avif" == null || "image/avif" == 0) {
            // jump to target [offset 3]
        }
        return "image/avif";
        return "application/mp4";
    }
}
