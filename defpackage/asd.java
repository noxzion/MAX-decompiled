package defpackage;

import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class asd implements Callable {
    public final /* synthetic */ List a;
    public final /* synthetic */ int b;
    public final /* synthetic */ dsd c;

    public asd(dsd dsdVar, List list, int i) {
        this.c = dsdVar;
        this.a = list;
        this.b = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        StringBuilder sbL = hr1.l("UPDATE events SET status = ? WHERE id in (");
        List<Long> list = this.a;
        a06.e(sbL, list.size());
        sbL.append(")");
        String string = sbL.toString();
        dsd dsdVar = this.c;
        yz5 yz5VarD = dsdVar.a.d(string);
        yz5VarD.j(1, wn6.d(this.b));
        int i = 2;
        for (Long l : list) {
            if (l == null) {
                yz5VarD.W(i);
            } else {
                yz5VarD.j(i, l.longValue());
            }
            i++;
        }
        aec aecVar = dsdVar.a;
        aecVar.c();
        try {
            yz5VarD.n();
            aecVar.r();
            aecVar.l();
            return jue.a;
        } catch (Throwable th) {
            aecVar.l();
            throw th;
        }
    }
}
