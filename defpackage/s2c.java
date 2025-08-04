package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final /* synthetic */ class s2c implements j6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ v2c b;
    public final /* synthetic */ List c;

    public /* synthetic */ s2c(v2c v2cVar, List list, int i) {
        this.a = i;
        this.b = v2cVar;
        this.c = list;
    }

    @Override // defpackage.j6
    public final void run() {
        a10 a10Var;
        List<f2c> list = this.c;
        v2c v2cVar = this.b;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList();
                for (f2c f2cVar : list) {
                    int iOrdinal = f2cVar.a.ordinal();
                    Long lValueOf = null;
                    if (iOrdinal == 2) {
                        utd utdVar = f2cVar instanceof utd ? (utd) f2cVar : null;
                        if (utdVar != null) {
                            lValueOf = Long.valueOf(utdVar.c);
                        }
                    } else if (iOrdinal == 3) {
                        c96 c96Var = f2cVar instanceof c96 ? (c96) f2cVar : null;
                        if (c96Var != null && (a10Var = c96Var.c) != null) {
                            lValueOf = Long.valueOf(a10Var.w0);
                        }
                    }
                    if (lValueOf != null) {
                        arrayList.add(lValueOf);
                    }
                }
                if (!arrayList.isEmpty()) {
                    ((gy9) ((pk) v2cVar.d.getValue())).f(6, ek8.n(arrayList));
                    break;
                }
                break;
            default:
                int i = v2c.g;
                ((gy9) ((pk) v2cVar.d.getValue())).f(6, ek8.n(list));
                break;
        }
    }
}
