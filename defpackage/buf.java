package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class buf {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;
    public Object l;

    public buf(aec aecVar) {
        this.a = aecVar;
        this.b = new qtf(aecVar, 1);
        this.c = new f74(aecVar, 7);
        this.d = new rtf(aecVar, 5);
        this.e = new rtf(aecVar, 6);
        this.f = new rtf(aecVar, 7);
        this.g = new rtf(aecVar, 8);
        this.h = new rtf(aecVar, 9);
        this.i = new rtf(aecVar, 10);
        this.j = new rtf(aecVar, 11);
        this.k = new rtf(aecVar, 1);
        this.l = new rtf(aecVar, 2);
        new rtf(aecVar, 3);
        new rtf(aecVar, 4);
    }

    public static void d(udd uddVar) {
        if (uddVar instanceof kgc) {
            ((kgc) uddVar).getClass();
        } else if (uddVar instanceof sx3) {
            ((sx3) uddVar).getClass();
        }
    }

    public void a(yr yrVar) {
        vr vrVar = (vr) yrVar.keySet();
        yr yrVar2 = vrVar.a;
        if (yrVar2.isEmpty()) {
            return;
        }
        if (yrVar.c > 999) {
            yr yrVar3 = new yr(999);
            int i = yrVar.c;
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                yrVar3.put((String) yrVar.f(i2), (ArrayList) yrVar.i(i2));
                i2++;
                i3++;
                if (i3 == 999) {
                    a(yrVar3);
                    yrVar3 = new yr(999);
                    i3 = 0;
                }
            }
            if (i3 > 0) {
                a(yrVar3);
                return;
            }
            return;
        }
        StringBuilder sbL = hr1.l("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int i4 = yrVar2.c;
        a06.e(sbL, i4);
        sbL.append(")");
        pec pecVarA = pec.a(i4, sbL.toString());
        Iterator it = vrVar.iterator();
        int i5 = 1;
        while (true) {
            ur urVar = (ur) it;
            if (!urVar.hasNext()) {
                break;
            }
            String str = (String) urVar.next();
            if (str == null) {
                pecVarA.W(i5);
            } else {
                pecVarA.f(i5, str);
            }
            i5++;
        }
        Cursor cursorO = ((aec) this.a).o(pecVarA, null);
        try {
            int iN = gp0.n(cursorO, "work_spec_id");
            if (iN == -1) {
                return;
            }
            while (cursorO.moveToNext()) {
                ArrayList arrayList = (ArrayList) yrVar.get(cursorO.getString(iN));
                if (arrayList != null) {
                    arrayList.add(zy3.a(cursorO.isNull(0) ? null : cursorO.getBlob(0)));
                }
            }
        } finally {
            cursorO.close();
        }
    }

    public void b(yr yrVar) {
        vr vrVar = (vr) yrVar.keySet();
        yr yrVar2 = vrVar.a;
        if (yrVar2.isEmpty()) {
            return;
        }
        if (yrVar.c > 999) {
            yr yrVar3 = new yr(999);
            int i = yrVar.c;
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                yrVar3.put((String) yrVar.f(i2), (ArrayList) yrVar.i(i2));
                i2++;
                i3++;
                if (i3 == 999) {
                    b(yrVar3);
                    yrVar3 = new yr(999);
                    i3 = 0;
                }
            }
            if (i3 > 0) {
                b(yrVar3);
                return;
            }
            return;
        }
        StringBuilder sbL = hr1.l("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int i4 = yrVar2.c;
        a06.e(sbL, i4);
        sbL.append(")");
        pec pecVarA = pec.a(i4, sbL.toString());
        Iterator it = vrVar.iterator();
        int i5 = 1;
        while (true) {
            ur urVar = (ur) it;
            if (!urVar.hasNext()) {
                break;
            }
            String str = (String) urVar.next();
            if (str == null) {
                pecVarA.W(i5);
            } else {
                pecVarA.f(i5, str);
            }
            i5++;
        }
        Cursor cursorO = ((aec) this.a).o(pecVarA, null);
        try {
            int iN = gp0.n(cursorO, "work_spec_id");
            if (iN == -1) {
                return;
            }
            while (cursorO.moveToNext()) {
                ArrayList arrayList = (ArrayList) yrVar.get(cursorO.getString(iN));
                if (arrayList != null) {
                    arrayList.add(cursorO.isNull(0) ? null : cursorO.getString(0));
                }
            }
        } finally {
            cursorO.close();
        }
    }

    public ead c() {
        ead eadVar = new ead();
        eadVar.a = (udd) this.a;
        eadVar.b = (udd) this.b;
        eadVar.c = (udd) this.c;
        eadVar.d = (udd) this.d;
        eadVar.e = (du3) this.e;
        eadVar.f = (du3) this.f;
        eadVar.g = (du3) this.g;
        eadVar.h = (du3) this.h;
        eadVar.i = (qr4) this.i;
        eadVar.j = (qr4) this.j;
        eadVar.k = (qr4) this.k;
        eadVar.l = (qr4) this.l;
        return eadVar;
    }

    public void e(String str) {
        aec aecVar = (aec) this.a;
        aecVar.b();
        rtf rtfVar = (rtf) this.d;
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
        } finally {
            aecVar.l();
            rtfVar.u(yz5VarF);
        }
    }

    public ArrayList f() throws Throwable {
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
        pec pecVarA = pec.a(1, "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
        pecVarA.j(1, 200);
        aec aecVar = (aec) this.a;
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
                int i9 = iO;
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
                iO = i9;
                i6 = i8;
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

    public ArrayList g(int i) throws Throwable {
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
        pec pecVarA = pec.a(1, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))");
        pecVarA.j(1, i);
        aec aecVar = (aec) this.a;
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
            int i7 = iO14;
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
                int i8 = cursorO.getInt(iO10);
                he0 he0VarQ = wx3.q(cursorO.getInt(iO11));
                long j4 = cursorO.getLong(iO12);
                long j5 = cursorO.getLong(iO13);
                int i9 = i7;
                long j6 = cursorO.getLong(i9);
                int i10 = iO;
                int i11 = iO15;
                long j7 = cursorO.getLong(i11);
                iO15 = i11;
                int i12 = iO16;
                if (cursorO.getInt(i12) != 0) {
                    iO16 = i12;
                    i2 = iO17;
                    z = true;
                } else {
                    iO16 = i12;
                    i2 = iO17;
                    z = false;
                }
                vga vgaVarS = wx3.s(cursorO.getInt(i2));
                iO17 = i2;
                int i13 = iO18;
                int i14 = cursorO.getInt(i13);
                iO18 = i13;
                int i15 = iO19;
                int i16 = cursorO.getInt(i15);
                iO19 = i15;
                int i17 = iO20;
                int iR = wx3.r(cursorO.getInt(i17));
                iO20 = i17;
                int i18 = iO21;
                if (cursorO.getInt(i18) != 0) {
                    iO21 = i18;
                    i3 = iO22;
                    z2 = true;
                } else {
                    iO21 = i18;
                    i3 = iO22;
                    z2 = false;
                }
                if (cursorO.getInt(i3) != 0) {
                    iO22 = i3;
                    i4 = iO23;
                    z3 = true;
                } else {
                    iO22 = i3;
                    i4 = iO23;
                    z3 = false;
                }
                if (cursorO.getInt(i4) != 0) {
                    iO23 = i4;
                    i5 = iO24;
                    z4 = true;
                } else {
                    iO23 = i4;
                    i5 = iO24;
                    z4 = false;
                }
                if (cursorO.getInt(i5) != 0) {
                    iO24 = i5;
                    i6 = iO25;
                    z5 = true;
                } else {
                    iO24 = i5;
                    i6 = iO25;
                    z5 = false;
                }
                long j8 = cursorO.getLong(i6);
                iO25 = i6;
                int i19 = iO26;
                long j9 = cursorO.getLong(i19);
                iO26 = i19;
                int i20 = iO27;
                iO27 = i20;
                arrayList.add(new ztf(string, ctfVarT, string2, string3, zy3VarA, zy3VarA2, j, j2, j3, new if3(iR, z2, z3, z4, z5, j8, j9, wx3.b(cursorO.isNull(i20) ? null : cursorO.getBlob(i20))), i8, he0VarQ, j4, j5, j6, j7, z, vgaVarS, i14, i16));
                iO = i10;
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

    public ArrayList h() throws Throwable {
        pec pecVar;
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
        pec pecVarA = pec.a(0, "SELECT * FROM workspec WHERE state=1");
        aec aecVar = (aec) this.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            int iO = gp0.o(cursorO, "id");
            int iO2 = gp0.o(cursorO, "state");
            int iO3 = gp0.o(cursorO, "worker_class_name");
            int iO4 = gp0.o(cursorO, "input_merger_class_name");
            int iO5 = gp0.o(cursorO, "input");
            int iO6 = gp0.o(cursorO, "output");
            int iO7 = gp0.o(cursorO, "initial_delay");
            int iO8 = gp0.o(cursorO, "interval_duration");
            int iO9 = gp0.o(cursorO, "flex_duration");
            int iO10 = gp0.o(cursorO, "run_attempt_count");
            int iO11 = gp0.o(cursorO, "backoff_policy");
            int iO12 = gp0.o(cursorO, "backoff_delay_duration");
            int iO13 = gp0.o(cursorO, "last_enqueue_time");
            int iO14 = gp0.o(cursorO, "minimum_retention_duration");
            pecVar = pecVarA;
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
                    int i9 = iO;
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
                    iO = i9;
                    i6 = i8;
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

    public ArrayList i() {
        pec pecVar;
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
        pec pecVarA = pec.a(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        aec aecVar = (aec) this.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            int iO = gp0.o(cursorO, "id");
            int iO2 = gp0.o(cursorO, "state");
            int iO3 = gp0.o(cursorO, "worker_class_name");
            int iO4 = gp0.o(cursorO, "input_merger_class_name");
            int iO5 = gp0.o(cursorO, "input");
            int iO6 = gp0.o(cursorO, "output");
            int iO7 = gp0.o(cursorO, "initial_delay");
            int iO8 = gp0.o(cursorO, "interval_duration");
            int iO9 = gp0.o(cursorO, "flex_duration");
            int iO10 = gp0.o(cursorO, "run_attempt_count");
            int iO11 = gp0.o(cursorO, "backoff_policy");
            int iO12 = gp0.o(cursorO, "backoff_delay_duration");
            int iO13 = gp0.o(cursorO, "last_enqueue_time");
            int iO14 = gp0.o(cursorO, "minimum_retention_duration");
            pecVar = pecVarA;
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
                    int i9 = iO;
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
                    iO = i9;
                    i6 = i8;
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

    public ctf j(String str) {
        pec pecVarA = pec.a(1, "SELECT state FROM workspec WHERE id=?");
        if (str == null) {
            pecVarA.W(1);
        } else {
            pecVarA.f(1, str);
        }
        aec aecVar = (aec) this.a;
        aecVar.b();
        ctf ctfVarT = null;
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            if (cursorO.moveToFirst()) {
                Integer numValueOf = cursorO.isNull(0) ? null : Integer.valueOf(cursorO.getInt(0));
                if (numValueOf != null) {
                    ctfVarT = wx3.t(numValueOf.intValue());
                }
            }
            return ctfVarT;
        } finally {
            cursorO.close();
            pecVarA.m();
        }
    }

    public ArrayList k(String str) {
        pec pecVarA = pec.a(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            pecVarA.W(1);
        } else {
            pecVarA.f(1, str);
        }
        aec aecVar = (aec) this.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                arrayList.add(cursorO.isNull(0) ? null : cursorO.getString(0));
            }
            return arrayList;
        } finally {
            cursorO.close();
            pecVarA.m();
        }
    }

    public ztf l(String str) {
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
        ztf ztfVar;
        boolean z;
        int i;
        boolean z2;
        int i2;
        boolean z3;
        int i3;
        boolean z4;
        int i4;
        boolean z5;
        int i5;
        pec pecVarA = pec.a(1, "SELECT * FROM workspec WHERE id=?");
        if (str == null) {
            pecVarA.W(1);
        } else {
            pecVarA.f(1, str);
        }
        aec aecVar = (aec) this.a;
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
            if (cursorO.moveToFirst()) {
                String string = cursorO.isNull(iO) ? null : cursorO.getString(iO);
                ctf ctfVarT = wx3.t(cursorO.getInt(iO2));
                String string2 = cursorO.isNull(iO3) ? null : cursorO.getString(iO3);
                String string3 = cursorO.isNull(iO4) ? null : cursorO.getString(iO4);
                zy3 zy3VarA = zy3.a(cursorO.isNull(iO5) ? null : cursorO.getBlob(iO5));
                zy3 zy3VarA2 = zy3.a(cursorO.isNull(iO6) ? null : cursorO.getBlob(iO6));
                long j = cursorO.getLong(iO7);
                long j2 = cursorO.getLong(iO8);
                long j3 = cursorO.getLong(iO9);
                int i6 = cursorO.getInt(iO10);
                he0 he0VarQ = wx3.q(cursorO.getInt(iO11));
                long j4 = cursorO.getLong(iO12);
                long j5 = cursorO.getLong(iO13);
                long j6 = cursorO.getLong(iO14);
                long j7 = cursorO.getLong(iO15);
                if (cursorO.getInt(iO16) != 0) {
                    i = iO17;
                    z = true;
                } else {
                    z = false;
                    i = iO17;
                }
                vga vgaVarS = wx3.s(cursorO.getInt(i));
                int i7 = cursorO.getInt(iO18);
                int i8 = cursorO.getInt(iO19);
                int iR = wx3.r(cursorO.getInt(iO20));
                if (cursorO.getInt(iO21) != 0) {
                    i2 = iO22;
                    z2 = true;
                } else {
                    z2 = false;
                    i2 = iO22;
                }
                if (cursorO.getInt(i2) != 0) {
                    i3 = iO23;
                    z3 = true;
                } else {
                    z3 = false;
                    i3 = iO23;
                }
                if (cursorO.getInt(i3) != 0) {
                    i4 = iO24;
                    z4 = true;
                } else {
                    z4 = false;
                    i4 = iO24;
                }
                if (cursorO.getInt(i4) != 0) {
                    i5 = iO25;
                    z5 = true;
                } else {
                    z5 = false;
                    i5 = iO25;
                }
                ztfVar = new ztf(string, ctfVarT, string2, string3, zy3VarA, zy3VarA2, j, j2, j3, new if3(iR, z2, z3, z4, z5, cursorO.getLong(i5), cursorO.getLong(iO26), wx3.b(cursorO.isNull(iO27) ? null : cursorO.getBlob(iO27))), i6, he0VarQ, j4, j5, j6, j7, z, vgaVarS, i7, i8);
            } else {
                ztfVar = null;
            }
            cursorO.close();
            pecVar.m();
            return ztfVar;
        } catch (Throwable th2) {
            th = th2;
            cursorO.close();
            pecVar.m();
            throw th;
        }
    }

    public ArrayList m(String str) {
        pec pecVarA = pec.a(1, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            pecVarA.W(1);
        } else {
            pecVarA.f(1, str);
        }
        aec aecVar = (aec) this.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                String string = cursorO.isNull(0) ? null : cursorO.getString(0);
                ctf ctfVarT = wx3.t(cursorO.getInt(1));
                xtf xtfVar = new xtf();
                xtfVar.a = string;
                xtfVar.b = ctfVarT;
                arrayList.add(xtfVar);
            }
            return arrayList;
        } finally {
            cursorO.close();
            pecVarA.m();
        }
    }

    public void n(long j, String str) {
        aec aecVar = (aec) this.a;
        aecVar.b();
        rtf rtfVar = (rtf) this.k;
        yz5 yz5VarF = rtfVar.f();
        yz5VarF.j(1, j);
        if (str == null) {
            yz5VarF.W(2);
        } else {
            yz5VarF.f(2, str);
        }
        aecVar.c();
        try {
            yz5VarF.n();
            aecVar.r();
        } finally {
            aecVar.l();
            rtfVar.u(yz5VarF);
        }
    }

    public void o(long j, String str) {
        aec aecVar = (aec) this.a;
        aecVar.b();
        rtf rtfVar = (rtf) this.h;
        yz5 yz5VarF = rtfVar.f();
        yz5VarF.j(1, j);
        if (str == null) {
            yz5VarF.W(2);
        } else {
            yz5VarF.f(2, str);
        }
        aecVar.c();
        try {
            yz5VarF.n();
            aecVar.r();
        } finally {
            aecVar.l();
            rtfVar.u(yz5VarF);
        }
    }

    public void p(String str, zy3 zy3Var) throws Throwable {
        aec aecVar = (aec) this.a;
        aecVar.b();
        rtf rtfVar = (rtf) this.g;
        yz5 yz5VarF = rtfVar.f();
        byte[] bArrF = zy3.f(zy3Var);
        if (bArrF == null) {
            yz5VarF.W(1);
        } else {
            yz5VarF.k(1, bArrF);
        }
        if (str == null) {
            yz5VarF.W(2);
        } else {
            yz5VarF.f(2, str);
        }
        aecVar.c();
        try {
            yz5VarF.n();
            aecVar.r();
        } finally {
            aecVar.l();
            rtfVar.u(yz5VarF);
        }
    }

    public void q(ctf ctfVar, String str) {
        aec aecVar = (aec) this.a;
        aecVar.b();
        rtf rtfVar = (rtf) this.e;
        yz5 yz5VarF = rtfVar.f();
        yz5VarF.j(1, wx3.G(ctfVar));
        if (str == null) {
            yz5VarF.W(2);
        } else {
            yz5VarF.f(2, str);
        }
        aecVar.c();
        try {
            yz5VarF.n();
            aecVar.r();
        } finally {
            aecVar.l();
            rtfVar.u(yz5VarF);
        }
    }

    public buf() {
        this.a = new kgc();
        this.b = new kgc();
        this.c = new kgc();
        this.d = new kgc();
        this.e = new a0(0.0f);
        this.f = new a0(0.0f);
        this.g = new a0(0.0f);
        this.h = new a0(0.0f);
        this.i = new qr4(0);
        this.j = new qr4(0);
        this.k = new qr4(0);
        this.l = new qr4(0);
    }
}
