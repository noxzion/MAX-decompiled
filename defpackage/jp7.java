package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class jp7 {
    public final t97 a;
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
    public final t97 s;
    public final t97 t;
    public final t97 u;
    public final t97 v;

    public jp7(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7, t97 t97Var8, t97 t97Var9, t97 t97Var10, t97 t97Var11, t97 t97Var12, t97 t97Var13, t97 t97Var14, t97 t97Var15, t97 t97Var16, t97 t97Var17, t97 t97Var18, t97 t97Var19, t97 t97Var20, t97 t97Var21, t97 t97Var22) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var4;
        this.e = t97Var5;
        this.f = t97Var6;
        this.g = t97Var7;
        this.h = t97Var8;
        this.i = t97Var9;
        this.j = t97Var10;
        this.k = t97Var11;
        this.l = t97Var12;
        this.m = t97Var13;
        this.n = t97Var14;
        this.o = t97Var15;
        this.p = t97Var16;
        this.q = t97Var17;
        this.r = t97Var18;
        this.s = t97Var19;
        this.t = t97Var20;
        this.u = t97Var21;
        this.v = t97Var22;
    }

    public final void a(boolean z) {
        gf6 gf6Var;
        OneMeRoomDatabase oneMeRoomDatabase;
        aec aecVar;
        yv8 yv8Var;
        yz5 yz5VarF;
        Object kccVar;
        int i = 12;
        int i2 = 1;
        int i3 = 10;
        int i4 = 3;
        int i5 = 0;
        int i6 = 2;
        udd.q(jp7.class.getName(), "process: start");
        ybe ybeVar = (ybe) ((qbe) this.j.getValue());
        ybeVar.getClass();
        String str = ybe.F0;
        udd.q(str, "restartSynchronous");
        if (z) {
            ((ExecutorService) ybeVar.C0.getValue()).shutdownNow();
        } else {
            ip7 ip7Var = new ip7(((j2b) ((g2b) ybeVar.Y.getValue())).a.n(), ((b9e) ((tf4) ((rf4) ybeVar.Z.getValue())).i.getValue()).d());
            ybeVar.b(ip7Var, ip7Var, false);
            ((ExecutorService) ybeVar.C0.getValue()).shutdown();
            if (ybeVar.b != null) {
                try {
                    ybeVar.b.await(5L, TimeUnit.SECONDS);
                } catch (InterruptedException e) {
                    udd.o(str, "syncLogoutLatch timeout", e);
                }
            }
        }
        ybeVar.C0 = new r7e(new q6e(3, ybeVar));
        if (z) {
            ((dce) ybeVar.B0.getValue()).i();
        } else {
            ((dce) ybeVar.B0.getValue()).Z.getAndUpdate(new pb2(10));
        }
        udd.q(str, "restartSynchronous finished");
        j2b j2bVar = (j2b) ((g2b) this.a.getValue());
        j2bVar.a.b();
        j2bVar.b.b();
        j2bVar.c.b();
        j2bVar.d.b();
        j2bVar.e.b();
        di3 di3Var = (di3) this.b.getValue();
        di3Var.b();
        di3Var.a.clear();
        di3Var.b.clear();
        di3Var.c.clear();
        ((o2b) this.c.getValue()).o.clear();
        t52 t52Var = (t52) this.d.getValue();
        t52Var.e();
        t52Var.f0("clear", new w42(t52Var, i2));
        m0c m0cVar = (m0c) this.e.getValue();
        m0cVar.getClass();
        ConcurrentHashMap concurrentHashMap = m0cVar.i;
        ArrayList arrayList = new ArrayList(concurrentHashMap.values());
        concurrentHashMap.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            tic.b((xi4) it.next());
        }
        n1b n1bVar = (n1b) this.f.getValue();
        if (n1bVar != null) {
            n1bVar.a();
        }
        zsd zsdVar = (zsd) this.g.getValue();
        zsdVar.getClass();
        udd.q("zsd", "Clear");
        zsdVar.a.clear();
        zsdVar.b.clear();
        ((j2b) zsdVar.d).a.k("user.stickersLastSync", 0L);
        v2c v2cVar = (v2c) zsdVar.j.get();
        v2cVar.getClass();
        udd.q("v2c", "Clear");
        v2cVar.f.d();
        iu7.a0(new w63(v2cVar.b().b(), 2, new lpa(14)).l(), z3d.j, new xsd(i), new d74(i3));
        synchronized (zsdVar) {
            ((mg5) ((bf5) zsdVar.e.get())).p().delete();
        }
        tic.b(zsdVar.k);
        Continuation continuation = null;
        tic.b(null);
        zsdVar.l.c(Collections.emptyList());
        zo0 zo0Var = (zo0) this.m.getValue();
        if (zo0Var != null) {
            tic.a(new f5(i6, zo0Var), (qmc) tic.a.b, null, new ak0(2), null);
        }
        zs8 zs8Var = (zs8) this.n.getValue();
        zs8Var.getClass();
        udd.q("zs8", "clear: ");
        try {
            Iterator it2 = ((List) ((ft8) zs8Var.a.getValue()).a().d(hw4.a)).iterator();
            while (it2.hasNext()) {
                ((uc5) zs8Var.c.getValue()).a(((ys8) it2.next()).a.a);
            }
        } catch (Throwable th) {
            udd.s("zs8", "clear failure!", th);
        }
        try {
            new w63(((ft8) zs8Var.a.getValue()).b(), 2, new be8(19)).a();
            udd.q("zs8", "clear: cleared message upload repository");
        } catch (Exception e2) {
            udd.s("zs8", "clear: failed to clear message upload repository", e2);
        }
        gm4 gm4Var = (gm4) this.o.getValue();
        if (gm4Var != null) {
            String str2 = gm4.g;
            udd.q(str2, "clear: ");
            try {
                k77 k77Var = gm4.f[2];
                kccVar = (List) new jx7(new au9(new lx7(new jx7(((om4) gm4Var.d.get()).a(), 2, jk9.w0), kk9.w0, 0), lk9.o, 3).v(), 2, mk9.o).b();
            } catch (Throwable th2) {
                kccVar = new kcc(th2);
            }
            Object obj = hw4.a;
            if (kccVar instanceof kcc) {
                kccVar = obj;
            }
            List list = (List) kccVar;
            if (list != null) {
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    long j = ((fm4) it3.next()).a.a;
                    udd.q(str2, "cancel: chatId = " + j);
                    k77 k77Var2 = gm4.f[1];
                    ((uc5) gm4Var.c.get()).b(j);
                }
            }
            try {
                k77 k77Var3 = gm4.f[2];
                new w63(((om4) gm4Var.d.get()).a(), 2, gk9.o).a();
                udd.q(str2, "clear: cleared draft upload repository");
            } catch (Throwable th3) {
                udd.s(str2, "clear: failed to clear draft upload repository", th3);
            }
        }
        ewe eweVar = (ewe) this.p.getValue();
        synchronized (eweVar) {
            udd.q("ewe", "clear: ");
            eweVar.i.d();
            eweVar.h.clear();
            ms9 ms9VarL = eweVar.a.clear().l();
            gf6Var = z3d.j;
            iu7.a0(ms9VarL, gf6Var, new are(7), new d74(i));
        }
        j3f j3fVar = (j3f) this.q.getValue();
        synchronized (j3fVar) {
            udd.q("j3f", "clear: ");
            j3fVar.h.d();
            j3fVar.i.clear();
            iu7.a0(new w63(j3fVar.b.a(), 2, new are(22)).l(), gf6Var, new are(19), new d74(13));
        }
        p7a p7aVar = (p7a) this.h.getValue();
        m14 m14VarB = p7aVar.b();
        m14VarB.getClass();
        udd.q(m14.k, "cancelAll");
        m14VarB.c(new e14(m14VarB, continuation, i5));
        ((o7a) p7aVar.a.getValue()).a(2);
        ((o7a) p7aVar.a.getValue()).a(6);
        ((um7) p7aVar.b.getValue()).getClass();
        hz3 hz3Var = (hz3) ((a04) this.i.getValue());
        c9a c9aVar = hz3Var.a;
        try {
            udd.q("hz3", "deleteAllExceptStats start");
            ((OneMeRoomDatabase) c9aVar.m()).c();
            cw8 cw8VarD = hz3Var.c.d();
            aecVar = cw8VarD.a;
            aecVar.b();
            yv8Var = cw8VarD.p;
            yz5VarF = yv8Var.f();
            try {
                aecVar.c();
            } catch (Throwable th4) {
                yv8Var.u(yz5VarF);
                throw th4;
            }
        } catch (Throwable th5) {
            try {
                udd.s("hz3", "During deleting got exception", th5);
                oneMeRoomDatabase = (OneMeRoomDatabase) c9aVar.m();
            } catch (Throwable th6) {
                ((OneMeRoomDatabase) c9aVar.m()).l();
                udd.q("hz3", "deleteAllExceptStats end");
                throw th6;
            }
        }
        try {
            yz5VarF.n();
            aecVar.r();
            yv8Var.u(yz5VarF);
            hz3Var.b.b();
            do3 do3VarX = hz3Var.d.x();
            aec aecVar2 = do3VarX.a;
            aecVar2.c();
            try {
                do3.a(do3VarX);
                aecVar2.r();
                aecVar2.l();
                hz3Var.e.a();
                mee meeVarB = hz3Var.f.b();
                aec aecVar3 = meeVarB.a;
                aecVar3.b();
                tdc tdcVar = meeVarB.h;
                yz5 yz5VarF2 = tdcVar.f();
                try {
                    aecVar3.c();
                    try {
                        yz5VarF2.n();
                        aecVar3.r();
                        tdcVar.u(yz5VarF2);
                        zud zudVar = (zud) ((r7e) hz3Var.h.b).getValue();
                        aec aecVar4 = zudVar.a;
                        aecVar4.b();
                        tdc tdcVar2 = zudVar.c;
                        yz5 yz5VarF3 = tdcVar2.f();
                        try {
                            aecVar4.c();
                            try {
                                yz5VarF3.n();
                                aecVar4.r();
                                tdcVar2.u(yz5VarF3);
                                hz3Var.u.d();
                                try {
                                    hz3Var.j.clear().a();
                                } catch (Throwable unused) {
                                }
                                try {
                                    new w63(hz3Var.p.a.n().h(new xsd(24)), 2, new xsd(20)).a();
                                } catch (Throwable unused2) {
                                }
                                ((OneMeRoomDatabase) c9aVar.m()).H().a();
                                ((OneMeRoomDatabase) c9aVar.m()).r();
                                oneMeRoomDatabase = (OneMeRoomDatabase) c9aVar.m();
                                oneMeRoomDatabase.l();
                                udd.q("hz3", "deleteAllExceptStats end");
                                ((rf4) this.k.getValue()).getClass();
                                s5a s5aVar = (s5a) this.l.getValue();
                                if (s5aVar != null) {
                                    udd.q("OneMeInitialDataStorage", "reset");
                                    h49 h49Var = (h49) s5aVar.b.getValue();
                                    ((AtomicReference) h49Var.c).set(hw4.a);
                                    try {
                                        dy dyVarB = h49Var.b();
                                        if (dyVarB.c.delete() && dyVarB.d.delete()) {
                                            dyVarB.e.delete();
                                        }
                                    } catch (Throwable unused3) {
                                    }
                                    s49 s49Var = (s49) s5aVar.c.getValue();
                                    ((AtomicReference) s49Var.c).set(hw4.a);
                                    try {
                                        dy dyVarB2 = s49Var.b();
                                        if (dyVarB2.c.delete() && dyVarB2.d.delete()) {
                                            dyVarB2.e.delete();
                                        }
                                    } catch (Throwable unused4) {
                                    }
                                }
                                ConcurrentHashMap concurrentHashMap2 = ((i3e) this.s.getValue()).a;
                                Iterator it4 = concurrentHashMap2.values().iterator();
                                while (it4.hasNext()) {
                                    ((h3e) it4.next()).clear();
                                }
                                concurrentHashMap2.clear();
                                ((hy) this.t.getValue()).a.clear();
                                fa5 fa5Var = (fa5) this.u.getValue();
                                fa5Var.getClass();
                                udd.q("fa5", "clear: ");
                                aa5 aa5Var = (aa5) fa5Var.g.get();
                                aa5Var.getClass();
                                udd.q("aa5", "cancelRequests: ");
                                aa5Var.f.clear();
                                aa5Var.g.d();
                                fa5Var.h.d();
                                iu7.a0(new w63(((a95) fa5Var.a.get()).a(), 2, new i74(22)).l(), z3d.j, new g95(23), new d74(i4));
                                for (pp7 pp7Var : (List) this.v.getValue()) {
                                    try {
                                        pp7Var.a();
                                    } catch (Throwable th7) {
                                        udd.s(jp7.class.getName(), "notifyListeners: listener " + pp7Var + " failed!", th7);
                                    }
                                }
                                hz3 hz3Var2 = (hz3) ((a04) this.i.getValue());
                                hz3Var2.getClass();
                                try {
                                    hz3Var2.a.close();
                                } catch (Throwable th8) {
                                    udd.s("hz3", "Got error during closing database", th8);
                                }
                                udd.q(jp7.class.getName(), "process: done");
                            } finally {
                                aecVar4.l();
                            }
                        } catch (Throwable th9) {
                            tdcVar2.u(yz5VarF3);
                            throw th9;
                        }
                    } finally {
                        aecVar3.l();
                    }
                } catch (Throwable th10) {
                    tdcVar.u(yz5VarF2);
                    throw th10;
                }
            } catch (Throwable th11) {
                aecVar2.l();
                throw th11;
            }
        } finally {
            aecVar.l();
        }
    }
}
