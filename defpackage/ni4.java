package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class ni4 implements Executor {
    public final ju3 a;

    public ni4(ju3 ju3Var) {
        this.a = ju3Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        bw4 bw4Var = bw4.a;
        ju3 ju3Var = this.a;
        if (ju3Var.isDispatchNeeded(bw4Var)) {
            ju3Var.mo16dispatch(bw4Var, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        return this.a.toString();
    }
}
