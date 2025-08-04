package defpackage;

import me.leolin.shortcutbadger.impl.NewHtcHomeBadger;

/* loaded from: classes2.dex */
public final class j2f extends ol implements qce {
    public final int X;
    public final boolean Y;
    public final String Z;
    public final long o;

    public j2f(long j, long j2, boolean z) {
        super(j);
        this.o = j2;
        this.X = 100;
        this.Y = z;
        this.Z = j2f.class.getName();
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        k2f k2fVar = (k2f) lbeVar;
        s77 s77Var = new s77();
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        for (b61 b61Var : k2fVar.c) {
            i22 i22VarY = m().y(b61Var.a);
            ym8 ym8Var = b61Var.b;
            if (j2 == j || ym8Var.b < j2) {
                j2 = ym8Var.b;
            }
            if (j3 == 0 || ym8Var.b > j3) {
                j3 = ym8Var.b;
            }
            if (i22VarY != null) {
                pl plVar = this.c;
                if (plVar == null) {
                    plVar = null;
                }
                ((hz3) ((a04) plVar.P.getValue())).c.e(i22VarY.a, ((j2b) r()).a.s(), ym8Var);
            } else {
                s77Var.a(Long.valueOf(b61Var.a), Long.valueOf(ym8Var.a));
            }
            j = 0;
        }
        String strT = ez3.T(Long.valueOf(j2));
        String strT2 = ez3.T(Long.valueOf(j3));
        int iB = s77Var.b();
        StringBuilder sbJ = c3d.j("onSuccess: startTime: ", strT, " endTime: ", strT2, " missedMessages: ");
        sbJ.append(iB);
        udd.q(this.Z, sbJ.toString());
        l().c(new l2f(this.a, j2, j3, k2fVar.o, k2fVar.X, k2fVar.Y, s77Var));
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        l().c(new jh0(this.a, uaeVar));
    }

    @Override // defpackage.ol
    public final ibe i() {
        bm9 bm9Var = new bm9((dfa) null, 14);
        long j = this.o;
        if (j > 0) {
            bm9Var.n(j, "marker");
        }
        bm9Var.g(this.X, NewHtcHomeBadger.COUNT);
        bm9Var.d("forward", this.Y);
        return bm9Var;
    }
}
