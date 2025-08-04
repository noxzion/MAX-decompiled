package defpackage;

import androidx.work.WorkRequest;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import one.me.sdk.tasks.TaskMonitor$TaskMonitorWorker;

/* loaded from: classes2.dex */
public final class gee {
    public static final /* synthetic */ int b = 0;
    public final mtf a;

    public gee(mtf mtfVar) {
        this.a = mtfVar;
        yma ymaVar = (yma) ((xma) ((xma) new xma(TaskMonitor$TaskMonitorWorker.class, 6L, TimeUnit.HOURS).setConstraints(new if3(1, false, true, false, false, -1L, -1L, o23.w0(new LinkedHashSet())))).addTag("TASK_MONITOR_PERIODIC_TASK")).build();
        udd.q("gee", "work " + ymaVar.getId() + " try to add TASK_MONITOR_PERIODIC_TASK request");
        mtf.e(mtfVar, "TASK_MONITOR_PERIODIC_TASK", 2, ymaVar, false, 24);
    }

    public final void a() {
        cfa cfaVar = (cfa) ((bfa) ((bfa) new bfa(TaskMonitor$TaskMonitorWorker.class).setBackoffCriteria(he0.a, WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS)).addTag("TASK_MONITOR_ONE_TIME_TASK")).build();
        udd.q("gee", "work " + cfaVar.getId() + " try to add TASK_MONITOR_ONE_TIME_TASK request");
        this.a.b("TASK_MONITOR_ONE_TIME_TASK", a35.b, cfaVar, false).m();
    }
}
