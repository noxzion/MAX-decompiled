package defpackage;

import android.content.Context;
import java.io.File;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import ru.ok.messages.video.fetcher.FetcherException;

/* loaded from: classes2.dex */
public final class l8f {
    public final Context b;
    public final oa7 c;
    public final ed3 d;
    public final nbe e;
    public final qmc f;
    public final j2b g;
    public final pk h;
    public final lce i;
    public final ad3 j;
    public final tt0 k;
    public final bf5 l;
    public final x3f a = new x3f();
    public final int m = 30;

    public l8f(Context context, ed3 ed3Var, oa7 oa7Var, mbe mbeVar, j2b j2bVar, pk pkVar, lce lceVar, ad3 ad3Var, tt0 tt0Var, bf5 bf5Var) {
        this.b = context;
        this.d = ed3Var;
        this.c = oa7Var;
        nbe nbeVar = (nbe) mbeVar;
        this.f = nbeVar.a();
        this.e = nbeVar;
        this.g = j2bVar;
        this.h = pkVar;
        this.i = lceVar;
        this.j = ad3Var;
        this.k = tt0Var;
        this.l = bf5Var;
    }

    public final boolean a(Throwable th) {
        int i = th instanceof FetcherException ? ((FetcherException) th).a : 0;
        if (i == 1 || i == 7 || i == 6 || i == 9) {
            return true;
        }
        return !this.d.f();
    }

    public final String b(o10 o10Var) {
        long j;
        boolean zL = ete.L(o10Var);
        if (!o10Var.i()) {
            if (zL) {
                j = 0;
            }
            return null;
        }
        j = o10Var.d.a;
        String str = o10Var.r;
        if (r1g.p(str)) {
            return null;
        }
        if (lp.n(new File(str))) {
            return str;
        }
        if (j == 0) {
            return null;
        }
        File fileS = ((mg5) this.l).s(j);
        if (lp.n(fileS)) {
            return fileS.getAbsolutePath();
        }
        return null;
    }

    public final phd c(o10 o10Var, long j, long j2) {
        udd.p("VideoRipper", "getVideoContent chatServerId=%d, messageServerId=%d", Long.valueOf(j), Long.valueOf(j2));
        n10 n10Var = ete.L(o10Var) ? o10Var.j.d.d : o10Var.d;
        fx7 fx7Var = new fx7(new k8f(this, n10Var, o10Var));
        n10 n10Var2 = ete.L(o10Var) ? o10Var.j.d.d : o10Var.d;
        phd phdVar = new phd(new mv9(1, new xd4(this, o10Var, j, j2, n10Var2, 2)), new are(27), 0);
        long j3 = this.m;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        qmc qmcVarA = cnc.a();
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(qmcVarA, "scheduler is null");
        return new o73(fx7Var, 1, new mhd(new mhd(new uid(phdVar, j3, timeUnit, qmcVarA), new k8f(this, o10Var, n10Var2), 2), new joc(this, 23, n10Var2), 1)).h(new xle(11, n10Var));
    }
}
