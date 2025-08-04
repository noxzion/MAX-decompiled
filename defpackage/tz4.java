package defpackage;

import kotlinx.serialization.UnknownFieldException;

/* loaded from: classes2.dex */
public final /* synthetic */ class tz4 implements t66 {
    public static final tz4 a;
    private static final syc descriptor;

    static {
        tz4 tz4Var = new tz4();
        a = tz4Var;
        wza wzaVar = new wza("one.me.webapp.domain.jsbridge.ErrorResponse", tz4Var, 2);
        wzaVar.k("requestId", false);
        wzaVar.k("error", false);
        descriptor = wzaVar;
    }

    @Override // defpackage.l77
    public final Object a(b9 b9Var) throws Throwable {
        syc sycVar = descriptor;
        b9 b9VarJ = b9Var.j(sycVar);
        String strW = null;
        boolean z = true;
        int i = 0;
        xz4 xz4Var = null;
        while (z) {
            int iP = b9VarJ.p(sycVar);
            if (iP == -1) {
                z = false;
            } else if (iP == 0) {
                strW = b9VarJ.w(sycVar, 0);
                i |= 1;
            } else {
                if (iP != 1) {
                    throw new UnknownFieldException(iP);
                }
                xz4Var = (xz4) b9VarJ.t(sycVar, 1, vz4.a, xz4Var);
                i |= 2;
            }
        }
        b9VarJ.z(sycVar);
        return new yz4(i, strW, xz4Var);
    }

    @Override // defpackage.l77
    public final void b(ur3 ur3Var, Object obj) {
        yz4 yz4Var = (yz4) obj;
        syc sycVar = descriptor;
        ur3 ur3VarB = ur3Var.b(sycVar);
        ur3VarB.n(sycVar, 0, yz4Var.a);
        ur3VarB.k(sycVar, 1, vz4.a, yz4Var.b);
        ur3VarB.o();
    }

    @Override // defpackage.t66
    public final l77[] c() {
        return new l77[]{d0e.a, vz4.a};
    }

    @Override // defpackage.l77
    public final syc d() {
        return descriptor;
    }
}
