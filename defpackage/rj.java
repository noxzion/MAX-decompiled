package defpackage;

import kotlinx.coroutines.internal.ContextScope;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class rj {
    public static final /* synthetic */ k77[] k;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;
    public final t97 g;
    public final ContextScope h;
    public final boolean j;
    public final String a = rj.class.getName();
    public final e3 i = hwf.t();

    static {
        hc9 hc9Var = new hc9(rj.class, "invalidateCacheJob", "getInvalidateCacheJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        k = new k77[]{hc9Var};
    }

    public rj(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, rf4 rf4Var, pae paeVar) {
        this.b = t97Var;
        this.c = t97Var2;
        this.d = t97Var3;
        this.e = t97Var4;
        this.f = t97Var5;
        this.g = t97Var6;
        this.h = n1g.a(((n3a) paeVar).a().plus(new qj(this)));
        this.j = rf4Var.b().compareTo(vf4.o) >= 0;
    }

    public final boolean a() {
        if (!((kp) ((ip) this.c.getValue())).g.getBoolean("app.media.animoji.enabled", this.j)) {
            return false;
        }
        vqc vqcVar = (vqc) ((xzc) this.b.getValue());
        vqcVar.getClass();
        return vqcVar.m(PmsKey.f17chatanimojienabled, false);
    }
}
