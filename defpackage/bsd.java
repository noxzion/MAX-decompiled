package defpackage;

import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class bsd implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ List b;
    public final /* synthetic */ dsd c;

    public /* synthetic */ bsd(dsd dsdVar, List list, int i) {
        this.a = i;
        this.c = dsdVar;
        this.b = list;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        aec aecVar;
        switch (this.a) {
            case 0:
                StringBuilder sbL = hr1.l("DELETE FROM events WHERE id in (");
                List<Long> list = this.b;
                a06.e(sbL, list.size());
                sbL.append(")");
                String string = sbL.toString();
                dsd dsdVar = this.c;
                yz5 yz5VarD = dsdVar.a.d(string);
                int i = 1;
                for (Long l : list) {
                    if (l == null) {
                        yz5VarD.W(i);
                    } else {
                        yz5VarD.j(i, l.longValue());
                    }
                    i++;
                }
                aecVar = dsdVar.a;
                aecVar.c();
                try {
                    yz5VarD.n();
                    aecVar.r();
                    aecVar.l();
                    return jue.a;
                } finally {
                }
            default:
                dsd dsdVar2 = this.c;
                aecVar = dsdVar2.a;
                aecVar.c();
                try {
                    dsdVar2.b.B(this.b);
                    aecVar.r();
                    aecVar.l();
                    return jue.a;
                } finally {
                }
        }
    }
}
