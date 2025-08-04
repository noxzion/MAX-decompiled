package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public final class e8d extends jgd {
    public final e3 X;

    public e8d(e3 e3Var, ExecutorService executorService) {
        super(executorService);
        this.X = e3Var;
    }

    @Override // defpackage.jgd, defpackage.f6c
    /* renamed from: H */
    public final void r(chd chdVar, int i) {
        if (!(chdVar instanceof d8d)) {
            chdVar.A((pg7) C(i));
            return;
        }
        d8d d8dVar = (d8d) chdVar;
        pg7 pg7Var = (pg7) C(i);
        if (pg7Var instanceof htc) {
            d8dVar.A(pg7Var);
            n7d n7dVar = (n7d) d8dVar.a;
            boolean z = ((htc) pg7Var).Z instanceof z6d;
            e3 e3Var = this.X;
            if (z) {
                n7dVar.setOnSwitchCheckedListener(new bk(16, e3Var));
            } else {
                n7dVar.setOnSwitchListener(null);
            }
            a24.Z(n7dVar, 300L, new p7d(e3Var, 1, (htc) pg7Var));
        }
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        if (i == saa.D) {
            return new d8d(new n7d(viewGroup.getContext(), null));
        }
        if (i != saa.C) {
            String name = e8d.class.getName();
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.Z, name, wn6.h(i, "unknown item viewType: "), null);
            }
            return new rx0(new View(viewGroup.getContext()), 13);
        }
        TextView textView = new TextView(viewGroup.getContext());
        float f = 16;
        textView.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), textView.getPaddingTop(), a24.X(f * dh4.c().getDisplayMetrics().density), textView.getPaddingBottom());
        nte.t.b(textView, yq4.b);
        urd.B(new y9(3, null, 22), textView);
        return new rx0(textView, 12);
    }
}
