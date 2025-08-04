package defpackage;

import kotlinx.serialization.UnknownFieldException;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes2.dex */
public final /* synthetic */ class qif implements t66 {
    public static final qif a;
    private static final syc descriptor;

    static {
        qif qifVar = new qif();
        a = qifVar;
        wza wzaVar = new wza("one.me.webapp.domain.jsbridge.delegates.biometry.WebAppBiometryUpdateTokenRequest", qifVar, 4);
        wzaVar.k("queryId", false);
        wzaVar.k("requestId", false);
        wzaVar.k("reason", false);
        wzaVar.k(ApiProtocol.KEY_TOKEN, false);
        descriptor = wzaVar;
    }

    @Override // defpackage.l77
    public final Object a(b9 b9Var) throws Throwable {
        syc sycVar = descriptor;
        b9 b9VarJ = b9Var.j(sycVar);
        int i = 0;
        String str = null;
        String strW = null;
        String str2 = null;
        String str3 = null;
        boolean z = true;
        while (z) {
            int iP = b9VarJ.p(sycVar);
            if (iP == -1) {
                z = false;
            } else if (iP == 0) {
                d0e d0eVar = d0e.a;
                str = (String) b9VarJ.s(sycVar, 0, str);
                i |= 1;
            } else if (iP == 1) {
                strW = b9VarJ.w(sycVar, 1);
                i |= 2;
            } else if (iP == 2) {
                d0e d0eVar2 = d0e.a;
                str2 = (String) b9VarJ.s(sycVar, 2, str2);
                i |= 4;
            } else {
                if (iP != 3) {
                    throw new UnknownFieldException(iP);
                }
                d0e d0eVar3 = d0e.a;
                str3 = (String) b9VarJ.s(sycVar, 3, str3);
                i |= 8;
            }
        }
        b9VarJ.z(sycVar);
        return new sif(i, str, strW, str2, str3);
    }

    @Override // defpackage.l77
    public final void b(ur3 ur3Var, Object obj) {
        sif sifVar = (sif) obj;
        syc sycVar = descriptor;
        ur3 ur3VarB = ur3Var.b(sycVar);
        d0e d0eVar = d0e.a;
        ur3VarB.i(sycVar, 0, sifVar.a);
        ur3VarB.n(sycVar, 1, sifVar.b);
        ur3VarB.i(sycVar, 2, sifVar.c);
        ur3VarB.i(sycVar, 3, sifVar.d);
        ur3VarB.o();
    }

    @Override // defpackage.t66
    public final l77[] c() {
        return new l77[]{iu7.x(), d0e.a, iu7.x(), iu7.x()};
    }

    @Override // defpackage.l77
    public final syc d() {
        return descriptor;
    }
}
