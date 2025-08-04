package defpackage;

import android.app.Application;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class lz {
    public static final /* synthetic */ k77[] f;
    public final gz a;
    public final Application b;
    public final ContextScope c;
    public final e3 d = hwf.t();
    public final grd e = hrd.a(null);

    static {
        hc9 hc9Var = new hc9(lz.class, "updateAttachJob", "getUpdateAttachJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        f = new k77[]{hc9Var};
    }

    public lz(pae paeVar, gz gzVar, Application application) {
        this.a = gzVar;
        this.b = application;
        this.c = n1g.a(((n3a) paeVar).a());
    }

    public final ez a(nyb nybVar) {
        Long l;
        boolean z = nybVar instanceof jyb;
        Application application = this.b;
        if (z) {
            jyb jybVar = (jyb) nybVar;
            float f2 = jybVar.c;
            Long l2 = jybVar.e;
            long jLongValue = (l2 == null || (l = jybVar.f) == null || l2.longValue() != 0) ? jybVar.d : (long) ((f2 / 100) * l.longValue());
            long j = jybVar.b;
            return new az(jybVar.a, f2, j > 0 ? new lge(me4.i(dhe.w(jLongValue, false, application), "/", dhe.v(j, dhe.m(j), true, application))) : new hge(c7a.t));
        }
        if (nybVar instanceof myb) {
            myb mybVar = (myb) nybVar;
            float f3 = mybVar.b;
            float f4 = mybVar.c;
            String strW = dhe.w((long) ((f4 / 100) * f3), false, application);
            long j2 = mybVar.b;
            return new dz(mybVar.a, f4, new lge(me4.i(strW, "/", dhe.v(j2, dhe.m(j2), true, application))));
        }
        if (nybVar instanceof kyb) {
            kyb kybVar = (kyb) nybVar;
            return new bz(kybVar.a, new lge(dhe.w(kybVar.b, true, application)));
        }
        if (!(nybVar instanceof lyb)) {
            throw new NoWhenBranchMatchedException();
        }
        lyb lybVar = (lyb) nybVar;
        return new cz(lybVar.a, new lge(dhe.w(lybVar.b, true, application)));
    }
}
