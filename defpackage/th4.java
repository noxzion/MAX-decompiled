package defpackage;

import bolts.Task;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class th4 implements dr3 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public th4(vh4 vh4Var, wz6 wz6Var, z4b z4bVar, ah0 ah0Var) {
        this.e = vh4Var;
        this.b = wz6Var;
        this.c = z4bVar;
        this.d = ah0Var;
    }

    @Override // defpackage.dr3
    public final Object a(Task task) {
        switch (this.a) {
            case 0:
                boolean zIsCancelled = task.isCancelled();
                ah0 ah0Var = (ah0) this.d;
                c5b c5bVar = (c5b) this.b;
                z4b z4bVar = (z4b) this.c;
                if (zIsCancelled || (task.isFaulted() && (task.getError() instanceof CancellationException))) {
                    c5bVar.k(z4bVar, "DiskCacheProducer");
                    ah0Var.c();
                } else {
                    boolean zIsFaulted = task.isFaulted();
                    vh4 vh4Var = (vh4) this.e;
                    if (zIsFaulted) {
                        c5bVar.d(z4bVar, "DiskCacheProducer", task.getError(), null);
                        vh4Var.d.a(ah0Var, z4bVar);
                    } else {
                        ax4 ax4Var = (ax4) task.getResult();
                        if (ax4Var != null) {
                            c5bVar.a(z4bVar, "DiskCacheProducer", vh4.c((wz6) c5bVar, z4bVar, true, ax4Var.o()));
                            c5bVar.e(z4bVar, "DiskCacheProducer", true);
                            ((ji0) z4bVar).h("disk", "default");
                            ah0Var.i(1.0f);
                            ah0Var.g(1, ax4Var);
                            ax4Var.close();
                        } else {
                            c5bVar.a(z4bVar, "DiskCacheProducer", vh4.c((wz6) c5bVar, z4bVar, false, 0));
                            vh4Var.d.a(ah0Var, z4bVar);
                        }
                    }
                }
                return null;
            default:
                if (!((Boolean) ((Callable) this.b).call()).booleanValue()) {
                    return Task.forResult(null);
                }
                Task taskForResult = Task.forResult(null);
                dr3 dr3Var = (dr3) this.c;
                Executor executor = (Executor) this.d;
                return taskForResult.onSuccessTask(dr3Var, executor).onSuccessTask((dr3) ((u5g) this.e).b, executor);
        }
    }

    public th4(Callable callable, dr3 dr3Var, Executor executor, u5g u5gVar) {
        this.b = callable;
        this.c = dr3Var;
        this.d = executor;
        this.e = u5gVar;
    }
}
