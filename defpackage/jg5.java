package defpackage;

/* loaded from: classes2.dex */
public final class jg5 extends kj0 {
    public final pk a;
    public final qmc b;
    public final lce c;
    public final long d;

    public jg5(pk pkVar, qmc qmcVar, lce lceVar, long j) {
        this.a = pkVar;
        this.b = qmcVar;
        this.c = lceVar;
        this.d = j;
    }

    @Override // defpackage.kj0
    public final dhd a() {
        yhd yhdVarL = ((gy9) this.a).L(new pn2(this.d, 14, (byte) 0), this.b);
        long jCurrentTimeMillis = System.currentTimeMillis();
        lce lceVar = this.c;
        lceVar.getClass();
        return new phd(yhdVarL, new i95(jCurrentTimeMillis), 2).j(new ice(lceVar, 1, 0)).h(new yc5(6));
    }
}
