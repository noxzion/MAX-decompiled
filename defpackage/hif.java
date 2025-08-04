package defpackage;

import kotlinx.serialization.UnknownFieldException;

/* loaded from: classes2.dex */
public final /* synthetic */ class hif implements t66 {
    public static final hif a;
    private static final syc descriptor;

    static {
        hif hifVar = new hif();
        a = hifVar;
        wza wzaVar = new wza("one.me.webapp.domain.jsbridge.delegates.biometry.WebAppBiometryOpenSettingsRequest", hifVar, 2);
        wzaVar.k("queryId", false);
        wzaVar.k("requestId", false);
        descriptor = wzaVar;
    }

    @Override // defpackage.l77
    public final Object a(b9 b9Var) throws Throwable {
        syc sycVar = descriptor;
        b9 b9VarJ = b9Var.j(sycVar);
        String str = null;
        boolean z = true;
        int i = 0;
        String strW = null;
        while (z) {
            int iP = b9VarJ.p(sycVar);
            if (iP == -1) {
                z = false;
            } else if (iP == 0) {
                d0e d0eVar = d0e.a;
                str = (String) b9VarJ.s(sycVar, 0, str);
                i |= 1;
            } else {
                if (iP != 1) {
                    throw new UnknownFieldException(iP);
                }
                strW = b9VarJ.w(sycVar, 1);
                i |= 2;
            }
        }
        b9VarJ.z(sycVar);
        return new jif(i, str, strW);
    }

    @Override // defpackage.l77
    public final void b(ur3 ur3Var, Object obj) {
        jif jifVar = (jif) obj;
        syc sycVar = descriptor;
        ur3 ur3VarB = ur3Var.b(sycVar);
        d0e d0eVar = d0e.a;
        ur3VarB.i(sycVar, 0, jifVar.a);
        ur3VarB.n(sycVar, 1, jifVar.b);
        ur3VarB.o();
    }

    @Override // defpackage.t66
    public final l77[] c() {
        return new l77[]{iu7.x(), d0e.a};
    }

    @Override // defpackage.l77
    public final syc d() {
        return descriptor;
    }
}
