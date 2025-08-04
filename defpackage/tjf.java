package defpackage;

import kotlinx.serialization.UnknownFieldException;

/* loaded from: classes2.dex */
public final /* synthetic */ class tjf implements t66 {
    public static final tjf a;
    private static final syc descriptor;

    static {
        tjf tjfVar = new tjf();
        a = tjfVar;
        wza wzaVar = new wza("one.me.webapp.domain.jsbridge.delegates.download.WebAppDownloadFileResponse", tjfVar, 2);
        wzaVar.k("requestId", false);
        wzaVar.k("status", false);
        descriptor = wzaVar;
    }

    @Override // defpackage.l77
    public final Object a(b9 b9Var) throws Throwable {
        syc sycVar = descriptor;
        b9 b9VarJ = b9Var.j(sycVar);
        String strW = null;
        boolean z = true;
        int i = 0;
        String strW2 = null;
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
                strW2 = b9VarJ.w(sycVar, 1);
                i |= 2;
            }
        }
        b9VarJ.z(sycVar);
        return new vjf(i, strW, strW2);
    }

    @Override // defpackage.l77
    public final void b(ur3 ur3Var, Object obj) {
        vjf vjfVar = (vjf) obj;
        syc sycVar = descriptor;
        ur3 ur3VarB = ur3Var.b(sycVar);
        ur3VarB.n(sycVar, 0, vjfVar.a);
        ur3VarB.n(sycVar, 1, vjfVar.b);
        ur3VarB.o();
    }

    @Override // defpackage.t66
    public final l77[] c() {
        d0e d0eVar = d0e.a;
        return new l77[]{d0eVar, d0eVar};
    }

    @Override // defpackage.l77
    public final syc d() {
        return descriptor;
    }
}
