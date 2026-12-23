// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.db.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.db;

import java.nio.ByteBuffer;

public class i extends a {

    private int g;
    private int h;
    private int i;
    private short j;

    public i() {
        new a(0, a$a.X, 0, 10);
        return;
    }

    public void d(ByteBuffer p0) {
        super.d(p0);
        ByteBuffer var2 = p0.order(ByteOrder.BIG_ENDIAN);
        ByteBuffer var3 = p0.put(42);
        ByteBuffer var4 = p0.put(0);
        ByteBuffer var5 = p0.putInt(this.g);
        ByteBuffer var6 = p0.put(0);
        ByteBuffer var7 = p0.putShort(this.j);
        return;
    }

    public void e(int p0, int p1, int p2) {
        this.b = p1;
        this.g = p0;
        this.h = p1;
        this.i = p2;
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        this.j = p0;
        return;
        g.l("transfer bytes is not a multiple of block size");
        return;
    }

    public String toString() {
        new StringBuilder("ScsiWrite10 [blockAddress=");
        StringBuilder var2 = new StringBuilder("ScsiWrite10 [blockAddress=").append(this.g);
        StringBuilder var3 = new StringBuilder("ScsiWrite10 [blockAddress=").append(", transferBytes=");
        StringBuilder var4 = new StringBuilder("ScsiWrite10 [blockAddress=").append(this.h);
        StringBuilder var5 = new StringBuilder("ScsiWrite10 [blockAddress=").append(", blockSize=");
        StringBuilder var6 = new StringBuilder("ScsiWrite10 [blockAddress=").append(this.i);
        StringBuilder var7 = new StringBuilder("ScsiWrite10 [blockAddress=").append(", transferBlocks=");
        StringBuilder var8 = new StringBuilder("ScsiWrite10 [blockAddress=").append(this.j);
        StringBuilder var9 = new StringBuilder("ScsiWrite10 [blockAddress=").append(", getdCbwDataTransferLength()=");
        int var10 = this.b();
        StringBuilder var11 = new StringBuilder("ScsiWrite10 [blockAddress=").append(var10);
        StringBuilder var12 = new StringBuilder("ScsiWrite10 [blockAddress=").append("]");
        String var13 = new StringBuilder("ScsiWrite10 [blockAddress=").toString();
        return var13;
    }
}
