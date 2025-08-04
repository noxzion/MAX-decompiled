package defpackage;

/* loaded from: classes.dex */
public final class ake implements ucc {
    public final long b;
    public final ucc c;

    public ake(long j, ucc uccVar) {
        e07.j("Timeout must be non-negative.", j >= 0);
        this.b = j;
        this.c = uccVar;
    }

    @Override // defpackage.ucc
    public final long a() {
        return this.b;
    }

    @Override // defpackage.ucc
    public final tcc b(tu1 tu1Var) {
        tcc tccVarB = this.c.b(tu1Var);
        long j = this.b;
        if (j > 0) {
            return tu1Var.b >= j - tccVarB.a ? tcc.d : tccVarB;
        }
        return tccVarB;
    }
}
