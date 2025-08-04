package defpackage;

import one.me.sdk.tasks.TaskMonitor$TaskMonitorWorker;

/* loaded from: classes2.dex */
public final class fee implements v1b, j26 {
    public final /* synthetic */ TaskMonitor$TaskMonitorWorker a;

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        udd.s("gee", "work " + this.a.getId() + " on error", (Throwable) obj);
        return Boolean.FALSE;
    }

    @Override // defpackage.v1b
    public boolean test(Object obj) {
        TaskMonitor$TaskMonitorWorker taskMonitor$TaskMonitorWorker = this.a;
        udd.q("gee", "work " + taskMonitor$TaskMonitorWorker.getId() + " Receive task remove callback");
        return taskMonitor$TaskMonitorWorker.c();
    }
}
