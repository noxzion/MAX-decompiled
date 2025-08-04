package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class yf6 implements Executor {
    public static volatile yf6 c;
    public final /* synthetic */ int a;
    public final Object b;

    public yf6(Looper looper) {
        this.a = 1;
        this.b = new z59(looper, 5);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.a) {
            case 0:
                ((ExecutorService) this.b).execute(runnable);
                break;
            default:
                ((z59) this.b).post(runnable);
                break;
        }
    }

    public yf6() {
        this.a = 0;
        this.b = Executors.newSingleThreadExecutor(new xf6());
    }
}
