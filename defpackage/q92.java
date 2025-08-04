package defpackage;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class q92 extends ol implements qce {
    public final Object X;
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q92(long j, Serializable serializable, int i) {
        super(j);
        this.o = i;
        this.X = serializable;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00eb  */
    @Override // defpackage.qce
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(defpackage.lbe r18) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q92.c(lbe):void");
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        switch (this.o) {
            case 0:
                l().c(new jh0(this.a, uaeVar));
                break;
            case 1:
                pl plVar = this.c;
                if (plVar == null) {
                    plVar = null;
                }
                zj3 zj3Var = (zj3) plVar.N.getValue();
                zj3Var.getClass();
                if ("not.found".equals(uaeVar.b)) {
                    di3 di3Var = (di3) zj3Var.b.getValue();
                    for (long j : (long[]) this.X) {
                        di3Var.o(j);
                    }
                }
                ((tt0) zj3Var.a.getValue()).c(new jh0(this.a, uaeVar));
                break;
            default:
                pl plVar2 = this.c;
                if (plVar2 == null) {
                    plVar2 = null;
                }
                plVar2.b().c(new jh0(this.a, uaeVar));
                break;
        }
    }

    @Override // defpackage.ol
    public final ibe i() {
        switch (this.o) {
            case 0:
                return new dt((String) this.X);
            case 1:
                pl plVar = this.c;
                if (plVar == null) {
                    plVar = null;
                }
                ((rf4) plVar.b.getValue()).e();
                return new pn2((long[]) this.X);
            default:
                bm9 bm9Var = new bm9(dfa.B0, 13);
                HashMap map = new HashMap();
                ((Map) this.X).forEach(new g03(1, map));
                bm9Var.p("contactList", map);
                return bm9Var;
        }
    }
}
