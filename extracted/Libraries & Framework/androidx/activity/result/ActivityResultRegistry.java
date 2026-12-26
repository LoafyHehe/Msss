// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.activity.result.ActivityResultRegistry (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.core.app.ActivityOptionsCompat;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayList;
import java.util.Map;

public abstract class ActivityResultRegistry {

    private static final int INITIAL_REQUEST_CODE_VALUE = 65536;
    private static final String KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS = "KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS";
    private static final String KEY_COMPONENT_ACTIVITY_PENDING_RESULTS = "KEY_COMPONENT_ACTIVITY_PENDING_RESULT";
    private static final String KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS = "KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS";
    private static final String KEY_COMPONENT_ACTIVITY_REGISTERED_RCS = "KEY_COMPONENT_ACTIVITY_REGISTERED_RCS";
    private static final String LOG_TAG = "ActivityResultRegistry";
    final Map mKeyToCallback;
    private final Map mKeyToLifecycleContainers;
    final Map mKeyToRc;
    ArrayList mLaunchedKeys;
    final Map mParsedPendingResults;
    final Bundle mPendingResults;
    private final Map mRcToKey;

    public ActivityResultRegistry() {
        super();
        HashMap var1 = new HashMap();
        this.mRcToKey = var1;
        HashMap var2 = new HashMap();
        this.mKeyToRc = var2;
        HashMap var3 = new HashMap();
        this.mKeyToLifecycleContainers = var3;
        ArrayList var4 = new ArrayList();
        this.mLaunchedKeys = var4;
        HashMap var5 = new HashMap();
        this.mKeyToCallback = var5;
        HashMap var6 = new HashMap();
        this.mParsedPendingResults = var6;
        Bundle var7 = new Bundle();
        this.mPendingResults = var7;
        return;
    }

    private void bindRcKey(int p0, String p1) {
        Integer var1 = Integer.valueOf(p0);
        Object var2 = this.mRcToKey.put(var1, p1);
        Integer var3 = Integer.valueOf(p0);
        Object var4 = this.mKeyToRc.put(p1, var3);
        return;
    }

    private void doDispatch(String p0, int p1, Intent p2, ActivityResultRegistry$CallbackAndContract p3) {
        if (p3 != null) {
            if (p3.mCallback != null) {
                boolean var1 = this.mLaunchedKeys.contains(p0);
                if (var1) {
                    Object var2 = p3.mContract.parseResult(p1, p2);
                    p3.mCallback.onActivityResult(var2);
                    boolean var3 = this.mLaunchedKeys.remove(p0);
                } else {
                    Object var4 = this.mParsedPendingResults.remove(p0);
                    ActivityResult var5 = new ActivityResult(p1, p2);
                    this.mPendingResults.putParcelable(p0, var5);
                }
            }
        }
        return;
    }

    private int generateRandomNumber() {
        int var1 = Random.Default.nextInt(2147418112);
        Integer var2 = Integer.valueOf((var1 + 65536));
        boolean var3 = this.mRcToKey.containsKey(var2);
        if (var3) {
            int var4 = Random.Default.nextInt(2147418112);
            continue;
        }
        return (var1 + 65536);
    }

    private void registerKey(String p0) {
        Object var1 = this.mKeyToRc.get(p0);
        if (var1 != null) {
            return;
        }
        int var2 = this.generateRandomNumber();
        this.bindRcKey(var2, p0);
        return;
    }

    public final boolean dispatchResult(int p0, int p1, Intent p2) {
        Integer var1 = Integer.valueOf(p0);
        Object var2 = this.mRcToKey.get(var1);
        if (var2 == null) {
            return false;
        }
        Object var3 = this.mKeyToCallback.get(var2);
        this.doDispatch(var2, p1, p2, var3);
        return true;
    }

    public final boolean dispatchResult(int p0, Object p1) {
        Integer var1 = Integer.valueOf(p0);
        Object var2 = this.mRcToKey.get(var1);
        if (var2 == null) {
            return false;
        }
        Object var3 = this.mKeyToCallback.get(var2);
        if (var3 != null) {
            if (var3.mCallback != null) {
                boolean var4 = this.mLaunchedKeys.remove(var2);
                if (!var4) { break; }
                var3.mCallback.onActivityResult(p1);
            }
        }
        this.mPendingResults.remove(var2);
        Object var5 = this.mParsedPendingResults.put(var2, p1);
        return true;
    }

    public abstract void onLaunch(int p0, ActivityResultContract p1, Object p2, ActivityOptionsCompat p3);

    public final void onRestoreInstanceState(Bundle p0) {
        if (p0 == null) {
            return;
        }
        ArrayList var1 = p0.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList var2 = p0.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (var2 != null) {
            if (var1 != null) {
                ArrayList var3 = p0.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                this.mLaunchedKeys = var3;
                Bundle var4 = p0.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                this.mPendingResults.putAll(var4);
                int var5 = var2.size();
                if (0 < var5) {
                    Object var6 = var2.get(0);
                    boolean var7 = this.mKeyToRc.containsKey(var6);
                    if (var7) {
                        Object var8 = this.mKeyToRc.remove(var6);
                        boolean var9 = this.mPendingResults.containsKey(var6);
                        if (!var9) {
                            Object var10 = this.mRcToKey.remove(var8);
                        }
                    }
                    Object var11 = var1.get(0);
                    int var12 = var11.intValue();
                    Object var13 = var2.get(0);
                    this.bindRcKey(var12, var13);
                    continue;
                }
            }
        }
        return;
    }

    public final void onSaveInstanceState(Bundle p0) {
        Collection var1 = this.mKeyToRc.values();
        ArrayList var2 = new ArrayList(var1);
        p0.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", var2);
        Set var3 = this.mKeyToRc.keySet();
        ArrayList var4 = new ArrayList(var3);
        p0.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", var4);
        ArrayList var5 = new ArrayList(this.mLaunchedKeys);
        p0.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", var5);
        Object var6 = this.mPendingResults.clone();
        p0.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", var6);
        return;
    }

    public final ActivityResultLauncher register(String p0, ActivityResultContract p1, ActivityResultCallback p2) {
        this.registerKey(p0);
        ActivityResultRegistry$CallbackAndContract var1 = new ActivityResultRegistry$CallbackAndContract(p2, p1);
        Object var2 = this.mKeyToCallback.put(p0, var1);
        boolean var3 = this.mParsedPendingResults.containsKey(p0);
        if (var3) {
            Object var4 = this.mParsedPendingResults.get(p0);
            Object var5 = this.mParsedPendingResults.remove(p0);
            p2.onActivityResult(var4);
        }
        Parcelable var6 = this.mPendingResults.getParcelable(p0);
        if (var6 != null) {
            this.mPendingResults.remove(p0);
            int var7 = var6.getResultCode();
            Intent var8 = var6.getData();
            Object var9 = p1.parseResult(var7, var8);
            p2.onActivityResult(var9);
        }
        ActivityResultRegistry$3 var10 = new ActivityResultRegistry$3(this, p0, p1);
        return var10;
    }

    public final ActivityResultLauncher register(String p0, LifecycleOwner p1, ActivityResultContract p2, ActivityResultCallback p3) {
        Lifecycle var1 = p1.getLifecycle();
        Lifecycle$State var2 = var1.getCurrentState();
        boolean var3 = var2.isAtLeast(Lifecycle$State.STARTED);
        if (!var3) {
            this.registerKey(p0);
            Object var4 = this.mKeyToLifecycleContainers.get(p0);
            if (var4 == null) {
                ActivityResultRegistry$LifecycleContainer var5 = new ActivityResultRegistry$LifecycleContainer(var1);
            }
            ActivityResultRegistry$1 var6 = new ActivityResultRegistry$1(this, p0, p3, p2);
            var5.addObserver(var6);
            Object var7 = this.mKeyToLifecycleContainers.put(p0, var5);
            ActivityResultRegistry$2 var8 = new ActivityResultRegistry$2(this, p0, p2);
            return var8;
        }
        StringBuilder var9 = new StringBuilder("LifecycleOwner ");
        var9.append(p1);
        var9.append(" is attempting to register while current state is ");
        Lifecycle$State var10 = var1.getCurrentState();
        var9.append(var10);
        var9.append(". LifecycleOwners must call register before they are STARTED.");
        String var11 = var9.toString();
        IllegalStateException var12 = new IllegalStateException(var11);
        throw var12;
    }

    final void unregister(String p0) {
        boolean var1 = this.mLaunchedKeys.contains(p0);
        if (!var1) {
            Object var2 = this.mKeyToRc.remove(p0);
            if (var2 != null) {
                Object var3 = this.mRcToKey.remove(var2);
            }
        }
        Object var4 = this.mKeyToCallback.remove(p0);
        boolean var5 = this.mParsedPendingResults.containsKey(p0);
        if (var5) {
            StringBuilder var6 = new StringBuilder("Dropping pending result for request ");
            var6.append(p0);
            var6.append(": ");
            Object var7 = this.mParsedPendingResults.get(p0);
            var6.append(var7);
            String var8 = var6.toString();
            int var9 = Log.w("ActivityResultRegistry", var8);
            Object var10 = this.mParsedPendingResults.remove(p0);
        }
        boolean var11 = this.mPendingResults.containsKey(p0);
        if (var11) {
            StringBuilder var12 = new StringBuilder("Dropping pending result for request ");
            var12.append(p0);
            var12.append(": ");
            Parcelable var13 = this.mPendingResults.getParcelable(p0);
            var12.append(var13);
            String var14 = var12.toString();
            int var15 = Log.w("ActivityResultRegistry", var14);
            this.mPendingResults.remove(p0);
        }
        Object var16 = this.mKeyToLifecycleContainers.get(p0);
        if (var16 != null) {
            var16.clearObservers();
            Object var17 = this.mKeyToLifecycleContainers.remove(p0);
        }
        return;
    }
}
