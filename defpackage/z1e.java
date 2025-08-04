package defpackage;

import kotlinx.serialization.UnknownFieldException;

/* loaded from: classes2.dex */
public final /* synthetic */ class z1e implements t66 {
    public static final z1e a;
    private static final syc descriptor;

    static {
        z1e z1eVar = new z1e();
        a = z1eVar;
        wza wzaVar = new wza("one.me.webapp.domain.jsbridge.SuccessResponse", z1eVar, 2);
        wzaVar.k("status", false);
        wzaVar.k("requestId", true);
        descriptor = wzaVar;
    }

    @Override // defpackage.l77
    public final Object a(b9 b9Var) throws Throwable {
        syc sycVar = descriptor;
        b9 b9VarJ = b9Var.j(sycVar);
        l77[] l77VarArr = d2e.c;
        c2e c2eVar = null;
        boolean z = true;
        int i = 0;
        String str = null;
        while (z) {
            int iP = b9VarJ.p(sycVar);
            if (iP == -1) {
                z = false;
            } else if (iP == 0) {
                c2eVar = (c2e) b9VarJ.t(sycVar, 0, l77VarArr[0], c2eVar);
                i |= 1;
            } else {
                if (iP != 1) {
                    throw new UnknownFieldException(iP);
                }
                d0e d0eVar = d0e.a;
                str = (String) b9VarJ.s(sycVar, 1, str);
                i |= 2;
            }
        }
        b9VarJ.z(sycVar);
        return new d2e(i, c2eVar, str);
    }

    @Override // defpackage.l77
    public final void b(ur3 ur3Var, Object obj) {
        d2e d2eVar = (d2e) obj;
        syc sycVar = descriptor;
        ur3 ur3VarB = ur3Var.b(sycVar);
        ur3VarB.k(sycVar, 0, d2e.c[0], d2eVar.a);
        boolean zW = ur3VarB.w();
        String str = d2eVar.b;
        if (zW || str != null) {
            d0e d0eVar = d0e.a;
            ur3VarB.i(sycVar, 1, str);
        }
        ur3VarB.o();
    }

    @Override // defpackage.t66
    public final l77[] c() {
        l77 l77Var = d2e.c[0];
        d0e d0eVar = d0e.a;
        return new l77[]{l77Var, iu7.x()};
    }

    @Override // defpackage.l77
    public final syc d() {
        return descriptor;
    }
}
