package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class l8e implements rmc {
    public static final String X = a24.e0("SystemJobScheduler");
    public final Context a;
    public final JobScheduler b;
    public final itf c;
    public final k8e o;

    public l8e(Context context, itf itfVar) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        k8e k8eVar = new k8e(context);
        this.a = context;
        this.c = itfVar;
        this.b = jobScheduler;
        this.o = k8eVar;
    }

    public static void a(JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable th) {
            a24.B().y(X, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i)), th);
        }
    }

    public static ArrayList b(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            a24.B().y(X, "getAllPendingJobs() is not reliable on this device.", th);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    public static btf f(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new btf(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // defpackage.rmc
    public final boolean c() {
        return true;
    }

    @Override // defpackage.rmc
    public final void d(String str) {
        ArrayList arrayList;
        Context context = this.a;
        JobScheduler jobScheduler = this.b;
        ArrayList arrayListB = b(context, jobScheduler);
        if (arrayListB == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            Iterator it = arrayListB.iterator();
            while (it.hasNext()) {
                JobInfo jobInfo = (JobInfo) it.next();
                btf btfVarF = f(jobInfo);
                if (btfVarF != null && str.equals(btfVarF.a)) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            a(jobScheduler, ((Integer) it2.next()).intValue());
        }
        j8e j8eVarV = this.c.c.v();
        aec aecVar = (aec) j8eVarV.a;
        aecVar.b();
        tdc tdcVar = (tdc) j8eVarV.o;
        yz5 yz5VarF = tdcVar.f();
        if (str == null) {
            yz5VarF.W(1);
        } else {
            yz5VarF.f(1, str);
        }
        aecVar.c();
        try {
            yz5VarF.n();
            aecVar.r();
        } finally {
            aecVar.l();
            tdcVar.u(yz5VarF);
        }
    }

    @Override // defpackage.rmc
    public final void e(ztf... ztfVarArr) {
        int iIntValue;
        itf itfVar = this.c;
        WorkDatabase workDatabase = itfVar.c;
        final e3 e3Var = new e3(workDatabase);
        for (ztf ztfVar : ztfVarArr) {
            workDatabase.c();
            try {
                ztf ztfVarL = workDatabase.y().l(ztfVar.a);
                String str = X;
                String str2 = ztfVar.a;
                if (ztfVarL == null) {
                    a24.B().k0(str, "Skipping scheduling " + str2 + " because it's no longer in the DB");
                    workDatabase.r();
                } else if (ztfVarL.b != ctf.a) {
                    a24.B().k0(str, "Skipping scheduling " + str2 + " because it is no longer enqueued");
                    workDatabase.r();
                } else {
                    btf btfVarO = vx3.o(ztfVar);
                    i8e i8eVarR = workDatabase.v().r(btfVarO);
                    if (i8eVarR != null) {
                        iIntValue = i8eVarR.c;
                    } else {
                        itfVar.b.getClass();
                        final int i = itfVar.b.g;
                        iIntValue = ((Number) ((WorkDatabase) e3Var.a).p(new Callable() { // from class: ap6
                            public final /* synthetic */ int b = 0;

                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                WorkDatabase workDatabase2 = (WorkDatabase) e3Var.a;
                                Long lZ = workDatabase2.u().z("next_job_scheduler_id");
                                int iLongValue = lZ != null ? (int) lZ.longValue() : 0;
                                workDatabase2.u().B(new a2b("next_job_scheduler_id", Long.valueOf(iLongValue != Integer.MAX_VALUE ? iLongValue + 1 : 0)));
                                int i2 = this.b;
                                if (i2 > iLongValue || iLongValue > i) {
                                    workDatabase2.u().B(new a2b("next_job_scheduler_id", Long.valueOf(i2 + 1)));
                                    iLongValue = i2;
                                }
                                return Integer.valueOf(iLongValue);
                            }
                        })).intValue();
                    }
                    if (i8eVarR == null) {
                        itfVar.c.v().s(new i8e(btfVarO.a, btfVarO.b, iIntValue));
                    }
                    g(ztfVar, iIntValue);
                    workDatabase.r();
                }
            } finally {
                workDatabase.l();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(ztf ztfVar, int i) {
        int i2;
        JobScheduler jobScheduler = this.b;
        k8e k8eVar = this.o;
        k8eVar.getClass();
        if3 if3Var = ztfVar.j;
        PersistableBundle persistableBundle = new PersistableBundle();
        String str = ztfVar.a;
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", str);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", ztfVar.t);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", ztfVar.d());
        JobInfo.Builder requiresCharging = new JobInfo.Builder(i, k8eVar.a).setRequiresCharging(if3Var.b);
        boolean z = if3Var.c;
        JobInfo.Builder extras = requiresCharging.setRequiresDeviceIdle(z).setExtras(persistableBundle);
        int i3 = Build.VERSION.SDK_INT;
        int i4 = if3Var.a;
        if (i3 < 30 || i4 != 6) {
            int iT = hr1.t(i4);
            if (iT == 0) {
                i2 = 0;
            } else if (iT != 1) {
                i2 = 2;
                if (iT != 2) {
                    i2 = 3;
                    if (iT != 3) {
                        i2 = 4;
                        if (iT != 4) {
                            a24.B().t(k8e.b, "API version too low. Cannot convert network type value ".concat(us8.u(i4)));
                            i2 = 1;
                        }
                    }
                }
            } else {
                i2 = 1;
            }
            extras.setRequiredNetworkType(i2);
        } else {
            extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
        if (!z) {
            extras.setBackoffCriteria(ztfVar.m, ztfVar.l == he0.b ? 0 : 1);
        }
        long jMax = Math.max(ztfVar.a() - System.currentTimeMillis(), 0L);
        if (jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!ztfVar.q) {
            extras.setImportantWhileForeground(true);
        }
        Set<hf3> set = if3Var.h;
        if (!set.isEmpty()) {
            for (hf3 hf3Var : set) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(hf3Var.a, hf3Var.b ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(if3Var.f);
            extras.setTriggerContentMaxDelay(if3Var.g);
        }
        extras.setPersisted(false);
        int i5 = Build.VERSION.SDK_INT;
        extras.setRequiresBatteryNotLow(if3Var.d);
        extras.setRequiresStorageNotLow(if3Var.e);
        byte b = ztfVar.k > 0;
        boolean z2 = jMax > 0;
        if (i5 >= 31 && ztfVar.q && b == false && !z2) {
            extras.setExpedited(true);
        }
        JobInfo jobInfoBuild = extras.build();
        String str2 = X;
        a24.B().t(str2, "Scheduling work ID " + str + "Job ID " + i);
        try {
            if (jobScheduler.schedule(jobInfoBuild) == 0) {
                a24.B().k0(str2, "Unable to schedule work ID " + str);
                if (ztfVar.q && ztfVar.r == vga.a) {
                    ztfVar.q = false;
                    a24.B().t(str2, "Scheduling a non-expedited job (work ID " + str + ")");
                    g(ztfVar, i);
                }
            }
        } catch (IllegalStateException e) {
            ArrayList arrayListB = b(this.a, jobScheduler);
            int size = arrayListB != null ? arrayListB.size() : 0;
            Locale locale = Locale.getDefault();
            Integer numValueOf = Integer.valueOf(size);
            itf itfVar = this.c;
            String str3 = String.format(locale, "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", numValueOf, Integer.valueOf(itfVar.c.y().i().size()), Integer.valueOf(itfVar.b.h));
            a24.B().x(str2, str3);
            IllegalStateException illegalStateException = new IllegalStateException(str3, e);
            itfVar.b.getClass();
            throw illegalStateException;
        } catch (Throwable th) {
            a24.B().y(str2, "Unable to schedule " + ztfVar, th);
        }
    }
}
