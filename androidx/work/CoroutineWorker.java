package androidx.work;

import android.content.Context;
import defpackage.b4d;
import defpackage.ch7;
import defpackage.ds1;
import defpackage.duf;
import defpackage.h37;
import defpackage.ha4;
import defpackage.hh7;
import defpackage.lp;
import defpackage.n1g;
import defpackage.oi4;
import defpackage.qm;
import defpackage.s37;
import defpackage.su3;
import defpackage.tu3;
import defpackage.xs7;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ContextScope;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/work/CoroutineWorker;", "Lhh7;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime-ktx_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes.dex */
public abstract class CoroutineWorker extends hh7 {
    public final h37 a;
    public final b4d b;
    public final ha4 c;

    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.a = lp.a();
        b4d b4dVar = new b4d();
        this.b = b4dVar;
        b4dVar.c(new ds1(18, this), (qm) ((duf) getTaskExecutor()).a);
        this.c = oi4.a;
    }

    public abstract Object doWork(Continuation continuation);

    @Override // defpackage.hh7
    public final ch7 getForegroundInfoAsync() {
        h37 h37VarA = lp.a();
        ContextScope contextScopeA = n1g.a(this.c.plus(h37VarA));
        s37 s37Var = new s37(h37VarA);
        xs7.E(contextScopeA, null, null, new su3(s37Var, this, null), 3);
        return s37Var;
    }

    @Override // defpackage.hh7
    public final void onStopped() {
        this.b.cancel(false);
    }

    @Override // defpackage.hh7
    public final ch7 startWork() {
        xs7.E(n1g.a(this.c.plus(this.a)), null, null, new tu3(this, null), 3);
        return this.b;
    }
}
