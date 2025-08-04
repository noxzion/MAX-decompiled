package defpackage;

import kotlinx.serialization.UnknownFieldException;

/* loaded from: classes2.dex */
public final /* synthetic */ class qjf implements t66 {
    public static final qjf a;
    private static final syc descriptor;

    static {
        qjf qjfVar = new qjf();
        a = qjfVar;
        wza wzaVar = new wza("one.me.webapp.domain.jsbridge.delegates.download.WebAppDownloadFileRequest", qjfVar, 3);
        wzaVar.k("requestId", false);
        wzaVar.k("url", false);
        wzaVar.k("file_name", false);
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
        String strW3 = null;
        while (z) {
            int iP = b9VarJ.p(sycVar);
            if (iP == -1) {
                z = false;
            } else if (iP == 0) {
                strW = b9VarJ.w(sycVar, 0);
                i |= 1;
            } else if (iP == 1) {
                strW2 = b9VarJ.w(sycVar, 1);
                i |= 2;
            } else {
                if (iP != 2) {
                    throw new UnknownFieldException(iP);
                }
                strW3 = b9VarJ.w(sycVar, 2);
                i |= 4;
            }
        }
        b9VarJ.z(sycVar);
        return new sjf(strW, i, strW2, strW3);
    }

    @Override // defpackage.l77
    public final void b(ur3 ur3Var, Object obj) {
        sjf sjfVar = (sjf) obj;
        syc sycVar = descriptor;
        ur3 ur3VarB = ur3Var.b(sycVar);
        ur3VarB.n(sycVar, 0, sjfVar.a);
        ur3VarB.n(sycVar, 1, sjfVar.b);
        ur3VarB.n(sycVar, 2, sjfVar.c);
        ur3VarB.o();
    }

    @Override // defpackage.t66
    public final l77[] c() {
        d0e d0eVar = d0e.a;
        return new l77[]{d0eVar, d0eVar, d0eVar};
    }

    @Override // defpackage.l77
    public final syc d() {
        return descriptor;
    }
}
