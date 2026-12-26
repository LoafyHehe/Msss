// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.activity.ComponentActivity$5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.activity;

class ComponentActivity$5 implements Runnable {

    final ComponentActivity this$0;

    ComponentActivity$5(ComponentActivity p0) {
        this.this$0 = p0;
        super();
        return;
    }

    public void run() {
        ComponentActivity.access$001(this.this$0);
        String var2 = var1.getMessage();
        boolean var3 = TextUtils.equals(var2, "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference");
        if (!(var3)) {
            throw var1;
            String var5 = var4.getMessage();
            boolean var6 = TextUtils.equals(var5, "Can not perform this action after onSaveInstanceState");
            if (!var6) { break; }
        }
        return;
        throw var4;
    }
}
