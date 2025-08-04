package defpackage;

import kotlinx.serialization.UnknownFieldException;

/* loaded from: classes2.dex */
public final /* synthetic */ class unf implements t66 {
    public static final unf a;
    private static final syc descriptor;

    static {
        unf unfVar = new unf();
        a = unfVar;
        wza wzaVar = new wza("one.me.webapp.domain.jsbridge.delegates.storage.WebAppStorageGetKeyRequest", unfVar, 3);
        wzaVar.k("queryId", false);
        wzaVar.k("requestId", false);
        wzaVar.k("key", false);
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
        String strW2 = null;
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
            } else {
                if (iP != 2) {
                    throw new UnknownFieldException(iP);
                }
                strW2 = b9VarJ.w(sycVar, 2);
                i |= 4;
            }
        }
        b9VarJ.z(sycVar);
        return new wnf(str, i, strW, strW2);
    }

    @Override // defpackage.l77
    public final void b(ur3 ur3Var, Object obj) {
        wnf wnfVar = (wnf) obj;
        syc sycVar = descriptor;
        ur3 ur3VarB = ur3Var.b(sycVar);
        d0e d0eVar = d0e.a;
        ur3VarB.i(sycVar, 0, wnfVar.a);
        ur3VarB.n(sycVar, 1, wnfVar.b);
        ur3VarB.n(sycVar, 2, wnfVar.c);
        ur3VarB.o();
    }

    @Override // defpackage.t66
    public final l77[] c() {
        d0e d0eVar = d0e.a;
        return new l77[]{iu7.x(), d0eVar, d0eVar};
    }

    @Override // defpackage.l77
    public final syc d() {
        return descriptor;
    }
}
