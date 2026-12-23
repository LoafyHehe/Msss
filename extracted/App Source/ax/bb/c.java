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
        this(p0, 0);
        return;
    }

    public c(a p0, int p1) {
        super();
        this.a = p0;
        int var1 = p0.b();
        this.c = var1;
        this.b = p1;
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
        if (Long.compare((p0 % ((long) this.c)), 0L) != 0) {
            ByteBuffer var1 = ByteBuffer.allocate(this.c);
            this.a.g(((p0 / ((long) this.c)) + ((long) this.b)), var1);
            Buffer var2 = var1.clear();
            Buffer var3 = var1.position(((int) (p0 % ((long) this.c))));
            int var4 = p1.remaining();
            int var5 = var1.remaining();
            int var6 = Math.min(var4, var5);
            int var7 = var1.position();
            Buffer var8 = var1.limit((var7 + var6));
            ByteBuffer var9 = p1.put(var1);
        }
        int var10 = p1.remaining();
        if (var10 > 0) {
            int var11 = p1.remaining();
            if ((var11 % this.c) != 0) {
                int var12 = p1.remaining();
                int var13 = p1.remaining();
                ByteBuffer var14 = ByteBuffer.allocate((var13 + (this.c - (var12 % this.c))));
                Buffer var15 = var14.limit((var13 + (this.c - (var12 % this.c))));
            }
            this.a.g((((p0 / ((long) this.c)) + ((long) this.b)) + 1L), p1);
            int var16 = p1.remaining();
            if ((var16 % this.c) != 0) {
                byte[] var17 = p1.array();
                byte[] var18 = p1.array();
                int var19 = p1.position();
                int var20 = p1.remaining();
                System.arraycopy(var17, 0, var18, var19, var20);
            }
            int var21 = p1.limit();
            Buffer var22 = p1.position(var21);
        }
        return;
    }

    public void j(long p0, ByteBuffer p1) {
        if (Long.compare((p0 % ((long) this.c)), 0L) != 0) {
            ByteBuffer var1 = ByteBuffer.allocate(this.c);
            this.a.g(((p0 / ((long) this.c)) + ((long) this.b)), var1);
            Buffer var2 = var1.clear();
            Buffer var3 = var1.position(((int) (p0 % ((long) this.c))));
            int var4 = var1.remaining();
            int var5 = p1.remaining();
            int var6 = Math.min(var4, var5);
            byte[] var7 = p1.array();
            int var8 = p1.position();
            ByteBuffer var9 = var1.put(var7, var8, var6);
            int var10 = p1.position();
            Buffer var11 = p1.position((var10 + var6));
            Buffer var12 = var1.clear();
            this.a.j(((p0 / ((long) this.c)) + ((long) this.b)), var1);
        }
        int var13 = p1.remaining();
        if (var13 > 0) {
            int var14 = p1.remaining();
            if ((var14 % this.c) != 0) {
                int var15 = p1.remaining();
                int var16 = p1.remaining();
                ByteBuffer var17 = ByteBuffer.allocate((var16 + (this.c - (var15 % this.c))));
                Buffer var18 = var17.limit((var16 + (this.c - (var15 % this.c))));
                byte[] var19 = p1.array();
                int var20 = p1.position();
                byte[] var21 = var17.array();
                int var22 = p1.remaining();
                System.arraycopy(var19, var20, var21, 0, var22);
                int var23 = p1.limit();
                Buffer var24 = p1.position(var23);
            }
            this.a.j((((p0 / ((long) this.c)) + ((long) this.b)) + 1L), var17);
        }
        return;
    }
}
