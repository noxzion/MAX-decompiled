package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class nb5 implements l51 {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // defpackage.l51
    public final void onFeedback(k51 k51Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((l51) it.next()).onFeedback(k51Var);
        }
    }
}
