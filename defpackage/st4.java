package defpackage;

import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes.dex */
public final class st4 extends a06 {
    public final /* synthetic */ a06 i;
    public final /* synthetic */ ThreadPoolExecutor j;

    public st4(a06 a06Var, ThreadPoolExecutor threadPoolExecutor) {
        this.i = a06Var;
        this.j = threadPoolExecutor;
    }

    @Override // defpackage.a06
    public final void A(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.j;
        try {
            this.i.A(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // defpackage.a06
    public final void B(o39 o39Var) {
        ThreadPoolExecutor threadPoolExecutor = this.j;
        try {
            this.i.B(o39Var);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
