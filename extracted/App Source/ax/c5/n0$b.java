// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.n0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import androidx.recyclerview.widget.RecyclerView;

final class n0$b extends n0$c {

    private final RecyclerView a;

    public n0$b(RecyclerView p0) {
        new n0$c();
        new n0$c().a = p0;
        return;
    }

    public int a() {
        new Rect();
        boolean var2 = this.a.getGlobalVisibleRect(new Rect());
        int var3 = new Rect().height();
        return var3;
    }

    public void b(Runnable p0) {
        boolean var1 = this.a.removeCallbacks(p0);
        return;
    }

    public void c(Runnable p0) {
        this.a.postOnAnimation(p0);
        return;
    }

    public void d(int p0) {
        this.a.V(0, p0, 0);
        return;
    }
}
