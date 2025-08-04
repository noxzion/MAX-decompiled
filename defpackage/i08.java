package defpackage;

import android.os.Build;
import java.util.Collection;
import java.util.List;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes.dex */
public final class i08 extends taf {
    public static final /* synthetic */ k77[] M0 = {new hc9(i08.class, "fillByEditMessagesAttachmentsJob", "getFillByEditMessagesAttachmentsJob()Lkotlinx/coroutines/Job;"), c3d.g(m7c.a, i08.class, "finalActionJob", "getFinalActionJob()Lkotlinx/coroutines/Job;")};
    public final l05 A0;
    public final grd B0;
    public final pna C0;
    public final pna D0;
    public final t0c E0;
    public final v11 F0;
    public final ik5 G0;
    public final t0c H0;
    public final t0c I0;
    public final t0c J0;
    public final e3 K0;
    public final e3 L0;
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final s16 b;
    public final t97 c;
    public final t97 o;
    public final grd w0;
    public final us0 x0;
    public volatile List y0;
    public final qe4 z0;

    public i08(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, gk2 gk2Var) {
        t97 t97Var5 = rl2.a;
        this.b = gk2Var;
        this.c = t97Var;
        this.o = t97Var2;
        this.X = t97Var5;
        this.Y = t97Var3;
        this.Z = t97Var4;
        this.w0 = hrd.a(qz.a);
        this.x0 = xs7.a(-2, 0, 6);
        this.z0 = new qe4(17);
        this.A0 = new l05(0);
        grd grdVarA = hrd.a(hw4.a);
        this.B0 = grdVarA;
        String[] strArr = qna.m;
        pna pnaVar = new pna(strArr);
        this.C0 = pnaVar;
        pna pnaVar2 = new pna(Build.VERSION.SDK_INT >= 34 ? new String[]{"android.permission.READ_MEDIA_VISUAL_USER_SELECTED"} : strArr);
        this.D0 = pnaVar2;
        int i = 3;
        Continuation continuation = null;
        v11 v11Var = new v11(pnaVar, pnaVar2, new c08(i, continuation, 0), 4);
        p3b p3bVar = p3b.a;
        qr4 qr4Var = ucd.a;
        t0c t0cVarD0 = ez3.d0(v11Var, this.a, qr4Var, p3bVar);
        this.E0 = t0cVarD0;
        this.F0 = new v11(pnaVar, pnaVar2, new c08(i, continuation, 1), 4);
        this.G0 = new ik5(t0cVarD0, 20);
        ik5 ik5Var = new ik5(grdVarA, 21);
        Boolean bool = Boolean.FALSE;
        this.H0 = ez3.d0(ik5Var, this.a, qr4Var, bool);
        ik5 ik5Var2 = new ik5(grdVarA, 22);
        grd grdVar = e87.f;
        this.I0 = ez3.d0(new v11(ik5Var2, grdVar, new j01(3, null, 1), 4), this.a, qr4Var, bool);
        this.J0 = ez3.d0(new bc(new v11(grdVar, grdVarA, a08.w0, 4), 27, this), this.a, qr4Var, jxc.b);
        this.K0 = hwf.t();
        this.L0 = hwf.t();
        taf.n(this, null, null, new b08(this, null), 3);
    }

    public static final wk7 q(i08 i08Var) {
        return (wk7) i08Var.o.getValue();
    }

    public final pwc r() {
        return (pwc) this.X.getValue();
    }

    public final boolean s() {
        return this.b.invoke() != null;
    }

    public final void t(boolean z) {
        us0 us0Var = this.x0;
        if (!z) {
            int i = e87.a;
            if (e87.b(e87.c)) {
                us0Var.n(wy7.a);
                return;
            }
        }
        Long l = (Long) this.b.invoke();
        ru3 ru3Var = ru3.b;
        e3 e3Var = this.L0;
        k77[] k77VarArr = M0;
        if (l == null) {
            e3Var.o1(this, k77VarArr[1], taf.n(this, null, ru3Var, new d08(this, null), 1));
            taf.o(this.A0, sz7.a);
            return;
        }
        long jLongValue = l.longValue();
        vqc vqcVar = (vqc) ((xzc) this.Z.getValue());
        vqcVar.getClass();
        int iO = (int) vqcVar.o(PmsKey.f57maxattachcount, 12);
        if (r().b() > iO) {
            us0Var.n(new dz7(iO));
            return;
        }
        e3Var.o1(this, k77VarArr[1], xs7.D(this.a, ((n3a) ((pae) this.Y.getValue())).b(), ru3Var, new yz7(this, jLongValue, null)));
    }

    public final boolean u() {
        if ((!(!((Collection) this.B0.getValue()).isEmpty()) || s()) && (this.y0 == null || hhd.f(this.B0.getValue(), this.y0))) {
            return true;
        }
        this.x0.n(zy7.a);
        return false;
    }
}
