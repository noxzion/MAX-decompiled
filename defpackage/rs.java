package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class rs implements iz0 {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // defpackage.iz0
    public final void onAsrRecordStarted(gz0 gz0Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((iz0) it.next()).onAsrRecordStarted(gz0Var);
        }
    }

    @Override // defpackage.iz0
    public final void onAsrRecordStopped(hz0 hz0Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((iz0) it.next()).onAsrRecordStopped(hz0Var);
        }
    }
}
