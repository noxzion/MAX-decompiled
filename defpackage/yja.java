package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class yja implements ue1 {
    public final /* synthetic */ int a;
    public final Object b;

    public yja() {
        this.a = 0;
        this.b = new CopyOnWriteArraySet();
    }

    private final void a(re1 re1Var) {
    }

    private final void b(se1 se1Var) {
    }

    private final void c(te1 te1Var) {
    }

    @Override // defpackage.ue1
    public final void onCallParticipantsAdded(qe1 qe1Var) {
        switch (this.a) {
            case 0:
                if (!qe1Var.b.isEmpty()) {
                    Iterator it = ((CopyOnWriteArraySet) this.b).iterator();
                    while (it.hasNext()) {
                        ((ue1) it.next()).onCallParticipantsAdded(qe1Var);
                    }
                    break;
                }
                break;
            default:
                nu7 nu7Var = (nu7) this.b;
                if (!((gx0) nu7Var.a).s() && !((gx0) nu7Var.a).t1.i().isEmpty()) {
                    gx0 gx0Var = (gx0) nu7Var.a;
                    gx0Var.B(gx0Var.C1.f);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.ue1
    public final void onCallParticipantsChanged(re1 re1Var) {
        switch (this.a) {
            case 0:
                if (!re1Var.a.isEmpty()) {
                    Iterator it = ((CopyOnWriteArraySet) this.b).iterator();
                    while (it.hasNext()) {
                        ((ue1) it.next()).onCallParticipantsChanged(re1Var);
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.ue1
    public final void onCallParticipantsDeAnonimized(se1 se1Var) {
        switch (this.a) {
            case 0:
                if (!se1Var.a.isEmpty()) {
                    Iterator it = ((CopyOnWriteArraySet) this.b).iterator();
                    while (it.hasNext()) {
                        ((ue1) it.next()).onCallParticipantsDeAnonimized(se1Var);
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.ue1
    public final void onCallParticipantsRemoved(te1 te1Var) {
        switch (this.a) {
            case 0:
                if (!te1Var.a.isEmpty()) {
                    Iterator it = ((CopyOnWriteArraySet) this.b).iterator();
                    while (it.hasNext()) {
                        ((ue1) it.next()).onCallParticipantsRemoved(te1Var);
                    }
                    break;
                }
                break;
        }
    }

    public yja(nu7 nu7Var) {
        this.a = 1;
        this.b = nu7Var;
    }
}
