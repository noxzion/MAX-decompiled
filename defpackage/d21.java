package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class d21 implements c21 {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // defpackage.c21
    public final void onDecorativeParticipantIdChanged(b21 b21Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((c21) it.next()).onDecorativeParticipantIdChanged(b21Var);
        }
    }
}
