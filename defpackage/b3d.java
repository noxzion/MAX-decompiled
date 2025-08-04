package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class b3d implements nj1 {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // defpackage.nj1
    public final void onCurrentParticipantActiveRoomChanged(jj1 jj1Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((nj1) it.next()).onCurrentParticipantActiveRoomChanged(jj1Var);
        }
    }

    @Override // defpackage.nj1
    public final void onCurrentParticipantInvitedToRoom(kj1 kj1Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((nj1) it.next()).onCurrentParticipantInvitedToRoom(kj1Var);
        }
    }

    @Override // defpackage.nj1
    public final void onRoomRemoved(lj1 lj1Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((nj1) it.next()).onRoomRemoved(lj1Var);
        }
    }

    @Override // defpackage.nj1
    public final void onRoomUpdated(mj1 mj1Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((nj1) it.next()).onRoomUpdated(mj1Var);
        }
    }
}
