package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class rid extends AtomicReference implements xi4 {
    public final zhd a;

    public rid(zhd zhdVar, sid sidVar) {
        this.a = zhdVar;
        lazySet(sidVar);
    }

    @Override // defpackage.xi4
    public final void f() {
        sid sidVar = (sid) getAndSet(null);
        if (sidVar != null) {
            sidVar.o(this);
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return get() == null;
    }
}
