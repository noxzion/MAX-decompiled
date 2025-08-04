package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class kye implements ul1 {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // defpackage.ul1
    public final void onUrlSharingInfoUpdated(tl1 tl1Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((ul1) it.next()).onUrlSharingInfoUpdated(tl1Var);
        }
    }
}
