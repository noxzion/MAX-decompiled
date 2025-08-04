package defpackage;

import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fo2 {
    public static final /* synthetic */ int m = 0;
    public final long a;
    public final xzc b;
    public final bv2 c;
    public final s16 d;
    public final t97 e;
    public g37 f;
    public volatile m62 g;
    public volatile long h;
    public volatile long i;
    public volatile boolean j;
    public final t97 k;
    public final hu3 l;

    public fo2(long j, lhd lhdVar, t97 t97Var, xzc xzcVar, bv2 bv2Var, yzb yzbVar) {
        this.a = j;
        this.b = xzcVar;
        this.c = bv2Var;
        this.d = yzbVar;
        this.e = t97Var;
        int i = zp4.o;
        this.i = 0L;
        this.k = ez3.O(2, new nl1(11, this));
        this.l = ((ju3) lhdVar.b).plus(new do2(zl3.b, 0));
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "fo2", us8.i(j, "init #"), null);
        }
    }

    public final i22 a() {
        return (i22) ((aw2) this.c).m(this.a).a.getValue();
    }

    public final boolean b() {
        if (a() != null) {
            i22 i22VarA = a();
            Long lValueOf = i22VarA != null ? Long.valueOf(i22VarA.a) : null;
            kv2 kv2Var = ((aw2) this.c).b;
            i22 i22Var = (i22) ((zqd) ((ConcurrentHashMap) kv2Var.Z).computeIfAbsent(0L, new di(4, new l(27, kv2Var)))).getValue();
            if (hhd.f(lValueOf, i22Var != null ? Long.valueOf(i22Var.a) : null)) {
                return true;
            }
        }
        return false;
    }

    public final jue c(long j, Continuation continuation) {
        boolean zB = b();
        jue jueVar = jue.a;
        if (zB && j == 0) {
            udd.R("fo2", null, "requestForChatSubscribeIfNeed #%d: invalid serverId == 0L", Arrays.copyOf(new Object[]{new Long(this.a)}, 1));
            return jueVar;
        }
        int i = zp4.o;
        long jQ = mt0.Q(System.nanoTime(), eq4.NANOSECONDS);
        long jG = zp4.g(jQ, this.i);
        if (zp4.c(jG, ((zp4) this.k.getValue()).a) < 0) {
            udd.R("fo2", null, "requestForChatSubscribeIfNeed #%d: request diff = %s", Arrays.copyOf(new Object[]{new Long(this.a), new zp4(jG)}, 2));
            return jueVar;
        }
        if (!((Boolean) this.d.invoke()).booleanValue()) {
            udd.T("fo2", "requestForChatSubscribeIfNeed: needSubscribeToPushes return false!", new Object[0]);
            return jueVar;
        }
        this.i = jQ;
        gy9 gy9Var = (gy9) ((pk) this.e.getValue());
        gy9.v(gy9Var, new xn2(((j2b) gy9Var.z()).a.n(), j, true));
        bv2 bv2Var = this.c;
        ((aw2) bv2Var).l().Y(this.a, true);
        return jueVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00be A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(kotlin.coroutines.Continuation r8) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fo2.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final jue e(Continuation continuation) {
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "fo2", us8.i(this.a, "unsubscribe() #"), null);
        }
        int i = zp4.o;
        this.i = 0L;
        i22 i22VarF = f(a());
        jue jueVar = jue.a;
        if (i22VarF == null) {
            return jueVar;
        }
        ((gy9) ((pk) this.e.getValue())).k(i22VarF.b.a, false);
        bv2 bv2Var = this.c;
        ((aw2) bv2Var).l().Y(this.a, false);
        return jueVar;
    }

    public final i22 f(i22 i22Var) {
        i22 i22VarA = a();
        long j = this.a;
        if (i22VarA == null) {
            udd.T("fo2", "validate #%d: chat is null", Long.valueOf(j));
            return null;
        }
        if (b()) {
            return i22VarA;
        }
        o62 o62Var = i22VarA.b;
        if (o62Var.a == 0) {
            udd.T("fo2", "validate #%d: chatServerId == 0L", Long.valueOf(j));
            return null;
        }
        if (i22VarA.A() || i22VarA.O()) {
            udd.p("fo2", "validate #%d: chat is valid!", Long.valueOf(j));
            return i22Var;
        }
        udd.T("fo2", "validate #%d: invalid chat status %s", Long.valueOf(j), o62Var.c);
        return null;
    }
}
