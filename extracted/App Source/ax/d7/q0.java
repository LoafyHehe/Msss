// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.q0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

public final class q0 implements Runnable {

    public final Object X;
    public final byte q;

    public q0(Object p0, byte p1) {
        this.q = p1;
        this.X = p0;
        new Object();
        return;
    }

    public final void run() {
        this.X.n();
        return;
        TextEditorActivity.I(this.X);
        return;
        o.a(this.X);
        return;
        ComponentActivity.access$onBackPressed$s1027565324(this.X);
        String var8 = this.q.getMessage();
        boolean var9 = j.a(var8, "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference");
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        throw this.q;
        String var14 = this.q.getMessage();
        boolean var15 = j.a(var14, "Can not perform this action after onSaveInstanceState");
        if (var15 == null || var15 == 0) {
            // jump to target [offset 3]
        }
        return;
        throw this.q;
        var15.A();
        return;
        e.a(var15);
        return;
        q1.L(var15);
        return;
    }
}
