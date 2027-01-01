// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.UnityPlayerForGameActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.app.Activity;
import android.content.Context;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import com.unity3d.player.a.C;

public class UnityPlayerForGameActivity extends UnityPlayer {

    Thread m_MainThread;
    private C m_PersistentUnitySurface;
    SurfaceView m_SurfaceView;

    static C -$$Nest$fgetm_PersistentUnitySurface(UnityPlayerForGameActivity p0) {
        return p0.m_PersistentUnitySurface;
    }

    static void -$$Nest$mnativeOrientationChanged(UnityPlayerForGameActivity p0, int p1, int p2) {
        p0.nativeOrientationChanged(p1, p2);
        return;
    }

    static void -$$Nest$mnativeUnityPlayerSetRunning(UnityPlayerForGameActivity p0, boolean p1) {
        p0.nativeUnityPlayerSetRunning(p1);
        return;
    }

    public UnityPlayerForGameActivity(Activity p0, FrameLayout p1, SurfaceView p2) {
        this(p0, p1, p2, null, "");
        return;
    }

    public UnityPlayerForGameActivity(Activity p0, FrameLayout p1, SurfaceView p2, IUnityPlayerLifecycleEvents p3) {
        this(p0, p1, p2, p3, "");
        return;
    }

    public UnityPlayerForGameActivity(Activity p0, FrameLayout p1, SurfaceView p2, IUnityPlayerLifecycleEvents p3, String p4) {
        super(p0, o.c, p3);
        this.m_SurfaceView = p2;
        this.initialize(p1, p4);
        this.m_MainThread = null;
        this.nativeUnityPlayerForGameActivityInitialized((!S.e));
        this.applySurfaceViewSettings(this.m_SurfaceView);
        C var1 = new C(p0);
        this.m_PersistentUnitySurface = var1;
        SurfaceHolder var2 = this.m_SurfaceView.getHolder();
        U0 var3 = new U0(this);
        var2.addCallback(var3);
        return;
    }

    public static int getUnityViewIdentifier(Context p0) {
        Resources var1 = p0.getResources();
        String var2 = p0.getPackageName();
        int var3 = var1.getIdentifier("unitySurfaceView", "id", var2);
        return var3;
    }

    private final void nativeOrientationChanged(int p0, int p1) /* native */;

    private final void nativeUnityPlayerForGameActivityInitialized(int p0) /* native */;

    private final void nativeUnityPlayerSetRunning(boolean p0) /* native */;

    protected void cleanupResourcesForDestroy() {
        return;
    }

    public SurfaceView getSurfaceView() {
        return this.m_SurfaceView;
    }

    public SurfaceView getView() {
        SurfaceView var1 = this.getSurfaceView();
        return var1;
    }

    public View getView() {
        SurfaceView var1 = this.getView();
        return var1;
    }

    View getViewForPadding() {
        return null;
    }

    boolean handleFocus(boolean p0) {
        return true;
    }

    void hidePreservedContent() {
        Y0 var1 = new Y0(this);
        this.runOnUiThread(var1);
        return;
    }

    void onOrientationChanged(int p0, int p1) {
        V0 var1 = new V0(this, p0, p1);
        this.invokeOnMainThread(var1);
        return;
    }

    void pauseUnity() {
        super.pauseUnity();
        W0 var1 = new W0(this);
        this.invokeOnMainThread(var1);
        return;
    }

    void resumeUnity() {
        super.resumeUnity();
        X0 var1 = new X0(this);
        this.invokeOnMainThread(var1);
        return;
    }

    public boolean runningOnMainThread() {
        if (this.m_MainThread != null) {
            Thread var1 = Thread.currentThread();
            if (var1 == this.m_MainThread) {
                return true;
            }
            return false;
        }
        RuntimeException var2 = new RuntimeException("Main Thread was not yet set.");
        throw var2;
    }

    public void setMainSurfaceViewAspectRatio(float p0) {
        t.Log(6, "setMainSurfaceViewAspectRatio is not supported for GameActivity");
        return;
    }

    protected void setMainThread() {
        if (this.m_MainThread == null) {
            Thread var1 = Thread.currentThread();
            this.m_MainThread = var1;
            return;
        }
        RuntimeException var2 = new RuntimeException("Main Thread was already set.");
        throw var2;
    }
}
