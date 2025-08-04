package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class ux0 extends jgd {
    public final u5g X;

    public ux0(u5g u5gVar, ExecutorService executorService) {
        super(executorService);
        this.X = u5gVar;
    }

    @Override // defpackage.jgd, defpackage.f6c
    /* renamed from: H */
    public final void r(chd chdVar, int i) {
        if (!(chdVar instanceof tx0)) {
            chdVar.A((pg7) C(i));
            return;
        }
        tx0 tx0Var = (tx0) chdVar;
        pg7 pg7Var = (pg7) C(i);
        if (pg7Var instanceof vy0) {
            View view = tx0Var.a;
            n7d n7dVar = (n7d) view;
            n7dVar.setThemeDepended(j7d.b);
            tx0Var.A(pg7Var);
            boolean z = ((vy0) pg7Var).x0;
            u5g u5gVar = this.X;
            if (z) {
                n7dVar.setEnabled(true);
                a24.Z(view, 300L, new sx0(tx0Var, u5gVar, (vy0) pg7Var, 0));
            } else {
                n7dVar.setEnabled(false);
                view.setOnClickListener(null);
            }
            n7dVar.setOnSwitchCheckedListener(new bk(2, u5gVar));
        }
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        if (i == o1a.g) {
            return new tx0(new n7d(viewGroup.getContext(), null));
        }
        if (i == o1a.f) {
            TextView textView = new TextView(viewGroup.getContext());
            nte.t.b(textView, yq4.b);
            textView.setTextColor(1895825407);
            return new rx0(textView, 1);
        }
        if (i != o1a.e) {
            throw new IllegalStateException(("unknown item viewType " + i).toString());
        }
        TextView textView2 = new TextView(viewGroup.getContext());
        nte.m.b(textView2, yq4.b);
        textView2.setTextColor(1895825407);
        return new rx0(textView2, 0);
    }
}
