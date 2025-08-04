package defpackage;

/* loaded from: classes.dex */
public final class lqd extends yw5 {
    public final /* synthetic */ vtc b;
    public final /* synthetic */ xw2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lqd(xw2 xw2Var, vtc vtcVar, vtc vtcVar2) {
        super(vtcVar);
        this.c = xw2Var;
        this.b = vtcVar2;
    }

    @Override // defpackage.yw5, defpackage.vtc
    public final ttc e(long j) {
        ttc ttcVarE = this.b.e(j);
        ztc ztcVar = ttcVarE.a;
        long j2 = ztcVar.a;
        long j3 = ztcVar.b;
        long j4 = this.c.b;
        ztc ztcVar2 = new ztc(j2, j3 + j4);
        ztc ztcVar3 = ttcVarE.b;
        return new ttc(ztcVar2, new ztc(ztcVar3.a, ztcVar3.b + j4));
    }
}
