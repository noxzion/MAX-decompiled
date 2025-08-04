package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class hef implements jn1 {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // defpackage.jn1
    public final void onAttendee(en1 en1Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((jn1) it.next()).onAttendee(en1Var);
        }
    }

    @Override // defpackage.jn1
    public final void onFeedback(fn1 fn1Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((jn1) it.next()).onFeedback(fn1Var);
        }
    }

    @Override // defpackage.jn1
    public final void onHandUp(gn1 gn1Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((jn1) it.next()).onHandUp(gn1Var);
        }
    }

    @Override // defpackage.jn1
    public final void onMeInWaitingRoomChanged(boolean z) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((jn1) it.next()).onMeInWaitingRoomChanged(z);
        }
    }

    @Override // defpackage.jn1
    public final void onPromotionUpdated(hn1 hn1Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((jn1) it.next()).onPromotionUpdated(hn1Var);
        }
    }
}
