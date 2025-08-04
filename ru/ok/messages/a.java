package ru.ok.messages;

import android.content.Context;
import android.content.Intent;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import defpackage.a34;
import defpackage.bd;
import defpackage.bm3;
import defpackage.che;
import defpackage.cic;
import defpackage.di7;
import defpackage.ed3;
import defpackage.ezd;
import defpackage.fp;
import defpackage.g2b;
import defpackage.gh7;
import defpackage.h7a;
import defpackage.hh7;
import defpackage.i22;
import defpackage.iuf;
import defpackage.j2b;
import defpackage.j4a;
import defpackage.jee;
import defpackage.luf;
import defpackage.mbe;
import defpackage.mf6;
import defpackage.mna;
import defpackage.mr9;
import defpackage.n1b;
import defpackage.o7a;
import defpackage.qm4;
import defpackage.rm4;
import defpackage.sn9;
import defpackage.sr7;
import defpackage.t52;
import defpackage.t97;
import defpackage.tf4;
import defpackage.udd;
import defpackage.un9;
import defpackage.wn6;
import defpackage.xce;
import defpackage.xy6;
import defpackage.yz;
import defpackage.zs7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import one.me.sdk.tasks.TaskMonitor$TaskMonitorWorker;
import ru.ok.messages.TimeChangeReceiver;
import ru.ok.messages.analytics.DailyAnalyticsWorker;
import ru.ok.messages.controllers.NotificationDraftScheduler$TaskNotificationDraftWorker;
import ru.ok.messages.location.StopLiveLocationSchedulerImpl$StopLiveLocationSchedulerWorker;
import ru.ok.tamtam.android.notifications.messages.tracker.NotificationTrackerCleanupScheduler$NotificationTrackerCleanupWorker;
import ru.ok.tamtam.android.services.HeartbeatScheduler$TaskHeartbeatWorker;

/* loaded from: classes2.dex */
public final class a extends iuf {
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;
    public final t97 g;
    public final t97 h;
    public final t97 i;
    public final t97 j;
    public final t97 k;
    public final t97 l;
    public final t97 m;
    public final t97 n;
    public final t97 o;
    public final t97 p;
    public final t97 q;
    public final t97 r;

    public a(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7, t97 t97Var8, t97 t97Var9, t97 t97Var10, t97 t97Var11, t97 t97Var12, t97 t97Var13, t97 t97Var14, t97 t97Var15, t97 t97Var16, t97 t97Var17) {
        this.b = t97Var17;
        this.c = t97Var;
        this.d = t97Var2;
        this.e = t97Var3;
        this.f = t97Var4;
        this.g = t97Var5;
        this.h = t97Var6;
        this.i = t97Var7;
        this.j = t97Var8;
        this.k = t97Var9;
        this.l = t97Var10;
        this.m = t97Var11;
        this.n = t97Var12;
        this.o = t97Var13;
        this.p = t97Var14;
        this.q = t97Var15;
        this.r = t97Var16;
    }

    @Override // defpackage.iuf
    public final hh7 a(final Context context, String str, final WorkerParameters workerParameters) {
        boolean zEquals = str.equals(DailyAnalyticsWorker.class.getName());
        t97 t97Var = this.d;
        if (zEquals) {
            return new DailyAnalyticsWorker(context, workerParameters, (bd) this.c.getValue(), (fp) t97Var.getValue(), (ed3) this.e.getValue(), (tf4) this.f.getValue(), (ezd) this.g.getValue(), (mna) this.r.getValue(), this.b);
        }
        boolean zEquals2 = str.equals(TaskMonitor$TaskMonitorWorker.class.getName());
        t97 t97Var2 = this.h;
        if (zEquals2) {
            return new TaskMonitor$TaskMonitorWorker(context, workerParameters, (jee) this.i.getValue(), (mbe) this.q.getValue(), (luf) this.j.getValue(), ((j2b) ((g2b) t97Var2.getValue())).a);
        }
        if (str.equals(HeartbeatScheduler$TaskHeartbeatWorker.class.getName())) {
            return new HeartbeatScheduler$TaskHeartbeatWorker(context, workerParameters, (mf6) this.k.getValue());
        }
        if (str.equals(TimeChangeReceiver.TaskTimeChangeWorker.class.getName())) {
            return new TimeChangeReceiver.TaskTimeChangeWorker(context, workerParameters, (n1b) this.l.getValue(), (t52) this.m.getValue(), (zs7) this.n.getValue(), (xce) this.o.getValue());
        }
        if (str.equals(NotificationDraftScheduler$TaskNotificationDraftWorker.class.getName())) {
            final qm4 qm4Var = (qm4) ((fp) t97Var.getValue()).m.getValue();
            return new Worker(context, workerParameters, qm4Var) { // from class: ru.ok.messages.controllers.NotificationDraftScheduler$TaskNotificationDraftWorker
                public final qm4 b;

                {
                    this.b = qm4Var;
                }

                @Override // androidx.work.Worker
                public final gh7 b() {
                    String str2;
                    Intent intentK;
                    int i = xy6.f;
                    udd.q("xy6", "work " + getId() + " started");
                    rm4 rm4Var = (rm4) this.b;
                    rm4Var.getClass();
                    udd.q("rm4", "notifyDrafts");
                    ArrayList arrayList = new ArrayList();
                    yz yzVar = t52.I;
                    ArrayList arrayListC = rm4Var.e.C(t52.M, true, null);
                    Collections.sort(arrayListC, yzVar);
                    Iterator it = Collections.unmodifiableList(arrayListC).iterator();
                    while (it.hasNext()) {
                        j4a j4aVar = ((i22) it.next()).b.f0;
                    }
                    if (arrayList.isEmpty()) {
                        udd.q("rm4", "notifyDrafts: no drafts");
                    } else {
                        j2b j2bVar = rm4Var.b;
                        j2bVar.a.i("app.draftsChanged", false);
                        int size = arrayList.size();
                        o7a o7aVar = rm4Var.c;
                        Context context2 = rm4Var.a;
                        if (size > 1) {
                            udd.q("rm4", "notifyDrafts: multiple chats");
                            str2 = String.format(context2.getString(cic.H1), Integer.valueOf(arrayList.size()));
                            intentK = o7aVar.f(false);
                        } else {
                            i22 i22Var = (i22) arrayList.get(0);
                            if (!i22Var.J() || i22Var.k() == null) {
                                udd.q("rm4", "notifyDrafts: chat");
                                String string = context2.getString(cic.F1);
                                String str3 = i22Var.b.g;
                                int i2 = che.a;
                                str2 = String.format(string, (str3 == null || str3.length() == 0) ? "" : wn6.i("\"", str3, "\""));
                            } else {
                                udd.q("rm4", "notifyDrafts: dialog");
                                str2 = String.format(context2.getString(cic.G1), i22Var.k().d());
                            }
                            o7aVar.getClass();
                            sr7.c.getClass();
                            intentK = o7aVar.k(new a34(wn6.k(new StringBuilder(":chats?id="), i22Var.a, "&type=local")));
                        }
                        Intent intent = intentK;
                        rm4Var.d.getClass();
                        j2bVar.c.getClass();
                        un9 un9VarH = o7aVar.h("ru.oneme.app.misc", false, false);
                        un9VarH.e(str2);
                        sn9 sn9Var = new sn9(0);
                        sn9Var.f = un9.c(str2);
                        un9VarH.q(sn9Var);
                        ((h7a) o7aVar.d.getValue()).getClass();
                        o7aVar.l(un9VarH, intent, null, 2, null);
                    }
                    int i3 = xy6.f;
                    udd.q("xy6", "work " + getId() + " finished");
                    return gh7.b();
                }
            };
        }
        if (str.equals(StopLiveLocationSchedulerImpl$StopLiveLocationSchedulerWorker.class.getName())) {
            final di7 di7Var = (di7) this.p.getValue();
            return new Worker(context, workerParameters, di7Var) { // from class: ru.ok.messages.location.StopLiveLocationSchedulerImpl$StopLiveLocationSchedulerWorker
                public final di7 b;

                {
                    this.b = di7Var;
                }

                @Override // androidx.work.Worker
                public final gh7 b() {
                    int i = bm3.w0;
                    udd.q("bm3", "work " + getId() + " started");
                    this.b.getClass();
                    udd.q("bm3", "work " + getId() + " finished");
                    return gh7.b();
                }
            };
        }
        if (str.equals(NotificationTrackerCleanupScheduler$NotificationTrackerCleanupWorker.class.getName())) {
            return new NotificationTrackerCleanupScheduler$NotificationTrackerCleanupWorker(context, workerParameters, (mr9) ((fp) t97Var.getValue()).h.getValue(), ((j2b) ((g2b) t97Var2.getValue())).a);
        }
        return null;
    }
}
