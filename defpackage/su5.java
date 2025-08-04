package defpackage;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.ForkJoinPool;

/* loaded from: classes2.dex */
public final class su5 {
    public final ConcurrentSkipListSet a = new ConcurrentSkipListSet();
    public final ru5 b = new ru5(this);
    public final ArrayList c = new ArrayList();

    public final pu5 a(String str, Iterable iterable, s16 s16Var) {
        pu5 pu5Var = new pu5(str, new wc3(iterable, s16Var, this, str, 5));
        ArrayList arrayList = this.c;
        qu5 qu5Var = pu5Var.b;
        arrayList.add(0, qu5Var);
        ForkJoinPool.commonPool().execute(qu5Var);
        return pu5Var;
    }
}
