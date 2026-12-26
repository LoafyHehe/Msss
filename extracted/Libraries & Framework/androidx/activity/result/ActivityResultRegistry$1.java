// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.activity.result.ActivityResultRegistry$1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.activity.result;

import androidx.activity.result.contract.ActivityResultContract;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

class ActivityResultRegistry$1 implements LifecycleEventObserver {

    final ActivityResultRegistry this$0;
    final ActivityResultCallback val$callback;
    final ActivityResultContract val$contract;
    final String val$key;

    ActivityResultRegistry$1(ActivityResultRegistry p0, String p1, ActivityResultCallback p2, ActivityResultContract p3) {
        this.this$0 = p0;
        this.val$key = p1;
        this.val$callback = p2;
        this.val$contract = p3;
        super();
        return;
    }

    public void onStateChanged(LifecycleOwner p0, Lifecycle$Event p1) {
        boolean var1 = Lifecycle$Event.ON_START.equals(p1);
        if (var1) {
            ActivityResultRegistry$CallbackAndContract var2 = new ActivityResultRegistry$CallbackAndContract(this.val$callback, this.val$contract);
            Object var3 = this.this$0.mKeyToCallback.put(this.val$key, var2);
            boolean var4 = this.this$0.mParsedPendingResults.containsKey(this.val$key);
            if (var4) {
                Object var5 = this.this$0.mParsedPendingResults.get(this.val$key);
                Object var6 = this.this$0.mParsedPendingResults.remove(this.val$key);
                this.val$callback.onActivityResult(var5);
            }
            Parcelable var7 = this.this$0.mPendingResults.getParcelable(this.val$key);
            if (var7 == null) { break; }
            this.this$0.mPendingResults.remove(this.val$key);
            int var8 = var7.getResultCode();
            Intent var9 = var7.getData();
            Object var10 = this.val$contract.parseResult(var8, var9);
            this.val$callback.onActivityResult(var10);
        } else {
            boolean var11 = Lifecycle$Event.ON_STOP.equals(p1);
            if (var11) {
                Object var12 = this.this$0.mKeyToCallback.remove(this.val$key);
            } else {
                boolean var13 = Lifecycle$Event.ON_DESTROY.equals(p1);
                if (var13) {
                    this.this$0.unregister(this.val$key);
                }
            }
        }
        return;
    }
}
