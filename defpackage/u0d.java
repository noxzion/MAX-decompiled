package defpackage;

import java.util.Collections;

/* loaded from: classes2.dex */
public final class u0d extends f1d {
    public final /* synthetic */ int D0 = 0;
    public final long E0;

    public u0d(long j, long j2) {
        super(new t0d(j, j2, 0));
        this.E0 = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013d  */
    @Override // defpackage.f1d, defpackage.c0d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void x() {
        /*
            Method dump skipped, instructions count: 518
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u0d.x():void");
    }

    @Override // defpackage.f1d
    public final uo8 y() {
        switch (this.D0) {
            case 0:
                return null;
            default:
                d0d d0dVar = this.a;
                if (d0dVar == null) {
                    d0dVar = null;
                }
                i10 i10VarS = fu7.s((osd) ((zsd) d0dVar.j.getValue()).a.get(Long.valueOf(this.E0)));
                m00 m00Var = new m00();
                m00Var.f = i10VarS;
                m00Var.a = j10.Y;
                o10 o10VarA = m00Var.a();
                p10 p10Var = new p10();
                p10Var.a = Collections.singletonList(o10VarA);
                jj7 jj7VarC = p10Var.c();
                uo8 uo8Var = new uo8();
                uo8Var.n = jj7VarC;
                return uo8Var;
        }
    }

    public u0d(t0d t0dVar) {
        super(t0dVar);
        this.E0 = t0dVar.m;
    }
}
