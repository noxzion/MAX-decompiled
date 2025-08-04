package defpackage;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class m0c {
    public static final /* synthetic */ int j = 0;
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;
    public final r7e g;
    public final t97 h;
    public final ConcurrentHashMap i = new ConcurrentHashMap();

    public m0c(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7, t97 t97Var8) {
        this.a = t97Var3;
        this.b = t97Var7;
        this.c = t97Var8;
        this.d = t97Var2;
        this.e = t97Var6;
        this.f = t97Var;
        this.g = new r7e(new xq(26, t97Var4));
        this.h = t97Var5;
    }

    public static /* synthetic */ long e(m0c m0cVar, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, int i) {
        return m0cVar.d(j2, j3, j4, (i & 8) != 0 ? false : z, (i & 16) != 0 ? true : z2, (i & 32) != 0 ? false : z3, false);
    }

    public final t52 a() {
        return (t52) this.a.getValue();
    }

    public final void b(i22 i22Var) {
        xm8 xm8Var = i22Var.c;
        if (xm8Var == null) {
            return;
        }
        long j2 = i22Var.b.a;
        vo8 vo8Var = xm8Var.a;
        e(this, j2, vo8Var.o, vo8Var.c, false, false, false, 88);
        ((p7a) this.b.getValue()).a(j2);
    }

    public final void c(i22 i22Var) {
        vo8 vo8Var;
        xm8 xm8Var = i22Var.c;
        if (xm8Var == null || (vo8Var = xm8Var.a) == null) {
            return;
        }
        long j2 = vo8Var.o;
        if (j2 <= 0) {
            return;
        }
        e(this, i22Var.b.a, j2, vo8Var.c, true, false, false, 112);
    }

    public final long d(long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        Integer num;
        int i = 0;
        long j5 = z ? j3 - 1 : j3;
        StringBuilder sbK = hr1.k(j2, "sendReadMark: chatServerId = ", ", mark = ");
        sbK.append(j3);
        sbK.append(", messageServerId = ");
        sbK.append(j4);
        udd.q("m0c", sbK.toString());
        i22 i22VarY = a().y(j2);
        if (i22VarY == null) {
            kq9 kq9Var = (kq9) this.c.getValue();
            if (kq9Var != null) {
                kq9Var.f(j2, j5);
            }
        } else {
            final t52 t52VarA = a();
            final long jS = ((j2b) ((g2b) this.d.getValue())).a.s();
            t52VarA.getClass();
            final long j6 = i22VarY.a;
            final long j7 = j5;
            qf3 qf3Var = new qf3() { // from class: j52
                public final /* synthetic */ Integer d = null;
                public final /* synthetic */ boolean e = true;

                @Override // defpackage.qf3
                public final void accept(Object obj) {
                    y52 y52Var = (y52) obj;
                    t52 t52Var = t52VarA;
                    t52Var.getClass();
                    Map mapD = y52Var.d();
                    long j8 = jS;
                    Long l = (Long) mapD.get(Long.valueOf(j8));
                    if (l == null) {
                        return;
                    }
                    long jLongValue = l.longValue();
                    long j9 = j7;
                    boolean z5 = jLongValue != j9;
                    if (z5) {
                        mapD.put(Long.valueOf(j8), Long.valueOf(j9));
                    }
                    Integer num2 = this.d;
                    if (num2 != null) {
                        y52Var.m = num2.intValue();
                    }
                    if (this.e && z5 && j8 == t52Var.J()) {
                        nj4 nj4Var = t52Var.B;
                        if (nj4Var.get() != null) {
                            ((kq9) nj4Var.get()).e(j6, j9);
                        }
                    }
                }
            };
            qf3 l0cVar = new l0c();
            if (z || z2) {
                final int iA = z ? (int) ((to8) this.e.getValue()).a(j6, j5) : 0;
                Integer numValueOf = Integer.valueOf(iA);
                a().getClass();
                l0cVar = new qf3() { // from class: h52
                    @Override // defpackage.qf3
                    public final void accept(Object obj) {
                        y52 y52Var = (y52) obj;
                        int i2 = iA;
                        y52Var.m = i2;
                        if (i2 == 0) {
                            y52Var.N = false;
                            y52Var.O = false;
                        }
                    }
                };
                num = numValueOf;
            } else {
                num = null;
            }
            a().getClass();
            g52 g52Var = new g52(z, i);
            udd.p("m0c", "update chat %d, setAsUnread = %b, count = %s", Long.valueOf(j6), Boolean.valueOf(z), num);
            t52 t52VarA2 = a();
            qf3[] qf3VarArr = {qf3Var, l0cVar, g52Var};
            t52VarA2.getClass();
            if (!t52VarA2.h(j6, false, new zx1(4, qf3VarArr)).b0()) {
                return 0L;
            }
        }
        gy9 gy9Var = (gy9) ((pk) this.f.getValue());
        long jD = !gy9Var.q(j4) ? 0L : sce.d(gy9Var.A(), new qa2(((j2b) gy9Var.z()).a.n(), j2, j3, j4, z, z3, z4), false, 0, 12);
        ConcurrentHashMap concurrentHashMap = this.i;
        xi4 xi4Var = (xi4) concurrentHashMap.get(Long.valueOf(j2));
        if (xi4Var != null) {
            xi4Var.f();
        }
        concurrentHashMap.remove(Long.valueOf(j2));
        concurrentHashMap.put(Long.valueOf(j2), ((qmc) this.g.getValue()).b(new ox4(2, jD, j2, this)));
        return jD;
    }
}
