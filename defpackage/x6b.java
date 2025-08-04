package defpackage;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes2.dex */
public final class x6b implements i5b {
    public final t97 a;
    public final t97 b;
    public final t97 c;

    public x6b(t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
    }

    @Override // defpackage.i5b
    public final Object a(tf3 tf3Var, i22 i22Var, z6b z6bVar, b7b b7bVar, Long l, Continuation continuation) {
        lg7 lg7VarC = hwf.c();
        int i = ((o2b) this.a.getValue()).b(tf3Var.n()).a;
        boolean z = i == 10 || i == 20 || i == 40;
        String strP = tf3Var.p(fj0.c);
        String str = strP == null ? "" : strP;
        CharSequence charSequenceB = ((q2b) ((s2b) this.b.getValue()).a.getValue()).b(tf3Var);
        boolean zQ = i22Var.q();
        boolean z2 = !z6bVar.a && zQ;
        long jN = tf3Var.n();
        String strD = tf3Var.d();
        lg7VarC.add(new xj3(jN, strD == null ? "" : strD, new lge(charSequenceB), str, z, tf3Var.m(), b7bVar, 536903680, false, 256));
        int i2 = f8a.S;
        lg7VarC.add(new b7(i2, new o7d(i2, 0, new hge(i8a.l1), null, null, null, new z6d(z6bVar.a, zQ), null, null, 0, null, 1944), -2147482624));
        lg7VarC.add(new xsc(new hge(i8a.w1), nte.o, 4096, 2));
        lg7VarC.add(new xsc(new hge(i8a.k1), null, 2048, 6));
        int i3 = f8a.O;
        lg7VarC.add(new b7(i3, new o7d(i3, 0, new hge(i8a.t1), null, null, null, new z6d(z6bVar.b, z2), null, null, 0, null, 1944), 536871936));
        int i4 = f8a.P;
        lg7VarC.add(new b7(i4, new o7d(i4, 0, new hge(i8a.i1), null, null, null, new z6d(z6bVar.c, z2), null, null, 0, null, 1944), 1073742848));
        int i5 = f8a.F;
        lg7VarC.add(new b7(i5, new o7d(i5, 0, new hge(i8a.p1), null, null, null, new z6d(z6bVar.d, z2), null, null, 0, null, 1944), 1073742848));
        int i6 = f8a.N;
        lg7VarC.add(new b7(i6, new o7d(i6, 0, new hge(i8a.s1), null, null, null, new z6d(z6bVar.e, z2), null, null, 0, null, 1944), -2147482624));
        lg7VarC.add(new xsc(mge.a, null, 0, 14));
        if (zQ && b7bVar == b7b.o) {
            int i7 = f8a.D;
            lg7VarC.add(new b7(i7, new o7d(i7, 0, new hge(i8a.e), null, null, new Integer(phc.Q0), w6d.a, null, null, 0, null, 1944), LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY));
            lg7VarC.add(new ge4(new hge(i8a.W0)));
        }
        return hwf.a(lg7VarC);
    }

    @Override // defpackage.i5b
    public final Object b(tf3 tf3Var, i22 i22Var, z6b z6bVar, b7b b7bVar, Long l, Continuation continuation) {
        lg7 lg7VarC = hwf.c();
        int i = ((o2b) this.a.getValue()).b(tf3Var.n()).a;
        boolean z = i == 10 || i == 20 || i == 40;
        String strP = tf3Var.p(fj0.c);
        String str = strP == null ? "" : strP;
        CharSequence charSequenceB = ((q2b) ((s2b) this.b.getValue()).a.getValue()).b(tf3Var);
        boolean zQ = i22Var.q();
        boolean z2 = !z6bVar.a && zQ;
        boolean z3 = z6bVar.e;
        boolean z4 = z2 && z3;
        long jN = tf3Var.n();
        String strD = tf3Var.d();
        boolean z5 = z2;
        boolean z6 = z4;
        lg7VarC.add(new xj3(jN, strD != null ? strD : "", new lge(charSequenceB), str, z, tf3Var.m(), b7bVar, 536903680, false, 256));
        int i2 = f8a.S;
        lg7VarC.add(new b7(i2, new o7d(i2, 0, new hge(i8a.l1), null, null, null, new z6d(z6bVar.a, zQ), null, null, 0, null, 1944), -2147482624));
        lg7VarC.add(new xsc(new hge(i8a.m1), nte.o, 4096, 2));
        lg7VarC.add(new xsc(new hge(i8a.k1), null, 2048, 6));
        int i3 = f8a.O;
        lg7VarC.add(new b7(i3, new o7d(i3, 0, new hge(i8a.c1), null, null, null, new z6d(z6bVar.b, z5), null, null, 0, null, 1944), 536871936));
        int i4 = f8a.P;
        lg7VarC.add(new b7(i4, new o7d(i4, 0, new hge(i8a.i1), null, null, null, new z6d(z6bVar.c, z5), null, null, 0, null, 1944), 1073742848));
        int i5 = f8a.F;
        lg7VarC.add(new b7(i5, new o7d(i5, 0, new hge(i8a.N0), null, null, null, new z6d(z6bVar.d, z5), null, null, 0, null, 1944), 1073742848));
        int i6 = f8a.N;
        o7d o7dVar = new o7d(i6, 0, new hge(i8a.b1), null, null, null, new z6d(z3, z5), null, null, 0, null, 1944);
        t97 t97Var = this.c;
        lg7VarC.add(new b7(i6, o7dVar, ((kb5) ((jb5) t97Var.getValue())).o() ? 1073742848 : -2147482624));
        if (((kb5) ((jb5) t97Var.getValue())).o()) {
            int i7 = f8a.M;
            lg7VarC.add(new b7(i7, new o7d(i7, 0, new hge(i8a.a1), null, null, null, new z6d(z6bVar.f, z6), null, null, 0, null, 1944), -2147482624));
        }
        lg7VarC.add(new xsc(mge.a, null, 0, 14));
        if (zQ && b7bVar == b7b.o) {
            int i8 = f8a.D;
            lg7VarC.add(new b7(i8, new o7d(i8, 0, new hge(i8a.e), null, null, new Integer(phc.Q0), w6d.a, null, null, 0, null, 1944), LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY));
            lg7VarC.add(new ge4(new hge(i8a.W0)));
        }
        return hwf.a(lg7VarC);
    }
}
