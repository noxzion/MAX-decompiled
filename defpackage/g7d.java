package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public final class g7d extends jgd {
    public final f7d X;

    public g7d(f7d f7dVar, ExecutorService executorService) {
        super(executorService);
        this.X = f7dVar;
    }

    @Override // defpackage.jgd, defpackage.f6c
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void r(q7d q7dVar, int i) {
        e7d e7dVar = (e7d) ((pg7) C(i));
        View view = q7dVar.a;
        ((n7d) view).setModelItem(e7dVar);
        f7d f7dVar = this.X;
        q7dVar.J0 = f7dVar;
        if (e7dVar.f() instanceof z6d) {
            ((n7d) view).setOnSwitchCheckedListener(new bk(15, f7dVar));
        } else {
            ((n7d) view).setOnSwitchListener(null);
        }
        a24.Z(view, 300L, new p7d(f7dVar, 0, e7dVar));
    }

    @Override // defpackage.f6c
    public final void s(b7c b7cVar, int i, List list) {
        q7d q7dVar = (q7d) b7cVar;
        if (!(!list.isEmpty())) {
            r(q7dVar, i);
            return;
        }
        c7d c7dVar = new c7d(7);
        for (Object obj : list) {
            c7d c7dVar2 = obj instanceof c7d ? (c7d) obj : null;
            if (c7dVar2 != null) {
                c7dVar.M1(c7dVar2);
            }
        }
        q7dVar.B((e7d) this.o.f.get(i), c7dVar);
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        return new q7d(new n7d(viewGroup.getContext(), null));
    }
}
