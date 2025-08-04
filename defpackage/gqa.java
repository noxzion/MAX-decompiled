package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public final class gqa implements mua {
    public static final /* synthetic */ k77[] l;
    public final long a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;
    public final hcd g;
    public final s0c h;
    public final AtomicLong i;
    public final e3 j;
    public ou3 k;

    static {
        hc9 hc9Var = new hc9(gqa.class, "addSubscribersJob", "getAddSubscribersJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        l = new k77[]{hc9Var};
    }

    public gqa(long j, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5) {
        this.a = j;
        this.b = t97Var;
        this.c = t97Var2;
        this.d = t97Var3;
        this.e = t97Var4;
        this.f = t97Var5;
        hcd hcdVarB = icd.b(0, Integer.MAX_VALUE, 0, 5);
        this.g = hcdVarB;
        this.h = new s0c(hcdVarB);
        this.i = new AtomicLong();
        this.j = hwf.t();
    }

    @Override // defpackage.mua
    public final void a() {
        this.k = null;
    }

    @Override // defpackage.mua
    public final void b(zta ztaVar) {
    }

    @Override // defpackage.mua
    public final void c(ou3 ou3Var) {
        this.k = ou3Var;
        ez3.N(new ck5(new s0c(((mqa) this.e.getValue()).a), new eqa(this, null), 5), ou3Var);
    }

    @Override // defpackage.mua
    public final void e(long j) {
    }
}
