package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes2.dex */
public final class dwc extends w9b {
    public final ImageView J0;
    public final AppCompatTextView K0;
    public final AppCompatTextView L0;

    public dwc(Context context) {
        ConstraintLayout constraintLayout = new ConstraintLayout(context);
        super(constraintLayout);
        ImageView imageView = new ImageView(context);
        float f = 24;
        re3 re3Var = new re3(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        int i = f8a.s0;
        imageView.setId(i);
        re3Var.t = 0;
        re3Var.i = 0;
        re3Var.l = 0;
        imageView.setLayoutParams(re3Var);
        this.J0 = imageView;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        int i2 = f8a.u0;
        appCompatTextView.setId(i2);
        re3 re3Var2 = new re3(0, -2);
        float f2 = 12;
        appCompatTextView.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f2), appCompatTextView.getPaddingTop(), appCompatTextView.getPaddingEnd(), appCompatTextView.getPaddingBottom());
        re3Var2.s = i;
        re3Var2.i = 0;
        re3Var2.v = 0;
        appCompatTextView.setLayoutParams(re3Var2);
        appCompatTextView.setSingleLine(true);
        nte.i.b(appCompatTextView, yq4.b);
        this.K0 = appCompatTextView;
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
        appCompatTextView2.setId(f8a.t0);
        re3 re3Var3 = new re3(0, -2);
        re3Var3.t = i2;
        re3Var3.j = i2;
        re3Var3.l = 0;
        re3Var3.v = 0;
        float f3 = 8;
        appCompatTextView2.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(4 * dh4.c().getDisplayMetrics().density), appCompatTextView2.getPaddingEnd(), a24.X(dh4.c().getDisplayMetrics().density * f3));
        appCompatTextView2.setLayoutParams(re3Var3);
        nte.m.b(appCompatTextView2, yq4.b);
        this.L0 = appCompatTextView2;
        constraintLayout.setLayoutParams(new re3(-1, -2));
        constraintLayout.addView(imageView);
        constraintLayout.addView(appCompatTextView);
        constraintLayout.addView(appCompatTextView2);
        constraintLayout.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f2 * dh4.c().getDisplayMetrics().density), a24.X(f3 * dh4.c().getDisplayMetrics().density));
        urd.B(new wua(this, null, 14, false), constraintLayout);
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        cwc cwcVar = (cwc) pg7Var;
        int i = tpb.profile_selectable_item_tag;
        Integer numValueOf = Integer.valueOf(cwcVar.a);
        View view = this.a;
        hhd.P(i, view, numValueOf);
        this.K0.setText(cwcVar.c.a(view.getContext()));
        this.L0.setText(cwcVar.o.a(view.getContext()));
        ImageView imageView = this.J0;
        boolean z = cwcVar.b;
        imageView.setSelected(z);
        imageView.setImageDrawable(z ? gq3.b(view.getContext(), l9a.n) : null);
    }
}
