package defpackage;

/* loaded from: classes.dex */
public final class kv7 extends vje {
    public final l68 e;

    public kv7(l68 l68Var) {
        this.e = l68Var;
    }

    @Override // defpackage.vje
    public final int b(Object obj) {
        return obj == iv7.h ? 0 : -1;
    }

    @Override // defpackage.vje
    public final qje g(int i, qje qjeVar, boolean z) {
        qjeVar.j(z ? 0 : null, z ? iv7.h : null, 0, -9223372036854775807L, 0L, w8.g, true);
        return qjeVar;
    }

    @Override // defpackage.vje
    public final int i() {
        return 1;
    }

    @Override // defpackage.vje
    public final Object m(int i) {
        return iv7.h;
    }

    @Override // defpackage.vje
    public final tje n(int i, tje tjeVar, long j) {
        tjeVar.b(tje.q, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
        tjeVar.k = true;
        return tjeVar;
    }

    @Override // defpackage.vje
    public final int p() {
        return 1;
    }
}
