package one.me.sdk.tasks;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import defpackage.ajb;
import defpackage.bu9;
import defpackage.eh7;
import defpackage.ek8;
import defpackage.f03;
import defpackage.fee;
import defpackage.gh7;
import defpackage.ho0;
import defpackage.i15;
import defpackage.jee;
import defpackage.lqc;
import defpackage.luf;
import defpackage.mbe;
import defpackage.nbe;
import defpackage.o1d;
import defpackage.o23;
import defpackage.ps9;
import defpackage.qmc;
import defpackage.u1c;
import defpackage.udd;
import defpackage.xs7;
import defpackage.xv9;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"one/me/sdk/tasks/TaskMonitor$TaskMonitorWorker", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "Ljee;", "taskRepository", "Lmbe;", "schedulers", "Lluf;", "workerService", "Lf03;", "clientPrefs", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Ljee;Lmbe;Lluf;Lf03;)V", "tamtam-android-sdk_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class TaskMonitor$TaskMonitorWorker extends Worker {
    public final f03 X;
    public final ho0 Y;
    public final jee b;
    public final mbe c;
    public final luf o;

    public TaskMonitor$TaskMonitorWorker(Context context, WorkerParameters workerParameters, jee jeeVar, mbe mbeVar, luf lufVar, f03 f03Var) {
        super(context, workerParameters);
        this.b = jeeVar;
        this.c = mbeVar;
        this.o = lufVar;
        this.X = f03Var;
        this.Y = new ho0(1);
    }

    @Override // androidx.work.Worker
    public final gh7 b() {
        Boolean bool;
        Throwable th;
        udd.p("gee", "work %s started at %s", getId(), Integer.valueOf(System.identityHashCode(this)));
        if (!c()) {
            udd.q("gee", "work " + getId() + " No tasks to be executed");
            return gh7.b();
        }
        ((lqc) this.X).w(true);
        o1d.y(this.o);
        ajb ajbVar = this.b.c;
        fee feeVar = new fee(this);
        ajbVar.getClass();
        ps9 ps9Var = new ps9(ajbVar, feeVar, 2);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        qmc qmcVar = (qmc) ((nbe) this.c).c.getValue();
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(qmcVar, "scheduler is null");
        xv9 xv9Var = new xv9(ps9Var, 15000L, timeUnit, qmcVar);
        fee feeVar2 = new fee(this);
        ho0 ho0Var = this.Y;
        Objects.requireNonNull(ho0Var, "observer is null");
        try {
            xv9Var.a(new bu9(ho0Var, feeVar2, 1));
            try {
                if (ho0Var.getCount() != 0) {
                    try {
                        ho0Var.await();
                    } catch (InterruptedException e) {
                        ho0Var.f();
                        throw i15.f(e);
                    }
                }
                th = ho0Var.b;
            } catch (Throwable th2) {
                udd.s("gee", "work " + getId() + " Exception", th2);
                bool = null;
            }
            if (th != null) {
                throw i15.f(th);
            }
            bool = (Boolean) ho0Var.a;
            if (bool == null) {
                udd.s("gee", "work " + getId() + " result null. Set failure state", null);
                return gh7.a();
            }
            if (bool.booleanValue()) {
                udd.q("gee", "work " + getId() + " finished");
                return gh7.b();
            }
            udd.T("gee", "work " + getId() + " Timeout. Set retry state", new Object[0]);
            return new eh7();
        } catch (NullPointerException e2) {
            throw e2;
        } catch (Throwable th3) {
            ek8.a0(th3);
            xs7.F(th3);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th3);
            throw nullPointerException;
        }
    }

    public final boolean c() throws IOException {
        jee jeeVar = this.b;
        int iK = jeeVar.k();
        udd.q("gee", "work " + getId() + " Task count to be executed = " + iK);
        if (1 <= iK && iK < 10) {
            String strC0 = o23.c0(jeeVar.m(), "; ", null, null, new u1c(19), 30);
            udd.q("gee", "work " + getId() + " Last task to execute: " + strC0);
        }
        return iK > 0;
    }

    @Override // defpackage.hh7
    public final void onStopped() {
        udd.q("gee", "work " + getId() + " requested to stop " + System.identityHashCode(this));
        ho0 ho0Var = this.Y;
        ho0Var.f();
        ho0Var.countDown();
        udd.q("gee", "work " + getId() + " stopped " + System.identityHashCode(this));
    }
}
