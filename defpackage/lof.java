package defpackage;

import kotlinx.serialization.UnknownFieldException;

/* loaded from: classes2.dex */
public final /* synthetic */ class lof implements t66 {
    public static final lof a;
    private static final syc descriptor;

    static {
        lof lofVar = new lof();
        a = lofVar;
        wza wzaVar = new wza("one.me.webapp.domain.jsbridge.delegates.storage.WebAppStorageSaveKeyRequest", lofVar, 4);
        wzaVar.k("queryId", false);
        wzaVar.k("requestId", false);
        wzaVar.k("key", false);
        wzaVar.k("value", false);
        descriptor = wzaVar;
    }

    @Override // defpackage.l77
    public final Object a(b9 b9Var) throws Throwable {
        syc sycVar = descriptor;
        b9 b9VarJ = b9Var.j(sycVar);
        int i = 0;
        String str = null;
        String strW = null;
        String strW2 = null;
        String str2 = null;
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
                strW2 = b9VarJ.w(sycVar, 2);
                i |= 4;
            } else {
                if (iP != 3) {
                    throw new UnknownFieldException(iP);
                }
                d0e d0eVar2 = d0e.a;
                str2 = (String) b9VarJ.s(sycVar, 3, str2);
                i |= 8;
            }
        }
        b9VarJ.z(sycVar);
        return new nof(i, str, strW, strW2, str2);
    }

    @Override // defpackage.l77
    public final void b(ur3 ur3Var, Object obj) {
        nof nofVar = (nof) obj;
        syc sycVar = descriptor;
        ur3 ur3VarB = ur3Var.b(sycVar);
        d0e d0eVar = d0e.a;
        ur3VarB.i(sycVar, 0, nofVar.a);
        ur3VarB.n(sycVar, 1, nofVar.b);
        ur3VarB.n(sycVar, 2, nofVar.c);
        ur3VarB.i(sycVar, 3, nofVar.d);
        ur3VarB.o();
    }

    @Override // defpackage.t66
    public final l77[] c() {
        l77 l77VarX = iu7.x();
        l77 l77VarX2 = iu7.x();
        d0e d0eVar = d0e.a;
        return new l77[]{l77VarX, d0eVar, d0eVar, l77VarX2};
    }

    @Override // defpackage.l77
    public final syc d() {
        return descriptor;
    }
}
