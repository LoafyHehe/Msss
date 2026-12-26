// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: android.support.v4.os.ResultReceiver$MyResultReceiver (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package android.support.v4.os;

import android.os.Bundle;

class ResultReceiver$MyResultReceiver extends IResultReceiver$Stub {

    final ResultReceiver this$0;

    ResultReceiver$MyResultReceiver(ResultReceiver p0) {
        this.this$0 = p0;
        super();
        return;
    }

    public void send(int p0, Bundle p1) {
        if (this.this$0.mHandler != null) {
            ResultReceiver$MyRunnable var1 = new ResultReceiver$MyRunnable(this.this$0, p0, p1);
            boolean var2 = this.this$0.mHandler.post(var1);
        } else {
            this.this$0.onReceiveResult(p0, p1);
        }
        return;
    }
}
