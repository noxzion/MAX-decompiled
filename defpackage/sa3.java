package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class sa3 {
    public final Executor a;
    public final Executor b;
    public final iuf c;
    public final cqc d;
    public final gvf e;
    public final int f;
    public final int g;
    public final int h;

    public sa3(di9 di9Var) {
        Executor executor = (Executor) di9Var.b;
        if (executor == null) {
            this.a = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new pa3(false));
        } else {
            this.a = executor;
        }
        Executor executor2 = (Executor) di9Var.d;
        if (executor2 == null) {
            this.b = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new pa3(true));
        } else {
            this.b = executor2;
        }
        iuf iufVar = (iuf) di9Var.c;
        if (iufVar == null) {
            String str = iuf.a;
            this.c = new huf();
        } else {
            this.c = iufVar;
        }
        this.d = new cqc();
        this.e = new gvf(12);
        this.f = 4;
        this.g = Integer.MAX_VALUE;
        this.h = di9Var.a;
    }
}
