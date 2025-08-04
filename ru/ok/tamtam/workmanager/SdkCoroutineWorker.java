package ru.ok.tamtam.workmanager;

import android.content.Context;
import androidx.work.WorkerParameters;
import defpackage.b4d;
import defpackage.ch7;
import defpackage.d73;
import defpackage.duf;
import defpackage.h37;
import defpackage.hh7;
import defpackage.hu5;
import defpackage.i47;
import defpackage.jh4;
import defpackage.ju3;
import defpackage.jue;
import defpackage.kae;
import defpackage.lp;
import defpackage.n1g;
import defpackage.n3a;
import defpackage.nqc;
import defpackage.oqc;
import defpackage.p36;
import defpackage.pqc;
import defpackage.pu3;
import defpackage.pzb;
import defpackage.q36;
import defpackage.qm;
import defpackage.qqc;
import defpackage.r0;
import defpackage.r7e;
import defpackage.rqc;
import defpackage.s37;
import defpackage.t2a;
import defpackage.t97;
import defpackage.urd;
import defpackage.xs7;
import defpackage.zv1;
import defpackage.zy3;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ContextScope;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\b¢\u0006\u0004\b\u0017\u0010\u000bJ\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020 8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010'\u001a\u00020&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lru/ok/tamtam/workmanager/SdkCoroutineWorker;", "Lhh7;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Lch7;", "Lgh7;", "startWork", "()Lch7;", "Ljue;", "onStopWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzy3;", "data", "setProgress", "(Lzy3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lhu5;", "foregroundInfo", "setForeground", "(Lhu5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getForegroundInfoAsync", "onStopped", "()V", "Ld73;", "job", "Ld73;", "Lb4d;", "future", "Lb4d;", "Lkae;", "tamComponent$delegate", "Lt97;", "getTamComponent", "()Lkae;", "tamComponent", "Lju3;", "coroutineContext", "Lju3;", "getCoroutineContext", "()Lju3;", "tamtam-android-sdk_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public abstract class SdkCoroutineWorker extends hh7 {
    private final ju3 coroutineContext;
    private final b4d future;
    private final d73 job;

    /* renamed from: tamComponent$delegate, reason: from kotlin metadata */
    private final t97 tamComponent;

    public SdkCoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.job = lp.a();
        b4d b4dVar = new b4d();
        this.future = b4dVar;
        b4dVar.c(new pzb(8, this), (qm) ((duf) getTaskExecutor()).a);
        this.tamComponent = new r7e(new t2a(context, 26));
        this.coroutineContext = ((n3a) ((nqc) getTamComponent()).s()).a();
    }

    public static void b(SdkCoroutineWorker sdkCoroutineWorker) {
        if (sdkCoroutineWorker.future.a instanceof r0) {
            ((i47) sdkCoroutineWorker.job).cancel((CancellationException) null);
        }
    }

    public static /* synthetic */ Object getForegroundInfo$suspendImpl(SdkCoroutineWorker sdkCoroutineWorker, Continuation<? super hu5> continuation) {
        throw new IllegalStateException("Not implemented");
    }

    public static /* synthetic */ Object onStopWork$suspendImpl(SdkCoroutineWorker sdkCoroutineWorker, Continuation<? super jue> continuation) {
        return jue.a;
    }

    public abstract Object doWork(Continuation continuation);

    /* renamed from: getCoroutineContext, reason: from getter */
    public ju3 getC() {
        return this.coroutineContext;
    }

    public Object getForegroundInfo(Continuation continuation) {
        return getForegroundInfo$suspendImpl(this, continuation);
    }

    @Override // defpackage.hh7
    public final ch7 getForegroundInfoAsync() {
        h37 h37VarA = lp.a();
        ContextScope contextScopeA = n1g.a(getC().plus(h37VarA));
        s37 s37Var = new s37(h37VarA);
        xs7.E(contextScopeA, null, null, new oqc(s37Var, this, null), 3);
        return s37Var;
    }

    public final kae getTamComponent() {
        return (kae) this.tamComponent.getValue();
    }

    public Object onStopWork(Continuation<? super jue> continuation) {
        return onStopWork$suspendImpl(this, continuation);
    }

    @Override // defpackage.hh7
    public final void onStopped() {
        this.future.cancel(false);
        xs7.E(n1g.a(getC().plus(this.job)), null, null, new pqc(this, null), 3);
    }

    public final Object setForeground(hu5 hu5Var, Continuation<? super jue> continuation) throws Throwable {
        ch7 foregroundAsync = setForegroundAsync(hu5Var);
        if (foregroundAsync.isDone()) {
            try {
                foregroundAsync.get();
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    throw e;
                }
                throw cause;
            }
        } else {
            zv1 zv1Var = new zv1(1, urd.y(continuation));
            zv1Var.n();
            foregroundAsync.c(new p36(zv1Var, 19, foregroundAsync), jh4.a);
            zv1Var.d(new qqc(foregroundAsync, 0));
            Object objM = zv1Var.m();
            if (objM == pu3.a) {
                return objM;
            }
        }
        return jue.a;
    }

    public final Object setProgress(zy3 zy3Var, Continuation<? super jue> continuation) throws Throwable {
        ch7 progressAsync = setProgressAsync(zy3Var);
        if (progressAsync.isDone()) {
            try {
                progressAsync.get();
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    throw e;
                }
                throw cause;
            }
        } else {
            zv1 zv1Var = new zv1(1, urd.y(continuation));
            zv1Var.n();
            progressAsync.c(new q36(zv1Var, 17, progressAsync), jh4.a);
            zv1Var.d(new qqc(progressAsync, 1));
            Object objM = zv1Var.m();
            if (objM == pu3.a) {
                return objM;
            }
        }
        return jue.a;
    }

    @Override // defpackage.hh7
    public final ch7 startWork() {
        xs7.E(n1g.a(getC().plus(this.job)), null, null, new rqc(this, null), 3);
        return this.future;
    }
}
