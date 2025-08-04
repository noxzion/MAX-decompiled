package defpackage;

import java.util.List;
import kotlinx.serialization.UnknownFieldException;

/* loaded from: classes2.dex */
public final /* synthetic */ class mhf implements t66 {
    public static final mhf a;
    private static final syc descriptor;

    static {
        mhf mhfVar = new mhf();
        a = mhfVar;
        wza wzaVar = new wza("one.me.webapp.domain.jsbridge.delegates.biometry.WebAppBiometryInfoResponse", mhfVar, 7);
        wzaVar.k("requestId", false);
        wzaVar.k("available", false);
        wzaVar.k("type", false);
        wzaVar.k("accessRequested", false);
        wzaVar.k("accessGranted", false);
        wzaVar.k("tokenSaved", false);
        wzaVar.k("deviceId", false);
        descriptor = wzaVar;
    }

    @Override // defpackage.l77
    public final Object a(b9 b9Var) throws Throwable {
        syc sycVar = descriptor;
        b9 b9VarJ = b9Var.j(sycVar);
        l77[] l77VarArr = ohf.h;
        int i = 0;
        boolean zO = false;
        boolean zO2 = false;
        boolean zO3 = false;
        boolean zO4 = false;
        String strW = null;
        List list = null;
        String strW2 = null;
        boolean z = true;
        while (z) {
            int iP = b9VarJ.p(sycVar);
            switch (iP) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strW = b9VarJ.w(sycVar, 0);
                    i |= 1;
                    break;
                case 1:
                    zO = b9VarJ.o(sycVar, 1);
                    i |= 2;
                    break;
                case 2:
                    list = (List) b9VarJ.t(sycVar, 2, l77VarArr[2], list);
                    i |= 4;
                    break;
                case 3:
                    zO2 = b9VarJ.o(sycVar, 3);
                    i |= 8;
                    break;
                case 4:
                    zO3 = b9VarJ.o(sycVar, 4);
                    i |= 16;
                    break;
                case 5:
                    zO4 = b9VarJ.o(sycVar, 5);
                    i |= 32;
                    break;
                case 6:
                    strW2 = b9VarJ.w(sycVar, 6);
                    i |= 64;
                    break;
                default:
                    throw new UnknownFieldException(iP);
            }
        }
        b9VarJ.z(sycVar);
        return new ohf(i, strW, zO, list, zO2, zO3, zO4, strW2);
    }

    @Override // defpackage.l77
    public final void b(ur3 ur3Var, Object obj) {
        ohf ohfVar = (ohf) obj;
        syc sycVar = descriptor;
        ur3 ur3VarB = ur3Var.b(sycVar);
        ur3VarB.n(sycVar, 0, ohfVar.a);
        ur3VarB.e(sycVar, 1, ohfVar.b);
        ur3VarB.k(sycVar, 2, ohf.h[2], ohfVar.c);
        ur3VarB.e(sycVar, 3, ohfVar.d);
        ur3VarB.e(sycVar, 4, ohfVar.e);
        ur3VarB.e(sycVar, 5, ohfVar.f);
        ur3VarB.n(sycVar, 6, ohfVar.g);
        ur3VarB.o();
    }

    @Override // defpackage.t66
    public final l77[] c() {
        l77 l77Var = ohf.h[2];
        d0e d0eVar = d0e.a;
        vo0 vo0Var = vo0.a;
        return new l77[]{d0eVar, vo0Var, l77Var, vo0Var, vo0Var, vo0Var, d0eVar};
    }

    @Override // defpackage.l77
    public final syc d() {
        return descriptor;
    }
}
