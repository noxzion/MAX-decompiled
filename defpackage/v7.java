package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class v7 implements qx0 {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // defpackage.qx0
    public final void onActiveParticipantUpdated(px0 px0Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((qx0) it.next()).onActiveParticipantUpdated(px0Var);
        }
    }

    @Override // defpackage.qx0
    public final void onActiveParticipantsAdded(lx0 lx0Var) {
        if (lx0Var.a.isEmpty()) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((qx0) it.next()).onActiveParticipantsAdded(lx0Var);
        }
    }

    @Override // defpackage.qx0
    public final void onActiveParticipantsChanged(mx0 mx0Var) {
        if (mx0Var.a.isEmpty()) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((qx0) it.next()).onActiveParticipantsChanged(mx0Var);
        }
    }

    @Override // defpackage.qx0
    public final void onActiveParticipantsDeAnonimized(nx0 nx0Var) {
        if (nx0Var.a.isEmpty()) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((qx0) it.next()).onActiveParticipantsDeAnonimized(nx0Var);
        }
    }

    @Override // defpackage.qx0
    public final void onActiveParticipantsRemoved(ox0 ox0Var) {
        if (ox0Var.a.isEmpty()) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((qx0) it.next()).onActiveParticipantsRemoved(ox0Var);
        }
    }
}
