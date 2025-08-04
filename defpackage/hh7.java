package defpackage;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.work.WorkerParameters;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class hh7 {
    private Context mAppContext;
    private volatile boolean mStopped;
    private boolean mUsed;
    private WorkerParameters mWorkerParams;

    public hh7(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.mAppContext = context;
        this.mWorkerParams = workerParameters;
    }

    public final Context getApplicationContext() {
        return this.mAppContext;
    }

    public Executor getBackgroundExecutor() {
        return this.mWorkerParams.f;
    }

    public ch7 getForegroundInfoAsync() {
        b4d b4dVar = new b4d();
        b4dVar.k(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return b4dVar;
    }

    public final UUID getId() {
        return this.mWorkerParams.a;
    }

    public final zy3 getInputData() {
        return this.mWorkerParams.b;
    }

    public final Network getNetwork() {
        return (Network) this.mWorkerParams.d.o;
    }

    public final int getRunAttemptCount() {
        return this.mWorkerParams.e;
    }

    public final Set<String> getTags() {
        return this.mWorkerParams.c;
    }

    public bee getTaskExecutor() {
        return this.mWorkerParams.g;
    }

    public final List<String> getTriggeredContentAuthorities() {
        return (List) this.mWorkerParams.d.b;
    }

    public final List<Uri> getTriggeredContentUris() {
        return (List) this.mWorkerParams.d.c;
    }

    public iuf getWorkerFactory() {
        return this.mWorkerParams.h;
    }

    public final boolean isStopped() {
        return this.mStopped;
    }

    public final boolean isUsed() {
        return this.mUsed;
    }

    public void onStopped() {
    }

    public final ch7 setForegroundAsync(hu5 hu5Var) {
        ku5 ku5Var = this.mWorkerParams.j;
        Context applicationContext = getApplicationContext();
        UUID id = getId();
        atf atfVar = (atf) ku5Var;
        atfVar.getClass();
        b4d b4dVar = new b4d();
        atfVar.a.c(new s18(atfVar, b4dVar, id, hu5Var, applicationContext, 2));
        return b4dVar;
    }

    public ch7 setProgressAsync(zy3 zy3Var) {
        kgb kgbVar = this.mWorkerParams.i;
        getApplicationContext();
        UUID id = getId();
        ttf ttfVar = (ttf) kgbVar;
        ttfVar.getClass();
        b4d b4dVar = new b4d();
        ttfVar.b.c(new kuf(ttfVar, id, zy3Var, b4dVar, 7));
        return b4dVar;
    }

    public final void setUsed() {
        this.mUsed = true;
    }

    public abstract ch7 startWork();

    public final void stop() {
        this.mStopped = true;
        onStopped();
    }
}
