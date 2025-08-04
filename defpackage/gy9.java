package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.exception.ApiArgumentValidateException;

/* loaded from: classes2.dex */
public final class gy9 implements pk {
    public static final long[] g = new long[0];
    public final String a = gy9.class.getName();
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;

    public gy9(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, r7e r7eVar) {
        this.b = t97Var;
        this.c = t97Var2;
        this.d = t97Var3;
        this.e = t97Var4;
        this.f = r7eVar;
    }

    public static long v(gy9 gy9Var, ol olVar) {
        sce sceVarA = gy9Var.A();
        sceVarA.getClass();
        return sce.a(sceVarA.a, new rce(olVar, false, false, 0L, 0));
    }

    public static long w(gy9 gy9Var, ol olVar) {
        return sce.d(gy9Var.A(), olVar, false, 0, 12);
    }

    public final sce A() {
        return (sce) this.b.getValue();
    }

    public final long B(String str, boolean z) {
        if (true ^ (str == null || h0e.c0(str))) {
            return sce.b(A(), new nd7(((j2b) z()).a.n(), str, z));
        }
        throw new IllegalArgumentException("link is empty".toString());
    }

    public final long[] C(long j, long j2, List list, List list2, j63 j63Var, boolean z, md4 md4Var) {
        int iOrdinal;
        boolean zO = o(j);
        long[] jArr = g02.b;
        if (!zO) {
            return jArr;
        }
        if (list.size() != list2.size() && (iOrdinal = y().ordinal()) != 0) {
            if (iOrdinal == 1) {
                udd.s(this.a, "messageIds.size() != messageServerIds.size()", new ApiArgumentValidateException("messageIds.size() != messageServerIds.size()"));
                return jArr;
            }
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            throw new ApiArgumentValidateException("messageIds.size() != messageServerIds.size()");
        }
        if (list2.isEmpty()) {
            return jArr;
        }
        ArrayList arrayListX0 = o23.x0(list2, 100, 100);
        ArrayList arrayListX02 = o23.x0(list, 100, 100);
        ArrayList arrayList = new ArrayList(q23.H(arrayListX02, 10));
        Iterator it = arrayListX02.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                p23.G();
                throw null;
            }
            arrayList.add(Long.valueOf(sce.d(A(), new j89(((j2b) z()).a.n(), j, j2, (List) next, (List) arrayListX0.get(i), j63Var, z, md4Var, false), false, 0, 12)));
            i = i2;
        }
        return o23.t0(arrayList);
    }

    public final long D(long j, long j2, long j3, long j4, String str, String str2, ls8 ls8Var, List list, boolean z, List list2) {
        if (!o(j) || !p(j2) || !q(j4)) {
            return 0L;
        }
        return sce.d(A(), new p89(((j2b) z()).a.n(), j, j2, j3, j4, str, str2, ls8Var, list, list2, z), false, 0, 12);
    }

    public final long E(long j, List list) {
        return v(this, new sm3(1, ((j2b) z()).a.n(), j, list));
    }

    public final long F(long j, long j2, long j3, long j4, String str, wr8 wr8Var) {
        int iOrdinal;
        if (!o(j) || !p(j2) || !q(j4)) {
            return 0L;
        }
        if (str.length() > 0 || (iOrdinal = y().ordinal()) == 0) {
            return sce.d(A(), new z89(((j2b) z()).a.n(), j, j2, j3, j4, new rr8(wr8Var, str)), false, 0, 12);
        }
        if (iOrdinal == 1) {
            udd.s(this.a, "reaction can't be empty", new ApiArgumentValidateException("reaction can't be empty"));
            return 0L;
        }
        if (iOrdinal != 2) {
            throw new NoWhenBranchMatchedException();
        }
        throw new ApiArgumentValidateException("reaction can't be empty");
    }

    public final long G(String str, d10 d10Var) {
        return ((luf) this.e.getValue()).b(new f02(((j2b) z()).a.n(), str, 0L, d10Var));
    }

    public final long H(boolean z) {
        udd.q(this.a, "ping, active = " + z + ", current time = " + ez3.T(Long.valueOf(System.currentTimeMillis())));
        return v(this, new ova(((j2b) z()).a.n(), z));
    }

    public final long I(int i, long j, d10 d10Var, String str, String str2, String str3, String str4, String str5) {
        return sce.d(A(), new k5b(((j2b) z()).a.n(), str, str2, str3, j, d10Var, str4, str5, i), false, 0, 12);
    }

    public final long J(long j, long j2, List list, boolean z, int i) {
        sh2 sh2Var = new sh2(((j2b) z()).a.n(), j, j2, 2, list, ch2.ADMIN, true, 0, i);
        return z ? sce.d(A(), sh2Var, false, 0, 12) : v(this, sh2Var);
    }

    public final Object K(ibe ibeVar, Continuation continuation) {
        return A().e(ibeVar, continuation);
    }

    public final yhd L(ibe ibeVar, qmc qmcVar) {
        ybe ybeVar = (ybe) A().a;
        ybeVar.getClass();
        return new mv9(1, new joc(ybeVar, 6, ibeVar)).i(qmcVar);
    }

    public final long M(boolean z, long j, long j2, long j3, long j4, String str, boolean z2, boolean z3, String str2) {
        f7f f7fVar = new f7f(((j2b) z()).a.n(), j, j2, j3, j4, str, z2, z3, str2, false);
        return z ? sce.d(A(), f7fVar, false, 0, 12) : v(this, f7fVar);
    }

    public final long d(long j, long j2, List list, boolean z) {
        if (!o(j)) {
            return 0L;
        }
        return sce.d(A(), new sh2(((j2b) z()).a.n(), j, j2, 1, list, ch2.MEMBER, z, 0, 0), false, 0, 12);
    }

    public final long e(int i, long j) {
        return sce.d(A(), new ct(i, ((j2b) z()).a.n(), j), false, 0, 12);
    }

    public final long f(int i, long[] jArr) {
        return sce.d(A(), new rt(i, ((j2b) z()).a.n(), jArr), false, 0, 12);
    }

    public final long g(int i, long j) {
        return v(this, new ut(i, ((j2b) z()).a.n(), j));
    }

    public final long h(long j, long j2, long j3) {
        if (o(j)) {
            return v(this, new mp2(((j2b) z()).a.n(), j, j2, 0, null, false, null, null, null, null, null, null, false, j3));
        }
        return 0L;
    }

    public final long i(long j, long j2, boolean z, long j3) {
        if (!o(j)) {
            return 0L;
        }
        return sce.d(A(), new u62(((j2b) z()).a.n(), j, j2, j3, z), false, 0, 12);
    }

    public final long j(long j) {
        return v(this, new m92(0, ((j2b) z()).a.n(), Collections.singletonList(Long.valueOf(j))));
    }

    public final long k(long j, boolean z) {
        xn2 xn2Var = new xn2(((j2b) z()).a.n(), j, false);
        return z ? sce.d(A(), xn2Var, false, 0, 12) : v(this, xn2Var);
    }

    public final long l(long j, long j2, int i, String str, boolean z, HashMap map) {
        if (o(j)) {
            return v(this, new mp2(((j2b) z()).a.n(), j, j2, i, str, z, null, map, null, null, null, null, false, 0L));
        }
        return 0L;
    }

    public final long m(long j, long j2, String str, String str2, d10 d10Var) {
        if (!o(j)) {
            return 0L;
        }
        return sce.d(A(), new mp2(((j2b) z()).a.n(), j, j2, 0, null, false, null, null, str, str2, d10Var, null, false, 0L), false, 0, 12);
    }

    public final long n(long j, String str, long j2) {
        if (!o(j)) {
            return 0L;
        }
        return sce.d(A(), new mp2(((j2b) z()).a.n(), j, j2, 0, null, false, str, null, null, null, null, null, false, 0L), false, 0, 12);
    }

    public final boolean o(long j) {
        int iOrdinal;
        if ((j != 0) || (iOrdinal = y().ordinal()) == 0) {
            return true;
        }
        if (iOrdinal == 1) {
            udd.s(this.a, "invalid chat local id", new ApiArgumentValidateException("invalid chat local id"));
            return false;
        }
        if (iOrdinal != 2) {
            throw new NoWhenBranchMatchedException();
        }
        throw new ApiArgumentValidateException("invalid chat local id");
    }

    public final boolean p(long j) {
        int iOrdinal;
        if ((j != 0) || (iOrdinal = y().ordinal()) == 0) {
            return true;
        }
        if (iOrdinal == 1) {
            udd.s(this.a, "invalid message local id", new ApiArgumentValidateException("invalid message local id"));
            return false;
        }
        if (iOrdinal != 2) {
            throw new NoWhenBranchMatchedException();
        }
        throw new ApiArgumentValidateException("invalid message local id");
    }

    public final boolean q(long j) {
        int iOrdinal;
        if ((j != 0) || (iOrdinal = y().ordinal()) == 0) {
            return true;
        }
        if (iOrdinal == 1) {
            udd.s(this.a, "invalid message server id", new ApiArgumentValidateException("invalid message server id"));
            return false;
        }
        if (iOrdinal != 2) {
            throw new NoWhenBranchMatchedException();
        }
        throw new ApiArgumentValidateException("invalid message server id");
    }

    public final long r(long j) {
        if (!o(j)) {
            return 0L;
        }
        return sce.d(A(), new ja3(((j2b) z()).a.n(), j, false, null, false, g, false, null, null), false, 0, 12);
    }

    public final long s() {
        return sce.d(A(), new ja3(((j2b) z()).a.n(), 0L, true, null, false, g, false, null, null), false, 0, 12);
    }

    public final long t(gze gzeVar, boolean z) {
        return sce.d(A(), new ja3(((j2b) z()).a.n(), 0L, false, gzeVar, z, g, false, null, null), false, 0, 12);
    }

    public final long[] u(List list) {
        if (list.isEmpty()) {
            return g02.b;
        }
        ArrayList arrayListX0 = o23.x0(list, 100, 100);
        int size = arrayListX0.size();
        long[] jArr = new long[size];
        for (int i = 0; i < size; i++) {
            jArr[i] = Long.valueOf(v(this, new sm3(((j2b) z()).a.n(), o23.t0((List) arrayListX0.get(i)), -1L))).longValue();
        }
        return jArr;
    }

    public final long x(String str, String str2, long j, long j2) {
        return sce.d(A(), new nd5(str, str2, ((j2b) z()).a.n(), j, j2), false, 0, 12);
    }

    public final fy9 y() {
        return (fy9) this.f.getValue();
    }

    public final g2b z() {
        return (g2b) this.c.getValue();
    }
}
