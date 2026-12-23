// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i;

public final class i implements Runnable {

    public final int X;
    public final IntentSender$SendIntentException Y;
    public final ComponentActivity$f q;

    public i(ComponentActivity$f p0, int p1, IntentSender$SendIntentException p2) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        new Object().Y = p2;
        return;
    }

    public final void run() {
        Class var1 = this.q.getClass();
        new Intent();
        Intent var3 = new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
        Intent var4 = var3.putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", this.Y);
        boolean var5 = this.q.a(this.X, 0, var4);
        return;
    }
}
