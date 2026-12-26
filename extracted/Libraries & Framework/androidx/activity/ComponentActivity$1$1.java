// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.activity.ComponentActivity$1$1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.activity;

class ComponentActivity$1$1 implements Runnable {

    final ComponentActivity$1 this$1;
    final int val$requestCode;
    final ActivityResultContract$SynchronousResult val$synchronousResult;

    ComponentActivity$1$1(ComponentActivity$1 p0, int p1, ActivityResultContract$SynchronousResult p2) {
        this.this$1 = p0;
        this.val$requestCode = p1;
        this.val$synchronousResult = p2;
        super();
        return;
    }

    public void run() {
        Object var1 = this.val$synchronousResult.getValue();
        boolean var2 = this.this$1.dispatchResult(this.val$requestCode, var1);
        return;
    }
}
