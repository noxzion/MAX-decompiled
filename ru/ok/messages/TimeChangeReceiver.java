package ru.ok.messages;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.WorkRequest;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import defpackage.a35;
import defpackage.bfa;
import defpackage.cfa;
import defpackage.gh7;
import defpackage.he0;
import defpackage.i22;
import defpackage.l04;
import defpackage.mtf;
import defpackage.mw2;
import defpackage.n1b;
import defpackage.o2a;
import defpackage.t52;
import defpackage.tt0;
import defpackage.udd;
import defpackage.vl;
import defpackage.wt;
import defpackage.xce;
import defpackage.xs7;
import java.util.Collections;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lru/ok/messages/TimeChangeReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "TaskTimeChangeWorker", "tamtam-app_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class TimeChangeReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lru/ok/messages/TimeChangeReceiver$TaskTimeChangeWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "Ln1b;", "preProcessDataCache", "Lt52;", "chatController", "Ltt0;", "uiBus", "Lxce;", "themeController", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Ln1b;Lt52;Ltt0;Lxce;)V", "tamtam-app_release"}, k = 1, mv = {2, 0, 0})
    public static final class TaskTimeChangeWorker extends Worker {
        public final xce X;
        public final n1b b;
        public final t52 c;
        public final tt0 o;

        public TaskTimeChangeWorker(Context context, WorkerParameters workerParameters, n1b n1bVar, t52 t52Var, tt0 tt0Var, xce xceVar) {
            super(context, workerParameters);
            this.b = n1bVar;
            this.c = t52Var;
            this.o = tt0Var;
            this.X = xceVar;
        }

        @Override // androidx.work.Worker
        public final gh7 b() {
            int i = TimeChangeReceiver.a;
            udd.p("ru.ok.messages.TimeChangeReceiver", "work %s started", getId());
            synchronized (xs7.c) {
                xs7.b = null;
            }
            synchronized (xs7.e) {
                xs7.d = null;
            }
            synchronized (xs7.g) {
                xs7.f = null;
            }
            synchronized (xs7.i) {
                xs7.h = null;
            }
            synchronized (xs7.k) {
                xs7.j = null;
            }
            synchronized (xs7.m) {
                xs7.l = null;
            }
            synchronized (xs7.o) {
                xs7.n = null;
            }
            synchronized (xs7.p) {
            }
            synchronized (xs7.v) {
                xs7.u = null;
            }
            synchronized (xs7.t) {
                xs7.s = null;
            }
            this.b.a();
            t52 t52Var = this.c;
            if (t52Var.i) {
                Iterator it = t52Var.f.values().iterator();
                while (it.hasNext()) {
                    ((i22) it.next()).D0 = null;
                }
                t52Var.m.c(new mw2(Collections.emptyList(), true));
            }
            this.o.c(new wt(12));
            this.X.f();
            new TimeChangeReceiver();
            TimeChangeReceiver.a(getApplicationContext());
            udd.p("ru.ok.messages.TimeChangeReceiver", "work %s finished", getId());
            return gh7.b();
        }
    }

    public static void a(Context context) {
        mtf mtfVar = (mtf) ((o2a) vl.b()).getAccessor().c(mtf.class);
        bfa bfaVar = new bfa(TaskTimeChangeWorker.class);
        he0 he0Var = he0.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        bfa bfaVar2 = (bfa) bfaVar.setBackoffCriteria(he0Var, WorkRequest.MIN_BACKOFF_MILLIS, timeUnit);
        l04 l04VarG = l04.g(System.currentTimeMillis(), TimeZone.getDefault());
        long jH = new l04(l04VarG.a, l04VarG.b, l04VarG.c, null, null, null, null).l(1).h(TimeZone.getDefault()) - l04.g(System.currentTimeMillis(), TimeZone.getDefault()).h(TimeZone.getDefault());
        if (jH > 0) {
            bfaVar2.setInitialDelay(jH, timeUnit);
        }
        cfa cfaVar = (cfa) ((bfa) bfaVar2.addTag("TIME_CHANGE")).build();
        udd.q("ru.ok.messages.TimeChangeReceiver", "work " + cfaVar.getId() + " try to add TIME_CHANGE request. Schedule on next date");
        mtfVar.b("TIME_CHANGE", a35.c, cfaVar, false).m();
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        mtf mtfVar = (mtf) ((o2a) vl.b()).getAccessor().c(mtf.class);
        cfa cfaVar = (cfa) ((bfa) ((bfa) new bfa(TaskTimeChangeWorker.class).setBackoffCriteria(he0.a, WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS)).addTag("TIME_CHANGE")).build();
        udd.q("ru.ok.messages.TimeChangeReceiver", "work " + cfaVar.getId() + " try to add TIME_CHANGE request. Schedule now");
        mtfVar.b("TIME_CHANGE", a35.a, cfaVar, false).m();
    }
}
