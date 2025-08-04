package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class k5c implements vf1 {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // defpackage.vf1
    public final void onRecordStarted(tf1 tf1Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((vf1) it.next()).onRecordStarted(tf1Var);
        }
    }

    @Override // defpackage.vf1
    public final void onRecordStopped(uf1 uf1Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((vf1) it.next()).onRecordStopped(uf1Var);
        }
    }
}
