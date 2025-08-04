package androidx.work;

import android.content.Context;
import defpackage.b4d;
import defpackage.ch7;
import defpackage.gh7;
import defpackage.hh7;
import defpackage.lde;
import defpackage.p36;

/* loaded from: classes.dex */
public abstract class Worker extends hh7 {
    public b4d a;

    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public abstract gh7 b();

    @Override // defpackage.hh7
    public final ch7 getForegroundInfoAsync() {
        b4d b4dVar = new b4d();
        getBackgroundExecutor().execute(new p36((Object) this, (Object) b4dVar, false, 28));
        return b4dVar;
    }

    @Override // defpackage.hh7
    public final ch7 startWork() {
        this.a = new b4d();
        getBackgroundExecutor().execute(new lde(9, this));
        return this.a;
    }
}
