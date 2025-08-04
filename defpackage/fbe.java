package defpackage;

import android.text.TextUtils;

/* loaded from: classes2.dex */
public final class fbe {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;

    public fbe(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var4;
        this.e = t97Var5;
        this.f = t97Var6;
    }

    public final hjb a() {
        return (hjb) this.c.getValue();
    }

    public final void b(String str, String str2, String str3, String str4) {
        a().f(false, !((ad3) r0.a.getValue()).c());
        ((bd) this.b.getValue()).f("ACTION_DEEP_LINK_PUSH_RECEIVE");
        ((gy9) ((pk) this.d.getValue())).B(str, false);
        b34 b34Var = (b34) this.a.getValue();
        o7a o7aVar = (o7a) b34Var.b.getValue();
        ((o54) b34Var.c.getValue()).getClass();
        un9 un9VarH = o7aVar.h("ru.oneme.app.misc", true, false);
        if (!TextUtils.isEmpty(str3)) {
            un9VarH.f(str3);
        }
        if (!TextUtils.isEmpty(str2)) {
            un9VarH.e(str2);
            sn9 sn9Var = new sn9(0);
            sn9Var.f = un9.c(str2);
            un9VarH.q(sn9Var);
        }
        if (TextUtils.isEmpty(str4)) {
            return;
        }
        un9VarH.k(lc0.a(b34Var.a, (w6a) b34Var.d.getValue(), (t52) b34Var.e.getValue(), (pc0) b34Var.f.getValue(), null, str4, ((lqc) ((f03) b34Var.g.getValue())).p(), (qmc) b34Var.h.getValue()));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(long r17, long r19, java.lang.String r21, java.lang.String r22, java.lang.String r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fbe.c(long, long, java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    public final void d(p7 p7Var) {
        hjb hjbVarA = a();
        kp0 kp0VarC = ((zy9) hjbVarA.z0.getValue()).c();
        boolean z = kp0VarC.b;
        boolean z2 = kp0VarC.a;
        if (z2 && !z) {
            ((kq9) hjbVarA.y0.getValue()).f(p7Var.b, p7Var.c);
            hjbVarA.f(false, hjbVarA.c());
            return;
        }
        udd.T("hjb", "onReadOnOtherDevice: skipped, authorized=" + z2 + ", external=" + z, new Object[0]);
    }

    public final void e() {
        a().f(false, !((ad3) r2.a.getValue()).c());
    }
}
