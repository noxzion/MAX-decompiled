package defpackage;

import android.view.ViewGroup;
import java.util.concurrent.ExecutorService;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes2.dex */
public final class ucb extends jgd {
    public final tcb X;

    public ucb(ExecutorService executorService, tcb tcbVar) {
        super(executorService);
        this.X = tcbVar;
    }

    @Override // defpackage.jgd, defpackage.f6c
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void r(w9b w9bVar, int i) {
        q8b q8bVar = (q8b) ((pg7) C(i));
        w9bVar.A(q8bVar);
        if (q8bVar instanceof b7) {
            r6 r6Var = w9bVar instanceof r6 ? (r6) w9bVar : null;
            if (r6Var != null) {
                ((n7d) r6Var.a).setOnSwitchListener(new qe4(new tg9(2, this.X, tcb.class, "onChecked", "onChecked(JZ)V", 0, 12), 2, new h87(1, this.X, tcb.class, "onDisabledClick", "onDisabledClick(J)V", 0, 12)));
            }
        }
    }

    @Override // defpackage.jgd, defpackage.f6c
    public final int l(int i) {
        return ((q8b) ((pg7) C(i))).getL0();
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        int i2 = 536870911 & i;
        if (jjd.m(i2, LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY)) {
            return new r6(viewGroup.getContext());
        }
        if (jjd.m(i2, 2048)) {
            return new axa(viewGroup.getContext(), 1);
        }
        throw new IllegalStateException(("unknown item viewType: " + i).toString());
    }
}
