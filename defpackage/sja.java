package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class sja implements oe1 {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // defpackage.oe1
    public final void onStateChanged(ge1 ge1Var, ie1 ie1Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((oe1) it.next()).onStateChanged(ge1Var, ie1Var);
        }
    }
}
