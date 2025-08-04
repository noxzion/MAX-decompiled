package defpackage;

import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final /* synthetic */ class b44 implements lh7, of3, m48, je8, le8, nf3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object o;

    public /* synthetic */ b44(gd gdVar, int i, long j, long j2) {
        this.a = 0;
        this.o = gdVar;
        this.c = i;
        this.b = j;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        int i = this.c;
        long j = this.b;
        Object obj2 = this.o;
        switch (this.a) {
            case 1:
                l95 l95Var = (l95) obj2;
                l95Var.getClass();
                Locale locale = Locale.ENGLISH;
                udd.s("l95", "onNotifMoved: failed to move id=" + j + " to position=" + i, (Throwable) obj);
                l95Var.f();
                break;
            case 2:
                fa5 fa5Var = (fa5) obj2;
                fa5Var.getClass();
                Locale locale2 = Locale.ENGLISH;
                udd.s("fa5", "onNotifMoved: failed to move id=" + j + " to position=" + i, (Throwable) obj);
                fa5Var.c();
                break;
            default:
                xw3 xw3Var = (xw3) obj;
                w1e w1eVar = (w1e) obj2;
                oyb.l(w1eVar.i);
                ws6 ws6Var = xw3Var.a;
                w1eVar.c.getClass();
                byte[] bArrK = m54.k(xw3Var.c, ws6Var);
                ija ijaVar = w1eVar.d;
                ijaVar.getClass();
                ijaVar.E(bArrK.length, bArrK);
                w1eVar.a.b(ijaVar, bArrK.length, 0);
                long j2 = xw3Var.b;
                if (j2 == -9223372036854775807L) {
                    oyb.k(w1eVar.i.s == Long.MAX_VALUE);
                } else {
                    long j3 = w1eVar.i.s;
                    j = j3 == Long.MAX_VALUE ? j + j2 : j2 + j3;
                }
                w1eVar.a.a(j, this.c, bArrK.length, 0, null);
                break;
        }
    }

    @Override // defpackage.m48
    public void f(nn6 nn6Var, int i) {
        nn6Var.P(((o48) this.o).c, i, this.c, this.b);
    }

    @Override // defpackage.je8
    public void g(qza qzaVar, ic8 ic8Var) {
        qzaVar.r(((me8) this.o).J0(ic8Var, qzaVar, this.c), this.b);
    }

    @Override // defpackage.le8
    public Object h(cd8 cd8Var, ic8 ic8Var, int i) {
        int i2 = this.c;
        return cd8Var.q(ic8Var, (e8c) ((List) this.o), i2 == -1 ? cd8Var.s.p0() : i2, i2 == -1 ? cd8Var.s.k() : this.b);
    }

    @Override // defpackage.lh7
    public void invoke(Object obj) {
        ((hd) obj).M((gd) this.o, this.c, this.b);
    }

    public /* synthetic */ b44(Object obj, int i, long j, int i2) {
        this.a = i2;
        this.o = obj;
        this.c = i;
        this.b = j;
    }

    public /* synthetic */ b44(Object obj, long j, int i, int i2) {
        this.a = i2;
        this.o = obj;
        this.b = j;
        this.c = i;
    }
}
