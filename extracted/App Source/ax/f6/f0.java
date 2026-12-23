// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f6.f0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f6;

import ax.e5.d;
import ax.i5.f;

public final class f0 extends d {

    public final String b() {
        return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count";
    }

    public final void d(f p0, Object p1) {
        if (p1.a != null && p1.a != 0) {
            // jump to target [offset 6]
        }
        p0.j0(1);
        p0.u(1, p1.a);
        int var6 = s0.k(p1.b);
        p0.L(2, r4, r5);
        if (p1.c != null && p1.c != 0) {
            // jump to target [offset 6]
        }
        p0.j0(3);
        p0.u(3, p1.c);
        if (p1.d != null && p1.d != 0) {
            // jump to target [offset 6]
        }
        p0.j0(4);
        p0.u(4, p1.d);
        byte[] var18 = b.b(p1.e);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 6]
        }
        p0.j0(5);
        p0.P(5, var18);
        byte[] var24 = b.b(p1.f);
        if (var24 != null && var24 != 0) {
            // jump to target [offset 6]
        }
        p0.j0(6);
        p0.P(6, var24);
        p0.L(7, p1.g, r9);
        p0.L(8, p1.h, r9);
        p0.L(9, p1.i, r9);
        p0.L(10, p1.i, r9);
        Class var34 = p1.l.getClass();
        int var35 = p1.l.ordinal();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 12]
        }
        if (var35 != 1) {
            // jump to target [offset 4]
        }
        new RuntimeException();
        throw new RuntimeException();
        new RuntimeException().L(11, r10, r11);
        new RuntimeException().L(12, p1.m, r10);
        new RuntimeException().L(13, p1.n, r10);
        new RuntimeException().L(14, p1.o, r10);
        new RuntimeException().L(15, p1.p, r10);
        new RuntimeException().L(16, r10, r11);
        Class var50 = p1.r.getClass();
        int var51 = p1.r.ordinal();
        if (var51 == null || var51 == 0) {
            // jump to target [offset 12]
        }
        if (var51 != 1) {
            // jump to target [offset 4]
        }
        new RuntimeException();
        throw new RuntimeException();
        new RuntimeException().L(17, r10, r11);
        new RuntimeException().L(18, 17, r10);
        new RuntimeException().L(19, 17, r10);
        if (p1.j == null || p1.j == 0) {
            // jump to target [offset 188]
        }
        Class var66 = p1.j.a.getClass();
        int var67 = p1.j.a.ordinal();
        if (var67 == null || var67 == 0) {
            // jump to target [offset 36]
        }
        if (var67 == 1) {
            // jump to target [offset 35]
        }
        if (var67 == 2) {
            // jump to target [offset 30]
        }
        if (var67 == 3) {
            // jump to target [offset 26]
        }
        if (var67 == 4) {
            // jump to target [offset 22]
        }
        if (Build$VERSION.SDK_INT < 30) {
            // jump to target [offset 8]
        }
        if (p1.j.a != h.o0) {
            // jump to target [offset 4]
        }
        e.h("Could not convert ", p1.j.a, " to int");
        return;
        "Could not convert ".L(20, h.o0, 0);
        "Could not convert ".L(21, " to int".b, 0);
        "Could not convert ".L(22, " to int".c, 0);
        "Could not convert ".L(23, " to int".d, 0);
        "Could not convert ".L(24, " to int".e, 0);
        "Could not convert ".L(25, " to int".f, 0);
        "Could not convert ".L(26, " to int".g, 0);
        Class var98 = " to int".h.getClass();
        boolean var99 = " to int".h.isEmpty();
        if (var99 == null || var99 == 0) {
            // jump to target [offset 7]
        }
        new ByteArrayOutputStream();
        new ObjectOutputStream(new ByteArrayOutputStream());
        int var105 = new byte[0].size();
        new ObjectOutputStream(new ByteArrayOutputStream()).writeInt(var105);
        Iterator var107 = new byte[0].iterator();
        boolean var108 = var107.hasNext();
        if (var108 == null || var108 == 0) {
            // jump to target [offset 26]
        }
        Object var112 = var107.next();
        String var113 = var112.a.toString();
        new ObjectOutputStream(new ByteArrayOutputStream()).writeUTF(var113);
        new ObjectOutputStream(new ByteArrayOutputStream()).writeBoolean(var112.b);
        new ObjectOutputStream(new ByteArrayOutputStream()).close();
        new ByteArrayOutputStream().close();
        byte[] var118 = new ByteArrayOutputStream().toByteArray();
        Class var119 = var118.getClass();
        "Could not convert ".P(new ByteArrayOutputStream(), var118);
        // ... (22 additional opcodes)
    }
}
