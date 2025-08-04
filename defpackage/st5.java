package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class st5 implements ot4 {
    public Handler X;
    public Executor Y;
    public ThreadPoolExecutor Z;
    public final Context a;
    public final bd4 b;
    public final zl3 c;
    public final Object o;
    public a06 w0;

    public st5(Context context, bd4 bd4Var) {
        zl3 zl3Var = tt5.i;
        this.o = new Object();
        e07.o(context, "Context cannot be null");
        this.a = context.getApplicationContext();
        this.b = bd4Var;
        this.c = zl3Var;
    }

    public final void a() {
        synchronized (this.o) {
            try {
                this.w0 = null;
                Handler handler = this.X;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.X = null;
                ThreadPoolExecutor threadPoolExecutor = this.Z;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.Y = null;
                this.Z = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.o) {
            try {
                if (this.w0 == null) {
                    return;
                }
                if (this.Y == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new v93(0, "emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.Z = threadPoolExecutor;
                    this.Y = threadPoolExecutor;
                }
                this.Y.execute(new oc4(22, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ot4
    public final void c(a06 a06Var) {
        synchronized (this.o) {
            this.w0 = a06Var;
        }
        b();
    }

    public final cu5 d() {
        try {
            zl3 zl3Var = this.c;
            Context context = this.a;
            bd4 bd4Var = this.b;
            zl3Var.getClass();
            og0 og0VarR = js.r(context, bd4Var);
            int i = og0VarR.b;
            if (i != 0) {
                throw new RuntimeException(rf0.f(i, "fetchFonts failed (", ")"));
            }
            cu5[] cu5VarArr = (cu5[]) og0VarR.c;
            if (cu5VarArr == null || cu5VarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return cu5VarArr[0];
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("provider not found", e);
        }
    }
}
