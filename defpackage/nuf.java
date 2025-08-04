package defpackage;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public final class nuf implements Runnable {
    public static final String H0 = a24.e0("WorkerWrapper");
    public final buf A0;
    public final qe4 B0;
    public final List C0;
    public String D0;
    public volatile boolean G0;
    public final ztf X;
    public hh7 Y;
    public final bee Z;
    public final Context a;
    public final String b;
    public final List c;
    public final w4g o;
    public final sa3 x0;
    public final ju5 y0;
    public final WorkDatabase z0;
    public gh7 w0 = gh7.a();
    public final b4d E0 = new b4d();
    public final b4d F0 = new b4d();

    public nuf(km4 km4Var) {
        this.a = (Context) km4Var.b;
        this.Z = (bee) km4Var.a;
        this.y0 = (ju5) km4Var.c;
        ztf ztfVar = (ztf) km4Var.Y;
        this.X = ztfVar;
        this.b = ztfVar.a;
        this.c = (List) km4Var.Z;
        this.o = (w4g) km4Var.x0;
        this.Y = null;
        this.x0 = (sa3) km4Var.o;
        WorkDatabase workDatabase = (WorkDatabase) km4Var.X;
        this.z0 = workDatabase;
        this.A0 = workDatabase.y();
        this.B0 = workDatabase.t();
        this.C0 = (List) km4Var.w0;
    }

    public final void a(gh7 gh7Var) {
        boolean z = gh7Var instanceof fh7;
        ztf ztfVar = this.X;
        String str = H0;
        if (!z) {
            if (gh7Var instanceof eh7) {
                a24.B().P(str, "Worker result RETRY for " + this.D0);
                c();
                return;
            }
            a24.B().P(str, "Worker result FAILURE for " + this.D0);
            if (ztfVar.d()) {
                d();
                return;
            } else {
                g();
                return;
            }
        }
        a24.B().P(str, "Worker result SUCCESS for " + this.D0);
        if (ztfVar.d()) {
            d();
            return;
        }
        qe4 qe4Var = this.B0;
        String str2 = this.b;
        buf bufVar = this.A0;
        WorkDatabase workDatabase = this.z0;
        workDatabase.c();
        try {
            bufVar.q(ctf.c, str2);
            bufVar.p(str2, ((fh7) this.w0).a);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it = qe4Var.x(str2).iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                if (bufVar.j(str3) == ctf.X && qe4Var.C(str3)) {
                    a24.B().P(str, "Setting status to enqueued for " + str3);
                    bufVar.q(ctf.a, str3);
                    bufVar.o(jCurrentTimeMillis, str3);
                }
            }
            workDatabase.r();
            workDatabase.l();
            e(false);
        } catch (Throwable th) {
            workDatabase.l();
            e(false);
            throw th;
        }
    }

    public final void b() {
        boolean zH = h();
        WorkDatabase workDatabase = this.z0;
        String str = this.b;
        if (!zH) {
            workDatabase.c();
            try {
                ctf ctfVarJ = this.A0.j(str);
                workDatabase.x().l(str);
                if (ctfVarJ == null) {
                    e(false);
                } else if (ctfVarJ == ctf.b) {
                    a(this.w0);
                } else if (!ctfVarJ.a()) {
                    c();
                }
                workDatabase.r();
                workDatabase.l();
            } catch (Throwable th) {
                workDatabase.l();
                throw th;
            }
        }
        List list = this.c;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((rmc) it.next()).d(str);
            }
            dnc.a(this.x0, workDatabase, list);
        }
    }

    public final void c() {
        String str = this.b;
        buf bufVar = this.A0;
        WorkDatabase workDatabase = this.z0;
        workDatabase.c();
        try {
            bufVar.q(ctf.a, str);
            bufVar.o(System.currentTimeMillis(), str);
            bufVar.n(-1L, str);
            workDatabase.r();
        } finally {
            workDatabase.l();
            e(true);
        }
    }

    public final void d() {
        String str = this.b;
        buf bufVar = this.A0;
        WorkDatabase workDatabase = this.z0;
        workDatabase.c();
        try {
            bufVar.o(System.currentTimeMillis(), str);
            aec aecVar = (aec) bufVar.a;
            bufVar.q(ctf.a, str);
            aecVar.b();
            rtf rtfVar = (rtf) bufVar.j;
            yz5 yz5VarF = rtfVar.f();
            if (str == null) {
                yz5VarF.W(1);
            } else {
                yz5VarF.f(1, str);
            }
            aecVar.c();
            try {
                yz5VarF.n();
                aecVar.r();
                aecVar.l();
                rtfVar.u(yz5VarF);
                aecVar.b();
                rtfVar = (rtf) bufVar.f;
                yz5VarF = rtfVar.f();
                if (str == null) {
                    yz5VarF.W(1);
                } else {
                    yz5VarF.f(1, str);
                }
                aecVar.c();
                try {
                    yz5VarF.n();
                    aecVar.r();
                    aecVar.l();
                    rtfVar.u(yz5VarF);
                    bufVar.n(-1L, str);
                    workDatabase.r();
                } finally {
                }
            } finally {
            }
        } finally {
            workDatabase.l();
            e(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(boolean r5) {
        /*
            r4 = this;
            androidx.work.impl.WorkDatabase r0 = r4.z0
            r0.c()
            androidx.work.impl.WorkDatabase r0 = r4.z0     // Catch: java.lang.Throwable -> L42
            buf r0 = r0.y()     // Catch: java.lang.Throwable -> L42
            r0.getClass()     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1"
            r2 = 0
            pec r1 = defpackage.pec.a(r2, r1)     // Catch: java.lang.Throwable -> L42
            java.lang.Object r0 = r0.a     // Catch: java.lang.Throwable -> L42
            aec r0 = (defpackage.aec) r0     // Catch: java.lang.Throwable -> L42
            r0.b()     // Catch: java.lang.Throwable -> L42
            r3 = 0
            android.database.Cursor r0 = r0.o(r1, r3)     // Catch: java.lang.Throwable -> L42
            boolean r3 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L2f
            if (r3 == 0) goto L31
            int r3 = r0.getInt(r2)     // Catch: java.lang.Throwable -> L2f
            if (r3 == 0) goto L31
            r3 = 1
            goto L32
        L2f:
            r5 = move-exception
            goto L9f
        L31:
            r3 = r2
        L32:
            r0.close()     // Catch: java.lang.Throwable -> L42
            r1.m()     // Catch: java.lang.Throwable -> L42
            if (r3 != 0) goto L44
            android.content.Context r0 = r4.a     // Catch: java.lang.Throwable -> L42
            java.lang.Class<androidx.work.impl.background.systemalarm.RescheduleReceiver> r1 = androidx.work.impl.background.systemalarm.RescheduleReceiver.class
            defpackage.iia.a(r0, r1, r2)     // Catch: java.lang.Throwable -> L42
            goto L44
        L42:
            r5 = move-exception
            goto La6
        L44:
            if (r5 == 0) goto L58
            buf r0 = r4.A0     // Catch: java.lang.Throwable -> L42
            ctf r1 = defpackage.ctf.a     // Catch: java.lang.Throwable -> L42
            java.lang.String r2 = r4.b     // Catch: java.lang.Throwable -> L42
            r0.q(r1, r2)     // Catch: java.lang.Throwable -> L42
            buf r0 = r4.A0     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = r4.b     // Catch: java.lang.Throwable -> L42
            r2 = -1
            r0.n(r2, r1)     // Catch: java.lang.Throwable -> L42
        L58:
            ztf r0 = r4.X     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L8b
            hh7 r0 = r4.Y     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L8b
            ju5 r0 = r4.y0     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = r4.b     // Catch: java.lang.Throwable -> L42
            t4b r0 = (defpackage.t4b) r0     // Catch: java.lang.Throwable -> L42
            java.lang.Object r2 = r0.A0     // Catch: java.lang.Throwable -> L42
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L42
            java.util.HashMap r0 = r0.Y     // Catch: java.lang.Throwable -> L88
            boolean r0 = r0.containsKey(r1)     // Catch: java.lang.Throwable -> L88
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L88
            if (r0 == 0) goto L8b
            ju5 r0 = r4.y0     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = r4.b     // Catch: java.lang.Throwable -> L42
            t4b r0 = (defpackage.t4b) r0     // Catch: java.lang.Throwable -> L42
            java.lang.Object r2 = r0.A0     // Catch: java.lang.Throwable -> L42
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L42
            java.util.HashMap r3 = r0.Y     // Catch: java.lang.Throwable -> L85
            r3.remove(r1)     // Catch: java.lang.Throwable -> L85
            r0.i()     // Catch: java.lang.Throwable -> L85
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L85
            goto L8b
        L85:
            r5 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L85
            throw r5     // Catch: java.lang.Throwable -> L42
        L88:
            r5 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L88
            throw r5     // Catch: java.lang.Throwable -> L42
        L8b:
            androidx.work.impl.WorkDatabase r0 = r4.z0     // Catch: java.lang.Throwable -> L42
            r0.r()     // Catch: java.lang.Throwable -> L42
            androidx.work.impl.WorkDatabase r0 = r4.z0
            r0.l()
            b4d r4 = r4.E0
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r4.j(r5)
            return
        L9f:
            r0.close()     // Catch: java.lang.Throwable -> L42
            r1.m()     // Catch: java.lang.Throwable -> L42
            throw r5     // Catch: java.lang.Throwable -> L42
        La6:
            androidx.work.impl.WorkDatabase r4 = r4.z0
            r4.l()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nuf.e(boolean):void");
    }

    public final void f() {
        buf bufVar = this.A0;
        String str = this.b;
        ctf ctfVarJ = bufVar.j(str);
        ctf ctfVar = ctf.b;
        String str2 = H0;
        if (ctfVarJ == ctfVar) {
            a24.B().t(str2, "Status for " + str + " is RUNNING; not doing any work and rescheduling for later execution");
            e(true);
            return;
        }
        a24.B().t(str2, "Status for " + str + " is " + ctfVarJ + " ; not doing any work");
        e(false);
    }

    public final void g() {
        String str = this.b;
        WorkDatabase workDatabase = this.z0;
        workDatabase.c();
        try {
            LinkedList linkedList = new LinkedList();
            linkedList.add(str);
            while (true) {
                boolean zIsEmpty = linkedList.isEmpty();
                buf bufVar = this.A0;
                if (zIsEmpty) {
                    bufVar.p(str, ((dh7) this.w0).a);
                    workDatabase.r();
                    return;
                } else {
                    String str2 = (String) linkedList.remove();
                    if (bufVar.j(str2) != ctf.Y) {
                        bufVar.q(ctf.o, str2);
                    }
                    linkedList.addAll(this.B0.x(str2));
                }
            }
        } finally {
            workDatabase.l();
            e(false);
        }
    }

    public final boolean h() {
        if (!this.G0) {
            return false;
        }
        a24.B().t(H0, "Work interrupted for " + this.D0);
        if (this.A0.j(this.b) == null) {
            e(false);
        } else {
            e(!r0.a());
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01dc  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 711
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nuf.run():void");
    }
}
