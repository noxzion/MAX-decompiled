package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PointF;
import android.view.WindowManager;

/* loaded from: classes.dex */
public final class v75 implements g85 {
    public static final /* synthetic */ k77[] i;
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public cf1 g;
    public final t97 f = ez3.O(3, new s75(this, 0));
    public final e3 h = hwf.t();

    static {
        hc9 hc9Var = new hc9(v75.class, "pipStateJob", "getPipStateJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        i = new k77[]{hc9Var};
    }

    public v75(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5) {
        this.a = t97Var3;
        this.b = t97Var4;
        this.c = t97Var;
        this.d = t97Var2;
        this.e = t97Var5;
    }

    public final cf1 a(Context context, sgc sgcVar) {
        cf1 cf1Var = new cf1(context);
        cf1Var.setPipTheme(qda.a);
        cf1Var.setPipMode(ze1.c);
        cf1Var.setApplicationPipDepended(new afc(this, cf1Var));
        cf1Var.setListener(new t75(sgcVar));
        cf1Var.setVideoLayoutUpdatesControllerProvider(new s75(this, 1));
        return cf1Var;
    }

    public final nwa b() {
        return (nwa) this.f.getValue();
    }

    public final void c(long j) {
        udd.q("FakePipController", "try to hide local pip");
        cf1 cf1Var = this.g;
        if (cf1Var == null) {
            return;
        }
        if (!mt0.s(cf1Var)) {
            udd.q("FakePipController", "local pip in hidden progress");
            return;
        }
        ye1 ye1Var = (ye1) this.a.getValue();
        String str = ((ep1) ((so1) this.e.getValue())).k().c;
        hsd hsdVar = (hsd) ye1Var;
        grd grdVar = hsdVar.a;
        if (grdVar.getValue() == gsd.b) {
            iq1 iq1Var = (iq1) hsdVar.c.getValue();
            iq1Var.getClass();
            iq1.c(iq1Var, "PIP_ENABLED", str, null, 0, null, null, false, 116);
        }
        grdVar.m(null, gsd.a);
        mt0.j(cf1Var, false, j, new ka(this, 14, cf1Var));
    }

    public final void d(Activity activity, sgc sgcVar) {
        Context context;
        udd.q("FakePipController", "start preparing local pip");
        try {
            if (this.g != null) {
                udd.q("FakePipController", "local pip already prepared");
                return;
            }
            cf1 cf1VarA = a(activity, sgcVar);
            this.g = cf1VarA;
            cf1VarA.setAlpha(0.0f);
            cf1VarA.d((bga) b().X.a.getValue());
            cf1 cf1Var = this.g;
            WindowManager windowManagerF = (cf1Var == null || (context = cf1Var.getContext()) == null) ? null : ek8.F(context);
            if (windowManagerF != null) {
                WindowManager.LayoutParams windowsViewLayoutParams = cf1VarA.getWindowsViewLayoutParams();
                m81 m81Var = (m81) ((l81) this.b.getValue());
                m81Var.getClass();
                PointF pointF = m81Var.b;
                PointF pointF2 = new PointF(pointF.x, pointF.y);
                windowsViewLayoutParams.x = (int) pointF2.x;
                windowsViewLayoutParams.y = (int) pointF2.y;
                windowManagerF.addView(cf1VarA, windowsViewLayoutParams);
            }
            b().c = cf1VarA;
            this.h.o1(this, i[0], xs7.E((ro1) this.c.getValue(), ((n3a) ((pae) this.d.getValue())).c(), null, new u75(this, null), 2));
        } catch (IllegalArgumentException e) {
            udd.s("FakePipController", "can't prepare local pip", e);
        }
    }
}
