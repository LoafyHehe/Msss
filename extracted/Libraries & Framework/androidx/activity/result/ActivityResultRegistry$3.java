// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.activity.result.ActivityResultRegistry$3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.activity.result;

import androidx.activity.result.contract.ActivityResultContract;
import androidx.core.app.ActivityOptionsCompat;

class ActivityResultRegistry$3 extends ActivityResultLauncher {

    final ActivityResultRegistry this$0;
    final ActivityResultContract val$contract;
    final String val$key;

    ActivityResultRegistry$3(ActivityResultRegistry p0, String p1, ActivityResultContract p2) {
        this.this$0 = p0;
        this.val$key = p1;
        this.val$contract = p2;
        super();
        return;
    }

    public ActivityResultContract getContract() {
        return this.val$contract;
    }

    public void launch(Object p0, ActivityOptionsCompat p1) {
        Object var1 = this.this$0.mKeyToRc.get(this.val$key);
        if (var1 != null) {
            boolean var2 = this.this$0.mLaunchedKeys.add(this.val$key);
            int var3 = var1.intValue();
            this.this$0.onLaunch(var3, this.val$contract, p0, p1);
            return;
            boolean var5 = this.this$0.mLaunchedKeys.remove(this.val$key);
            throw var4;
        }
        StringBuilder var6 = new StringBuilder("Attempting to launch an unregistered ActivityResultLauncher with contract ");
        var6.append(this.val$contract);
        var6.append(" and input ");
        var6.append(p0);
        var6.append(". You must ensure the ActivityResultLauncher is registered before calling launch().");
        String var7 = var6.toString();
        IllegalStateException var8 = new IllegalStateException(var7);
        throw var8;
    }

    public void unregister() {
        this.this$0.unregister(this.val$key);
        return;
    }
}
