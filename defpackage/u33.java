package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class u33 implements p15 {
    public static final String X = a24.e0("CommandHandler");
    public final Context a;
    public final HashMap b = new HashMap();
    public final Object c = new Object();
    public final f2b o;

    public u33(Context context, f2b f2bVar) {
        this.a = context;
        this.o = f2bVar;
    }

    public static btf c(Intent intent) {
        return new btf(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    public static void d(Intent intent, btf btfVar) {
        intent.putExtra("KEY_WORKSPEC_ID", btfVar.a);
        intent.putExtra("KEY_WORKSPEC_GENERATION", btfVar.b);
    }

    public final void a(Intent intent, int i, w7e w7eVar) {
        List<nqd> listL;
        int i2 = 4;
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            a24.B().t(X, "Handling constraints changed " + intent);
            kf3 kf3Var = new kf3(this.a, i, w7eVar);
            ArrayList arrayListI = w7eVar.X.c.y().i();
            String str = te3.a;
            Iterator it = arrayListI.iterator();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            while (it.hasNext()) {
                if3 if3Var = ((ztf) it.next()).j;
                z |= if3Var.d;
                z2 |= if3Var.b;
                z3 |= if3Var.e;
                z4 |= if3Var.a != 1;
                if (z && z2 && z3 && z4) {
                    break;
                }
            }
            String str2 = ConstraintProxyUpdateReceiver.a;
            Intent intent2 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
            Context context = kf3Var.a;
            intent2.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
            intent2.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z2).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z3).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z4);
            context.sendBroadcast(intent2);
            ydc ydcVar = kf3Var.c;
            ydcVar.G(arrayListI);
            ArrayList arrayList = new ArrayList(arrayListI.size());
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it2 = arrayListI.iterator();
            while (it2.hasNext()) {
                ztf ztfVar = (ztf) it2.next();
                String str3 = ztfVar.a;
                if (jCurrentTimeMillis >= ztfVar.a() && (!ztfVar.c() || ydcVar.q(str3))) {
                    arrayList.add(ztfVar);
                }
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                ztf ztfVar2 = (ztf) it3.next();
                String str4 = ztfVar2.a;
                btf btfVarO = vx3.o(ztfVar2);
                Intent intent3 = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent3.setAction("ACTION_DELAY_MET");
                d(intent3, btfVarO);
                a24.B().t(kf3.d, wn6.i("Creating a delay_met command for workSpec with id (", str4, ")"));
                ((m30) ((duf) w7eVar.b).c).execute(new fo(w7eVar, intent3, kf3Var.b, i2));
            }
            ydcVar.H();
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            a24.B().t(X, "Handling reschedule " + intent + ", " + i);
            w7eVar.X.g();
            return;
        }
        Bundle extras = intent.getExtras();
        String[] strArr = {"KEY_WORKSPEC_ID"};
        if (extras == null || extras.isEmpty() || extras.get(strArr[0]) == null) {
            a24.B().x(X, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            btf btfVarC = c(intent);
            String str5 = X;
            a24.B().t(str5, "Handling schedule work for " + btfVarC);
            WorkDatabase workDatabase = w7eVar.X.c;
            workDatabase.c();
            try {
                ztf ztfVarL = workDatabase.y().l(btfVarC.a);
                if (ztfVarL == null) {
                    a24.B().k0(str5, "Skipping scheduling " + btfVarC + " because it's no longer in the DB");
                } else if (ztfVarL.b.a()) {
                    a24.B().k0(str5, "Skipping scheduling " + btfVarC + "because it is finished.");
                } else {
                    long jA = ztfVarL.a();
                    boolean zC = ztfVarL.c();
                    Context context2 = this.a;
                    if (zC) {
                        a24.B().t(str5, "Opportunistically setting an alarm for " + btfVarC + "at " + jA);
                        nc.b(context2, workDatabase, btfVarC, jA);
                        Intent intent4 = new Intent(context2, (Class<?>) SystemAlarmService.class);
                        intent4.setAction("ACTION_CONSTRAINTS_CHANGED");
                        ((m30) ((duf) w7eVar.b).c).execute(new fo(w7eVar, intent4, i, i2));
                    } else {
                        a24.B().t(str5, "Setting up Alarms for " + btfVarC + "at " + jA);
                        nc.b(context2, workDatabase, btfVarC, jA);
                    }
                    workDatabase.r();
                }
                return;
            } finally {
                workDatabase.l();
            }
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            synchronized (this.c) {
                try {
                    btf btfVarC2 = c(intent);
                    a24 a24VarB = a24.B();
                    String str6 = X;
                    a24VarB.t(str6, "Handing delay met for " + btfVarC2);
                    if (this.b.containsKey(btfVarC2)) {
                        a24.B().t(str6, "WorkSpec " + btfVarC2 + " is is already being handled for ACTION_DELAY_MET");
                    } else {
                        kd4 kd4Var = new kd4(this.a, i, w7eVar, this.o.m(btfVarC2));
                        this.b.put(btfVarC2, kd4Var);
                        kd4Var.d();
                    }
                } finally {
                }
            }
            return;
        }
        if (!"ACTION_STOP_WORK".equals(action)) {
            if (!"ACTION_EXECUTION_COMPLETED".equals(action)) {
                a24.B().k0(X, "Ignoring intent " + intent);
                return;
            }
            btf btfVarC3 = c(intent);
            boolean z5 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
            a24.B().t(X, "Handling onExecutionCompleted " + intent + ", " + i);
            b(btfVarC3, z5);
            return;
        }
        Bundle extras2 = intent.getExtras();
        String string = extras2.getString("KEY_WORKSPEC_ID");
        boolean zContainsKey = extras2.containsKey("KEY_WORKSPEC_GENERATION");
        f2b f2bVar = this.o;
        if (zContainsKey) {
            int i3 = extras2.getInt("KEY_WORKSPEC_GENERATION");
            ArrayList arrayList2 = new ArrayList(1);
            nqd nqdVarK = f2bVar.k(new btf(string, i3));
            listL = arrayList2;
            if (nqdVarK != null) {
                arrayList2.add(nqdVarK);
                listL = arrayList2;
            }
        } else {
            listL = f2bVar.l(string);
        }
        for (nqd nqdVar : listL) {
            a24.B().t(X, rf0.h("Handing stopWork work for ", string));
            itf itfVar = w7eVar.X;
            itfVar.d.c(new uyd(itfVar, nqdVar, false));
            WorkDatabase workDatabase2 = w7eVar.X.c;
            btf btfVar = nqdVar.a;
            String str7 = nc.a;
            j8e j8eVarV = workDatabase2.v();
            i8e i8eVarR = j8eVarV.r(btfVar);
            if (i8eVarR != null) {
                nc.a(this.a, btfVar, i8eVarR.c);
                a24.B().t(nc.a, "Removing SystemIdInfo for workSpecId (" + btfVar + ")");
                aec aecVar = (aec) j8eVarV.a;
                aecVar.b();
                tdc tdcVar = (tdc) j8eVarV.c;
                yz5 yz5VarF = tdcVar.f();
                String str8 = btfVar.a;
                if (str8 == null) {
                    yz5VarF.W(1);
                } else {
                    yz5VarF.f(1, str8);
                }
                yz5VarF.j(2, btfVar.b);
                aecVar.c();
                try {
                    yz5VarF.n();
                    aecVar.r();
                } finally {
                    aecVar.l();
                    tdcVar.u(yz5VarF);
                }
            }
            w7eVar.b(nqdVar.a, false);
        }
    }

    @Override // defpackage.p15
    public final void b(btf btfVar, boolean z) {
        synchronized (this.c) {
            try {
                kd4 kd4Var = (kd4) this.b.remove(btfVar);
                this.o.k(btfVar);
                if (kd4Var != null) {
                    kd4Var.e(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
