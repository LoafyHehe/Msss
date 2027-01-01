// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.UnityPlayerForRenderService (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.Context;
import android.graphics.Rect;
import com.unity3d.player.a.F;

public class UnityPlayerForRenderService extends UnityPlayerForActivityOrService {

    private final F a;

    public UnityPlayerForRenderService(Context p0) {
        this(p0, null, "");
        return;
    }

    public UnityPlayerForRenderService(Context p0, IUnityPlayerLifecycleEvents p1) {
        this(p0, p1, "");
        return;
    }

    public UnityPlayerForRenderService(Context p0, IUnityPlayerLifecycleEvents p1, String p2) {
        D var1 = new D();
        super(p0, p1, p2, var1);
        StringBuilder var2 = new StringBuilder("Creating UnityPlayerForRenderService with cmdline: ");
        var2.append(p2);
        String var3 = var2.toString();
        t.Log(4, var3);
        F var4 = new F();
        this.a = var4;
        return;
    }

    public void forwardSoftInputArea(Rect p0) {
        return;
    }

    public void forwardSoftInputIsVisible(boolean p0) {
        super.reportSoftInputIsVisible(p0);
        return;
    }

    public void forwardSoftInputSelection(int p0, int p1) {
        super.reportSoftInputSelection(p0, p1);
        return;
    }

    public void forwardSoftInputStr(String p0, int p1, boolean p2) {
        super.reportSoftInputStr(p0, p1, p2);
        return;
    }

    public ISoftInputListener getSoftInputListener() {
        return this.a.b;
    }

    final boolean handleFocus(boolean p0) {
        boolean var1 = super.handleFocus(true);
        return var1;
    }

    public void mute(boolean p0) {
        if (this.m_PhoneCallListener.a == 1) {
            return;
        }
        this.nativeMuteMasterAudio(p0);
        return;
    }

    protected void resetSoftInput() {
        return;
    }

    protected void saveFocusState(boolean p0) {
        this.mState.a = true;
        return;
    }

    public void setSoftInputListener(ISoftInputListener p0) {
        this.a.b = p0;
        return;
    }

    protected void showSoftInput(String p0, int p1, boolean p2, boolean p3, boolean p4, boolean p5, String p6, int p7, boolean p8, boolean p9) {
        this.a.a(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    protected boolean showVideoPlayer(String p0, int p1, int p2, int p3, boolean p4, int p5, int p6) {
        t.Log(5, "VideoPlayer Not Supported");
        return false;
    }
}
