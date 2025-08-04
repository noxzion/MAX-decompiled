package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.PersistableBundle;
import defpackage.a24;
import defpackage.btf;
import defpackage.f2b;
import defpackage.itf;
import defpackage.m8e;
import defpackage.n8e;
import defpackage.nqd;
import defpackage.p15;
import defpackage.t4b;
import defpackage.uyd;
import defpackage.w4g;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public class SystemJobService extends JobService implements p15 {
    public static final String o = a24.e0("SystemJobService");
    public itf a;
    public final HashMap b = new HashMap();
    public final f2b c = new f2b(8);

    public static btf a(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new btf(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // defpackage.p15
    public final void b(btf btfVar, boolean z) {
        JobParameters jobParameters;
        a24.B().t(o, btfVar.a + " executed on JobScheduler");
        synchronized (this.b) {
            jobParameters = (JobParameters) this.b.remove(btfVar);
        }
        this.c.k(btfVar);
        if (jobParameters != null) {
            jobFinished(jobParameters, z);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            itf itfVarD = itf.d(getApplicationContext());
            this.a = itfVarD;
            itfVarD.f.a(this);
        } catch (IllegalStateException unused) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
            }
            a24.B().k0(o, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        itf itfVar = this.a;
        if (itfVar != null) {
            itfVar.f.e(this);
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        if (this.a == null) {
            a24.B().t(o, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        btf btfVarA = a(jobParameters);
        if (btfVarA == null) {
            a24.B().x(o, "WorkSpec id not found!");
            return false;
        }
        synchronized (this.b) {
            try {
                if (this.b.containsKey(btfVarA)) {
                    a24.B().t(o, "Job is already being executed by SystemJobService: " + btfVarA);
                    return false;
                }
                a24.B().t(o, "onStartJob for " + btfVarA);
                this.b.put(btfVarA, jobParameters);
                w4g w4gVar = new w4g(18);
                if (m8e.b(jobParameters) != null) {
                    w4gVar.c = Arrays.asList(m8e.b(jobParameters));
                }
                if (m8e.a(jobParameters) != null) {
                    w4gVar.b = Arrays.asList(m8e.a(jobParameters));
                }
                w4gVar.o = n8e.a(jobParameters);
                this.a.h(this.c.m(btfVarA), w4gVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean zContains;
        if (this.a == null) {
            a24.B().t(o, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        btf btfVarA = a(jobParameters);
        if (btfVarA == null) {
            a24.B().x(o, "WorkSpec id not found!");
            return false;
        }
        a24.B().t(o, "onStopJob for " + btfVarA);
        synchronized (this.b) {
            this.b.remove(btfVarA);
        }
        nqd nqdVarK = this.c.k(btfVarA);
        if (nqdVarK != null) {
            itf itfVar = this.a;
            itfVar.d.c(new uyd(itfVar, nqdVarK, false));
        }
        t4b t4bVar = this.a.f;
        String str = btfVarA.a;
        synchronized (t4bVar.A0) {
            zContains = t4bVar.y0.contains(str);
        }
        return !zContains;
    }
}
