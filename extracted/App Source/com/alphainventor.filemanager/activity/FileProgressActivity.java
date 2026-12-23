// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        FileProgressActivity$a var1 = new FileProgressActivity$a(this);
        this.p0 = var1;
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
        this.o0 = true;
        Intent var1 = CommandService.j(this, false);
        boolean var2 = this.bindService(var1, this.p0, 1);
        return;
    }

    private void U() {
        if (this.Z != null) {
            this.Z.G(this);
            f var1 = f.k(this);
            var1.b(102);
        }
        return;
    }

    private void V() {
        View var1 = this.findViewById(2131362303);
        this.q = var1;
        View var2 = this.findViewById(2131362307);
        this.X = var2;
        this.q.setEmptyView(var2);
        FileProgressActivity$b var3 = new FileProgressActivity$b(this);
        this.q.setOnItemClickListener(var3);
        return;
    }

    private void W(int p0) {
        if (this.Z == null) {
        } else {
            if (p0 >= 0) {
                List var1 = this.Z.n();
                int var2 = var1.size();
                if (p0 >= var2) {
                } else {
                    List var3 = this.Z.n();
                    Object var4 = var3.get(p0);
                    this.Z.I(this, var4, false);
                }
            }
        }
        return;
    }

    public void T() {
        if (this.o0) {
            this.o0 = false;
            if (this.Z != null) {
                this.Z.H(this);
                this.unbindService(this.p0);
            }
        }
        return;
    }

    public void X() {
        FileProgressActivity$d var1 = new FileProgressActivity$d(this);
        this.runOnUiThread(var1);
        return;
    }

    public void Y(i p0, int p1, boolean p2) {
        long var1 = SystemClock.uptimeMillis();
        if (!p2) {
            if (p2 > 0) {
            } else {
                return;
            }
        }
        this.n0 = var1;
        FileProgressActivity$c var2 = new FileProgressActivity$c(this, p1, p0);
        this.runOnUiThread(var2);
        return;
    }

    public boolean isContentClipToPadding(boolean p0) {
        return false;
    }

    public boolean m() {
        FragmentManager var1 = this.getSupportFragmentManager();
        boolean var2 = var1.M();
        return var2;
    }

    public void onApplyWindowsInsets(b p0, boolean p1) {
        if (!p1) {
            this.q.setClipToPadding(false);
            int var1 = this.q.getPaddingLeft();
            int var2 = this.q.getPaddingTop();
            int var3 = this.q.getPaddingRight();
            this.q.setPadding(var1, var2, var3, p0.d);
        }
        return;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        this.setContentView(2131558430);
        Window var1 = this.getWindow();
        var1.addFlags(128);
        this.V();
        this.onSetContentView(true);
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
