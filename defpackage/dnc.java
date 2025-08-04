package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class dnc {
    public static final String a = a24.e0("Schedulers");

    public static void a(sa3 sa3Var, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        buf bufVarY = workDatabase.y();
        workDatabase.c();
        try {
            ArrayList arrayListG = bufVarY.g(sa3Var.h);
            ArrayList arrayListF = bufVarY.f();
            if (arrayListG.size() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it = arrayListG.iterator();
                while (it.hasNext()) {
                    bufVarY.n(jCurrentTimeMillis, ((ztf) it.next()).a);
                }
            }
            workDatabase.r();
            workDatabase.l();
            if (arrayListG.size() > 0) {
                ztf[] ztfVarArr = (ztf[]) arrayListG.toArray(new ztf[arrayListG.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    rmc rmcVar = (rmc) it2.next();
                    if (rmcVar.c()) {
                        rmcVar.e(ztfVarArr);
                    }
                }
            }
            if (arrayListF.size() > 0) {
                ztf[] ztfVarArr2 = (ztf[]) arrayListF.toArray(new ztf[arrayListF.size()]);
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    rmc rmcVar2 = (rmc) it3.next();
                    if (!rmcVar2.c()) {
                        rmcVar2.e(ztfVarArr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.l();
            throw th;
        }
    }
}
