package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import defpackage.hb0;
import defpackage.lc;
import defpackage.nx4;
import defpackage.tre;
import defpackage.vxe;
import defpackage.w3b;
import defpackage.ydc;
import org.apache.commons.logging.LogFactory;

/* loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter(LogFactory.PRIORITY_KEY)).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        tre.b(context);
        ydc ydcVarA = hb0.a();
        ydcVarA.I(queryParameter);
        ydcVarA.o = w3b.b(iIntValue);
        if (queryParameter2 != null) {
            ydcVarA.c = Base64.decode(queryParameter2, 0);
        }
        vxe vxeVar = tre.a().d;
        hb0 hb0VarR = ydcVarA.r();
        lc lcVar = new lc(0);
        vxeVar.getClass();
        vxeVar.e.execute(new nx4(vxeVar, hb0VarR, i, lcVar));
    }
}
