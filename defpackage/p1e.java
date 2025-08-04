package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class p1e extends rx implements g1e {
    public long X;
    public long c;
    public g1e o;

    @Override // defpackage.g1e
    public final int h(long j) {
        g1e g1eVar = this.o;
        g1eVar.getClass();
        return g1eVar.h(j - this.X);
    }

    @Override // defpackage.g1e
    public final long k(int i) {
        g1e g1eVar = this.o;
        g1eVar.getClass();
        return g1eVar.k(i) + this.X;
    }

    @Override // defpackage.g1e
    public final List q(long j) {
        g1e g1eVar = this.o;
        g1eVar.getClass();
        return g1eVar.q(j - this.X);
    }

    @Override // defpackage.g1e
    public final int u() {
        g1e g1eVar = this.o;
        g1eVar.getClass();
        return g1eVar.u();
    }

    public abstract void v();

    public final void w(long j, g1e g1eVar, long j2) {
        this.c = j;
        this.o = g1eVar;
        if (j2 != Long.MAX_VALUE) {
            j = j2;
        }
        this.X = j;
    }
}
