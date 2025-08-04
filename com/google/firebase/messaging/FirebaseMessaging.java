package com.google.firebase.messaging;

import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Binder;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import defpackage.a24;
import defpackage.bb5;
import defpackage.c1e;
import defpackage.cd;
import defpackage.cqc;
import defpackage.dzd;
import defpackage.e06;
import defpackage.ea6;
import defpackage.gwf;
import defpackage.h2g;
import defpackage.i6g;
import defpackage.ih5;
import defpackage.j1c;
import defpackage.j83;
import defpackage.jib;
import defpackage.mh4;
import defpackage.mh5;
import defpackage.mif;
import defpackage.n6g;
import defpackage.oyb;
import defpackage.ph5;
import defpackage.v5g;
import defpackage.w48;
import defpackage.xme;
import defpackage.xqd;
import defpackage.xz;
import defpackage.yr;
import defpackage.z29;
import defpackage.zf9;
import defpackage.zgc;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class FirebaseMessaging {
    public static ea6 k;
    public static ScheduledThreadPoolExecutor m;
    public final ih5 a;
    public final Context b;
    public final mif c;
    public final j1c d;
    public final e06 e;
    public final Executor f;
    public final Executor g;
    public final z29 h;
    public boolean i;
    public static final long j = TimeUnit.HOURS.toSeconds(8);
    public static jib l = new j83(5);

    public FirebaseMessaging(ih5 ih5Var, jib jibVar, jib jibVar2, mh5 mh5Var, jib jibVar3, c1e c1eVar) {
        final int i = 1;
        final int i2 = 0;
        ih5Var.a();
        Context context = ih5Var.a;
        final z29 z29Var = new z29(context);
        ih5Var.a();
        zgc zgcVar = new zgc(ih5Var.a);
        final mif mifVar = new mif();
        mifVar.a = ih5Var;
        mifVar.b = z29Var;
        mifVar.c = zgcVar;
        mifVar.o = jibVar;
        mifVar.X = jibVar2;
        mifVar.Y = mh5Var;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new zf9("Firebase-Messaging-Task", 0));
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new zf9("Firebase-Messaging-Init", 0));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zf9("Firebase-Messaging-File-Io", 0));
        this.i = false;
        l = jibVar3;
        this.a = ih5Var;
        e06 e06Var = new e06();
        e06Var.o = this;
        e06Var.b = c1eVar;
        this.e = e06Var;
        ih5Var.a();
        final Context context2 = ih5Var.a;
        this.b = context2;
        bb5 bb5Var = new bb5();
        this.h = z29Var;
        this.c = mifVar;
        this.d = new j1c(executorServiceNewSingleThreadExecutor);
        this.f = scheduledThreadPoolExecutor;
        this.g = threadPoolExecutor;
        ih5Var.a();
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(bb5Var);
        } else {
            Objects.toString(context);
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: oh5
            public final /* synthetic */ FirebaseMessaging b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                n6g n6gVarN;
                int i3;
                switch (i2) {
                    case 0:
                        FirebaseMessaging firebaseMessaging = this.b;
                        if (firebaseMessaging.e.k() && firebaseMessaging.i(firebaseMessaging.e())) {
                            synchronized (firebaseMessaging) {
                                if (!firebaseMessaging.i) {
                                    firebaseMessaging.h(0L);
                                }
                            }
                            return;
                        }
                        return;
                    default:
                        FirebaseMessaging firebaseMessaging2 = this.b;
                        Context context3 = firebaseMessaging2.b;
                        oyb.G(context3);
                        boolean zG = firebaseMessaging2.g();
                        SharedPreferences sharedPreferencesB = udd.B(context3);
                        if (!sharedPreferencesB.contains("proxy_retention") || sharedPreferencesB.getBoolean("proxy_retention", false) != zG) {
                            zgc zgcVar2 = (zgc) firebaseMessaging2.c.c;
                            if (zgcVar2.c.g() >= 241100000) {
                                Bundle bundle = new Bundle();
                                bundle.putBoolean("proxy_retention", zG);
                                i6g i6gVarG = i6g.g(zgcVar2.b);
                                synchronized (i6gVarG) {
                                    i3 = i6gVarG.b;
                                    i6gVarG.b = i3 + 1;
                                }
                                n6gVarN = i6gVarG.h(new v5g(i3, 4, bundle, 0));
                            } else {
                                n6gVarN = gwf.n(new IOException("SERVICE_NOT_AVAILABLE"));
                            }
                            n6gVarN.d(new gr(2), new qib(0, context3, zG));
                        }
                        if (firebaseMessaging2.g()) {
                            firebaseMessaging2.f();
                            return;
                        }
                        return;
                }
            }
        });
        final ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new zf9("Firebase-Messaging-Topics-Io", 0));
        int i3 = xme.j;
        gwf.c(new Callable() { // from class: wme
            @Override // java.util.concurrent.Callable
            public final Object call() {
                vme vmeVar;
                Context context3 = context2;
                ScheduledExecutorService scheduledExecutorService = scheduledThreadPoolExecutor2;
                FirebaseMessaging firebaseMessaging = this;
                z29 z29Var2 = z29Var;
                mif mifVar2 = mifVar;
                synchronized (vme.class) {
                    try {
                        WeakReference weakReference = vme.c;
                        vmeVar = weakReference != null ? (vme) weakReference.get() : null;
                        if (vmeVar == null) {
                            SharedPreferences sharedPreferences = context3.getSharedPreferences("com.google.android.gms.appid", 0);
                            vme vmeVar2 = new vme(sharedPreferences, (ScheduledThreadPoolExecutor) scheduledExecutorService);
                            synchronized (vmeVar2) {
                                vmeVar2.a = bd4.c(sharedPreferences, (ScheduledThreadPoolExecutor) scheduledExecutorService);
                            }
                            vme.c = new WeakReference(vmeVar2);
                            vmeVar = vmeVar2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return new xme(firebaseMessaging, z29Var2, vmeVar, mifVar2, context3, (ScheduledThreadPoolExecutor) scheduledExecutorService);
            }
        }, scheduledThreadPoolExecutor2).d(scheduledThreadPoolExecutor, new ph5(this, i2));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: oh5
            public final /* synthetic */ FirebaseMessaging b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                n6g n6gVarN;
                int i32;
                switch (i) {
                    case 0:
                        FirebaseMessaging firebaseMessaging = this.b;
                        if (firebaseMessaging.e.k() && firebaseMessaging.i(firebaseMessaging.e())) {
                            synchronized (firebaseMessaging) {
                                if (!firebaseMessaging.i) {
                                    firebaseMessaging.h(0L);
                                }
                            }
                            return;
                        }
                        return;
                    default:
                        FirebaseMessaging firebaseMessaging2 = this.b;
                        Context context3 = firebaseMessaging2.b;
                        oyb.G(context3);
                        boolean zG = firebaseMessaging2.g();
                        SharedPreferences sharedPreferencesB = udd.B(context3);
                        if (!sharedPreferencesB.contains("proxy_retention") || sharedPreferencesB.getBoolean("proxy_retention", false) != zG) {
                            zgc zgcVar2 = (zgc) firebaseMessaging2.c.c;
                            if (zgcVar2.c.g() >= 241100000) {
                                Bundle bundle = new Bundle();
                                bundle.putBoolean("proxy_retention", zG);
                                i6g i6gVarG = i6g.g(zgcVar2.b);
                                synchronized (i6gVarG) {
                                    i32 = i6gVarG.b;
                                    i6gVarG.b = i32 + 1;
                                }
                                n6gVarN = i6gVarG.h(new v5g(i32, 4, bundle, 0));
                            } else {
                                n6gVarN = gwf.n(new IOException("SERVICE_NOT_AVAILABLE"));
                            }
                            n6gVarN.d(new gr(2), new qib(0, context3, zG));
                        }
                        if (firebaseMessaging2.g()) {
                            firebaseMessaging2.f();
                            return;
                        }
                        return;
                }
            }
        });
    }

    public static void b(Runnable runnable, long j2) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (m == null) {
                    m = new ScheduledThreadPoolExecutor(1, new zf9("TAG", 0));
                }
                m.schedule(runnable, j2, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized ea6 c(Context context) {
        try {
            if (k == null) {
                k = new ea6(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return k;
    }

    @Keep
    public static synchronized FirebaseMessaging getInstance(ih5 ih5Var) {
        FirebaseMessaging firebaseMessaging;
        ih5Var.a();
        firebaseMessaging = (FirebaseMessaging) ih5Var.d.a(FirebaseMessaging.class);
        a24.p(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    public final String a() {
        Task taskK;
        dzd dzdVarE = e();
        if (!i(dzdVarE)) {
            return dzdVarE.a;
        }
        String strH = z29.h(this.a);
        j1c j1cVar = this.d;
        synchronized (j1cVar) {
            taskK = (Task) ((yr) j1cVar.c).get(strH);
            if (taskK == null) {
                mif mifVar = this.c;
                taskK = mifVar.e(mifVar.n(z29.h((ih5) mifVar.a), "*", new Bundle())).l(this.g, new xz(this, strH, dzdVarE, 10)).k((Executor) j1cVar.b, new w48(j1cVar, 25, strH));
                ((yr) j1cVar.c).put(strH, taskK);
            }
        }
        try {
            return (String) gwf.a(taskK);
        } catch (InterruptedException | ExecutionException e) {
            throw new IOException(e);
        }
    }

    public final String d() {
        ih5 ih5Var = this.a;
        ih5Var.a();
        return "[DEFAULT]".equals(ih5Var.b) ? "" : ih5Var.c();
    }

    public final dzd e() {
        dzd dzdVarA;
        ea6 ea6VarC = c(this.b);
        String strD = d();
        String strH = z29.h(this.a);
        synchronized (ea6VarC) {
            dzdVarA = dzd.a(((SharedPreferences) ea6VarC.b).getString(ea6.F(strD, strH), null));
        }
        return dzdVarA;
    }

    public final void f() {
        n6g n6gVarN;
        int i;
        zgc zgcVar = (zgc) this.c.c;
        if (zgcVar.c.g() >= 241100000) {
            i6g i6gVarG = i6g.g(zgcVar.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (i6gVarG) {
                i = i6gVarG.b;
                i6gVarG.b = i + 1;
            }
            n6gVarN = i6gVarG.h(new v5g(i, 5, bundle, 1)).j(mh4.o, cqc.Z);
        } else {
            n6gVarN = gwf.n(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        n6gVarN.d(this.f, new ph5(this, 1));
    }

    public final boolean g() {
        Context context = this.b;
        oyb.G(context);
        if (!(Binder.getCallingUid() == context.getApplicationInfo().uid)) {
            context.getPackageName();
            return false;
        }
        if (!"com.google.android.gms".equals(((NotificationManager) context.getSystemService(NotificationManager.class)).getNotificationDelegate())) {
            return false;
        }
        ih5 ih5Var = this.a;
        ih5Var.a();
        if (ih5Var.d.a(cd.class) != null) {
            return true;
        }
        return h2g.i() && l != null;
    }

    public final synchronized void h(long j2) {
        b(new xqd(this, Math.min(Math.max(30L, 2 * j2), j)), j2);
        this.i = true;
    }

    public final boolean i(dzd dzdVar) {
        if (dzdVar != null) {
            String strG = this.h.g();
            if (System.currentTimeMillis() <= dzdVar.c + dzd.d && strG.equals(dzdVar.b)) {
                return false;
            }
        }
        return true;
    }
}
