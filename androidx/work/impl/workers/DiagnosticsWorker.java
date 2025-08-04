package androidx.work.impl.workers;

import android.content.Context;
import android.database.Cursor;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import defpackage.a24;
import defpackage.aec;
import defpackage.buf;
import defpackage.ctf;
import defpackage.duf;
import defpackage.fg4;
import defpackage.gh7;
import defpackage.gp0;
import defpackage.he0;
import defpackage.if3;
import defpackage.itf;
import defpackage.j8e;
import defpackage.otf;
import defpackage.pec;
import defpackage.vga;
import defpackage.wx3;
import defpackage.ztf;
import defpackage.zy3;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes.dex */
public final class DiagnosticsWorker extends Worker {
    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    public final gh7 b() throws Throwable {
        pec pecVar;
        int iO;
        int iO2;
        int iO3;
        int iO4;
        int iO5;
        int iO6;
        int iO7;
        int iO8;
        int iO9;
        int iO10;
        int iO11;
        int iO12;
        int iO13;
        int iO14;
        j8e j8eVar;
        otf otfVar;
        duf dufVar;
        int i;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        boolean z5;
        WorkDatabase workDatabase = itf.d(getApplicationContext()).c;
        buf bufVarY = workDatabase.y();
        otf otfVarW = workDatabase.w();
        duf dufVarZ = workDatabase.z();
        j8e j8eVarV = workDatabase.v();
        long jCurrentTimeMillis = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L);
        bufVarY.getClass();
        pec pecVarA = pec.a(1, "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
        pecVarA.j(1, jCurrentTimeMillis);
        aec aecVar = (aec) bufVarY.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            iO = gp0.o(cursorO, "id");
            iO2 = gp0.o(cursorO, "state");
            iO3 = gp0.o(cursorO, "worker_class_name");
            iO4 = gp0.o(cursorO, "input_merger_class_name");
            iO5 = gp0.o(cursorO, "input");
            iO6 = gp0.o(cursorO, "output");
            iO7 = gp0.o(cursorO, "initial_delay");
            iO8 = gp0.o(cursorO, "interval_duration");
            iO9 = gp0.o(cursorO, "flex_duration");
            iO10 = gp0.o(cursorO, "run_attempt_count");
            iO11 = gp0.o(cursorO, "backoff_policy");
            iO12 = gp0.o(cursorO, "backoff_delay_duration");
            iO13 = gp0.o(cursorO, "last_enqueue_time");
            iO14 = gp0.o(cursorO, "minimum_retention_duration");
            pecVar = pecVarA;
        } catch (Throwable th) {
            th = th;
            pecVar = pecVarA;
        }
        try {
            int iO15 = gp0.o(cursorO, "schedule_requested_at");
            int iO16 = gp0.o(cursorO, "run_in_foreground");
            int iO17 = gp0.o(cursorO, "out_of_quota_policy");
            int iO18 = gp0.o(cursorO, "period_count");
            int iO19 = gp0.o(cursorO, "generation");
            int iO20 = gp0.o(cursorO, "required_network_type");
            int iO21 = gp0.o(cursorO, "requires_charging");
            int iO22 = gp0.o(cursorO, "requires_device_idle");
            int iO23 = gp0.o(cursorO, "requires_battery_not_low");
            int iO24 = gp0.o(cursorO, "requires_storage_not_low");
            int iO25 = gp0.o(cursorO, "trigger_content_update_delay");
            int iO26 = gp0.o(cursorO, "trigger_max_content_delay");
            int iO27 = gp0.o(cursorO, "content_uri_triggers");
            int i6 = iO14;
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                String string = cursorO.isNull(iO) ? null : cursorO.getString(iO);
                ctf ctfVarT = wx3.t(cursorO.getInt(iO2));
                String string2 = cursorO.isNull(iO3) ? null : cursorO.getString(iO3);
                String string3 = cursorO.isNull(iO4) ? null : cursorO.getString(iO4);
                zy3 zy3VarA = zy3.a(cursorO.isNull(iO5) ? null : cursorO.getBlob(iO5));
                zy3 zy3VarA2 = zy3.a(cursorO.isNull(iO6) ? null : cursorO.getBlob(iO6));
                long j = cursorO.getLong(iO7);
                long j2 = cursorO.getLong(iO8);
                long j3 = cursorO.getLong(iO9);
                int i7 = cursorO.getInt(iO10);
                he0 he0VarQ = wx3.q(cursorO.getInt(iO11));
                long j4 = cursorO.getLong(iO12);
                long j5 = cursorO.getLong(iO13);
                int i8 = i6;
                long j6 = cursorO.getLong(i8);
                int i9 = iO11;
                int i10 = iO15;
                long j7 = cursorO.getLong(i10);
                iO15 = i10;
                int i11 = iO16;
                if (cursorO.getInt(i11) != 0) {
                    iO16 = i11;
                    i = iO17;
                    z = true;
                } else {
                    iO16 = i11;
                    i = iO17;
                    z = false;
                }
                vga vgaVarS = wx3.s(cursorO.getInt(i));
                iO17 = i;
                int i12 = iO18;
                int i13 = cursorO.getInt(i12);
                iO18 = i12;
                int i14 = iO19;
                int i15 = cursorO.getInt(i14);
                iO19 = i14;
                int i16 = iO20;
                int iR = wx3.r(cursorO.getInt(i16));
                iO20 = i16;
                int i17 = iO21;
                if (cursorO.getInt(i17) != 0) {
                    iO21 = i17;
                    i2 = iO22;
                    z2 = true;
                } else {
                    iO21 = i17;
                    i2 = iO22;
                    z2 = false;
                }
                if (cursorO.getInt(i2) != 0) {
                    iO22 = i2;
                    i3 = iO23;
                    z3 = true;
                } else {
                    iO22 = i2;
                    i3 = iO23;
                    z3 = false;
                }
                if (cursorO.getInt(i3) != 0) {
                    iO23 = i3;
                    i4 = iO24;
                    z4 = true;
                } else {
                    iO23 = i3;
                    i4 = iO24;
                    z4 = false;
                }
                if (cursorO.getInt(i4) != 0) {
                    iO24 = i4;
                    i5 = iO25;
                    z5 = true;
                } else {
                    iO24 = i4;
                    i5 = iO25;
                    z5 = false;
                }
                long j8 = cursorO.getLong(i5);
                iO25 = i5;
                int i18 = iO26;
                long j9 = cursorO.getLong(i18);
                iO26 = i18;
                int i19 = iO27;
                iO27 = i19;
                arrayList.add(new ztf(string, ctfVarT, string2, string3, zy3VarA, zy3VarA2, j, j2, j3, new if3(iR, z2, z3, z4, z5, j8, j9, wx3.b(cursorO.isNull(i19) ? null : cursorO.getBlob(i19))), i7, he0VarQ, j4, j5, j6, j7, z, vgaVarS, i13, i15));
                iO11 = i9;
                i6 = i8;
            }
            cursorO.close();
            pecVar.m();
            ArrayList arrayListH = bufVarY.h();
            ArrayList arrayListF = bufVarY.f();
            if (!arrayList.isEmpty()) {
                a24 a24VarB = a24.B();
                String str = fg4.a;
                a24VarB.P(str, "Recently completed work:\n\n");
                j8eVar = j8eVarV;
                otfVar = otfVarW;
                dufVar = dufVarZ;
                a24.B().P(str, fg4.a(otfVar, dufVar, j8eVar, arrayList));
            } else {
                j8eVar = j8eVarV;
                otfVar = otfVarW;
                dufVar = dufVarZ;
            }
            if (!arrayListH.isEmpty()) {
                a24 a24VarB2 = a24.B();
                String str2 = fg4.a;
                a24VarB2.P(str2, "Running work:\n\n");
                a24.B().P(str2, fg4.a(otfVar, dufVar, j8eVar, arrayListH));
            }
            if (!arrayListF.isEmpty()) {
                a24 a24VarB3 = a24.B();
                String str3 = fg4.a;
                a24VarB3.P(str3, "Enqueued work:\n\n");
                a24.B().P(str3, fg4.a(otfVar, dufVar, j8eVar, arrayListF));
            }
            return gh7.b();
        } catch (Throwable th2) {
            th = th2;
            cursorO.close();
            pecVar.m();
            throw th;
        }
    }
}
