// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.FileProgressActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.content.ServiceConnection;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;
import ax.m6.a;
import ax.m6.d;
import ax.n.e;
import ax.q0.b;
import ax.r6.i;
import ax.t7.r;
import com.alphainventor.filemanager.service.CommandService;

public class FileProgressActivity extends d implements a {

    private TextView X;
    private r Y;
    private CommandService Z;
    private long n0;
    private boolean o0;
    private ServiceConnection p0;
    private ListView q;

    public FileProgressActivity() {
        super();
        FileProgressActivity$a var2 = new FileProgressActivity$a(this);
        this.p0 = var2;
        return;
    }

    public static CommandService I(FileProgressActivity p0) {
        return p0.Z;
    }

    public static CommandService J(FileProgressActivity p0, CommandService p1) {
        p0.Z = p1;
        return p1;
    }

    public static void L(FileProgressActivity p0) {
        p0.U();
        return;
    }

    public static r M(FileProgressActivity p0) {
        return p0.Y;
    }

    public static r N(FileProgressActivity p0, r p1) {
        p0.Y = p1;
        return p1;
    }

    public static ListView P(FileProgressActivity p0) {
        return p0.q;
    }

    public static void Q(FileProgressActivity p0, int p1) {
        p0.W(p1);
        return;
    }

    private void R() {
        this.o0 = 1;
        Intent var2 = CommandService.j(this, 0);
        boolean var3 = this.bindService(var2, this.p0, 1);
        return;
    }

    private void U() {
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 14]
        }
        this.Z.G(this);
        f var5 = f.k(this);
        var5.b(102);
        return;
    }

    private void V() {
        View var1 = this.findViewById(2131362303);
        this.q = var1;
        View var3 = this.findViewById(2131362307);
        this.X = var3;
        this.q.setEmptyView(var3);
        FileProgressActivity$b var6 = new FileProgressActivity$b(this);
        this.q.setOnItemClickListener(var6);
        return;
    }

    private void W(int p0) {
        if (this.Z != null && this.Z != 0) {
            // jump to target [offset 3]
        }
        if (p0 < 0) {
            // jump to target [offset 31]
        }
        List var7 = this.Z.n();
        int var8 = var7.size();
        if (p0 < var8) {
            // jump to target [offset 3]
        }
        List var12 = this.Z.n();
        Object var13 = var12.get(p0);
        this.Z.I(this, var13, 0);
        return;
    }

    public void T() {
        if (this.o0 == null || this.o0 == 0) {
            // jump to target [offset 17]
        }
        this.o0 = 0;
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 10]
        }
        this.Z.H(this);
        this.unbindService(this.p0);
        return;
    }

    public void X() {
        FileProgressActivity$d var1 = new FileProgressActivity$d(this);
        this.runOnUiThread(var1);
        return;
    }

    public void Y(i p0, int p1, boolean p2) {
        long var1 = SystemClock.uptimeMillis();
        if (p2 != null && p2 != 0) {
            // jump to target [offset 14]
        }
        if (p2 <= 0) {
            // jump to target [offset 3]
        }
        return;
        this.n0 = var1;
        FileProgressActivity$c var10 = new FileProgressActivity$c(this, p1, p0);
        this.runOnUiThread(var10);
        return;
    }

    public boolean isContentClipToPadding(boolean p0) {
        return 0;
    }

    public boolean m() {
        FragmentManager var1 = this.getSupportFragmentManager();
        boolean var2 = var1.M();
        return var2;
    }

    public void onApplyWindowsInsets(b p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 31]
        }
        this.q.setClipToPadding(0);
        int var5 = this.q.getPaddingLeft();
        int var6 = this.q.getPaddingTop();
        int var7 = this.q.getPaddingRight();
        this.q.setPadding(var5, var6, var7, p0.d);
        return;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        this.setContentView(2131558430);
        Window var3 = this.getWindow();
        var3.addFlags(128);
        this.V();
        this.onSetContentView(1);
        this.R();
        return;
    }

    public void onDestroy() {
        this.T();
        super.onDestroy();
        return;
    }

    public void onResume() {
        super.onResume();
        this.U();
        return;
    }

    public e u() {
        return this;
    }
}
