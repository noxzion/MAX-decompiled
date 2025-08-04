package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class na2 implements m11 {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // defpackage.m11
    public final void onNewMessage(fv6 fv6Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((m11) it.next()).onNewMessage(fv6Var);
        }
    }
}
