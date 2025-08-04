package defpackage;

import android.graphics.drawable.Drawable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class uv4 extends taf {
    public static final /* synthetic */ k77[] z0;
    public final t97 X;
    public final grd Y;
    public final t0c Z;
    public final ji b;
    public final c9 c;
    public final pae o;
    public final e3 w0;
    public final grd x0;
    public final t0c y0;

    static {
        hc9 hc9Var = new hc9(uv4.class, "selectedFindJob", "getSelectedFindJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        z0 = new k77[]{hc9Var};
    }

    public uv4(t97 t97Var, ji jiVar, c9 c9Var, pae paeVar, v2c v2cVar) {
        this.b = jiVar;
        this.c = c9Var;
        this.o = paeVar;
        this.X = t97Var;
        grd grdVarA = hrd.a(new sv4(0, 0, 0, 7));
        this.Y = grdVarA;
        this.Z = new t0c(grdVarA);
        this.w0 = hwf.t();
        hw4 hw4Var = hw4.a;
        grd grdVarA2 = hrd.a(new rv4(hw4Var, hw4Var));
        this.x0 = grdVarA2;
        this.y0 = new t0c(grdVarA2);
        udd.q(uv4.class.getName(), "Load emoji. Start");
        djc djcVar = new djc(new ov4(this, null));
        rn1 rn1VarC = am7.c(v2cVar.b().a(p23.B(r2c.EMOJI, r2c.ANIMOJI)));
        gj gjVar = (gj) t97Var.getValue();
        gjVar.getClass();
        ez3.N(ez3.J(new ck5(ez3.s(djcVar, rn1VarC, new djc(new yi(gjVar, null)), pv4.w0), new qv4(this, null), 5), ((n3a) paeVar).b()), this.a);
    }

    public final ku4 q(List list, ph phVar, int i, int i2) {
        Object next;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (hhd.f(((ku4) next).c, phVar.b)) {
                break;
            }
        }
        ku4 ku4Var = (ku4) next;
        Drawable drawable = ku4Var != null ? ku4Var.X : null;
        long j = phVar.a;
        int iX = a24.X(28 * dh4.c().getDisplayMetrics().density);
        ji jiVar = this.b;
        jiVar.getClass();
        Long lValueOf = Long.valueOf(j);
        String str = phVar.c;
        if (str == null) {
            str = "";
        }
        String str2 = phVar.e;
        zj zjVar = new zj(jiVar.b, iX, hrd.a(new ese(lValueOf, str, str2 != null ? str2 : "")), drawable == null ? li.a : new ki(drawable), jiVar.a);
        zjVar.setBounds(0, 0, iX, iX);
        return new ku4(i, ku4Var != null ? ku4Var.b : i2, phVar.b, null, zjVar, phVar.a, 8);
    }

    public final void r(int i, u16 u16Var) {
        qod qodVarD = xs7.D(this.a, ((n3a) this.o).b(), ru3.b, new tv4(u16Var, i, this, null));
        this.w0.o1(this, z0[0], qodVarD);
    }
}
