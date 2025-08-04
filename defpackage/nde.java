package defpackage;

import bolts.Task;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class nde implements dr3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ wde c;

    public /* synthetic */ nde(AtomicBoolean atomicBoolean, wde wdeVar, int i) {
        this.a = i;
        this.b = atomicBoolean;
        this.c = wdeVar;
    }

    @Override // defpackage.dr3
    public final Object a(Task task) {
        switch (this.a) {
            case 0:
                if (!this.b.compareAndSet(false, true)) {
                    task.getError();
                    break;
                } else {
                    this.c.c(task);
                    break;
                }
            default:
                if (!this.b.compareAndSet(false, true)) {
                    task.getError();
                    break;
                } else {
                    this.c.c(task);
                    break;
                }
        }
        return null;
    }
}
