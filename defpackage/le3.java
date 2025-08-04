package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class le3 implements dyc {
    public final AtomicReference a;

    public le3(dyc dycVar) {
        this.a = new AtomicReference(dycVar);
    }

    @Override // defpackage.dyc
    public final Iterator iterator() {
        dyc dycVar = (dyc) this.a.getAndSet(null);
        if (dycVar != null) {
            return dycVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
