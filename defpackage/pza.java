package defpackage;

/* loaded from: classes.dex */
public final class pza extends vje {
    public static final Object j = new Object();
    public final l68 e;
    public final boolean f;
    public final boolean g;
    public final z58 h;
    public final long i;

    public pza(qza qzaVar) {
        this.e = qzaVar.R0();
        this.f = qzaVar.n1();
        this.g = qzaVar.y1();
        this.h = qzaVar.K1() ? z58.f : null;
        this.i = oze.S(qzaVar.A());
    }

    @Override // defpackage.vje
    public final int b(Object obj) {
        return j.equals(obj) ? 0 : -1;
    }

    @Override // defpackage.vje
    public final qje g(int i, qje qjeVar, boolean z) {
        Object obj = j;
        qjeVar.getClass();
        qjeVar.j(obj, obj, 0, this.i, 0L, w8.g, false);
        return qjeVar;
    }

    @Override // defpackage.vje
    public final int i() {
        return 1;
    }

    @Override // defpackage.vje
    public final Object m(int i) {
        return j;
    }

    @Override // defpackage.vje
    public final tje n(int i, tje tjeVar, long j2) {
        tjeVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        return tjeVar;
    }

    @Override // defpackage.vje
    public final int p() {
        return 1;
    }
}
