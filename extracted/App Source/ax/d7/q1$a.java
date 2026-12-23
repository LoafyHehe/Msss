// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.q1$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import ax.n.e;

class q1$a implements Runnable {

    final e X;
    final int Y;
    private boolean q;

    public q1$a(e p0, int p1) {
        this.X = p0;
        this.Y = p1;
        new Object();
        return;
    }

    public void run() {
        if (this.q != null && this.q != 0) {
            // jump to target [offset 33]
        }
        boolean var4 = this.X.isFinishing();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 25]
        }
        boolean var8 = this.X.isDestroyed();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        this.q = 1;
        Toast var13 = Toast.makeText(this.X, this.Y, 1);
        var13.show();
        return;
    }
}
