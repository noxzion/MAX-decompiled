package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class s2d implements hj1 {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // defpackage.hj1
    public final void a(afc afcVar) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((hj1) it.next()).a(afcVar);
        }
    }
}
