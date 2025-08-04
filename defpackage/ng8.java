package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.List;

/* loaded from: classes.dex */
public final class ng8 extends LinearLayout implements mhe {
    public u16 a;
    public final View b;
    public final LinearLayout c;

    public ng8(Context context) {
        super(context, null, 0);
        View view = new View(context);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, a24.X(1 * dh4.c().getDisplayMetrics().density)));
        this.b = view;
        LinearLayout linearLayout = new LinearLayout(context);
        float f = 12;
        linearLayout.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), linearLayout.getPaddingTop(), a24.X(f * dh4.c().getDisplayMetrics().density), linearLayout.getPaddingBottom());
        this.c = linearLayout;
        setOrientation(1);
        addView(view);
        addView(linearLayout);
        view.setBackgroundColor(km4.y0.r(this).h().k);
    }

    public final u16 getOnClickListener() {
        return this.a;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        s59 s59Var = km4.y0;
        km4.d(s59Var.n(getContext()), this);
        this.b.setBackgroundColor(s59Var.r(this).h().k);
    }

    public final void setOnClickListener(u16 u16Var) {
        this.a = u16Var;
    }

    public final void setSelected(dh8 dh8Var) {
        u1 u1Var = new u1(4, this.c);
        while (u1Var.hasNext()) {
            View view = (View) u1Var.next();
            mg8 mg8Var = view instanceof mg8 ? (mg8) view : null;
            if (mg8Var != null) {
                mg8Var.setIsSelected(hhd.f(mg8Var.getState(), dh8Var));
            }
        }
    }

    public final void setState(List<? extends dh8> list) {
        LinearLayout linearLayout = this.c;
        linearLayout.removeAllViews();
        for (dh8 dh8Var : list) {
            mg8 mg8Var = new mg8(getContext());
            mg8Var.setIsSelected(false);
            mg8Var.setState(dh8Var);
            a24.Z(mg8Var, 300L, new xv5(this, 11, dh8Var));
            linearLayout.addView(mg8Var);
        }
    }
}
