package defpackage;

import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public final class itf extends ftf {
    public static itf k;
    public static itf l;
    public static final Object m;
    public final Context a;
    public final sa3 b;
    public final WorkDatabase c;
    public final bee d;
    public final List e;
    public final t4b f;
    public final lv1 g;
    public boolean h;
    public BroadcastReceiver.PendingResult i;
    public final j8e j;

    static {
        a24.e0("WorkManagerImpl");
        k = null;
        l = null;
        m = new Object();
    }

    public itf(Context context, sa3 sa3Var, duf dufVar) throws Resources.NotFoundException {
        zdc zdcVarW;
        byte b = 0;
        boolean z = context.getResources().getBoolean(amb.workmanager_test_configuration);
        Context applicationContext = context.getApplicationContext();
        qm qmVar = (qm) dufVar.a;
        if (z) {
            zdcVarW = new zdc(applicationContext, null, WorkDatabase.class);
            zdcVarW.j = true;
        } else {
            zdcVarW = ez3.w(applicationContext, "androidx.work.workdb", WorkDatabase.class);
            zdcVarW.i = new ep(applicationContext);
        }
        zdcVarW.g = qmVar;
        zdcVarW.d.add(cz2.b);
        zdcVarW.a(y39.g);
        zdcVarW.a(new cbc(2, 3, applicationContext));
        zdcVarW.a(y39.h);
        zdcVarW.a(y39.i);
        zdcVarW.a(new cbc(5, 6, applicationContext));
        zdcVarW.a(y39.j);
        zdcVarW.a(y39.k);
        zdcVarW.a(y39.l);
        zdcVarW.a(new cbc(applicationContext));
        zdcVarW.a(new cbc(10, 11, applicationContext));
        zdcVarW.a(y39.d);
        zdcVarW.a(y39.e);
        zdcVarW.a(y39.f);
        zdcVarW.l = false;
        zdcVarW.m = true;
        WorkDatabase workDatabase = (WorkDatabase) zdcVarW.b();
        Context applicationContext2 = context.getApplicationContext();
        int i = sa3Var.f;
        do7 do7Var = new do7(b, b);
        synchronized (a24.c) {
            a24.d = do7Var;
        }
        ek0 ek0Var = new ek0(applicationContext2.getApplicationContext(), dufVar, 0);
        ek0 ek0Var2 = new ek0(applicationContext2.getApplicationContext(), dufVar, 1);
        Context applicationContext3 = applicationContext2.getApplicationContext();
        String str = wh9.a;
        vh9 vh9Var = new vh9(applicationContext3, dufVar);
        ek0 ek0Var3 = new ek0(applicationContext2.getApplicationContext(), dufVar, 2);
        j8e j8eVar = new j8e();
        j8eVar.a = ek0Var;
        j8eVar.b = ek0Var2;
        j8eVar.c = vh9Var;
        j8eVar.o = ek0Var3;
        this.j = j8eVar;
        String str2 = dnc.a;
        l8e l8eVar = new l8e(applicationContext2, this);
        iia.a(applicationContext2, SystemJobService.class, true);
        a24.B().t(dnc.a, "Created SystemJobScheduler and enabled SystemJobService");
        List listAsList = Arrays.asList(l8eVar, new qb6(applicationContext2, sa3Var, j8eVar, this));
        t4b t4bVar = new t4b(context, sa3Var, dufVar, workDatabase, listAsList);
        Context applicationContext4 = context.getApplicationContext();
        this.a = applicationContext4;
        this.b = sa3Var;
        this.d = dufVar;
        this.c = workDatabase;
        this.e = listAsList;
        this.f = t4bVar;
        this.g = new lv1(26, workDatabase);
        this.h = false;
        if (htf.a(applicationContext4)) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        this.d.c(new du5(applicationContext4, this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static itf d(Context context) {
        itf itfVarD;
        Object obj = m;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    itfVarD = k;
                    if (itfVarD == null) {
                        itfVarD = l;
                    }
                }
                return itfVarD;
            } catch (Throwable th) {
                throw th;
            } finally {
            }
        }
        if (itfVarD == null) {
            Context applicationContext = context.getApplicationContext();
            if (!(applicationContext instanceof qa3)) {
                throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
            }
            e(applicationContext, ((qa3) applicationContext).a());
            itfVarD = d(applicationContext);
        }
        return itfVarD;
    }

    public static void e(Context context, sa3 sa3Var) {
        synchronized (m) {
            try {
                itf itfVar = k;
                if (itfVar != null && l != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (itfVar == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (l == null) {
                        l = new itf(applicationContext, sa3Var, new duf(sa3Var.b));
                    }
                    k = l;
                }
            } finally {
            }
        }
    }

    @Override // defpackage.ftf
    public final aga b(String str, int i, yma ymaVar) {
        if (i != 3) {
            return new wsf(this, str, i == 2 ? a35.b : a35.a, Collections.singletonList(ymaVar)).m();
        }
        otf otfVar = new otf(25);
        ((qm) ((duf) this.d).a).execute(new co1(this, str, otfVar, new muf(ymaVar, this, str, otfVar), ymaVar));
        return otfVar;
    }

    public final PendingIntent c(UUID uuid) {
        Context context = this.a;
        String string = uuid.toString();
        String str = b8e.y0;
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_CANCEL_WORK");
        intent.setData(Uri.parse("workspec://" + string));
        intent.putExtra("KEY_WORKSPEC_ID", string);
        return PendingIntent.getService(context, 0, intent, Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728);
    }

    public final void f() {
        synchronized (m) {
            try {
                this.h = true;
                BroadcastReceiver.PendingResult pendingResult = this.i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        ArrayList arrayListB;
        WorkDatabase workDatabase = this.c;
        Context context = this.a;
        String str = l8e.X;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler != null && (arrayListB = l8e.b(context, jobScheduler)) != null && !arrayListB.isEmpty()) {
            Iterator it = arrayListB.iterator();
            while (it.hasNext()) {
                l8e.a(jobScheduler, ((JobInfo) it.next()).getId());
            }
        }
        buf bufVarY = workDatabase.y();
        aec aecVar = (aec) bufVarY.a;
        aecVar.b();
        rtf rtfVar = (rtf) bufVarY.l;
        yz5 yz5VarF = rtfVar.f();
        aecVar.c();
        try {
            yz5VarF.n();
            aecVar.r();
            aecVar.l();
            rtfVar.u(yz5VarF);
            dnc.a(this.b, workDatabase, this.e);
        } catch (Throwable th) {
            aecVar.l();
            rtfVar.u(yz5VarF);
            throw th;
        }
    }

    public final void h(nqd nqdVar, w4g w4gVar) {
        bee beeVar = this.d;
        ue3 ue3Var = new ue3(7);
        ue3Var.b = this;
        ue3Var.c = nqdVar;
        ue3Var.o = w4gVar;
        beeVar.c(ue3Var);
    }
}
