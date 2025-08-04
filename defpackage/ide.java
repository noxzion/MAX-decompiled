package defpackage;

import bolts.Task;

/* loaded from: classes.dex */
public final class ide implements dr3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ dr3 b;

    public /* synthetic */ ide(dr3 dr3Var, int i) {
        this.a = i;
        this.b = dr3Var;
    }

    @Override // defpackage.dr3
    public final Object a(Task task) {
        switch (this.a) {
            case 0:
                return task.isFaulted() ? Task.forError(task.getError()) : task.isCancelled() ? Task.cancelled() : task.continueWith(this.b);
            default:
                return task.isFaulted() ? Task.forError(task.getError()) : task.isCancelled() ? Task.cancelled() : task.continueWithTask(this.b);
        }
    }
}
