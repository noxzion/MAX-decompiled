package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class y2d implements ij1 {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // defpackage.ij1
    public final void a(otf otfVar) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((ij1) it.next()).a(otfVar);
        }
    }
}
