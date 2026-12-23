// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bb.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bb;

import java.nio.ByteBuffer;

public class c implements a {

    private a a;
    private int b;
    private int c;

    public c(a p0) {
        new c(p0, 0);
        return;
    }

    public c(a p0, int p1) {
        new Object();
        new Object().a = p0;
        int var3 = p0.b();
        new Object().c = var3;
        new Object().b = p1;
        return;
    }

    public int b() {
        int var1 = this.a.b();
        return var1;
    }

    public void c() {
        this.a.c();
        return;
    }

    public void g(long p0, ByteBuffer p1) {
        if (r7 == null || r7 == 0) {
            // jump to target [offset 48]
        }
        ByteBuffer var4 = ByteBuffer.allocate(this.c);
        this.a.g(r1, r2, var4);
        Buffer var6 = var4.clear();
        Buffer var7 = var4.position(r10);
        int var8 = p1.remaining();
        int var9 = var4.remaining();
        int var10 = Math.min(var8, var9);
        int var11 = var4.position();
        Buffer var12 = var4.limit(var11);
        ByteBuffer var13 = p1.put(var4);
        int var14 = p1.remaining();
        if (var14 <= 0) {
            // jump to target [offset 74]
        }
        int var18 = p1.remaining();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 23]
        }
        int var22 = p1.remaining();
        int var23 = p1.remaining();
        ByteBuffer var24 = ByteBuffer.allocate(var23);
        Buffer var25 = var24.limit(var23);
        this.a.g(r1, r2, p1);
        int var27 = p1.remaining();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 22]
        }
        byte[] var31 = p1.array();
        byte[] var32 = p1.array();
        int var33 = p1.position();
        int var34 = p1.remaining();
        System.arraycopy(var31, 0, var32, var33, var34);
        int var36 = p1.limit();
        Buffer var37 = p1.position(var36);
        return;
    }

    public void j(long p0, ByteBuffer p1) {
        if (r7 == null || r7 == 0) {
            // jump to target [offset 64]
        }
        ByteBuffer var4 = ByteBuffer.allocate(this.c);
        this.a.g(r1, r2, var4);
        Buffer var6 = var4.clear();
        Buffer var7 = var4.position(r10);
        int var8 = var4.remaining();
        int var9 = p1.remaining();
        int var10 = Math.min(var8, var9);
        byte[] var11 = p1.array();
        int var12 = p1.position();
        ByteBuffer var13 = var4.put(var11, var12, var10);
        int var14 = p1.position();
        Buffer var15 = p1.position(var14);
        Buffer var16 = var4.clear();
        this.a.j(r1, r2, var4);
        int var18 = p1.remaining();
        if (var18 <= 0) {
            // jump to target [offset 64]
        }
        int var22 = p1.remaining();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 50]
        }
        int var26 = p1.remaining();
        int var27 = p1.remaining();
        ByteBuffer var28 = ByteBuffer.allocate(var27);
        Buffer var29 = var28.limit(var27);
        byte[] var30 = p1.array();
        int var31 = p1.position();
        byte[] var32 = var28.array();
        int var33 = p1.remaining();
        System.arraycopy(var30, var31, var32, 0, var33);
        int var35 = p1.limit();
        Buffer var36 = p1.position(var35);
        this.a.j(r1, r2, var28);
        return;
    }
}
