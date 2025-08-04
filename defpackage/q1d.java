package defpackage;

/* loaded from: classes2.dex */
public final class q1d extends c0d {
    public final boolean X;
    public final long b;
    public final long c;
    public final long o;

    public q1d(long j, long j2, boolean z, long j3) {
        this.b = j;
        this.c = j2;
        this.o = j3;
        this.X = z;
    }

    @Override // defpackage.c0d
    public final void x() {
        to8 to8VarN = n();
        to8VarN.getClass();
        long j = this.o;
        Long lValueOf = Long.valueOf(j);
        boolean z = this.X;
        udd.p("to8", "updateDelayedAttrs %d, %b", lValueOf, Boolean.valueOf(z));
        nec necVar = ((hz3) to8VarN.a).c;
        Long lValueOf2 = Long.valueOf(j);
        Boolean boolValueOf = Boolean.valueOf(z);
        long j2 = this.c;
        necVar.q(j2, lValueOf2, boolValueOf);
        to8VarN.f.c.remove(Long.valueOf(j2));
        n().x(n().q(j2), bp8.X);
        jve jveVar = new jve(((lqc) i()).n(), this.b, this.c, this.o, this.X);
        d0d d0dVar = this.a;
        if (d0dVar == null) {
            d0dVar = null;
        }
        sce.d((sce) d0dVar.h.getValue(), jveVar, true, 1, 4);
        d0d d0dVar2 = this.a;
        ((tt0) (d0dVar2 != null ? d0dVar2 : null).c.getValue()).c(new ove(this.b, this.c, 0));
    }
}
