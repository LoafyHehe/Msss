// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.activity.ComponentActivity$1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.activity;

import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.core.app.ActivityOptionsCompat;

class ComponentActivity$1 extends ActivityResultRegistry {

    final ComponentActivity this$0;

    ComponentActivity$1(ComponentActivity p0) {
        this.this$0 = p0;
        super();
        return;
    }

    public void onLaunch(int p0, ActivityResultContract p1, Object p2, ActivityOptionsCompat p3) {
        ActivityResultContract$SynchronousResult var1 = p1.getSynchronousResult(this.this$0, p2);
        if (var1 != null) {
            Looper var2 = Looper.getMainLooper();
            Handler var3 = new Handler(var2);
            ComponentActivity$1$1 var4 = new ComponentActivity$1$1(this, p0, var1);
            boolean var5 = var3.post(var4);
            return;
        }
        Intent var6 = p1.createIntent(this.this$0, p2);
        Bundle var7 = var6.getExtras();
        if (var7 != null) {
            Bundle var8 = var6.getExtras();
            ClassLoader var9 = var8.getClassLoader();
            if (var9 == null) {
                ClassLoader var10 = this.this$0.getClassLoader();
                var6.setExtrasClassLoader(var10);
            }
        }
        boolean var11 = var6.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        if (var11) {
            Bundle var12 = var6.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            var6.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            if (p3 != null) {
                Bundle var13 = p3.toBundle();
            }
        }
        String var14 = var6.getAction();
        boolean var15 = "androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(var14);
        if (var15) {
            String[] var16 = var6.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (var16 == null) {
            }
            ActivityCompat.requestPermissions(this.this$0, new String[0], p0);
        } else {
            String var17 = var6.getAction();
            boolean var18 = "androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(var17);
            if (var18) {
                Parcelable var19 = var6.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
                IntentSender var20 = var19.getIntentSender();
                Intent var21 = var19.getFillInIntent();
                int var22 = var19.getFlagsMask();
                int var23 = var19.getFlagsValues();
                ActivityCompat.startIntentSenderForResult(this.this$0, var20, p0, var21, var22, var23, 0, null);
                Looper var25 = Looper.getMainLooper();
                Handler var26 = new Handler(var25);
                ComponentActivity$1$2 var27 = new ComponentActivity$1$2(this, p0, var24);
                boolean var28 = var26.post(var27);
            } else {
                ActivityCompat.startActivityForResult(this.this$0, var6, p0, null);
            }
        }
        return;
    }
}
