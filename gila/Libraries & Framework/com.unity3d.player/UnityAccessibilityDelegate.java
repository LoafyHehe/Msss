// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.UnityAccessibilityDelegate (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.res.Configuration;
import android.view.SurfaceView;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.accessibility.CaptioningManager;

class UnityAccessibilityDelegate extends View$AccessibilityDelegate {

    private final UnityPlayer a;
    private final SurfaceView b;
    private AccessibilityManager c;
    private T d;
    private CaptioningManager e;
    private V f;
    private int g;
    private int h;
    private boolean i;
    private float j;
    private final Q k;

    static UnityPlayer -$$Nest$fgeta(UnityAccessibilityDelegate p0) {
        return p0.a;
    }

    static SurfaceView -$$Nest$fgetb(UnityAccessibilityDelegate p0) {
        return p0.b;
    }

    static AccessibilityManager -$$Nest$fgetc(UnityAccessibilityDelegate p0) {
        return p0.c;
    }

    static CaptioningManager -$$Nest$fgete(UnityAccessibilityDelegate p0) {
        return p0.e;
    }

    static int -$$Nest$fgeth(UnityAccessibilityDelegate p0) {
        return p0.h;
    }

    static boolean -$$Nest$fgeti(UnityAccessibilityDelegate p0) {
        return p0.i;
    }

    static void -$$Nest$fputd(UnityAccessibilityDelegate p0, T p1) {
        p0.d = p1;
        return;
    }

    static void -$$Nest$fputf(UnityAccessibilityDelegate p0, V p1) {
        p0.f = p1;
        return;
    }

    static void -$$Nest$fputh(UnityAccessibilityDelegate p0, int p1) {
        p0.h = p1;
        return;
    }

    static void -$$Nest$fputi(UnityAccessibilityDelegate p0, boolean p1) {
        p0.i = p1;
        return;
    }

    static int[] -$$Nest$smgetRootNodeIds() {
        int[] var1 = UnityAccessibilityDelegate.getRootNodeIds();
        return var1;
    }

    static int -$$Nest$smhitTest(float p0, float p1) {
        int var1 = UnityAccessibilityDelegate.hitTest(p0, p1);
        return var1;
    }

    static boolean -$$Nest$smisNodeDismissable(int p0) {
        boolean var1 = UnityAccessibilityDelegate.isNodeDismissable(p0);
        return var1;
    }

    static boolean -$$Nest$smisNodeInvokable(int p0) {
        boolean var1 = UnityAccessibilityDelegate.isNodeInvokable(p0);
        return var1;
    }

    static boolean -$$Nest$smisNodeScrollable(int p0) {
        boolean var1 = UnityAccessibilityDelegate.isNodeScrollable(p0);
        return var1;
    }

    static boolean -$$Nest$smisNodeSlider(int p0) {
        boolean var1 = UnityAccessibilityDelegate.isNodeSlider(p0);
        return var1;
    }

    static void -$$Nest$smonClosedCaptioningStatusChanged(boolean p0) {
        UnityAccessibilityDelegate.onClosedCaptioningStatusChanged(p0);
        return;
    }

    static void -$$Nest$smonFontScaleChanged(float p0) {
        UnityAccessibilityDelegate.onFontScaleChanged(p0);
        return;
    }

    static boolean -$$Nest$smonNodeDecremented(int p0) {
        boolean var1 = UnityAccessibilityDelegate.onNodeDecremented(p0);
        return var1;
    }

    static boolean -$$Nest$smonNodeDismissed(int p0) {
        boolean var1 = UnityAccessibilityDelegate.onNodeDismissed(p0);
        return var1;
    }

    static void -$$Nest$smonNodeFocusChanged(int p0, boolean p1) {
        UnityAccessibilityDelegate.onNodeFocusChanged(p0, p1);
        return;
    }

    static boolean -$$Nest$smonNodeIncremented(int p0) {
        boolean var1 = UnityAccessibilityDelegate.onNodeIncremented(p0);
        return var1;
    }

    static boolean -$$Nest$smonNodeInvoked(int p0) {
        boolean var1 = UnityAccessibilityDelegate.onNodeInvoked(p0);
        return var1;
    }

    static boolean -$$Nest$smonNodeScrolled(int p0, int p1) {
        boolean var1 = UnityAccessibilityDelegate.onNodeScrolled(p0, p1);
        return var1;
    }

    static void -$$Nest$smonScreenReaderStatusChanged(boolean p0) {
        UnityAccessibilityDelegate.onScreenReaderStatusChanged(p0);
        return;
    }

    static boolean -$$Nest$smpopulateNodeInfo(AccessibilityNodeInfo p0, int p1, View p2) {
        boolean var1 = UnityAccessibilityDelegate.populateNodeInfo(p0, p1, p2);
        return var1;
    }

    UnityAccessibilityDelegate(UnityPlayer p0) {
        super();
        this.g = -1;
        this.h = -1;
        this.i = false;
        this.j = 1065353216;
        Q var1 = new Q(this);
        this.k = var1;
        this.a = p0;
        SurfaceView var2 = p0.getSurfaceView();
        this.b = var2;
        return;
    }

    private static int[] getRootNodeIds() /* native */;

    private static int hitTest(float p0, float p1) /* native */;

    protected static UnityAccessibilityDelegate init(UnityPlayer p0) {
        UnityAccessibilityDelegate var1 = new UnityAccessibilityDelegate(p0);
        Context var2 = var1.a.getContext();
        Object var3 = var2.getSystemService("accessibility");
        var1.c = var3;
        Context var4 = var1.a.getContext();
        Object var5 = var4.getSystemService("captioning");
        var1.e = var5;
        if (var1.c == null) {
            if (var5 == null) { break; }
        }
        Semaphore var6 = new Semaphore(0);
        H var7 = new H(var1, var6);
        var1.a.runOnUiThread(var7);
        var6.acquire();
        Context var8 = var1.a.getContext();
        Resources var9 = var8.getResources();
        Configuration var10 = var9.getConfiguration();
        var1.j = var10.fontScale;
        var1.a.setAccessibilityDelegate(var1);
        return var1;
    }

    private static boolean isNodeDismissable(int p0) /* native */;

    private static boolean isNodeInvokable(int p0) /* native */;

    private static boolean isNodeScrollable(int p0) /* native */;

    private static boolean isNodeSlider(int p0) /* native */;

    private static void onClosedCaptioningStatusChanged(boolean p0) /* native */;

    private static void onFontScaleChanged(float p0) /* native */;

    private static boolean onNodeDecremented(int p0) /* native */;

    private static boolean onNodeDismissed(int p0) /* native */;

    private static void onNodeFocusChanged(int p0, boolean p1) /* native */;

    private static boolean onNodeIncremented(int p0) /* native */;

    private static boolean onNodeInvoked(int p0) /* native */;

    private static boolean onNodeScrolled(int p0, int p1) /* native */;

    private static void onScreenReaderStatusChanged(boolean p0) /* native */;

    private static boolean populateNodeInfo(AccessibilityNodeInfo p0, int p1, View p2) /* native */;

    public final void a(Configuration p0) {
        if (Float.compare(p0.fontScale, this.j) != 0) {
            this.j = p0.fontScale;
            Object var1 = Objects.requireNonNull(this.a);
            I var2 = new I(this.a, p0);
            this.a.invokeOnMainThread(var2);
        }
        return;
    }

    protected void cleanup() {
        if (this.d != null) {
            this.d.cleanup();
        }
        if (this.f != null) {
            this.f.cleanup();
        }
        this.a.setAccessibilityDelegate(null);
        return;
    }

    public final AccessibilityNodeProvider getAccessibilityNodeProvider(View p0) {
        return this.k;
    }

    protected int getFocusedNodeId() {
        return this.g;
    }

    protected boolean sendAccessibilityEvent(AccessibilityEvent p0) {
        if (p0 == null) {
            return false;
        }
        ViewParent var1 = this.b.getParent();
        if (var1 == null) {
            return false;
        }
        boolean var2 = var1.requestSendAccessibilityEvent(this.b, p0);
        return var2;
    }

    protected boolean sendAnnouncementForVirtualViewId(int p0, String p1) {
        AccessibilityEvent var1 = AccessibilityEvent.obtain(16384);
        var1.setEnabled(true);
        var1.setSource(this.b, p0);
        List var2 = var1.getText();
        boolean var3 = var2.add(p1);
        boolean var4 = this.sendAccessibilityEvent(var1);
        return var4;
    }

    protected boolean sendEventForVirtualViewId(int p0, int p1) {
        boolean var1 = this.c.isEnabled();
        if (!var1) {
            return false;
        }
        AccessibilityEvent var2 = AccessibilityEvent.obtain(p1);
        var2.setEnabled(true);
        var2.setSource(this.b, p0);
        if (p1 == 2048) {
            var2.setContentChangeTypes(1);
        }
        if (p1 == 32768) {
            if (this.g == p0) {
                return false;
            }
            this.g = p0;
            this.b.invalidate();
            Object var3 = Objects.requireNonNull(this.a);
            K var4 = new K(this.a, p0);
            this.a.invokeOnMainThread(var4);
        }
        if (p1 == 65536) {
            if (this.g == p0) {
                this.g = -1;
            }
            this.b.invalidate();
            Object var5 = Objects.requireNonNull(this.a);
            L var6 = new L(this.a, p0);
            this.a.invokeOnMainThread(var6);
        }
        boolean var7 = this.sendAccessibilityEvent(var2);
        return var7;
    }

    protected boolean sendEventForVirtualViewIdFromNative(int p0, int p1) {
        J var1 = new J(this, p0, p1);
        this.a.runOnUiThread(var1);
        return true;
    }
}
