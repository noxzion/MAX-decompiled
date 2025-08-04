package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class fhd extends AtomicBoolean implements xi4 {
    public final zhd a;
    public final ghd b;

    public fhd(zhd zhdVar, ghd ghdVar) {
        this.a = zhdVar;
        this.b = ghdVar;
    }

    @Override // defpackage.xi4
    public final void f() {
        if (compareAndSet(false, true)) {
            this.b.o(this);
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return get();
    }
}
