package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import defpackage.hb0;
import defpackage.nx4;
import defpackage.tre;
import defpackage.vxe;
import defpackage.w3b;
import defpackage.ydc;
import defpackage.zo5;
import org.apache.commons.logging.LogFactory;

/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt(LogFactory.PRIORITY_KEY);
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        tre.b(getApplicationContext());
        ydc ydcVarA = hb0.a();
        ydcVarA.I(string);
        ydcVarA.o = w3b.b(i);
        if (string2 != null) {
            ydcVarA.c = Base64.decode(string2, 0);
        }
        vxe vxeVar = tre.a().d;
        hb0 hb0VarR = ydcVarA.r();
        zo5 zo5Var = new zo5(this, 9, jobParameters);
        vxeVar.getClass();
        vxeVar.e.execute(new nx4(vxeVar, hb0VarR, i2, zo5Var));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
