package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class i99 {
    public final to8 a;
    public final a04 b;
    public final zpc c;
    public final n1b d;
    public final t52 e;
    public final rf4 f;
    public final tt0 g;
    public final pk h;
    public final jc5 i;
    public final m0c j;

    public i99(to8 to8Var, a04 a04Var, zpc zpcVar, n1b n1bVar, t52 t52Var, rf4 rf4Var, tt0 tt0Var, pk pkVar, jc5 jc5Var, m0c m0cVar) {
        this.a = to8Var;
        this.b = a04Var;
        this.c = zpcVar;
        this.d = n1bVar;
        this.e = t52Var;
        this.f = rf4Var;
        this.g = tt0Var;
        this.h = pkVar;
        this.i = jc5Var;
        this.j = m0cVar;
    }

    public final void a(long j, long j2, ym8 ym8Var) {
        long j3 = ym8Var.Y;
        to8 to8Var = this.a;
        nec necVar = ((hz3) to8Var.a).c;
        jp8 jp8VarH = necVar.d().h(j, j3);
        vo8 vo8VarB = jp8VarH != null ? necVar.b(jp8VarH) : null;
        if (vo8VarB == null) {
            return;
        }
        if (vo8VarB.c == 0) {
            nec necVar2 = ((hz3) this.b).c;
            s59 s59Var = bp8.b;
            necVar2.getClass();
            necVar2.o(ym8Var, j, false, null);
            to8Var.w(vo8VarB, fu7.g(ym8Var.w0, this.c));
            nec necVar3 = ((hz3) to8Var.a).c;
            jp8 jp8VarH2 = necVar3.d().h(j, ym8Var.Y);
            vo8VarB = jp8VarH2 != null ? necVar3.b(jp8VarH2) : null;
        }
        if (vo8VarB == null) {
            return;
        }
        i22 i22VarS = this.e.S(vo8VarB.x0, j2, vo8VarB);
        this.d.b(i22VarS, vo8VarB);
        long j4 = vo8VarB.b;
        if (i22VarS != null) {
            if (i22VarS.b.m == 0) {
                this.j.b(i22VarS);
            }
            if (this.f.d()) {
                ArrayList arrayListI = i22VarS.i();
                ArrayList arrayList = new ArrayList(arrayListI.size());
                Iterator it = arrayListI.iterator();
                while (it.hasNext()) {
                    try {
                        arrayList.add(Long.valueOf(((tf3) it.next()).n()));
                    } catch (Throwable th) {
                        throw new RuntimeException(th);
                    }
                }
                ((gy9) this.h).u(arrayList);
            }
            long j5 = i22VarS.a;
            ove oveVar = new ove(j5, j4, 0);
            tt0 tt0Var = this.g;
            tt0Var.c(oveVar);
            xm8 xm8Var = i22VarS.c;
            if (xm8Var != null && xm8Var.a.b == j4) {
                tt0Var.c(new mw2(Collections.singletonList(Long.valueOf(j5)), false));
            }
        }
        if (vo8VarB.m()) {
            for (o10 o10Var : (List) vo8VarB.D0.a) {
                a10 a10Var = o10Var.b;
                if (a10Var != null && a10Var.X) {
                    String str = o10Var.r;
                    if (!r1g.p(str)) {
                        int i = lp.i;
                        if (!str.endsWith(".mp4")) {
                        }
                    }
                    tde tdeVar = new tde();
                    tdeVar.a = j4;
                    tdeVar.b = o10Var.q;
                    a10 a10Var2 = o10Var.b;
                    tdeVar.e = a10Var2.w0;
                    tdeVar.g = a10Var2.x0;
                    this.i.a(new ude(tdeVar));
                }
            }
        }
    }
}
