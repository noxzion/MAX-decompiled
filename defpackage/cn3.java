package defpackage;

import java.util.Collections;

/* loaded from: classes2.dex */
public final class cn3 {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;

    public cn3(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var4;
        this.e = t97Var5;
        this.f = t97Var6;
    }

    public final void a(long j) {
        udd.q(cn3.class.getName(), "remove, id = " + j);
        t97 t97Var = this.a;
        di3 di3Var = (di3) t97Var.getValue();
        mi3 mi3Var = mi3.b;
        li3 li3Var = li3.b;
        di3Var.getClass();
        di3Var.c(j, new j9(mi3Var, 20, li3Var));
        ((di3) t97Var.getValue()).r(j, true);
        int i = zp4.o;
        int i2 = (int) zp4.i(mt0.Q(((lqc) ((f03) this.c.getValue())).m(), eq4.MILLISECONDS), eq4.SECONDS);
        q2b q2bVar = (q2b) this.d.getValue();
        l2b l2bVar = new l2b(0, i2);
        q2bVar.getClass();
        q2bVar.k(Collections.singletonMap(Long.valueOf(j), l2bVar));
        gy9 gy9Var = (gy9) ((pk) this.e.getValue());
        gy9.w(gy9Var, new on3(3, ((j2b) gy9Var.z()).a.n(), j, null, null, null, null));
        ((nae) this.b.getValue()).f(hr1.o(j));
        di3 di3Var2 = (di3) t97Var.getValue();
        di3Var2.getClass();
        tic.a(new ci3(0, j, 0L, di3Var2), di3Var2.m, null, new ak0(28), null);
        ((tt0) this.f.getValue()).c(new lp3(j));
    }
}
