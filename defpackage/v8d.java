package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public final class v8d extends jgd {
    public final lhd X;

    public v8d(lhd lhdVar, ExecutorService executorService) {
        super(executorService);
        this.X = lhdVar;
    }

    @Override // defpackage.jgd, defpackage.f6c
    /* renamed from: H */
    public final void r(chd chdVar, int i) {
        if (!(chdVar instanceof u8d)) {
            chdVar.A((pg7) C(i));
            return;
        }
        u8d u8dVar = (u8d) chdVar;
        pg7 pg7Var = (pg7) C(i);
        if (pg7Var instanceof atc) {
            u8dVar.A(pg7Var);
            boolean z = ((atc) pg7Var).x0;
            View view = u8dVar.a;
            lhd lhdVar = this.X;
            if (z) {
                ((n7d) view).setEnabled(true);
                a24.Z(view, 300L, new p7d(lhdVar, 2, (atc) pg7Var));
            } else {
                ((n7d) view).setEnabled(false);
                view.setOnClickListener(null);
            }
            ((n7d) view).setOnSwitchCheckedListener(new bk(17, lhdVar));
        }
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        if (i == vaa.t) {
            return new u8d(new n7d(viewGroup.getContext(), null));
        }
        if (i != vaa.s) {
            String name = v8d.class.getName();
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.Z, name, wn6.h(i, "unknown item viewType: "), null);
            }
            return new rx0(new View(viewGroup.getContext()), 15);
        }
        TextView textView = new TextView(viewGroup.getContext());
        float f = 16;
        textView.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), textView.getPaddingTop(), a24.X(f * dh4.c().getDisplayMetrics().density), textView.getPaddingBottom());
        nte.t.b(textView, yq4.b);
        urd.B(new y9(3, null, 23), textView);
        return new rx0(textView, 14);
    }
}
