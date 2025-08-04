package defpackage;

import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class x95 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ List b;
    public final /* synthetic */ y95 c;

    public /* synthetic */ x95(y95 y95Var, List list, int i) {
        this.a = i;
        this.c = y95Var;
        this.b = list;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        aec aecVar;
        switch (this.a) {
            case 0:
                y95 y95Var = this.c;
                aecVar = y95Var.a;
                aecVar.c();
                try {
                    y95Var.b.B(this.b);
                    aecVar.r();
                    aecVar.l();
                    return null;
                } finally {
                }
            default:
                StringBuilder sbL = hr1.l("DELETE FROM favorite_sticker_sets WHERE id IN (");
                int i = 1;
                List<Long> list = this.b;
                a06.e(sbL, list == null ? 1 : list.size());
                sbL.append(")");
                String string = sbL.toString();
                y95 y95Var2 = this.c;
                yz5 yz5VarD = y95Var2.a.d(string);
                if (list == null) {
                    yz5VarD.W(1);
                } else {
                    for (Long l : list) {
                        if (l == null) {
                            yz5VarD.W(i);
                        } else {
                            yz5VarD.j(i, l.longValue());
                        }
                        i++;
                    }
                }
                aecVar = y95Var2.a;
                aecVar.c();
                try {
                    yz5VarD.n();
                    aecVar.r();
                    aecVar.l();
                    return null;
                } finally {
                }
        }
    }
}
