package defpackage;

import android.view.ViewGroup;
import java.util.concurrent.ExecutorService;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class pc2 extends jgd {
    public final oc2 X;

    public pc2(ExecutorService executorService, oc2 oc2Var) {
        super(executorService);
        this.X = oc2Var;
    }

    @Override // defpackage.jgd, defpackage.f6c
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void r(qc2 qc2Var, int i) {
        rh8 rh8Var = (rh8) ((pg7) C(i));
        if (rh8Var instanceof oh8) {
            qc2Var.F(rh8Var, new f(1, this.X, oc2.class, "onAttachClick", "onAttachClick(Lone/me/profile/screens/media/model/MediaUiMessage;)V", 0, 8), new zv(2, this.X, oc2.class, "onAttachLongClick", "onAttachLongClick(Lone/me/profile/screens/media/model/MediaUiMessage;Landroid/view/View;)V", 0, 3));
            return;
        }
        if (!(rh8Var instanceof ph8)) {
            if (rh8Var instanceof qh8) {
                qc2Var.F(rh8Var, new f(1, this.X, oc2.class, "onAttachClick", "onAttachClick(Lone/me/profile/screens/media/model/MediaUiMessage;)V", 0, 11), new zv(2, this.X, oc2.class, "onAttachLongClick", "onAttachLongClick(Lone/me/profile/screens/media/model/MediaUiMessage;Landroid/view/View;)V", 0, 5));
                return;
            } else {
                if (!(rh8Var instanceof jh8)) {
                    throw new NoWhenBranchMatchedException();
                }
                qc2Var.F(rh8Var, new f(1, this.X, oc2.class, "onAttachClick", "onAttachClick(Lone/me/profile/screens/media/model/MediaUiMessage;)V", 0, 12), new zv(2, this.X, oc2.class, "onAttachLongClick", "onAttachLongClick(Lone/me/profile/screens/media/model/MediaUiMessage;Landroid/view/View;)V", 0, 6));
                return;
            }
        }
        ca2 ca2Var = qc2Var instanceof ca2 ? (ca2) qc2Var : null;
        if (ca2Var != null) {
            ph8 ph8Var = (ph8) rh8Var;
            f fVar = new f(1, this.X, oc2.class, "onAttachClick", "onAttachClick(Lone/me/profile/screens/media/model/MediaUiMessage;)V", 0, 9);
            zv zvVar = new zv(2, this.X, oc2.class, "onAttachLongClick", "onAttachLongClick(Lone/me/profile/screens/media/model/MediaUiMessage;Landroid/view/View;)V", 0, 4);
            f fVar2 = new f(1, this.X, oc2.class, "onLinkLongClick", "onLinkLongClick(Lone/me/profile/screens/media/model/MediaUiMessage$Link;)V", 0, 10);
            nc2 nc2Var = (nc2) ca2Var.a;
            ca2Var.A(ph8Var);
            a24.Z(nc2Var, 300L, new aa2(fVar, ph8Var, 0));
            nc2Var.setOnLongClickListener(new ba2(zvVar, ph8Var, ca2Var, 0));
            nc2Var.setLinkOnLongClickListener(new eb1(fVar2, 1, ph8Var));
            nc2Var.setOnLinkClickListener(new aa2(fVar2, ph8Var, 1));
        }
    }

    @Override // defpackage.jgd, defpackage.f6c
    public final int l(int i) {
        return ((rh8) this.o.f.get(i)).getL0();
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        int iOrdinal = ((ie2) ie2.o.get(i)).ordinal();
        if (iOrdinal == 0) {
            return new e32(new td2(viewGroup.getContext(), null), 2);
        }
        if (iOrdinal == 1) {
            return new e32(new mc2(viewGroup.getContext(), null), 1);
        }
        if (iOrdinal == 2) {
            return new ca2(new nc2(viewGroup.getContext(), null));
        }
        if (iOrdinal == 3) {
            return new e32(new ua2(viewGroup.getContext(), null), 0);
        }
        throw new NoWhenBranchMatchedException();
    }
}
