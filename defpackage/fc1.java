package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class fc1 extends jgd {
    public final u5g X;
    public final w4c Y;

    public fc1(u5g u5gVar, w4c w4cVar, ExecutorService executorService) {
        super(executorService);
        this.X = u5gVar;
        this.Y = w4cVar;
    }

    @Override // defpackage.jgd, defpackage.f6c
    /* renamed from: H */
    public final void r(chd chdVar, int i) {
        boolean z = chdVar instanceof ec1;
        final u5g u5gVar = this.X;
        if (!z) {
            if (!(chdVar instanceof dc1)) {
                chdVar.A((pg7) C(i));
                return;
            }
            dc1 dc1Var = (dc1) chdVar;
            pg7 pg7Var = (pg7) C(i);
            if (pg7Var instanceof jx0) {
                dc1Var.A(pg7Var);
                View view = dc1Var.a;
                boolean z2 = ((jx0) pg7Var).y0;
                ((n7d) view).setEnabled(z2);
                if (!z2) {
                    view.setOnClickListener(null);
                    return;
                }
                final jx0 jx0Var = (jx0) pg7Var;
                final int i2 = 0;
                a24.Z(view, 300L, new View.OnClickListener() { // from class: cc1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        switch (i2) {
                            case 0:
                                u5gVar.j(((jx0) jx0Var).o);
                                break;
                            default:
                                u5gVar.j(((jx0) jx0Var).o);
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        ec1 ec1Var = (ec1) chdVar;
        pg7 pg7Var2 = (pg7) C(i);
        if (pg7Var2 instanceof jx0) {
            View view2 = ec1Var.a;
            n7d n7dVar = (n7d) view2;
            jx0 jx0Var2 = (jx0) pg7Var2;
            boolean z3 = jx0Var2.y0;
            n7dVar.setDisableStartIconText(z3);
            ec1Var.A(pg7Var2);
            n7dVar.setEnabled(z3);
            if (z3) {
                final jx0 jx0Var3 = (jx0) pg7Var2;
                final int i3 = 1;
                a24.Z(view2, 300L, new View.OnClickListener() { // from class: cc1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        switch (i3) {
                            case 0:
                                u5gVar.j(((jx0) jx0Var3).o);
                                break;
                            default:
                                u5gVar.j(((jx0) jx0Var3).o);
                                break;
                        }
                    }
                });
            } else {
                view2.setOnClickListener(null);
            }
            CharSequence charSequence = ec1Var.J0.b;
            n7dVar.setDescription(charSequence != null ? new lge(charSequence) : jx0Var2.Y);
        }
    }

    @Override // defpackage.jgd, defpackage.f6c
    /* renamed from: I */
    public final void y(chd chdVar) {
        chdVar.D();
        ec1 ec1Var = chdVar instanceof ec1 ? (ec1) chdVar : null;
        if (ec1Var != null) {
            ec1Var.J0.a.remove(ec1Var);
        }
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        if (i == o1a.k0) {
            n7d n7dVar = new n7d(viewGroup.getContext(), null);
            dc1 dc1Var = new dc1(n7dVar);
            n7dVar.setThemeDepended(j7d.b);
            return dc1Var;
        }
        if (i == o1a.i0) {
            return new ec1(viewGroup.getContext(), this.Y);
        }
        String name = fc1.class.getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.Z, name, wn6.h(i, "unknown item viewType: "), null);
        }
        return new rx0(new View(viewGroup.getContext()), 3);
    }
}
