package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class lhc implements dg1 {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // defpackage.dg1
    public final void onRtcStats(zwb zwbVar) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((dg1) it.next()).onRtcStats(zwbVar);
        }
    }
}
