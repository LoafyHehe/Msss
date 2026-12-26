// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.activity.ComponentActivity$1$2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.activity;

class ComponentActivity$1$2 implements Runnable {

    final ComponentActivity$1 this$1;
    final IntentSender$SendIntentException val$e;
    final int val$requestCode;

    ComponentActivity$1$2(ComponentActivity$1 p0, int p1, IntentSender$SendIntentException p2) {
        this.this$1 = p0;
        this.val$requestCode = p1;
        this.val$e = p2;
        super();
        return;
    }

    public void run() {
        Intent var1 = new Intent();
        Intent var2 = var1.setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
        Intent var3 = var2.putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", this.val$e);
        boolean var4 = this.this$1.dispatchResult(this.val$requestCode, 0, var3);
        return;
    }
}
