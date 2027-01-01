// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.n (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

import android.content.Context;
import com.unity3d.player.q;
import java.util.HashMap;

public class n extends q {

    public static HashMap F;
    public String E;

    public n(q p0) {
        super(p0);
        this.E = null;
        return;
    }

    public static String[] a(Context p0) {
        CameraManager var1 = q.getCameraManager(p0);
        String[] var2 = var1.getCameraIdList();
        ArrayList var3 = new ArrayList();
        HashMap var4 = new HashMap();
        n.F = var4;
        if (0 < var2.length) {
            boolean var5 = var3.add(var2[0]);
            Object var6 = n.F.put(var2[0], var2[0]);
            continue;
        }
        if (0 < var2.length) {
            CameraManager var7 = q.getCameraManager(p0);
            CameraCharacteristics var8 = var7.getCameraCharacteristics(var2[0]);
            Object var9 = var8.get(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (0 < var9.length) {
                if (var9[0] == 11) {
                    StringBuilder var10 = new StringBuilder("Camera2 ");
                    var10.append(var2[0]);
                    var10.append(" is a logical camera backed by two or more physical cameras");
                    String var11 = var10.toString();
                    t.Log(4, var11);
                    Set var12 = var8.getPhysicalCameraIds();
                    Iterator var13 = var12.iterator();
                    boolean var14 = var13.hasNext();
                    if (!var14) { break; }
                    Object var15 = var13.next();
                    int var16 = var3.indexOf(var15);
                    if (var16 == -1) {
                        boolean var17 = var3.add(var15);
                        Object var18 = n.F.put(var15, var2[0]);
                    }
                    StringBuilder var19 = new StringBuilder("Physical camera2 found : ");
                    var19.append(var15);
                    String var20 = var19.toString();
                    t.Log(4, var20);
                    continue;
                }
                continue;
            }
            StringBuilder var21 = new StringBuilder("Camera2 ");
            var21.append(var2[0]);
            var21.append(" is a simple camera");
            String var22 = var21.toString();
            t.Log(4, var22);
            continue;
        }
        int var23 = var3.size();
        Object[] var24 = var3.toArray(new String[var23]);
        return var24;
    }

    public void createCaptureSession(CameraCaptureSession$StateCallback p0) {
        OutputConfiguration var1 = new OutputConfiguration(this.w);
        if (this.E != null) {
            var1.setPhysicalCameraId(this.E);
        }
        List var2 = Collections.singletonList(var1);
        m var3 = new m(this.d);
        SessionConfiguration var4 = new SessionConfiguration(0, var2, var3, p0);
        this.b.createCaptureSession(var4);
        return;
    }

    public String getCameraIdToOpen(Context p0, int p1) {
        String[] var1 = q.getCameraIds(p0);
        Object var2 = n.F.get(var1[p1]);
        boolean var3 = var2.equals(var1[p1]);
        if (var3) {
            this.E = null;
            return var1[p1];
        }
        this.E = var1[p1];
        return var2;
    }

    public CameraCaptureSession$CaptureCallback getCaptureCallback() {
        if (this.s == null) {
            l var1 = new l(this);
            this.s = var1;
        }
        return this.s;
    }
}
