package defpackage;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class uid extends dhd {
    public final dhd X = null;
    public final dhd a;
    public final long b;
    public final TimeUnit c;
    public final qmc o;

    public uid(phd phdVar, long j, TimeUnit timeUnit, qmc qmcVar) {
        this.a = phdVar;
        this.b = j;
        this.c = timeUnit;
        this.o = qmcVar;
    }

    @Override // defpackage.dhd
    public final void l(zhd zhdVar) {
        tid tidVar = new tid(zhdVar, this.X, this.b, this.c);
        zhdVar.d(tidVar);
        bj4.c(tidVar.b, this.o.c(tidVar, this.b, this.c));
        this.a.k(tidVar);
    }
}
