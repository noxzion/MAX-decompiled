package defpackage;

import java.util.Collections;

/* loaded from: classes2.dex */
public final class cp0 extends ol implements qce {
    public final long X;
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cp0(long j, long j2, int i) {
        super(j);
        this.o = i;
        this.X = j2;
    }

    private final void u(uae uaeVar) {
    }

    private final void v(uae uaeVar) {
    }

    private final void w(lbe lbeVar) {
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        switch (this.o) {
            case 0:
                dp0 dp0Var = (dp0) lbeVar;
                uj3 uj3Var = dp0Var.o;
                if (uj3Var != null) {
                    tf3 tf3VarI = n().i(uj3Var.a, false);
                    if ((tf3VarI != null ? tf3VarI.a.c.k : null) == mi3.a) {
                        n().u(Collections.singletonList(uj3Var));
                    } else {
                        n().v(Collections.singletonList(uj3Var));
                    }
                    t52 t52VarM = m();
                    long j = this.X;
                    i22 i22VarE = t52VarM.E(j);
                    l().c(new m32(this.a, i22VarE.a, dp0Var.c, Collections.singletonMap(Long.valueOf(j), uj3Var)));
                    break;
                }
                break;
        }
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        int i = this.o;
    }

    @Override // defpackage.ol
    public final ibe i() {
        long j = this.X;
        switch (this.o) {
            case 0:
                dt dtVar = new dt(dfa.a2, 9);
                dtVar.n(j, "botId");
                return dtVar;
            default:
                if (j == 0) {
                    return new pn2(0L, 26, (byte) 0);
                }
                i22 i22VarB = m().B(j);
                if (i22VarB != null) {
                    o62 o62Var = i22VarB.b;
                    if (o62Var.a != 0 || m().P(i22VarB)) {
                        return new pn2(o62Var.a, 26, (byte) 0);
                    }
                }
                udd.s("cp0", "createRequest: No chat or serverId == 0. return null", null);
                return null;
        }
    }
}
