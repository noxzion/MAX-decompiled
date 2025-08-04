package defpackage;

import kotlinx.serialization.UnknownFieldException;

/* loaded from: classes2.dex */
public final /* synthetic */ class inf implements t66 {
    public static final inf a;
    private static final syc descriptor;

    static {
        inf infVar = new inf();
        a = infVar;
        wza wzaVar = new wza("one.me.webapp.domain.jsbridge.WebAppShareRequest", infVar, 3);
        wzaVar.k("url", true);
        wzaVar.k("title", true);
        wzaVar.k("text", true);
        descriptor = wzaVar;
    }

    @Override // defpackage.l77
    public final Object a(b9 b9Var) throws Throwable {
        syc sycVar = descriptor;
        b9 b9VarJ = b9Var.j(sycVar);
        String str = null;
        boolean z = true;
        int i = 0;
        String str2 = null;
        String str3 = null;
        while (z) {
            int iP = b9VarJ.p(sycVar);
            if (iP == -1) {
                z = false;
            } else if (iP == 0) {
                d0e d0eVar = d0e.a;
                str = (String) b9VarJ.s(sycVar, 0, str);
                i |= 1;
            } else if (iP == 1) {
                d0e d0eVar2 = d0e.a;
                str2 = (String) b9VarJ.s(sycVar, 1, str2);
                i |= 2;
            } else {
                if (iP != 2) {
                    throw new UnknownFieldException(iP);
                }
                d0e d0eVar3 = d0e.a;
                str3 = (String) b9VarJ.s(sycVar, 2, str3);
                i |= 4;
            }
        }
        b9VarJ.z(sycVar);
        return new knf(str, i, str2, str3);
    }

    @Override // defpackage.l77
    public final void b(ur3 ur3Var, Object obj) {
        knf knfVar = (knf) obj;
        syc sycVar = descriptor;
        ur3 ur3VarB = ur3Var.b(sycVar);
        boolean zW = ur3VarB.w();
        String str = knfVar.a;
        if (zW || str != null) {
            d0e d0eVar = d0e.a;
            ur3VarB.i(sycVar, 0, str);
        }
        boolean zW2 = ur3VarB.w();
        String str2 = knfVar.b;
        if (zW2 || str2 != null) {
            d0e d0eVar2 = d0e.a;
            ur3VarB.i(sycVar, 1, str2);
        }
        boolean zW3 = ur3VarB.w();
        String str3 = knfVar.c;
        if (zW3 || str3 != null) {
            d0e d0eVar3 = d0e.a;
            ur3VarB.i(sycVar, 2, str3);
        }
        ur3VarB.o();
    }

    @Override // defpackage.t66
    public final l77[] c() {
        d0e d0eVar = d0e.a;
        return new l77[]{iu7.x(), iu7.x(), iu7.x()};
    }

    @Override // defpackage.l77
    public final syc d() {
        return descriptor;
    }
}
