package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.os.Looper;
import androidx.work.impl.model.WorkersQueueDao;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class mtf {
    public static final /* synthetic */ int l = 0;
    public final Context a;
    public final qmc b;
    public final xzc c;
    public final t97 e;
    public volatile xi4 g;
    public volatile boolean h;
    public final pt9 j;
    public final jk0 d = jk0.z(Boolean.TRUE);
    public final Set f = z3d.N("ru.ok.tamtam.", "ru.ok.messages.");
    public final t97 i = ez3.O(1, new q6e(16, this));
    public volatile int k = 999;

    public mtf(Context context, qmc qmcVar, qmc qmcVar2, r7e r7eVar, xzc xzcVar) {
        this.a = context;
        this.b = qmcVar2;
        this.c = xzcVar;
        this.e = r7eVar;
        this.j = new pt9(new au9(new ps9(new et9(new ea5(1, this), 0).r(qmcVar).n(qmcVar), j06.Z, 1), new mb1(23, this), 3));
        d();
    }

    public static ga3 e(mtf mtfVar, String str, int i, yma ymaVar, boolean z, int i2) {
        if ((i2 & 16) != 0) {
            z = false;
        }
        if (mtfVar.k < mtfVar.f()) {
            udd.p("mtf", "enqueueUniquePeriodicWork %s", str);
            mtfVar.k++;
            mtfVar.h().b(str, i, ymaVar);
            return new ga3(2, false, false);
        }
        udd.R("mtf", null, "enqueueUniquePeriodicWork: put %s in backlog", Arrays.copyOf(new Object[]{str}, 1));
        juf jufVar = new juf(str, i == 2 ? a35.b : a35.a, ymaVar);
        mtfVar.a(jufVar, z);
        ftf ftfVarH = mtfVar.h();
        vqc vqcVar = (vqc) mtfVar.c;
        vqcVar.getClass();
        int iO = (int) vqcVar.o(PmsKey.f128wmbacklogworkerbackoffdelaysec, 10);
        if (iO < 1) {
            iO = 1;
        }
        gp0.G(ftfVarH, Integer.valueOf(iO), jufVar).m();
        return new ga3(2, true, false);
    }

    public final void a(juf jufVar, boolean z) {
        if (z || hhd.f(Looper.getMainLooper(), Looper.myLooper())) {
            this.b.b(new zbe(this, 23, jufVar));
        } else {
            try {
                g().insert(jufVar);
            } catch (Throwable th) {
                udd.u("mtf", th, "fail to add item %s", jufVar.b);
            }
        }
    }

    public final vc7 b(String str, a35 a35Var, cfa cfaVar, boolean z) {
        if (!z && this.k >= f()) {
            udd.R("mtf", null, "beginUniqueWork: put %s in backlog", Arrays.copyOf(new Object[]{str}, 1));
            juf jufVar = new juf(str, a35Var, cfaVar);
            a(jufVar, false);
            ftf ftfVarH = h();
            vqc vqcVar = (vqc) this.c;
            vqcVar.getClass();
            int iO = (int) vqcVar.o(PmsKey.f128wmbacklogworkerbackoffdelaysec, 10);
            if (iO < 1) {
                iO = 1;
            }
            return new vc7(true, gp0.G(ftfVarH, Integer.valueOf(iO), jufVar));
        }
        udd.p("mtf", "beginUniqueWork %s", str);
        if (z) {
            udd.R("mtf", null, "ATTENTION! run NOT LIMITED WORK %s", Arrays.copyOf(new Object[]{str}, 1));
        }
        this.k++;
        ftf ftfVarH2 = h();
        ftfVarH2.getClass();
        List listSingletonList = Collections.singletonList(cfaVar);
        itf itfVar = (itf) ftfVarH2;
        if (listSingletonList.isEmpty()) {
            throw new IllegalArgumentException("beginUniqueWork needs at least one OneTimeWorkRequest.");
        }
        return new vc7(false, new wsf(itfVar, str, a35Var, listSingletonList));
    }

    public final void c(String str) {
        udd.p("mtf", "cancelUniqueWork %s", str);
        itf itfVar = (itf) h();
        itfVar.getClass();
        itfVar.d.c(new tv1(itfVar, str, true));
    }

    public final void d() {
        udd.q("mtf", "enableWorkManager");
        this.d.c(Boolean.TRUE);
        if (this.h) {
            return;
        }
        pt9 pt9Var = this.j;
        bae baeVar = new bae(4, this);
        xhd xhdVar = xhd.o;
        pt9Var.getClass();
        pt9Var.k(new pn1(baeVar, 2, xhdVar));
    }

    public final int f() {
        xzc xzcVar = this.c;
        vqc vqcVar = (vqc) xzcVar;
        vqcVar.getClass();
        int iO = (int) vqcVar.o(PmsKey.f131wmworkerslimit, 16);
        if (iO < 1) {
            iO = 1;
        }
        vqc vqcVar2 = (vqc) xzcVar;
        vqcVar2.getClass();
        int iO2 = (int) vqcVar2.o(PmsKey.f132wmworkersoffset, 2);
        if (iO2 < 0) {
            iO2 = 0;
        }
        int i = iO - iO2;
        if (i < 1) {
            return 1;
        }
        return i;
    }

    public final WorkersQueueDao g() {
        return (WorkersQueueDao) this.e.getValue();
    }

    public final ftf h() {
        return (ftf) this.i.getValue();
    }

    public final void i(ftf ftfVar) {
        xi4 xi4Var = this.g;
        if (xi4Var != null) {
            xi4Var.f();
        }
        String strC0 = o23.c0(this.f, " OR ", "(", ")", new jtf(0), 24);
        Cursor cursorQ0 = ((itf) ftfVar).c.h().getReadableDatabase().q0("SELECT COUNT(*) FROM workspec WHERE " + strC0 + " AND state=0 AND schedule_requested_at<>-1");
        try {
            cursorQ0.moveToFirst();
            Integer numValueOf = cursorQ0.isNull(0) ? null : Integer.valueOf(cursorQ0.getInt(0));
            int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
            urd.l(cursorQ0, null);
            this.k = iIntValue;
            udd.p("mtf", "scheduleWorkersCountChecking: workersCount = %d", Integer.valueOf(this.k));
            qmc qmcVar = this.b;
            zbe zbeVar = new zbe(this, 22, ftfVar);
            vqc vqcVar = (vqc) this.c;
            vqcVar.getClass();
            int iO = (int) vqcVar.o(PmsKey.f130wmcheckworkerscountintervalsec, 10);
            if (iO < 1) {
                iO = 1;
            }
            this.g = qmcVar.c(zbeVar, iO, TimeUnit.SECONDS);
        } finally {
        }
    }
}
