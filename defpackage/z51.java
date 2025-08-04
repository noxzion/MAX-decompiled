package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.b;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class z51 extends jgd {
    public final /* synthetic */ int X = 1;
    public final Object Y;
    public final Object Z;
    public final Object w0;
    public final Object x0;

    public z51(ExecutorService executorService, er7 er7Var, mv4 mv4Var) {
        super(executorService);
        this.Y = executorService;
        this.Z = er7Var;
        this.w0 = mv4Var;
        this.x0 = new ygd(this);
    }

    @Override // defpackage.jgd
    /* renamed from: H */
    public void r(chd chdVar, int i) {
        switch (this.X) {
            case 0:
                ((y51) chdVar).J0.setOpponents((dga) ((pg7) C(i)));
                break;
            default:
                super.r(chdVar, i);
                break;
        }
    }

    @Override // defpackage.ig7, defpackage.f6c
    public int j() {
        switch (this.X) {
            case 0:
                return this.o.f.size();
            default:
                return super.j();
        }
    }

    @Override // defpackage.jgd, defpackage.f6c
    public void r(b7c b7cVar, int i) {
        switch (this.X) {
            case 0:
                ((y51) b7cVar).J0.setOpponents((dga) ((pg7) C(i)));
                break;
            default:
                super.r(b7cVar, i);
                break;
        }
    }

    @Override // defpackage.f6c
    public void s(b7c b7cVar, int i, List list) {
        switch (this.X) {
            case 0:
                y51 y51Var = (y51) b7cVar;
                if (!list.isEmpty()) {
                    y51Var.B((dga) this.o.f.get(i), list);
                    break;
                } else {
                    y51Var.J0.setOpponents((dga) ((pg7) C(i)));
                    break;
                }
            default:
                super.s(b7cVar, i, list);
                break;
        }
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        switch (this.X) {
            case 0:
                FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
                frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                w51 w51Var = new w51(viewGroup.getContext(), null);
                w51Var.setId(uob.call_opponents);
                w51Var.setParentSizeProvider((o51) this.Y);
                w51Var.setVideoLayoutUpdatesControllerProvider((s16) this.w0);
                w51Var.setListener((v51) this.Z);
                w51Var.setOpponentsViewPool((b) ((s16) this.x0).invoke());
                frameLayout.addView(w51Var, -1, -1);
                return new y51(frameLayout);
            default:
                return new rq3(viewGroup.getContext(), (er7) this.Z, (ExecutorService) ((Executor) this.Y), (ygd) this.x0);
        }
    }

    public z51(x3a x3aVar, wwc wwcVar, p51 p51Var, p51 p51Var2) {
        super(nqc.a.p().a());
        this.Y = x3aVar;
        this.Z = wwcVar;
        this.w0 = p51Var;
        this.x0 = p51Var2;
    }
}
