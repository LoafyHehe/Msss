// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.oss.OssLicenseActivity$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.oss;

import android.view.View;
import android.widget.AdapterView;

class OssLicenseActivity$a implements AdapterView$OnItemClickListener {

    final OssLicenseActivity q;

    public OssLicenseActivity$a(OssLicenseActivity p0) {
        this.q = p0;
        super();
        return;
    }

    public void onItemClick(AdapterView p0, View p1, int p2, long p3) {
        Adapter var1 = p0.getAdapter();
        Object var2 = var1.getItem(p2);
        OssLicenseActivity.I(this.q, var2);
        return;
    }
}
