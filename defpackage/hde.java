package defpackage;

import bolts.Task;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class hde implements dr3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ wde b;
    public final /* synthetic */ dr3 c;
    public final /* synthetic */ Executor d;

    public /* synthetic */ hde(wde wdeVar, dr3 dr3Var, Executor executor, int i) {
        this.a = i;
        this.b = wdeVar;
        this.c = dr3Var;
        this.d = executor;
    }

    @Override // defpackage.dr3
    public final Object a(Task task) {
        switch (this.a) {
            case 0:
                Task.completeImmediately(this.b, this.c, task, this.d, null);
                break;
            default:
                Task.completeAfterTask(this.b, this.c, task, this.d, null);
                break;
        }
        return null;
    }
}
