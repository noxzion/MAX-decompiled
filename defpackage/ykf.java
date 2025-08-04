package defpackage;

import kotlinx.serialization.UnknownFieldException;

/* loaded from: classes2.dex */
public final /* synthetic */ class ykf implements t66 {
    public static final ykf a;
    private static final syc descriptor;

    static {
        ykf ykfVar = new ykf();
        a = ykfVar;
        wza wzaVar = new wza("one.me.webapp.domain.jsbridge.delegates.phone.WebAppRequestPhoneRequest", ykfVar, 1);
        wzaVar.k("requestId", false);
        descriptor = wzaVar;
    }

    @Override // defpackage.l77
    public final Object a(b9 b9Var) throws Throwable {
        syc sycVar = descriptor;
        b9 b9VarJ = b9Var.j(sycVar);
        String strW = null;
        boolean z = true;
        int i = 0;
        while (z) {
            int iP = b9VarJ.p(sycVar);
            if (iP == -1) {
                z = false;
            } else {
                if (iP != 0) {
                    throw new UnknownFieldException(iP);
                }
                strW = b9VarJ.w(sycVar, 0);
                i = 1;
            }
        }
        b9VarJ.z(sycVar);
        return new alf(i, strW);
    }

    @Override // defpackage.l77
    public final void b(ur3 ur3Var, Object obj) {
        syc sycVar = descriptor;
        ur3 ur3VarB = ur3Var.b(sycVar);
        ur3VarB.n(sycVar, 0, ((alf) obj).a);
        ur3VarB.o();
    }

    @Override // defpackage.t66
    public final l77[] c() {
        return new l77[]{d0e.a};
    }

    @Override // defpackage.l77
    public final syc d() {
        return descriptor;
    }
}
