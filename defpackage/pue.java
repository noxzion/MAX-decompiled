package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;

/* loaded from: classes2.dex */
public final class pue extends LinearLayout {
    public final ey9 a;
    public final ey9 b;

    public pue(Context context) {
        super(context);
        ey9 ey9Var = new ey9(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        float f = 12;
        float f2 = 8;
        layoutParams.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(16 * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f2));
        layoutParams.weight = 1.0f;
        ey9Var.setLayoutParams(layoutParams);
        ey9Var.setAppearance(dy9.a);
        ey9Var.setText(b8a.f);
        this.a = ey9Var;
        ey9 ey9Var2 = new ey9(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(0, a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        layoutParams2.weight = 1.0f;
        ey9Var2.setLayoutParams(layoutParams2);
        ey9Var2.setAppearance(dy9.b);
        ey9Var2.setText(b8a.g);
        this.b = ey9Var2;
        setOrientation(0);
        addView(ey9Var);
        addView(ey9Var2);
    }

    public final void setOnAddContactClickListener(View.OnClickListener onClickListener) {
        a24.Z(this.a, 300L, onClickListener);
    }

    public final void setOnBlockContactClickListener(View.OnClickListener onClickListener) {
        a24.Z(this.b, 300L, onClickListener);
    }
}
