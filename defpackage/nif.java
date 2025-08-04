package defpackage;

import kotlinx.serialization.UnknownFieldException;

/* loaded from: classes2.dex */
public final /* synthetic */ class nif implements t66 {
    public static final nif a;
    private static final syc descriptor;

    static {
        nif nifVar = new nif();
        a = nifVar;
        wza wzaVar = new wza("one.me.webapp.domain.jsbridge.delegates.biometry.WebAppBiometryUnavailableResponse", nifVar, 2);
        wzaVar.k("requestId", false);
        wzaVar.k("available", false);
        descriptor = wzaVar;
    }

    @Override // defpackage.l77
    public final Object a(b9 b9Var) throws Throwable {
        syc sycVar = descriptor;
        b9 b9VarJ = b9Var.j(sycVar);
        String strW = null;
        boolean z = true;
        int i = 0;
        boolean zO = false;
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
                zO = b9VarJ.o(sycVar, 1);
                i |= 2;
            }
        }
        b9VarJ.z(sycVar);
        return new pif(strW, i, zO);
    }

    @Override // defpackage.l77
    public final void b(ur3 ur3Var, Object obj) {
        pif pifVar = (pif) obj;
        syc sycVar = descriptor;
        ur3 ur3VarB = ur3Var.b(sycVar);
        ur3VarB.n(sycVar, 0, pifVar.a);
        ur3VarB.e(sycVar, 1, pifVar.b);
        ur3VarB.o();
    }

    @Override // defpackage.t66
    public final l77[] c() {
        return new l77[]{d0e.a, vo0.a};
    }

    @Override // defpackage.l77
    public final syc d() {
        return descriptor;
    }
}
