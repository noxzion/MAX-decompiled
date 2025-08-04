package defpackage;

import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class ga5 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ List b;
    public final /* synthetic */ ha5 c;

    public /* synthetic */ ga5(ha5 ha5Var, List list, int i) {
        this.a = i;
        this.c = ha5Var;
        this.b = list;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        aec aecVar;
        switch (this.a) {
            case 0:
                ha5 ha5Var = this.c;
                aecVar = ha5Var.a;
                aecVar.c();
                try {
                    ha5Var.b.B(this.b);
                    aecVar.r();
                    aecVar.l();
                    return null;
                } finally {
                }
            default:
                StringBuilder sbL = hr1.l("DELETE FROM favorite_stickers WHERE id IN (");
                int i = 1;
                List<Long> list = this.b;
                a06.e(sbL, list == null ? 1 : list.size());
                sbL.append(")");
                String string = sbL.toString();
                ha5 ha5Var2 = this.c;
                yz5 yz5VarD = ha5Var2.a.d(string);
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
                aecVar = ha5Var2.a;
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
