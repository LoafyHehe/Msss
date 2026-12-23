// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.oss.OssLicenseActivity$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.oss;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import java.util.List;

class OssLicenseActivity$c extends ArrayAdapter {

    public OssLicenseActivity$c(Context p0, List p1) {
        super(p0, 0, p1);
        return;
    }

    public View getView(int p0, View p1, ViewGroup p2) {
        Context var1 = this.getContext();
        LayoutInflater var2 = LayoutInflater.from(var1);
        View var3 = var2.inflate(2131558581, null, false);
        View var4 = var3.findViewById(2131362464);
        Object var5 = this.getItem(p0);
        var4.setText(var5.q);
        return var3;
    }
}
