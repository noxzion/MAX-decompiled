package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class dd0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(dd0.class, "notCompletedCount$volatile");
    public final yc4[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public dd0(yc4[] yc4VarArr) {
        this.a = yc4VarArr;
        this.notCompletedCount$volatile = yc4VarArr.length;
    }

    public final Object a(Continuation continuation) {
        zv1 zv1Var = new zv1(1, urd.y(continuation));
        zv1Var.n();
        g37[] g37VarArr = this.a;
        int length = g37VarArr.length;
        bd0[] bd0VarArr = new bd0[length];
        for (int i = 0; i < length; i++) {
            g37 g37Var = g37VarArr[i];
            ((i47) g37Var).start();
            bd0 bd0Var = new bd0(this, zv1Var);
            bd0Var.c = lp.t(g37Var, true, bd0Var);
            bd0VarArr[i] = bd0Var;
        }
        cd0 cd0Var = new cd0(bd0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            bd0 bd0Var2 = bd0VarArr[i2];
            bd0Var2.getClass();
            bd0.X.set(bd0Var2, cd0Var);
        }
        if (!(zv1.o.get(zv1Var) instanceof dl9)) {
            cd0Var.a();
        } else {
            bm3.s(zv1Var, cd0Var);
        }
        return zv1Var.m();
    }
}
