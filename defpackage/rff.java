package defpackage;

import kotlinx.serialization.UnknownFieldException;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes2.dex */
public final /* synthetic */ class rff implements t66 {
    public static final rff a;
    private static final syc descriptor;

    static {
        rff rffVar = new rff();
        a = rffVar;
        wza wzaVar = new wza("one.me.webapp.domain.jsbridge.delegates.biometry.WebAppBiometryAuthResponse", rffVar, 3);
        wzaVar.k("requestId", false);
        wzaVar.k(ApiProtocol.KEY_TOKEN, false);
        wzaVar.k("status", false);
        descriptor = wzaVar;
    }

    @Override // defpackage.l77
    public final Object a(b9 b9Var) throws Throwable {
        syc sycVar = descriptor;
        b9 b9VarJ = b9Var.j(sycVar);
        l77[] l77VarArr = tff.d;
        String strW = null;
        boolean z = true;
        int i = 0;
        String strW2 = null;
        c2e c2eVar = null;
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
                c2eVar = (c2e) b9VarJ.t(sycVar, 2, l77VarArr[2], c2eVar);
                i |= 4;
            }
        }
        b9VarJ.z(sycVar);
        return new tff(i, strW, strW2, c2eVar);
    }

    @Override // defpackage.l77
    public final void b(ur3 ur3Var, Object obj) {
        tff tffVar = (tff) obj;
        syc sycVar = descriptor;
        ur3 ur3VarB = ur3Var.b(sycVar);
        ur3VarB.n(sycVar, 0, tffVar.a);
        ur3VarB.n(sycVar, 1, tffVar.b);
        ur3VarB.k(sycVar, 2, tff.d[2], tffVar.c);
        ur3VarB.o();
    }

    @Override // defpackage.t66
    public final l77[] c() {
        l77 l77Var = tff.d[2];
        d0e d0eVar = d0e.a;
        return new l77[]{d0eVar, d0eVar, l77Var};
    }

    @Override // defpackage.l77
    public final syc d() {
        return descriptor;
    }
}
