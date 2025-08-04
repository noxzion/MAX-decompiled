package defpackage;

import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class bz4 implements Runnable {
    public static final String c = a24.e0("EnqueueRunnable");
    public final wsf a;
    public final otf b;

    public bz4(wsf wsfVar, otf otfVar) {
        this.a = wsfVar;
        this.b = otfVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x016b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01c0  */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(defpackage.wsf r25) {
        /*
            Method dump skipped, instructions count: 697
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bz4.a(wsf):boolean");
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        otf otfVar = this.b;
        wsf wsfVar = this.a;
        try {
            wsfVar.getClass();
            itf itfVar = wsfVar.s;
            HashSet hashSet = new HashSet();
            hashSet.addAll(wsfVar.w);
            HashSet hashSetO = wsf.O(wsfVar);
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    hashSet.removeAll(wsfVar.w);
                    z = false;
                    break;
                } else if (hashSetO.contains((String) it.next())) {
                    z = true;
                    break;
                }
            }
            if (z) {
                throw new IllegalStateException("WorkContinuation has cycles (" + wsfVar + ")");
            }
            WorkDatabase workDatabase = itfVar.c;
            workDatabase.c();
            try {
                boolean zA = a(wsfVar);
                workDatabase.r();
                if (zA) {
                    iia.a(itfVar.a, RescheduleReceiver.class, true);
                    dnc.a(itfVar.b, itfVar.c, itfVar.e);
                }
                otfVar.L(aga.Q);
            } finally {
                workDatabase.l();
            }
        } catch (Throwable th) {
            otfVar.L(new xfa(th));
        }
    }
}
