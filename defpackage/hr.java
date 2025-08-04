package defpackage;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public final class hr extends urd {
    public static volatile hr k;
    public static final gr l = new gr(0);
    public final cb4 j = new cb4();

    public static hr U() {
        if (k != null) {
            return k;
        }
        synchronized (hr.class) {
            try {
                if (k == null) {
                    k = new hr();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return k;
    }

    public final boolean V() {
        this.j.getClass();
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public final void W(Runnable runnable) {
        cb4 cb4Var = this.j;
        if (cb4Var.l == null) {
            synchronized (cb4Var.j) {
                try {
                    if (cb4Var.l == null) {
                        cb4Var.l = Handler.createAsync(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        cb4Var.l.post(runnable);
    }
}
