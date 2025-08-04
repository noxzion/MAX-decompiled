package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class t7f implements wm1 {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // defpackage.wm1
    public final void a(mod modVar) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((wm1) it.next()).a(modVar);
        }
    }
}
