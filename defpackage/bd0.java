package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.internal.Symbol;

/* loaded from: classes.dex */
public final class bd0 extends t37 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater X = AtomicReferenceFieldUpdater.newUpdater(bd0.class, Object.class, "_disposer$volatile");
    private volatile /* synthetic */ Object _disposer$volatile;
    public final yv1 b;
    public aj4 c;
    public final /* synthetic */ dd0 o;

    public bd0(dd0 dd0Var, zv1 zv1Var) {
        this.o = dd0Var;
        this.b = zv1Var;
    }

    @Override // defpackage.t37
    public final boolean c() {
        return false;
    }

    @Override // defpackage.t37
    public final void d(Throwable th) {
        yv1 yv1Var = this.b;
        if (th != null) {
            Symbol symbolJ = yv1Var.j(th);
            if (symbolJ != null) {
                yv1Var.q(symbolJ);
                cd0 cd0Var = (cd0) X.get(this);
                if (cd0Var != null) {
                    cd0Var.a();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = dd0.b;
        dd0 dd0Var = this.o;
        if (atomicIntegerFieldUpdater.decrementAndGet(dd0Var) == 0) {
            yc4[] yc4VarArr = dd0Var.a;
            ArrayList arrayList = new ArrayList(yc4VarArr.length);
            for (yc4 yc4Var : yc4VarArr) {
                arrayList.add(yc4Var.m());
            }
            yv1Var.resumeWith(arrayList);
        }
    }
}
