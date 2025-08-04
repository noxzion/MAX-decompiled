package defpackage;

import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class sya {
    public static final /* synthetic */ k77[] i;
    public final va9 a;
    public final v40 b;
    public final ContextScope c;
    public final t0c f;
    public final e3 d = hwf.t();
    public final grd e = hrd.a(null);
    public final u5g g = new u5g(22, this);
    public final AtomicReference h = new AtomicReference(null);

    static {
        hc9 hc9Var = new hc9(sya.class, "updatePlayerJob", "getUpdatePlayerJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        i = new k77[]{hc9Var};
    }

    public sya(pae paeVar, va9 va9Var, v40 v40Var) {
        this.a = va9Var;
        this.b = v40Var;
        this.c = n1g.a(((n3a) paeVar).a());
        this.f = ((nb9) va9Var).H;
    }

    public final void a(long j, long j2, String str, String str2, String str3, String str4) {
        Map map;
        nb9 nb9Var = (nb9) this.b.a;
        ua9 ua9VarN = nb9Var.n();
        Object obj = (ua9VarN == null || (map = ua9VarN.c) == null) ? null : map.get("MediaMetadata.Extra.MESSAGE_ID");
        Long l = obj instanceof Long ? (Long) obj : null;
        long jLongValue = l != null ? l.longValue() : 0L;
        if (jLongValue == j2 && nb9Var.y) {
            nb9Var.t();
            return;
        }
        if (jLongValue == j2 && nb9Var.x) {
            nb9Var.q();
        } else if (jLongValue == j2 && nb9Var.w) {
            nb9Var.r();
        } else {
            xs7.E(nb9Var.h, ((n3a) nb9Var.b).b(), null, new hb9(new ra9(j, j2, str, str2, str3, str4), nb9Var, null), 2);
        }
    }

    public final void b() {
        qod qodVarE = xs7.E(this.c, null, null, new qya(this, null), 3);
        this.d.o1(this, i[0], qodVarE);
    }
}
