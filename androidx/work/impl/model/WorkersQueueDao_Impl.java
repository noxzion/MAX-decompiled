package androidx.work.impl.model;

import android.database.Cursor;
import defpackage.a06;
import defpackage.a35;
import defpackage.aec;
import defpackage.ctf;
import defpackage.gp0;
import defpackage.he0;
import defpackage.if3;
import defpackage.juf;
import defpackage.kjd;
import defpackage.lz4;
import defpackage.pec;
import defpackage.puf;
import defpackage.vga;
import defpackage.wx3;
import defpackage.yz5;
import defpackage.ztf;
import defpackage.zy3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class WorkersQueueDao_Impl implements WorkersQueueDao {
    private final aec __db;
    private final lz4 __insertionAdapterOfWorkerQueueItem;
    private final lz4 __insertionAdapterOfWorkerQueueItem_1;

    public WorkersQueueDao_Impl(aec aecVar) {
        this.__db = aecVar;
        this.__insertionAdapterOfWorkerQueueItem = new puf(this, aecVar, 0);
        this.__insertionAdapterOfWorkerQueueItem_1 = new puf(this, aecVar, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String __ExistingWorkPolicy_enumToString(a35 a35Var) {
        int iOrdinal = a35Var.ordinal();
        if (iOrdinal == 0) {
            return "REPLACE";
        }
        if (iOrdinal == 1) {
            return "KEEP";
        }
        if (iOrdinal == 2) {
            return "APPEND";
        }
        if (iOrdinal == 3) {
            return "APPEND_OR_REPLACE";
        }
        throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + a35Var);
    }

    private a35 __ExistingWorkPolicy_stringToEnum(String str) {
        str.getClass();
        switch (str) {
            case "APPEND_OR_REPLACE":
                return a35.o;
            case "KEEP":
                return a35.b;
            case "REPLACE":
                return a35.a;
            case "APPEND":
                return a35.c;
            default:
                throw new IllegalArgumentException("Can't convert value to enum, unknown value: ".concat(str));
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // androidx.work.impl.model.WorkersQueueDao
    public boolean contains(List<String> list) {
        this.__db.c();
        try {
            boolean zContains = super.contains(list);
            this.__db.r();
            return zContains;
        } finally {
            this.__db.l();
        }
    }

    @Override // androidx.work.impl.model.WorkersQueueDao
    public int count(int i) {
        pec pecVarA = pec.a(1, "SELECT COUNT(*) FROM WorkerQueueItem WHERE state = ?");
        pecVarA.j(1, i);
        this.__db.b();
        Cursor cursorO = this.__db.o(pecVarA, null);
        try {
            return cursorO.moveToFirst() ? cursorO.getInt(0) : 0;
        } finally {
            cursorO.close();
            pecVarA.m();
        }
    }

    @Override // androidx.work.impl.model.WorkersQueueDao
    public void delete(List<String> list) {
        this.__db.b();
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM WorkerQueueItem WHERE uuid IN (");
        a06.e(sb, list.size());
        sb.append(")");
        yz5 yz5VarD = this.__db.d(sb.toString());
        int i = 1;
        for (String str : list) {
            if (str == null) {
                yz5VarD.W(i);
            } else {
                yz5VarD.f(i, str);
            }
            i++;
        }
        this.__db.c();
        try {
            yz5VarD.n();
            this.__db.r();
        } finally {
            this.__db.l();
        }
    }

    @Override // androidx.work.impl.model.WorkersQueueDao
    public List<juf> getItemsForRunning(int i) {
        this.__db.c();
        try {
            List<juf> itemsForRunning = super.getItemsForRunning(i);
            this.__db.r();
            return itemsForRunning;
        } finally {
            this.__db.l();
        }
    }

    @Override // androidx.work.impl.model.WorkersQueueDao
    public void insert(juf jufVar) {
        this.__db.c();
        try {
            super.insert(jufVar);
            this.__db.r();
        } finally {
            this.__db.l();
        }
    }

    @Override // androidx.work.impl.model.WorkersQueueDao
    public void insertOrIgnore(juf jufVar) {
        this.__db.b();
        this.__db.c();
        try {
            this.__insertionAdapterOfWorkerQueueItem.C(jufVar);
            this.__db.r();
        } finally {
            this.__db.l();
        }
    }

    @Override // androidx.work.impl.model.WorkersQueueDao
    public void insertOrReplace(juf jufVar) {
        this.__db.b();
        this.__db.c();
        try {
            this.__insertionAdapterOfWorkerQueueItem_1.C(jufVar);
            this.__db.r();
        } finally {
            this.__db.l();
        }
    }

    @Override // androidx.work.impl.model.WorkersQueueDao
    public List<juf> select(int i) throws Throwable {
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
        int i2;
        boolean z;
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        int i5;
        boolean z4;
        int i6;
        boolean z5;
        WorkersQueueDao_Impl workersQueueDao_Impl = this;
        pec pecVarA = pec.a(1, "SELECT * FROM WorkerQueueItem ORDER BY time ASC LIMIT ?");
        pecVarA.j(1, i);
        workersQueueDao_Impl.__db.b();
        Cursor cursorO = workersQueueDao_Impl.__db.o(pecVarA, null);
        try {
            iO = gp0.o(cursorO, "uuid");
            iO2 = gp0.o(cursorO, "uniqueWorkName");
            iO3 = gp0.o(cursorO, "existingWorkPolicy");
            iO4 = gp0.o(cursorO, "tags");
            iO5 = gp0.o(cursorO, "time");
            iO6 = gp0.o(cursorO, "state");
            iO7 = gp0.o(cursorO, "work_spec_id");
            iO8 = gp0.o(cursorO, "work_spec_state");
            iO9 = gp0.o(cursorO, "work_spec_worker_class_name");
            iO10 = gp0.o(cursorO, "work_spec_input_merger_class_name");
            iO11 = gp0.o(cursorO, "work_spec_input");
            iO12 = gp0.o(cursorO, "work_spec_output");
            iO13 = gp0.o(cursorO, "work_spec_initial_delay");
            pecVar = pecVarA;
        } catch (Throwable th) {
            th = th;
            pecVar = pecVarA;
        }
        try {
            int iO14 = gp0.o(cursorO, "work_spec_interval_duration");
            int iO15 = gp0.o(cursorO, "work_spec_flex_duration");
            int iO16 = gp0.o(cursorO, "work_spec_run_attempt_count");
            int iO17 = gp0.o(cursorO, "work_spec_backoff_policy");
            int iO18 = gp0.o(cursorO, "work_spec_backoff_delay_duration");
            int iO19 = gp0.o(cursorO, "work_spec_last_enqueue_time");
            int iO20 = gp0.o(cursorO, "work_spec_minimum_retention_duration");
            int iO21 = gp0.o(cursorO, "work_spec_schedule_requested_at");
            int iO22 = gp0.o(cursorO, "work_spec_run_in_foreground");
            int iO23 = gp0.o(cursorO, "work_spec_out_of_quota_policy");
            int iO24 = gp0.o(cursorO, "work_spec_period_count");
            int iO25 = gp0.o(cursorO, "work_spec_generation");
            int iO26 = gp0.o(cursorO, "work_spec_required_network_type");
            int iO27 = gp0.o(cursorO, "work_spec_requires_charging");
            int iO28 = gp0.o(cursorO, "work_spec_requires_device_idle");
            int iO29 = gp0.o(cursorO, "work_spec_requires_battery_not_low");
            int iO30 = gp0.o(cursorO, "work_spec_requires_storage_not_low");
            int iO31 = gp0.o(cursorO, "work_spec_trigger_content_update_delay");
            int iO32 = gp0.o(cursorO, "work_spec_trigger_max_content_delay");
            int iO33 = gp0.o(cursorO, "work_spec_content_uri_triggers");
            int i7 = iO13;
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                String string = cursorO.isNull(iO) ? null : cursorO.getString(iO);
                String string2 = cursorO.isNull(iO2) ? null : cursorO.getString(iO2);
                a35 a35Var__ExistingWorkPolicy_stringToEnum = workersQueueDao_Impl.__ExistingWorkPolicy_stringToEnum(cursorO.getString(iO3));
                HashSet hashSetW = kjd.w(cursorO.isNull(iO4) ? null : cursorO.getString(iO4));
                long j = cursorO.getLong(iO5);
                int i8 = cursorO.getInt(iO6);
                String string3 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                ctf ctfVarT = wx3.t(cursorO.getInt(iO8));
                String string4 = cursorO.isNull(iO9) ? null : cursorO.getString(iO9);
                String string5 = cursorO.isNull(iO10) ? null : cursorO.getString(iO10);
                zy3 zy3VarA = zy3.a(cursorO.isNull(iO11) ? null : cursorO.getBlob(iO11));
                zy3 zy3VarA2 = zy3.a(cursorO.isNull(iO12) ? null : cursorO.getBlob(iO12));
                int i9 = i7;
                long j2 = cursorO.getLong(i9);
                int i10 = iO14;
                long j3 = cursorO.getLong(i10);
                iO14 = i10;
                int i11 = iO15;
                long j4 = cursorO.getLong(i11);
                iO15 = i11;
                int i12 = iO16;
                int i13 = cursorO.getInt(i12);
                iO16 = i12;
                int i14 = iO17;
                he0 he0VarQ = wx3.q(cursorO.getInt(i14));
                iO17 = i14;
                int i15 = iO18;
                long j5 = cursorO.getLong(i15);
                iO18 = i15;
                int i16 = iO19;
                long j6 = cursorO.getLong(i16);
                iO19 = i16;
                int i17 = iO20;
                long j7 = cursorO.getLong(i17);
                iO20 = i17;
                int i18 = iO21;
                long j8 = cursorO.getLong(i18);
                iO21 = i18;
                int i19 = iO22;
                if (cursorO.getInt(i19) != 0) {
                    iO22 = i19;
                    i2 = iO23;
                    z = true;
                } else {
                    iO22 = i19;
                    i2 = iO23;
                    z = false;
                }
                vga vgaVarS = wx3.s(cursorO.getInt(i2));
                iO23 = i2;
                int i20 = iO24;
                int i21 = cursorO.getInt(i20);
                iO24 = i20;
                int i22 = iO25;
                int i23 = cursorO.getInt(i22);
                iO25 = i22;
                int i24 = iO26;
                int iR = wx3.r(cursorO.getInt(i24));
                iO26 = i24;
                int i25 = iO27;
                if (cursorO.getInt(i25) != 0) {
                    iO27 = i25;
                    i3 = iO28;
                    z2 = true;
                } else {
                    iO27 = i25;
                    i3 = iO28;
                    z2 = false;
                }
                if (cursorO.getInt(i3) != 0) {
                    iO28 = i3;
                    i4 = iO29;
                    z3 = true;
                } else {
                    iO28 = i3;
                    i4 = iO29;
                    z3 = false;
                }
                if (cursorO.getInt(i4) != 0) {
                    iO29 = i4;
                    i5 = iO30;
                    z4 = true;
                } else {
                    iO29 = i4;
                    i5 = iO30;
                    z4 = false;
                }
                if (cursorO.getInt(i5) != 0) {
                    iO30 = i5;
                    i6 = iO31;
                    z5 = true;
                } else {
                    iO30 = i5;
                    i6 = iO31;
                    z5 = false;
                }
                long j9 = cursorO.getLong(i6);
                iO31 = i6;
                int i26 = iO32;
                long j10 = cursorO.getLong(i26);
                iO32 = i26;
                int i27 = iO33;
                iO33 = i27;
                arrayList.add(new juf(string, string2, a35Var__ExistingWorkPolicy_stringToEnum, new ztf(string3, ctfVarT, string4, string5, zy3VarA, zy3VarA2, j2, j3, j4, new if3(iR, z2, z3, z4, z5, j9, j10, wx3.b(cursorO.isNull(i27) ? null : cursorO.getBlob(i27))), i13, he0VarQ, j5, j6, j7, j8, z, vgaVarS, i21, i23), hashSetW, j, i8));
                workersQueueDao_Impl = this;
                i7 = i9;
            }
            cursorO.close();
            pecVar.m();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorO.close();
            pecVar.m();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkersQueueDao
    public void updateState(int i, List<String> list) {
        this.__db.b();
        StringBuilder sb = new StringBuilder();
        sb.append("UPDATE WorkerQueueItem SET state = ? WHERE uuid IN (");
        a06.e(sb, list.size());
        sb.append(")");
        yz5 yz5VarD = this.__db.d(sb.toString());
        yz5VarD.j(1, i);
        int i2 = 2;
        for (String str : list) {
            if (str == null) {
                yz5VarD.W(i2);
            } else {
                yz5VarD.f(i2, str);
            }
            i2++;
        }
        this.__db.c();
        try {
            yz5VarD.n();
            this.__db.r();
        } finally {
            this.__db.l();
        }
    }

    @Override // androidx.work.impl.model.WorkersQueueDao
    public List<juf> select(int i, int i2) throws Throwable {
        pec pecVar;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        boolean z3;
        int i6;
        boolean z4;
        int i7;
        boolean z5;
        WorkersQueueDao_Impl workersQueueDao_Impl = this;
        pec pecVarA = pec.a(2, "SELECT * FROM WorkerQueueItem WHERE state = ? ORDER BY time ASC LIMIT ?");
        pecVarA.j(1, i2);
        pecVarA.j(2, i);
        workersQueueDao_Impl.__db.b();
        Cursor cursorO = workersQueueDao_Impl.__db.o(pecVarA, null);
        try {
            int iO = gp0.o(cursorO, "uuid");
            int iO2 = gp0.o(cursorO, "uniqueWorkName");
            int iO3 = gp0.o(cursorO, "existingWorkPolicy");
            int iO4 = gp0.o(cursorO, "tags");
            int iO5 = gp0.o(cursorO, "time");
            int iO6 = gp0.o(cursorO, "state");
            int iO7 = gp0.o(cursorO, "work_spec_id");
            int iO8 = gp0.o(cursorO, "work_spec_state");
            int iO9 = gp0.o(cursorO, "work_spec_worker_class_name");
            int iO10 = gp0.o(cursorO, "work_spec_input_merger_class_name");
            int iO11 = gp0.o(cursorO, "work_spec_input");
            int iO12 = gp0.o(cursorO, "work_spec_output");
            int iO13 = gp0.o(cursorO, "work_spec_initial_delay");
            pecVar = pecVarA;
            try {
                int iO14 = gp0.o(cursorO, "work_spec_interval_duration");
                int iO15 = gp0.o(cursorO, "work_spec_flex_duration");
                int iO16 = gp0.o(cursorO, "work_spec_run_attempt_count");
                int iO17 = gp0.o(cursorO, "work_spec_backoff_policy");
                int iO18 = gp0.o(cursorO, "work_spec_backoff_delay_duration");
                int iO19 = gp0.o(cursorO, "work_spec_last_enqueue_time");
                int iO20 = gp0.o(cursorO, "work_spec_minimum_retention_duration");
                int iO21 = gp0.o(cursorO, "work_spec_schedule_requested_at");
                int iO22 = gp0.o(cursorO, "work_spec_run_in_foreground");
                int iO23 = gp0.o(cursorO, "work_spec_out_of_quota_policy");
                int iO24 = gp0.o(cursorO, "work_spec_period_count");
                int iO25 = gp0.o(cursorO, "work_spec_generation");
                int iO26 = gp0.o(cursorO, "work_spec_required_network_type");
                int iO27 = gp0.o(cursorO, "work_spec_requires_charging");
                int iO28 = gp0.o(cursorO, "work_spec_requires_device_idle");
                int iO29 = gp0.o(cursorO, "work_spec_requires_battery_not_low");
                int iO30 = gp0.o(cursorO, "work_spec_requires_storage_not_low");
                int iO31 = gp0.o(cursorO, "work_spec_trigger_content_update_delay");
                int iO32 = gp0.o(cursorO, "work_spec_trigger_max_content_delay");
                int iO33 = gp0.o(cursorO, "work_spec_content_uri_triggers");
                int i8 = iO13;
                ArrayList arrayList = new ArrayList(cursorO.getCount());
                while (cursorO.moveToNext()) {
                    String string = cursorO.isNull(iO) ? null : cursorO.getString(iO);
                    String string2 = cursorO.isNull(iO2) ? null : cursorO.getString(iO2);
                    a35 a35Var__ExistingWorkPolicy_stringToEnum = workersQueueDao_Impl.__ExistingWorkPolicy_stringToEnum(cursorO.getString(iO3));
                    HashSet hashSetW = kjd.w(cursorO.isNull(iO4) ? null : cursorO.getString(iO4));
                    long j = cursorO.getLong(iO5);
                    int i9 = cursorO.getInt(iO6);
                    String string3 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                    ctf ctfVarT = wx3.t(cursorO.getInt(iO8));
                    String string4 = cursorO.isNull(iO9) ? null : cursorO.getString(iO9);
                    String string5 = cursorO.isNull(iO10) ? null : cursorO.getString(iO10);
                    zy3 zy3VarA = zy3.a(cursorO.isNull(iO11) ? null : cursorO.getBlob(iO11));
                    zy3 zy3VarA2 = zy3.a(cursorO.isNull(iO12) ? null : cursorO.getBlob(iO12));
                    int i10 = i8;
                    long j2 = cursorO.getLong(i10);
                    int i11 = iO14;
                    long j3 = cursorO.getLong(i11);
                    iO14 = i11;
                    int i12 = iO15;
                    long j4 = cursorO.getLong(i12);
                    iO15 = i12;
                    int i13 = iO16;
                    int i14 = cursorO.getInt(i13);
                    iO16 = i13;
                    int i15 = iO17;
                    he0 he0VarQ = wx3.q(cursorO.getInt(i15));
                    iO17 = i15;
                    int i16 = iO18;
                    long j5 = cursorO.getLong(i16);
                    iO18 = i16;
                    int i17 = iO19;
                    long j6 = cursorO.getLong(i17);
                    iO19 = i17;
                    int i18 = iO20;
                    long j7 = cursorO.getLong(i18);
                    iO20 = i18;
                    int i19 = iO21;
                    long j8 = cursorO.getLong(i19);
                    iO21 = i19;
                    int i20 = iO22;
                    if (cursorO.getInt(i20) != 0) {
                        iO22 = i20;
                        i3 = iO23;
                        z = true;
                    } else {
                        iO22 = i20;
                        i3 = iO23;
                        z = false;
                    }
                    vga vgaVarS = wx3.s(cursorO.getInt(i3));
                    iO23 = i3;
                    int i21 = iO24;
                    int i22 = cursorO.getInt(i21);
                    iO24 = i21;
                    int i23 = iO25;
                    int i24 = cursorO.getInt(i23);
                    iO25 = i23;
                    int i25 = iO26;
                    int iR = wx3.r(cursorO.getInt(i25));
                    iO26 = i25;
                    int i26 = iO27;
                    if (cursorO.getInt(i26) != 0) {
                        iO27 = i26;
                        i4 = iO28;
                        z2 = true;
                    } else {
                        iO27 = i26;
                        i4 = iO28;
                        z2 = false;
                    }
                    if (cursorO.getInt(i4) != 0) {
                        iO28 = i4;
                        i5 = iO29;
                        z3 = true;
                    } else {
                        iO28 = i4;
                        i5 = iO29;
                        z3 = false;
                    }
                    if (cursorO.getInt(i5) != 0) {
                        iO29 = i5;
                        i6 = iO30;
                        z4 = true;
                    } else {
                        iO29 = i5;
                        i6 = iO30;
                        z4 = false;
                    }
                    if (cursorO.getInt(i6) != 0) {
                        iO30 = i6;
                        i7 = iO31;
                        z5 = true;
                    } else {
                        iO30 = i6;
                        i7 = iO31;
                        z5 = false;
                    }
                    long j9 = cursorO.getLong(i7);
                    iO31 = i7;
                    int i27 = iO32;
                    long j10 = cursorO.getLong(i27);
                    iO32 = i27;
                    int i28 = iO33;
                    iO33 = i28;
                    arrayList.add(new juf(string, string2, a35Var__ExistingWorkPolicy_stringToEnum, new ztf(string3, ctfVarT, string4, string5, zy3VarA, zy3VarA2, j2, j3, j4, new if3(iR, z2, z3, z4, z5, j9, j10, wx3.b(cursorO.isNull(i28) ? null : cursorO.getBlob(i28))), i14, he0VarQ, j5, j6, j7, j8, z, vgaVarS, i22, i24), hashSetW, j, i9));
                    workersQueueDao_Impl = this;
                    i8 = i10;
                }
                cursorO.close();
                pecVar.m();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorO.close();
                pecVar.m();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            pecVar = pecVarA;
        }
    }
}
