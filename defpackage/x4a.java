package defpackage;

import java.lang.Thread;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class x4a {
    public static final /* synthetic */ k77[] p = {new khb(x4a.class, "ioExecutor", "getIoExecutor()Ljava/util/concurrent/ExecutorService;", 0), m4b.g(m7c.a, x4a.class, "computationExecutor", "getComputationExecutor()Ljava/util/concurrent/ExecutorService;", 0), new khb(x4a.class, "singleExecutor", "getSingleExecutor()Ljava/util/concurrent/ExecutorService;", 0), new khb(x4a.class, "singleLowPriorityExecutor", "getSingleLowPriorityExecutor()Ljava/util/concurrent/ExecutorService;", 0), new khb(x4a.class, "network", "getNetwork()Ljava/util/concurrent/ExecutorService;", 0), new khb(x4a.class, "singleTransmitExecutor", "getSingleTransmitExecutor()Ljava/util/concurrent/ExecutorService;", 0)};
    public final zb8 a;
    public volatile eie b;
    public final Thread.UncaughtExceptionHandler c;
    public final ConcurrentHashMap d;
    public final r7e e;
    public final q15 f;
    public final q15 g;
    public final q15 h;
    public final q15 i;
    public final q15 j;
    public final q15 k;
    public final r7e l;
    public final r7e m;
    public final r7e n;
    public final r7e o;

    static {
        int i = 9;
        int i2 = zp4.o;
        eq4 eq4Var = eq4.SECONDS;
        new zb8(false, mt0.P(Integer.MAX_VALUE, eq4Var), mt0.P(Integer.MAX_VALUE, eq4Var), new qq9(i), new qq9(i));
    }

    public x4a(zb8 zb8Var, x93 x93Var, final q15 q15Var, q15 q15Var2, final q15 q15Var3) {
        he heVar = he.a;
        final q15 q15Var4 = new q15("single", 1, 0L, false, true, 0, 72);
        q15 q15Var5 = new q15("single-low", 1, 0L, false, true, 1, 8);
        q15 q15Var6 = new q15("trnsmt", 1, 1, 0L, true, false, 10);
        this.a = zb8Var;
        this.b = heVar;
        this.c = x93Var;
        this.d = new ConcurrentHashMap();
        this.e = new r7e(new v4a(this, 1));
        this.f = q15Var;
        this.g = q15Var3;
        this.h = q15Var4;
        this.i = q15Var5;
        this.j = q15Var2;
        this.k = q15Var6;
        final int i = 1;
        this.l = new r7e(new s16(this) { // from class: u4a
            public final /* synthetic */ x4a b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        x4a x4aVar = this.b;
                        t4a t4aVar = (t4a) x4aVar.e.getValue();
                        t4aVar.getClass();
                        q15 q15Var7 = q15Var;
                        return x4aVar.j((ScheduledExecutorService) ScheduledExecutorService.class.cast(new ug5(q15Var7.b, t4aVar.a.t("OneMeScheduler", Integer.valueOf(q15Var7.g)))), "OneMeScheduler");
                    case 1:
                        x4a x4aVar2 = this.b;
                        return x4aVar2.h(x4aVar2.b(), q15Var.a);
                    case 2:
                        x4a x4aVar3 = this.b;
                        return x4aVar3.h(x4aVar3.a(), q15Var.a);
                    default:
                        x4a x4aVar4 = this.b;
                        return x4aVar4.h(x4aVar4.c(), q15Var.a);
                }
            }
        });
        final int i2 = 2;
        this.m = new r7e(new s16(this) { // from class: u4a
            public final /* synthetic */ x4a b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        x4a x4aVar = this.b;
                        t4a t4aVar = (t4a) x4aVar.e.getValue();
                        t4aVar.getClass();
                        q15 q15Var7 = q15Var3;
                        return x4aVar.j((ScheduledExecutorService) ScheduledExecutorService.class.cast(new ug5(q15Var7.b, t4aVar.a.t("OneMeScheduler", Integer.valueOf(q15Var7.g)))), "OneMeScheduler");
                    case 1:
                        x4a x4aVar2 = this.b;
                        return x4aVar2.h(x4aVar2.b(), q15Var3.a);
                    case 2:
                        x4a x4aVar3 = this.b;
                        return x4aVar3.h(x4aVar3.a(), q15Var3.a);
                    default:
                        x4a x4aVar4 = this.b;
                        return x4aVar4.h(x4aVar4.c(), q15Var3.a);
                }
            }
        });
        final int i3 = 3;
        this.n = new r7e(new s16(this) { // from class: u4a
            public final /* synthetic */ x4a b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        x4a x4aVar = this.b;
                        t4a t4aVar = (t4a) x4aVar.e.getValue();
                        t4aVar.getClass();
                        q15 q15Var7 = q15Var4;
                        return x4aVar.j((ScheduledExecutorService) ScheduledExecutorService.class.cast(new ug5(q15Var7.b, t4aVar.a.t("OneMeScheduler", Integer.valueOf(q15Var7.g)))), "OneMeScheduler");
                    case 1:
                        x4a x4aVar2 = this.b;
                        return x4aVar2.h(x4aVar2.b(), q15Var4.a);
                    case 2:
                        x4a x4aVar3 = this.b;
                        return x4aVar3.h(x4aVar3.a(), q15Var4.a);
                    default:
                        x4a x4aVar4 = this.b;
                        return x4aVar4.h(x4aVar4.c(), q15Var4.a);
                }
            }
        });
        final int i4 = 0;
        this.o = new r7e(new s16(this) { // from class: u4a
            public final /* synthetic */ x4a b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        x4a x4aVar = this.b;
                        t4a t4aVar = (t4a) x4aVar.e.getValue();
                        t4aVar.getClass();
                        q15 q15Var7 = q15Var4;
                        return x4aVar.j((ScheduledExecutorService) ScheduledExecutorService.class.cast(new ug5(q15Var7.b, t4aVar.a.t("OneMeScheduler", Integer.valueOf(q15Var7.g)))), "OneMeScheduler");
                    case 1:
                        x4a x4aVar2 = this.b;
                        return x4aVar2.h(x4aVar2.b(), q15Var4.a);
                    case 2:
                        x4a x4aVar3 = this.b;
                        return x4aVar3.h(x4aVar3.a(), q15Var4.a);
                    default:
                        x4a x4aVar4 = this.b;
                        return x4aVar4.h(x4aVar4.c(), q15Var4.a);
                }
            }
        });
    }

    public final ExecutorService a() {
        k77 k77Var = p[1];
        return d(this.g);
    }

    public final ExecutorService b() {
        k77 k77Var = p[0];
        return d(this.f);
    }

    public final ExecutorService c() {
        k77 k77Var = p[2];
        return d(this.h);
    }

    public final ExecutorService d(q15 q15Var) {
        return (ExecutorService) this.d.computeIfAbsent(q15Var, new di(11, new ka(this, 24, q15Var)));
    }

    public final ExecutorService e(int i, String str, int i2, int i3) {
        t4a t4aVar = (t4a) this.e.getValue();
        t4aVar.getClass();
        s4a s4aVar = new s4a();
        vg5 vg5Var = new vg5(i, i2, 60000L, TimeUnit.MILLISECONDS, s4aVar, t4aVar.a.t(str, Integer.valueOf(i3)));
        vg5Var.allowCoreThreadTimeOut(true);
        vg5Var.setRejectedExecutionHandler(new xt1(1));
        return i(vg5Var, str);
    }

    public final ExecutorService f(int i, String str) {
        t4a t4aVar = (t4a) this.e.getValue();
        t4aVar.getClass();
        s4a s4aVar = new s4a();
        vg5 vg5Var = new vg5(1, 1, 0L, TimeUnit.MILLISECONDS, s4aVar, t4aVar.a.t(str, Integer.valueOf(i)));
        vg5Var.setRejectedExecutionHandler(new xt1(1));
        return i(vg5Var, str);
    }

    public final ExecutorService g() {
        t4a t4aVar = (t4a) this.e.getValue();
        t4aVar.getClass();
        vg5 vg5Var = new vg5(3, 3, 60000L, TimeUnit.MILLISECONDS, new s4a(), t4aVar.a.t("tam-srvc", 5));
        vg5Var.allowCoreThreadTimeOut(true);
        vg5Var.setRejectedExecutionHandler(new xt1(1));
        return i(vg5Var, "tam-srvc");
    }

    public final ScheduledExecutorService h(ExecutorService executorService, String str) {
        boolean z = executorService instanceof f25;
        r7e r7eVar = this.o;
        return z ? new zd4(executorService, r7eVar) : j(new zd4(executorService, r7eVar), str);
    }

    public final ExecutorService i(vg5 vg5Var, String str) {
        return this.a.b ? new f25(vg5Var, new w4a(this, 0), new uy1(str, 3)) : vg5Var;
    }

    public final ScheduledExecutorService j(ScheduledExecutorService scheduledExecutorService, String str) {
        return (!this.a.b || (scheduledExecutorService instanceof rlc)) ? scheduledExecutorService : new rlc(scheduledExecutorService, new w4a(this, 1), new uy1(str, 4));
    }
}
