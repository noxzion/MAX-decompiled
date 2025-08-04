package defpackage;

import android.os.SystemClock;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ContextScope;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class xg9 {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final ContextScope e;
    public final String f;
    public final tc9 g;
    public final AtomicInteger h;
    public volatile long i;
    public final AtomicReference j;
    public final AtomicReference k;
    public final AtomicReference l;

    public xg9(pae paeVar, aq aqVar, hsd hsdVar, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        this.a = t97Var2;
        this.b = t97Var3;
        this.c = t97Var;
        this.d = t97Var4;
        ContextScope contextScopeA = n1g.a(((n3a) paeVar).b());
        this.e = contextScopeA;
        this.f = xg9.class.getName();
        this.g = uc9.a();
        this.h = new AtomicInteger(1);
        this.j = new AtomicReference();
        this.k = new AtomicReference();
        this.l = new AtomicReference(gsd.a);
        ((kdf) aqVar).i.add(new en7(1, this));
        ez3.N(new ck5(hsdVar.b, new tg9(2, this, xg9.class, "onNewCondition", "onNewCondition(Lone/me/sdk/statistics/conditions/StatsExternalConditions$ConditionType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 0), 5), contextScopeA);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.xg9 r7, kotlin.coroutines.Continuation r8) {
        /*
            r7.getClass()
            boolean r0 = r8 instanceof defpackage.wg9
            if (r0 == 0) goto L16
            r0 = r8
            wg9 r0 = (defpackage.wg9) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.w0 = r1
            goto L1b
        L16:
            wg9 r0 = new wg9
            r0.<init>(r7, r8)
        L1b:
            java.lang.Object r8 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            tc9 r7 = r0.X
            xg9 r0 = r0.o
            defpackage.wx3.H(r8)
            r8 = r7
            r7 = r0
            goto L5e
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            defpackage.wx3.H(r8)
            java.util.concurrent.atomic.AtomicReference r8 = r7.k
            r8.set(r4)
            java.util.concurrent.atomic.AtomicReference r8 = r7.j
            r8.set(r4)
            java.util.concurrent.atomic.AtomicInteger r8 = r7.h
            r8.set(r3)
            r5 = 0
            r7.i = r5
            tc9 r8 = r7.g
            r0.o = r7
            r0.X = r8
            r0.w0 = r3
            java.lang.Object r0 = r8.d(r0)
            if (r0 != r1) goto L5e
            goto L87
        L5e:
            t97 r0 = r7.a     // Catch: java.lang.Throwable -> L88
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L88
            f03 r0 = (defpackage.f03) r0     // Catch: java.lang.Throwable -> L88
            i03 r0 = (defpackage.i03) r0     // Catch: java.lang.Throwable -> L88
            long r0 = r0.D()     // Catch: java.lang.Throwable -> L88
            r2 = 1
            long r0 = r0 + r2
            t97 r7 = r7.a     // Catch: java.lang.Throwable -> L88
            java.lang.Object r7 = r7.getValue()     // Catch: java.lang.Throwable -> L88
            f03 r7 = (defpackage.f03) r7     // Catch: java.lang.Throwable -> L88
            i03 r7 = (defpackage.i03) r7     // Catch: java.lang.Throwable -> L88
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L88
            java.lang.String r1 = "app.stats.session.id"
            r7.k(r1, r0)     // Catch: java.lang.Throwable -> L88
            r8.e(r4)
            jue r1 = defpackage.jue.a
        L87:
            return r1
        L88:
            r7 = move-exception
            r8.e(r4)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg9.a(xg9, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void g(xg9 xg9Var, mnc mncVar) {
        xg9Var.f(mncVar, eja.e);
    }

    public final ht7 b(int i, ln7 ln7Var, eja ejaVar) {
        uld uldVar;
        Map map;
        ht7 ht7Var = new ht7();
        ht7Var.put("action_id", Integer.valueOf(this.h.getAndIncrement()));
        ht7Var.put("screen_to", Integer.valueOf(i));
        Object obj = (ln7Var == null || (map = ln7Var.e) == null) ? null : map.get("screen_to");
        if (obj != null) {
            ht7Var.put("prev_time", Long.valueOf(ln7Var.a));
            ht7Var.put("screen_from", obj);
        }
        gsd gsdVar = (gsd) this.l.get();
        boolean zF = hhd.f(ejaVar, eja.e);
        int i2 = 2;
        gsd gsdVar2 = gsd.c;
        gsd gsdVar3 = gsd.b;
        if (zF) {
            gsdVar.getClass();
            if (gsdVar == gsdVar3 || gsdVar == gsdVar2) {
                if (gsdVar == gsdVar3) {
                    g02 g02Var = vwa.b;
                    i2 = 1;
                } else {
                    g02 g02Var2 = vwa.b;
                }
                ht7Var.put("pip", Integer.valueOf(i2));
            }
        } else {
            vwa vwaVar = ejaVar.a;
            if (vwaVar != null) {
                ht7Var.put("pip", Integer.valueOf(vwaVar.a));
            } else {
                gsdVar.getClass();
                if (gsdVar == gsdVar3 || gsdVar == gsdVar2) {
                    if (gsdVar == gsdVar3) {
                        g02 g02Var3 = vwa.b;
                        i2 = 1;
                    } else {
                        g02 g02Var4 = vwa.b;
                    }
                    ht7Var.put("pip", Integer.valueOf(i2));
                }
            }
            int i3 = ejaVar.b;
            if (i3 != 0) {
                ht7Var.put("reason", Integer.valueOf(us8.c(i3)));
            }
            Long l = ejaVar.d;
            if (l != null && (uldVar = ejaVar.c) != null) {
                ht7Var.put("source_id", l);
                ht7Var.put("source_type", Integer.valueOf(uldVar.a));
            }
        }
        return ht7Var.b();
    }

    public final ln7 c(int i, ht7 ht7Var) {
        String str;
        a07 a07Var = new a07();
        a07Var.c = "NAV";
        t97 t97Var = this.a;
        a07Var.b = ((lqc) ((f03) t97Var.getValue())).s();
        if (i == 1) {
            str = "COLD_START";
        } else if (i == 2) {
            str = "WARM_START";
        } else {
            if (i != 3) {
                throw null;
            }
            str = "GO";
        }
        a07Var.o = str;
        a07Var.X = ((i03) ((f03) t97Var.getValue())).D();
        a07Var.a = System.currentTimeMillis();
        a07Var.c(ht7Var);
        return a07Var.d();
    }

    public final Integer d() {
        Map map;
        ln7 ln7Var = (ln7) this.k.get();
        Object obj = (ln7Var == null || (map = ln7Var.e) == null) ? null : map.get("screen_to");
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        return null;
    }

    public final boolean e() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.i;
        vqc vqcVar = (vqc) ((xzc) this.b.getValue());
        vqcVar.getClass();
        return jElapsedRealtime < vqcVar.o(PmsKey.f108statsessionbackgroundthreshold, 60000L);
    }

    public final void f(mnc mncVar, eja ejaVar) {
        Map map;
        ln7 ln7Var = (ln7) this.k.get();
        int i = ln7Var == null ? 1 : 3;
        Object obj = (ln7Var == null || (map = ln7Var.e) == null) ? null : map.get("screen_to");
        if (hhd.f(obj, 1) && !e()) {
            gsd gsdVar = (gsd) this.l.get();
            gsdVar.getClass();
            if (gsdVar != gsd.b && gsdVar != gsd.c) {
                return;
            }
        }
        xs7.E(this.e, null, null, new vg9(i, this, mncVar, ejaVar, ln7Var, null), 3);
        if (obj == null) {
            return;
        }
        boolean zEquals = Integer.valueOf(mncVar.a).equals(1);
        boolean zEquals2 = obj.equals(150);
        t97 t97Var = this.d;
        if (zEquals2) {
            ((uma) t97Var.getValue()).e(2, zEquals ? 2 : 3);
        } else if (obj.equals(350)) {
            ((uma) t97Var.getValue()).d(2, zEquals ? 2 : 3);
        }
    }

    public final Object h(int i, ln7 ln7Var, int i2, eja ejaVar, boolean z, Continuation continuation) {
        boolean zF = false;
        if (ln7Var != null) {
            Map map = ln7Var.e;
            Object obj = map.get("screen_to");
            if ((obj instanceof Integer) && i == ((Number) obj).intValue()) {
                Object obj2 = map.get("pip");
                vwa vwaVar = ejaVar.a;
                if (hhd.f(vwaVar != null ? Integer.valueOf(vwaVar.a) : null, obj2)) {
                    Object obj3 = map.get("reason");
                    int i3 = ejaVar.b;
                    if (hhd.f(i3 != 0 ? Integer.valueOf(us8.c(i3)) : null, obj3)) {
                        Object obj4 = map.get("source_type");
                        uld uldVar = ejaVar.c;
                        if (hhd.f(uldVar != null ? Integer.valueOf(uldVar.a) : null, obj4)) {
                            zF = hhd.f(ejaVar.d, map.get("source_id"));
                        }
                    }
                }
            }
        }
        jue jueVar = jue.a;
        if (zF) {
            return jueVar;
        }
        ln7 ln7VarC = c(i2, b(i, ln7Var, ejaVar));
        this.k.updateAndGet(new zx0(8, ln7VarC));
        if (i != 1) {
            this.j.updateAndGet(new zx0(9, ejaVar));
        }
        t97 t97Var = this.c;
        if (z) {
            Object objK = ((bd) t97Var.getValue()).k(ln7VarC, continuation);
            return objK == pu3.a ? objK : jueVar;
        }
        ((bd) t97Var.getValue()).j(ln7VarC);
        return jueVar;
    }
}
