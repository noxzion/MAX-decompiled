package defpackage;

/* loaded from: classes2.dex */
public abstract class tic {
    public static final wwc a = new wwc(22, cnc.b());

    public static pn1 a(j6 j6Var, qmc qmcVar, j6 j6Var2, of3 of3Var, qmc qmcVar2) {
        f73 f73VarK = new y63(0, new ric(j6Var)).k(qmcVar);
        if (qmcVar2 != null) {
            f73VarK = f73VarK.h(qmcVar2);
        }
        if (j6Var2 == null) {
            j6Var2 = new d74(8);
        }
        pn1 pn1Var = new pn1(of3Var, 0, j6Var2);
        f73VarK.i(pn1Var);
        return pn1Var;
    }

    public static void b(xi4 xi4Var) {
        if (c(xi4Var)) {
            return;
        }
        xi4Var.f();
    }

    public static boolean c(xi4 xi4Var) {
        return xi4Var == null || xi4Var.h();
    }
}
