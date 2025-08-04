package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.b;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class bc1 extends jgd {
    public final f5f A0;
    public final b B0;
    public final t97 C0;
    public final t97 D0;
    public final dwa X;
    public final gk1 Y;
    public final q51 Z;
    public final tj1 w0;
    public final bk1 x0;
    public final Executor y0;
    public final al1 z0;

    /* JADX WARN: Illegal instructions before constructor call */
    public bc1(dwa dwaVar, yg1 yg1Var, pg1 pg1Var, xg1 xg1Var, bk1 bk1Var, t97 t97Var, t97 t97Var2, al1 al1Var, f5f f5fVar, b bVar) {
        ExecutorService executorServiceA = nqc.a.p().a();
        super(executorServiceA);
        this.X = dwaVar;
        this.Y = yg1Var;
        this.Z = pg1Var;
        this.w0 = xg1Var;
        this.x0 = bk1Var;
        this.y0 = executorServiceA;
        this.z0 = al1Var;
        this.A0 = f5fVar;
        this.B0 = bVar;
        this.C0 = t97Var;
        this.D0 = t97Var2;
    }

    @Override // defpackage.jgd, defpackage.f6c
    /* renamed from: H */
    public final void r(chd chdVar, int i) {
        chdVar.A((ac1) ((pg7) C(i)));
    }

    @Override // defpackage.jgd, defpackage.f6c
    /* renamed from: I */
    public final void y(chd chdVar) {
        chdVar.D();
        kk1 kk1Var = chdVar instanceof kk1 ? (kk1) chdVar : null;
        if (kk1Var != null) {
            kk1Var.J0.a.remove(kk1Var);
        }
    }

    @Override // defpackage.f6c
    public final void s(b7c b7cVar, int i, List list) {
        u2 wb1Var;
        chd chdVar = (chd) b7cVar;
        if (!(!list.isEmpty())) {
            r(chdVar, i);
            return;
        }
        pg7 pg7Var = (ac1) ((pg7) C(i));
        if (pg7Var instanceof zb1) {
            wb1Var = new yb1(7);
            for (Object obj : list) {
                u2 u2Var = obj instanceof yb1 ? (yb1) obj : null;
                if (u2Var != null) {
                    wb1Var.M1(u2Var);
                }
            }
        } else if (pg7Var instanceof vb1) {
            wb1Var = new ub1(7);
            for (Object obj2 : list) {
                u2 u2Var2 = obj2 instanceof ub1 ? (ub1) obj2 : null;
                if (u2Var2 != null) {
                    wb1Var.M1(u2Var2);
                }
            }
        } else {
            if (!(pg7Var instanceof xb1)) {
                throw new NoWhenBranchMatchedException();
            }
            wb1Var = new wb1(7);
            for (Object obj3 : list) {
                u2 u2Var3 = obj3 instanceof wb1 ? (wb1) obj3 : null;
                if (u2Var3 != null) {
                    wb1Var.M1(u2Var3);
                }
            }
        }
        chdVar.B(pg7Var, wb1Var);
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        t97 t97Var = this.C0;
        t97 t97Var2 = this.D0;
        b bVar = this.B0;
        f5f f5fVar = this.A0;
        if (i == 111) {
            ik1 ik1Var = new ik1(viewGroup.getContext(), null);
            ik1Var.setLayoutParams(new re3(-1, -1));
            ik1Var.setVisibility(0);
            ik1Var.setOnTouchListener((View.OnTouchListener) t97Var.getValue());
            ik1Var.setControlsMediator((rs3) t97Var2.getValue());
            ik1Var.setVideoLayoutUpdatesController(f5fVar);
            ik1Var.setCallSpeakerMediator(this.x0);
            ik1Var.setListener(this.Y);
            ik1Var.setOpponentsViewPool(bVar);
            ((rs3) t97Var2.getValue()).a.add(ik1Var);
            this.X.a.add(ik1Var);
            return new kk1(ik1Var, this.z0);
        }
        if (i != 222) {
            if (i != 225) {
                throw new IllegalStateException(("unknown item view type " + i).toString());
            }
            uj1 uj1Var = new uj1(viewGroup.getContext(), null);
            uj1Var.setLayoutParams(new re3(-1, -1));
            uj1Var.setVisibility(0);
            uj1Var.setListener(this.w0);
            return new rx0(uj1Var, 5);
        }
        r51 r51Var = new r51(viewGroup.getContext(), null);
        r51Var.setLayoutParams(new re3(-1, -1));
        r51Var.setVisibility(0);
        r51Var.setOnTouchListener((View.OnTouchListener) t97Var.getValue());
        r51Var.setControlsMediator((rs3) t97Var2.getValue());
        r51Var.setListener(this.Z);
        r51Var.setVideoLayoutUpdatesController(f5fVar);
        r51Var.setOpponentsViewPool(bVar);
        ((rs3) t97Var2.getValue()).a.add(r51Var);
        return new rx0(r51Var, 2);
    }
}
