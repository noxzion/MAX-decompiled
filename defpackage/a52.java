package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final /* synthetic */ class a52 implements Runnable {
    public final /* synthetic */ t52 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ i22 c;
    public final /* synthetic */ boolean o;

    public /* synthetic */ a52(t52 t52Var, long j, i22 i22Var, boolean z) {
        this.a = t52Var;
        this.b = j;
        this.c = i22Var;
        this.o = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t52 t52Var = this.a;
        ConcurrentHashMap concurrentHashMap = t52Var.f;
        long j = this.b;
        boolean zContainsKey = concurrentHashMap.containsKey(Long.valueOf(j));
        Long lValueOf = Long.valueOf(j);
        i22 i22Var = this.c;
        concurrentHashMap.put(lValueOf, i22Var);
        t52Var.c.put(Long.valueOf(i22Var.b.l), i22Var);
        long J = t52Var.J();
        o62 o62Var = i22Var.b;
        boolean zF = o62Var.f(J);
        long j2 = o62Var.a;
        if (zF || j2 != 0) {
            t52Var.g.put(Long.valueOf(j2), i22Var);
        }
        boolean zP = r1g.p(o62Var.I);
        ConcurrentHashMap concurrentHashMap2 = t52Var.h;
        if (zP) {
            concurrentHashMap2.remove(Long.valueOf(j));
        } else {
            concurrentHashMap2.put(Long.valueOf(j), i22Var);
        }
        if (zContainsKey) {
            t97 t97Var = t52Var.C;
            if (t97Var.getValue() != null) {
                ((b92) ((v72) t97Var.getValue())).k(j, i22Var);
            }
            if (this.o) {
                t52Var.m.c(new mw2(Collections.singletonList(Long.valueOf(j)), false, false, md4.REGULAR, null, true, qw4.a));
                List listSingletonList = Collections.singletonList(i22Var);
                s52 s52Var = t52Var.G;
                if (s52Var != null) {
                    s52Var.c(listSingletonList);
                }
            }
        }
    }
}
