package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class c27 implements Executor {
    public static volatile c27 c;
    public final /* synthetic */ int a;
    public final Object b;

    public c27(ExecutorService executorService) {
        this.a = 2;
        this.b = executorService;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.a) {
            case 0:
                ((ExecutorService) this.b).execute(runnable);
                break;
            case 1:
                ((Handler) this.b).post(runnable);
                break;
            case 2:
                ((Executor) this.b).execute(new kjc(runnable, 0));
                break;
            default:
                ((z59) this.b).post(runnable);
                break;
        }
    }

    public c27(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new Handler(Looper.getMainLooper());
                break;
            case 2:
            default:
                this.b = Executors.newFixedThreadPool(2, new l30(3));
                break;
            case 3:
                z59 z59Var = new z59(Looper.getMainLooper(), 3, false);
                Looper.getMainLooper();
                this.b = z59Var;
                break;
        }
    }
}
