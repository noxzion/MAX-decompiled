package defpackage;

import kotlinx.serialization.UnknownFieldException;

/* loaded from: classes2.dex */
public final /* synthetic */ class enf implements t66 {
    public static final enf a;
    private static final syc descriptor;

    static {
        enf enfVar = new enf();
        a = enfVar;
        wza wzaVar = new wza("one.me.webapp.domain.jsbridge.delegates.system.WebAppSetupClosingBehaviorRequest", enfVar, 1);
        wzaVar.k("needConfirmation", false);
        descriptor = wzaVar;
    }

    @Override // defpackage.l77
    public final Object a(b9 b9Var) throws Throwable {
        syc sycVar = descriptor;
        b9 b9VarJ = b9Var.j(sycVar);
        boolean z = true;
        int i = 0;
        boolean zO = false;
        while (z) {
            int iP = b9VarJ.p(sycVar);
            if (iP == -1) {
                z = false;
            } else {
                if (iP != 0) {
                    throw new UnknownFieldException(iP);
                }
                zO = b9VarJ.o(sycVar, 0);
                i = 1;
            }
        }
        b9VarJ.z(sycVar);
        return new gnf(i, zO);
    }

    @Override // defpackage.l77
    public final void b(ur3 ur3Var, Object obj) {
        syc sycVar = descriptor;
        ur3 ur3VarB = ur3Var.b(sycVar);
        ur3VarB.e(sycVar, 0, ((gnf) obj).a);
        ur3VarB.o();
    }

    @Override // defpackage.t66
    public final l77[] c() {
        return new l77[]{vo0.a};
    }

    @Override // defpackage.l77
    public final syc d() {
        return descriptor;
    }
}
