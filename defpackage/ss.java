package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class ss implements jz0 {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // defpackage.jz0
    public final void onAsrDataPackage(vs vsVar) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((jz0) it.next()).onAsrDataPackage(vsVar);
        }
    }
}
