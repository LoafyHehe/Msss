// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.UnityPlayerForActivityOrService (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.Context;
import android.content.res.Configuration;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import com.unity3d.player.a.d;
import com.unity3d.player.a.g;
import com.unity3d.player.a.r;
import com.unity3d.player.a.y;

public class UnityPlayerForActivityOrService extends UnityPlayer {

    private boolean mMainDisplayOverride;
    private y mOnHandleFocusListener;
    private boolean mProcessKillRequested;
    private r mSoftInput;
    private long mSoftInputTimeoutMilliSeconds;
    private int m_IsNoWindowMode;
    private a0 m_MainThread;

    static boolean -$$Nest$fgetmMainDisplayOverride(UnityPlayerForActivityOrService p0) {
        return p0.mMainDisplayOverride;
    }

    static r -$$Nest$fgetmSoftInput(UnityPlayerForActivityOrService p0) {
        return p0.mSoftInput;
    }

    static void -$$Nest$fputmSoftInput(UnityPlayerForActivityOrService p0, r p1) {
        p0.mSoftInput = p1;
        return;
    }

    static void -$$Nest$mdismissSoftInput(UnityPlayerForActivityOrService p0) {
        p0.dismissSoftInput();
        return;
    }

    static boolean -$$Nest$mnativePause(UnityPlayerForActivityOrService p0) {
        boolean var1 = p0.nativePause();
        return var1;
    }

    static void -$$Nest$mnativeRecreateGfxState(UnityPlayerForActivityOrService p0, int p1, Surface p2) {
        p0.nativeRecreateGfxState(p1, p2);
        return;
    }

    static void -$$Nest$mnativeReportKeyboardConfigChanged(UnityPlayerForActivityOrService p0) {
        p0.nativeReportKeyboardConfigChanged();
        return;
    }

    static void -$$Nest$mnativeResume(UnityPlayerForActivityOrService p0) {
        p0.nativeResume();
        return;
    }

    static void -$$Nest$mnativeSendSurfaceChangedEvent(UnityPlayerForActivityOrService p0) {
        p0.nativeSendSurfaceChangedEvent();
        return;
    }

    static void -$$Nest$mnativeSetInputFieldHeight(UnityPlayerForActivityOrService p0, int p1) {
        p0.nativeSetInputFieldHeight(p1);
        return;
    }

    static void -$$Nest$mnativeSetInputSelection(UnityPlayerForActivityOrService p0, int p1, int p2) {
        p0.nativeSetInputSelection(p1, p2);
        return;
    }

    static void -$$Nest$mnativeSetInputString(UnityPlayerForActivityOrService p0, String p1) {
        p0.nativeSetInputString(p1);
        return;
    }

    static void -$$Nest$mnativeSetKeyboardIsVisible(UnityPlayerForActivityOrService p0, boolean p1) {
        p0.nativeSetKeyboardIsVisible(p1);
        return;
    }

    static void -$$Nest$mnativeSoftInputCanceled(UnityPlayerForActivityOrService p0) {
        p0.nativeSoftInputCanceled();
        return;
    }

    static void -$$Nest$mnativeSoftInputClosed(UnityPlayerForActivityOrService p0) {
        p0.nativeSoftInputClosed();
        return;
    }

    static void -$$Nest$mnativeSoftInputLostFocus(UnityPlayerForActivityOrService p0) {
        p0.nativeSoftInputLostFocus();
        return;
    }

    static void -$$Nest$mqueueDestroy(UnityPlayerForActivityOrService p0) {
        p0.queueDestroy();
        return;
    }

    public UnityPlayerForActivityOrService(Context p0) {
        d var1 = new d();
        this(p0, null, "", var1);
        return;
    }

    public UnityPlayerForActivityOrService(Context p0, IUnityPlayerLifecycleEvents p1) {
        d var1 = new d();
        this(p0, p1, "", var1);
        return;
    }

    public UnityPlayerForActivityOrService(Context p0, IUnityPlayerLifecycleEvents p1, String p2) {
        d var1 = new d();
        this(p0, p1, p2, var1);
        return;
    }

    UnityPlayerForActivityOrService(Context p0, IUnityPlayerLifecycleEvents p1, String p2, d p3) {
        super(p0, o.b, p1);
        a0 var1 = new a0(this);
        this.m_MainThread = var1;
        this.mMainDisplayOverride = false;
        this.mSoftInput = null;
        this.m_IsNoWindowMode = -1;
        this.mProcessKillRequested = true;
        this.mSoftInputTimeoutMilliSeconds = 1000L;
        var1.start();
        if (p3.a) {
            p var2 = new p(p0, this);
        }
        this.initialize(var2, p2);
        Class var3 = this.m_MainThread.getClass();
        this.m_MainThread.b.await();
        return;
        StringBuilder var5 = new StringBuilder("UnityMainThread was interrupted:");
        String var6 = var4.toString();
        var5.append(var6);
        String var7 = var5.toString();
        t.Log(6, var7);
        return;
    }

    private void dismissSoftInput() {
        if (this.mSoftInput != null) {
            this.mSoftInput.hide();
            this.nativeReportKeyboardConfigChanged();
        }
        return;
    }

    private long getSoftInputTimeout() {
        ContentResolver var1 = this.mContext.getContentResolver();
        float var2 = Settings$System.getFloat(var1, "animator_duration_scale", 0);
        float var3 = Math.max(1065353216, var2);
        long var4 = Math.round((((double) this.mSoftInputTimeoutMilliSeconds) * ((double) var3)));
        return var4;
    }

    private boolean isMainWindow(int p0) {
        int var1 = this.nativeGetMainWindowIndex();
        if (p0 == var1) {
            return true;
        }
        return false;
    }

    private final boolean nativeDone() /* native */;

    private final boolean nativeGetNoWindowMode() /* native */;

    private final void nativeMemoryUsageChanged(int p0) /* native */;

    private final boolean nativePause() /* native */;

    private final void nativeRecreateGfxState(int p0, Surface p1) /* native */;

    private final void nativeReportKeyboardConfigChanged() /* native */;

    private final void nativeResume() /* native */;

    private final void nativeSendSurfaceChangedEvent() /* native */;

    private final void nativeSetInputFieldHeight(int p0) /* native */;

    private final void nativeSetInputSelection(int p0, int p1) /* native */;

    private final void nativeSetInputString(String p0) /* native */;

    private final void nativeSetKeyboardIsVisible(boolean p0) /* native */;

    private final void nativeSoftInputCanceled() /* native */;

    private final void nativeSoftInputClosed() /* native */;

    private final void nativeSoftInputLostFocus() /* native */;

    private void queueDestroy() {
        t.Log(4, "Queue Destroy");
        F0 var1 = new F0(this);
        this.runOnUiThread(var1);
        return;
    }

    private void raiseFocusListener(boolean p0) {
        if (this.mOnHandleFocusListener != null) {
            this.mOnHandleFocusListener.a.b = true;
            if (this.mOnHandleFocusListener.a.a) {
                this.mOnHandleFocusListener.a.c.release();
            }
        }
        return;
    }

    private boolean updateDisplayInternal(int p0, Surface p1) {
        boolean var1 = this.isNativeInitialized();
        if (!var1) {
            return false;
        }
        Semaphore var2 = new Semaphore(0);
        K0 var3 = new K0(this, p0, p1, var2);
        boolean var4 = this.isMainWindow(p0);
        if (var4) {
            if (p1 == null) {
                Message var5 = Message.obtain(this.m_MainThread.c, 2269, Z.d);
                var5.sendToTarget();
                Message var6 = Message.obtain(this.m_MainThread.c, var3);
                var6.sendToTarget();
            } else {
                Message var7 = Message.obtain(this.m_MainThread.c, var3);
                var7.sendToTarget();
                Message var8 = Message.obtain(this.m_MainThread.c, 2269, Z.e);
                var8.sendToTarget();
                var3.run();
            }
        }
        if (var4) {
            if (p1 == null) {
                int var9 = UnityPlayerForActivityOrService$SynchronizationTimeout.SurfaceDetach.getTimeout();
                boolean var10 = var2.tryAcquire(((long) var9), TimeUnit.MILLISECONDS);
                if (!var10) {
                    StringBuilder var11 = new StringBuilder("Timeout (");
                    int var12 = UnityPlayerForActivityOrService$SynchronizationTimeout.SurfaceDetach.getTimeout();
                    var11.append(var12);
                    var11.append(" ms) while trying detaching primary window.");
                    String var13 = var11.toString();
                    t.Log(5, var13);
                    t.Log(5, "UI thread got interrupted while trying to detach the primary window from the Unity Engine.");
                }
            }
        }
        return true;
    }

    void cleanupResourcesForDestroy() {
        Message var1 = Message.obtain(this.m_MainThread.c, 2269, Z.c);
        var1.sendToTarget();
        int var2 = UnityPlayerForActivityOrService$SynchronizationTimeout.Destroy.getTimeout();
        this.m_MainThread.join(((long) var2));
        this.m_MainThread.interrupt();
        if (S.e) {
            FrameLayout var3 = this.getFrameLayout();
            if (var3 != null) {
                FrameLayout var4 = this.getFrameLayout();
                var4.removeAllViews();
            }
        }
        if (this.mProcessKillRequested) {
            this.m_UnityPlayerLifecycleEvents.onUnityPlayerQuitted();
            this.kill();
        }
        return;
    }

    public void configurationChanged(Configuration p0) {
        super.configurationChanged(p0);
        boolean var1 = this.isNativeInitialized();
        if (!var1) {
            return;
        }
        Configuration var2 = new Configuration(p0);
        H0 var3 = new H0(this, var2);
        this.invokeOnMainThread(var3);
        return;
    }

    public boolean displayChanged(int p0, Surface p1) {
        boolean var1 = this.isMainWindow(p0);
        if (var1) {
            FrameLayout var2 = this.getFrameLayout();
            if (var2 != null) {
                if (p1 == null) {
                }
                this.mMainDisplayOverride = false;
                L0 var3 = new L0(this);
                this.runOnUiThread(var3);
            }
        }
        boolean var4 = this.updateDisplayInternal(p0, p1);
        return var4;
    }

    boolean getHaveAndroidWindowSupport() {
        if (this.m_IsNoWindowMode == -1) {
            boolean var1 = this.nativeGetNoWindowMode();
            this.m_IsNoWindowMode = var1;
        }
        if (this.m_IsNoWindowMode == 1) {
            return true;
        }
        return false;
    }

    public SurfaceView getSurfaceView() {
        g var1 = this.getSurfaceView();
        return var1;
    }

    public g getSurfaceView() {
        X var1 = this.getView();
        if (var1 == null) {
            return null;
        }
        return var1.a;
    }

    public View getView() {
        X var1 = this.getView();
        return var1;
    }

    public X getView() {
        FrameLayout var1 = this.getFrameLayout();
        if (var1 == null) {
            return null;
        }
        return var1.b;
    }

    View getViewForPadding() {
        X var1 = this.getView();
        if (var1.a != null) {
            if (Float.compare(var1.a.a, 0) > 0) {
                return var1;
            }
        }
        FrameLayout var2 = this.getFrameLayout();
        return var2;
    }

    boolean handleFocus(boolean p0) {
        if (this.mState.d) {
            if (this.mSoftInput != null) {
                boolean var1 = this.mSoftInput.isConsumeOutsideTouchesEnabled();
                if (var1) {
                    if (!(p0)) {
                    }
                    Message var2 = Message.obtain(this.m_MainThread.c, 2269, Z.f);
                    var2.sendToTarget();
                    this.raiseFocusListener(p0);
                    return true;
                }
            }
        }
        this.raiseFocusListener(p0);
        return false;
    }

    void hidePreservedContent() {
        FrameLayout var1 = this.getFrameLayout();
        if (var1 == null) {
            return;
        }
        N0 var2 = new N0(this);
        this.runOnUiThread(var2);
        return;
    }

    protected void hideSoftInput() {
        if (this.mSoftInput == null) {
            return;
        }
        this.reportSoftInputIsVisible(false);
        Thread var1 = Thread.currentThread();
        Looper var2 = Looper.getMainLooper();
        Thread var3 = var2.getThread();
        if (var1 == var3) {
            this.dismissSoftInput();
            this.resetSoftInput();
            return;
        }
        Semaphore var4 = new Semaphore(0);
        T0 var5 = new T0(this, var4, this);
        this.postOnUiThread(var5);
        long var6 = this.getSoftInputTimeout();
        boolean var7 = var4.tryAcquire(var6, TimeUnit.MILLISECONDS);
        if (!var7) {
            StringBuilder var8 = new StringBuilder("Timeout (");
            long var9 = this.getSoftInputTimeout();
            var8.append(var9);
            var8.append(" ms) while waiting softinput hiding operation.");
            String var10 = var8.toString();
            t.Log(6, var10);
        }
        this.mSoftInput = null;
        return;
        t.Log(6, "UI thread got interrupted while waiting softinput hiding operation.");
        this.mSoftInput = null;
        return;
        this.mSoftInput = null;
        throw var11;
    }

    final void nativeConfigurationChanged(Configuration p0) /* native */;

    final void nativeFocusChanged(boolean p0) /* native */;

    final void nativeOrientationChanged(int p0, int p1) /* native */;

    final boolean nativeRender() /* native */;

    void onOrientationChanged(int p0, int p1) {
        this.m_MainThread.h = this.mNaturalOrientation;
        this.m_MainThread.i = p1;
        Message var1 = Message.obtain(this.m_MainThread.c, 2269, Z.i);
        var1.sendToTarget();
        return;
    }

    public void onTrimMemory(UnityPlayerForActivityOrService$MemoryUsage p0) {
        if (!S.e) {
            return;
        }
        this.nativeMemoryUsageChanged(p0.value);
        return;
    }

    void pauseUnity() {
        super.pauseUnity();
        this.reportSoftInputStr(null, 1, true);
        this.mState.b = false;
        this.mState.c = true;
        if (S.e) {
            Semaphore var1 = new Semaphore(0);
            boolean var2 = this.isFinishing();
            if (var2) {
                G0 var3 = new G0(this, var1);
            } else {
                I0 var4 = new I0(this, var1);
            }
            Message var5 = Message.obtain(this.m_MainThread.c, 2269, Z.a);
            var5.sendToTarget();
            Message var6 = Message.obtain(this.m_MainThread.c, var4);
            var6.sendToTarget();
            int var7 = UnityPlayerForActivityOrService$SynchronizationTimeout.Pause.getTimeout();
            boolean var8 = var1.tryAcquire(((long) var7), TimeUnit.MILLISECONDS);
            if (!var8) {
                StringBuilder var9 = new StringBuilder("Timeout (");
                int var10 = UnityPlayerForActivityOrService$SynchronizationTimeout.Pause.getTimeout();
                var9.append(var10);
                var9.append(" ms) while trying to pause the Unity Engine.");
                String var11 = var9.toString();
                t.Log(5, var11);
                t.Log(5, "UI thread got interrupted while trying to pause the Unity Engine.");
            }
        }
        if (this.m_AddPhoneCallListener) {
            this.m_TelephonyManager.listen(this.m_PhoneCallListener, 0);
        }
        return;
    }

    protected void reportSoftInputFieldHeight(int p0) {
        D0 var1 = new D0(this, p0);
        this.invokeOnMainThread(var1);
        return;
    }

    protected void reportSoftInputIsVisible(boolean p0) {
        E0 var1 = new E0(this, p0);
        this.invokeOnMainThread(var1);
        return;
    }

    protected void reportSoftInputSelection(int p0, int p1) {
        C0 var1 = new C0(this, p0, p1);
        this.invokeOnMainThread(var1);
        return;
    }

    protected void reportSoftInputStr(String p0, int p1, boolean p2) {
        if (p1 == 1) {
            this.hideSoftInput();
        }
        B0 var1 = new B0(this, p2, p0, p1);
        this.invokeOnMainThread(var1);
        return;
    }

    protected void resetSoftInput() {
        this.mSoftInput = null;
        return;
    }

    void resumeUnity() {
        super.resumeUnity();
        M0 var1 = new M0(this);
        this.invokeOnMainThread(var1);
        Message var2 = Message.obtain(this.m_MainThread.c, 2269, Z.b);
        var2.sendToTarget();
        return;
    }

    public boolean runningOnMainThread() {
        Thread var1 = Thread.currentThread();
        if (var1 == this.m_MainThread) {
            return true;
        }
        return false;
    }

    void sendSurfaceChangedEvent() {
        boolean var1 = this.isNativeInitialized();
        if (!var1) {
            return;
        }
        J0 var2 = new J0(this);
        Message var3 = Message.obtain(this.m_MainThread.c, var2);
        var3.sendToTarget();
        return;
    }

    protected void setCharacterLimit(int p0) {
        y0 var1 = new y0(this, p0);
        this.runOnUiThread(var1);
        return;
    }

    protected void setHideInputField(boolean p0) {
        z0 var1 = new z0(this, p0);
        this.runOnUiThread(var1);
        return;
    }

    public void setMainSurfaceViewAspectRatio(float p0) {
        FrameLayout var1 = this.getFrameLayout();
        if (var1 == null) {
            return;
        }
        O0 var2 = new O0(this, p0);
        this.runOnUiThread(var2);
        return;
    }

    public void setOnHandleFocusListener(y p0) {
        this.mOnHandleFocusListener = p0;
        return;
    }

    protected void setSelection(int p0, int p1) {
        A0 var1 = new A0(this, p0, p1);
        this.runOnUiThread(var1);
        return;
    }

    protected void setSoftInputStr(String p0) {
        x0 var1 = new x0(this, p0);
        this.runOnUiThread(var1);
        return;
    }

    protected void showSoftInput(String p0, int p1, boolean p2, boolean p3, boolean p4, boolean p5, String p6, int p7, boolean p8, boolean p9) {
        Semaphore var1 = new Semaphore(0);
        Q0 var2 = new Q0(this, this, p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, var1);
        this.postOnUiThread(var2);
        long var3 = this.getSoftInputTimeout();
        boolean var4 = var1.tryAcquire(var3, TimeUnit.MILLISECONDS);
        if (!var4) {
            StringBuilder var5 = new StringBuilder("Timeout (");
            long var6 = this.getSoftInputTimeout();
            var5.append(var6);
            var5.append(" ms) while waiting softinput showing operation.");
            String var7 = var5.toString();
            t.Log(6, var7);
        }
        return;
        t.Log(6, "UI thread got interrupted while waiting softinput showing operation.");
        return;
    }

    void shutdown() {
        boolean var1 = this.nativeDone();
        this.mProcessKillRequested = var1;
        super.shutdown();
        return;
    }

    void updateGLDisplay(int p0, Surface p1) {
        if (this.mMainDisplayOverride) {
            return;
        }
        boolean var1 = this.updateDisplayInternal(p0, p1);
        return;
    }
}
