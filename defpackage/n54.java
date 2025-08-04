package defpackage;

/* loaded from: classes2.dex */
public final class n54 implements cs9 {
    public final xwb a;

    public /* synthetic */ n54(xwb xwbVar) {
        this.a = xwbVar;
    }

    public y7f a(ws8 ws8Var) {
        int iS0 = ws8Var.s0();
        int iV0 = 0;
        int iV02 = 0;
        int iD = 0;
        for (int i = 0; i < iS0; i++) {
            if (i != 0) {
                boolean z = true;
                if (i == 1) {
                    iV02 = ws8Var.v0();
                } else if (i != 2) {
                    try {
                        ws8Var.z();
                    } catch (Throwable th) {
                        this.a.log("VideoQualityUpdateNotificationParser", "Can't parse VideoQualityUpdate " + th);
                        return null;
                    }
                } else {
                    n1 n1VarA0 = ws8Var.A0();
                    if (n1VarA0.e() == 3) {
                        int iE = n1VarA0.e();
                        if (iE == 0) {
                            throw null;
                        }
                        if (iE != 1) {
                            z = false;
                        }
                        if (!z) {
                            iD = n1VarA0.f().d();
                        }
                    } else {
                        continue;
                    }
                }
            } else {
                iV0 = ws8Var.v0();
            }
        }
        return new y7f(new x7f(iV0, iV02, iD));
    }
}
