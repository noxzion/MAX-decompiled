package defpackage;

import android.content.Context;
import android.text.SpannableString;
import androidx.work.WorkRequest;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.internal.ContextScope;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;

/* loaded from: classes2.dex */
public final class q2b implements e3d {
    public static final /* synthetic */ k77[] A0;
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final tt0 a;
    public final t97 b;
    public final t97 c;
    public final t97 o;
    public final ContextScope w0;
    public final hcd x0 = icd.b(0, 0, 0, 7);
    public final e3 y0 = hwf.t();
    public final AtomicBoolean z0 = new AtomicBoolean(false);

    static {
        hc9 hc9Var = new hc9(q2b.class, "presencesJob", "getPresencesJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        A0 = new k77[]{hc9Var};
    }

    public q2b(t97 t97Var, t97 t97Var2, t97 t97Var3, tt0 tt0Var, t97 t97Var4, t97 t97Var5, pae paeVar, r7e r7eVar) {
        this.a = tt0Var;
        this.b = t97Var;
        this.c = t97Var2;
        this.o = t97Var3;
        this.X = r7eVar;
        this.Y = t97Var4;
        this.Z = t97Var5;
        this.w0 = n1g.a(((n3a) paeVar).a());
    }

    public final CharSequence a(long j, boolean z, l2b l2bVar) {
        t97 t97Var = this.c;
        if (!z) {
            return ((w6a) t97Var.getValue()).a.getString(whc.m);
        }
        if (d().e(j)) {
            w6a w6aVar = (w6a) t97Var.getValue();
            int i = avb.tt_contact_status_online;
            Context context = w6aVar.a;
            String string = context.getString(i);
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new whe(km4.y0.n(context).g(), new qq9(10)), 0, string.length(), 33);
            return spannableString;
        }
        if (l2bVar == null) {
            l2bVar = d().b(j);
        }
        w6a w6aVar2 = (w6a) t97Var.getValue();
        i03 i03Var = w6aVar2.c;
        sz0 sz0VarV = xs7.v(l2bVar.b * 1000, i03Var.m());
        Locale localeU = i03Var.u();
        String[] strArr = dhe.b;
        int i2 = sz0VarV.b;
        int iT = hr1.t(i2);
        Context context2 = w6aVar2.a;
        long j2 = sz0VarV.c;
        switch (iT) {
            case 0:
                return context2.getString(avb.tt_dates_right_now);
            case 1:
                return context2.getString(avb.tt_dates_minutes_last_seen, Integer.valueOf((int) j2));
            case 2:
                return context2.getString(avb.tt_dates_hours_last_seen, Integer.valueOf((int) j2));
            case 3:
                return j2 == 0 ? context2.getString(avb.tt_dates_yesterday_at_last_seen_no_time) : String.format(context2.getString(avb.tt_dates_yesterday_at), xs7.p(context2, j2, localeU));
            case 4:
                return context2.getString(avb.tt_dates_days_last_seen, Integer.valueOf((int) j2));
            case 5:
                return context2.getString(avb.tt_dates_weeks_last_seen, Integer.valueOf((int) j2));
            case 6:
                return context2.getString(avb.tt_dates_months_last_seen, Integer.valueOf((int) j2));
            case 7:
            case 8:
                return context2.getString(avb.tt_dates_full_last_seen_u, xs7.x(localeU, j2, hr1.c(i2, 8)));
            case 9:
                return context2.getString(avb.presence_unknown_date);
            default:
                return "";
        }
    }

    public final CharSequence b(tf3 tf3Var) {
        return a(tf3Var.n(), tf3Var.c(), null);
    }

    @Override // defpackage.e3d
    public final void c(int i) {
        AtomicBoolean atomicBoolean = this.z0;
        if (i != 1) {
            atomicBoolean.set(true);
        } else if (atomicBoolean.get()) {
            g();
            atomicBoolean.set(false);
        }
    }

    public final o2b d() {
        return (o2b) this.b.getValue();
    }

    public final f03 e() {
        return (f03) this.o.getValue();
    }

    public final g37 f() {
        return (g37) this.y0.T0(this, A0[0]);
    }

    public final void g() {
        udd.q("PresenceController", "moveOnlineToLastSeen");
        yr yrVar = new yr(0);
        int iM = (int) (((lqc) e()).m() / 1000);
        Iterator it = ((tr) d().d().entrySet()).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            long jLongValue = ((Number) entry.getKey()).longValue();
            if (((l2b) entry.getValue()).a != 0) {
                yrVar.put(Long.valueOf(jLongValue), new l2b(0, iM));
            }
        }
        h(0L, yrVar);
    }

    public final void h(long j, Map map) {
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "PresenceController", wn6.h(map.size(), "onContactPresence, presence.count() = "), null);
        }
        if (!map.isEmpty()) {
            k(map);
            if (j > 0) {
                lqc lqcVar = (lqc) e();
                if (j > lqcVar.e("user.presenceLastSync", 0L)) {
                    lqcVar.k("user.presenceLastSync", Long.valueOf(j));
                }
            }
        }
    }

    public final void i(HashMap map, long j) {
        if (!map.containsKey(Long.valueOf(((lqc) e()).s()))) {
            map.put(Long.valueOf(((lqc) e()).s()), l2b.d);
        }
        h(j, map);
    }

    public final void j(sm9 sm9Var) {
        int i;
        g37 g37VarF;
        g37 g37VarF2;
        ConcurrentHashMap concurrentHashMap = d().o;
        if (concurrentHashMap.isEmpty()) {
            i = 0;
        } else {
            Iterator it = concurrentHashMap.entrySet().iterator();
            i = 0;
            while (it.hasNext()) {
                if (((mc9) ((Map.Entry) it.next()).getValue()).getValue() != null) {
                    i++;
                }
            }
        }
        long j = i < 500 ? 0L : i < 1000 ? MultiFileUploader.UPLOAD_NEXT_INTERVAL : WorkRequest.MIN_BACKOFF_MILLIS;
        if (j > 0 && (f() == null || ((g37VarF2 = f()) != null && !g37VarF2.isActive()))) {
            this.y0.o1(this, A0[0], xs7.E(this.w0, null, ru3.b, new p2b(this, j, null), 1));
        }
        if (f() != null && (g37VarF = f()) != null && g37VarF.isActive()) {
            udd.q("PresenceController", "onNotifPresence: post to subject");
            this.x0.g(sm9Var);
            return;
        }
        List<sm9> listSingletonList = Collections.singletonList(sm9Var);
        if (listSingletonList.isEmpty()) {
            return;
        }
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "PresenceController", "onNotifPresence: " + listSingletonList + ".size", null);
        }
        yr yrVar = new yr(listSingletonList.size());
        long j2 = 0;
        for (sm9 sm9Var2 : listSingletonList) {
            yrVar.put(Long.valueOf(sm9Var2.c), fu7.l(sm9Var2.o));
            long j3 = sm9Var2.X;
            if (j3 > j2) {
                j2 = j3;
            }
        }
        lqc lqcVar = (lqc) e();
        if (j2 > lqcVar.e("user.presenceLastSync", 0L)) {
            lqcVar.k("user.presenceLastSync", Long.valueOf(j2));
        }
        k(yrVar);
    }

    public final void k(Map map) {
        if (!this.z0.get()) {
            yr yrVar = new yr(map.size());
            for (Map.Entry entry : map.entrySet()) {
                yrVar.put(Long.valueOf(((Number) entry.getKey()).longValue()), new l2b(0, ((l2b) entry.getValue()).b));
            }
            map = yrVar;
        }
        o2b o2bVarD = d();
        o2bVarD.getClass();
        zb9 zb9Var = new zb9(map.size());
        for (Map.Entry entry2 : map.entrySet()) {
            long jLongValue = ((Number) entry2.getKey()).longValue();
            l2b l2bVar = (l2b) entry2.getValue();
            zb9Var.a(jLongValue);
            o2bVarD.f(jLongValue, l2bVar);
        }
        ((Executor) o2bVarD.c.getValue()).execute(new hg9(o2bVarD, 14, zb9Var));
        this.a.c(new lp3(map.keySet()));
    }
}
