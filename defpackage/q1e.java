package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class q1e extends o24 implements h1e {
    public h1e X;
    public long Y;

    @Override // defpackage.h1e, defpackage.g1e
    public final int h(long j) {
        h1e h1eVar = this.X;
        h1eVar.getClass();
        return h1eVar.h(j - this.Y);
    }

    @Override // defpackage.h1e, defpackage.g1e
    public final long k(int i) {
        h1e h1eVar = this.X;
        h1eVar.getClass();
        return h1eVar.k(i) + this.Y;
    }

    @Override // defpackage.h1e, defpackage.g1e
    public final List q(long j) {
        h1e h1eVar = this.X;
        h1eVar.getClass();
        return h1eVar.q(j - this.Y);
    }

    @Override // defpackage.h1e, defpackage.g1e
    public final int u() {
        h1e h1eVar = this.X;
        h1eVar.getClass();
        return h1eVar.u();
    }

    @Override // defpackage.o24
    public final void v() {
        super.v();
        this.X = null;
    }
}
