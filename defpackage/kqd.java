package defpackage;

/* loaded from: classes.dex */
public final class kqd implements utc {
    public final /* synthetic */ utc a;
    public final /* synthetic */ xw2 b;

    public kqd(xw2 xw2Var, utc utcVar) {
        this.b = xw2Var;
        this.a = utcVar;
    }

    @Override // defpackage.utc
    public final boolean c() {
        return this.a.c();
    }

    @Override // defpackage.utc
    public final stc e(long j) {
        stc stcVarE = this.a.e(j);
        ytc ytcVar = stcVarE.a;
        long j2 = ytcVar.a;
        long j3 = ytcVar.b;
        long j4 = this.b.b;
        ytc ytcVar2 = new ytc(j2, j3 + j4);
        ytc ytcVar3 = stcVarE.b;
        return new stc(ytcVar2, new ytc(ytcVar3.a, ytcVar3.b + j4));
    }

    @Override // defpackage.utc
    public final long f() {
        return this.a.f();
    }
}
