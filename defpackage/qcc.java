package defpackage;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class qcc implements o3e {
    public final Set a = Collections.newSetFromMap(new WeakHashMap());
    public o3e b = null;

    public final void a(o3e o3eVar) {
        this.b = o3eVar;
        for (pcc pccVar : this.a) {
            if (!pccVar.g()) {
                pccVar.p(o3eVar);
            }
        }
    }

    @Override // defpackage.o3e
    public final Object get() {
        pcc pccVar = new pcc();
        pccVar.h = null;
        pccVar.p(this.b);
        this.a.add(pccVar);
        return pccVar;
    }
}
