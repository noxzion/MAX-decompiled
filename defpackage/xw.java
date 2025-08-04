package defpackage;

import android.os.Process;

/* loaded from: classes.dex */
public final class xw extends Thread {
    public final /* synthetic */ int a = 0;

    public /* synthetic */ xw(String str) {
        super(str);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        ax axVarF;
        switch (this.a) {
            case 0:
                break;
            case 1:
            default:
                super.run();
                return;
            case 2:
                Process.setThreadPriority(19);
                synchronized (this) {
                    while (true) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                            return;
                        }
                    }
                }
        }
        while (true) {
            try {
                synchronized (ax.class) {
                    ax axVar = ax.j;
                    axVarF = udd.f();
                    if (axVarF == ax.j) {
                        ax.j = null;
                        return;
                    }
                }
                if (axVarF != null) {
                    axVarF.l();
                }
            } catch (InterruptedException unused2) {
                continue;
            }
        }
    }

    public /* synthetic */ xw(String str, Runnable runnable) {
        super(runnable, str);
    }

    public /* synthetic */ xw(ThreadGroup threadGroup, String str) {
        super(threadGroup, str);
    }
}
