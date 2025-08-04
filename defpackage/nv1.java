package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.ArrayList;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public final class nv1 extends w9b implements mhe {
    public final OneMeButton J0;
    public final AppCompatTextView K0;

    public nv1(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        super(linearLayout);
        OneMeButton oneMeButton = new OneMeButton(context, null);
        oneMeButton.setSize(v0a.c);
        oneMeButton.setMode(u0a.a);
        oneMeButton.setAppearance(s0a.c);
        oneMeButton.setGravity(17);
        oneMeButton.setText(i8a.i);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = a24.X(8 * dh4.c().getDisplayMetrics().density);
        float f = 12;
        layoutParams.topMargin = a24.X(dh4.c().getDisplayMetrics().density * f);
        layoutParams.leftMargin = a24.X(dh4.c().getDisplayMetrics().density * f);
        layoutParams.rightMargin = a24.X(dh4.c().getDisplayMetrics().density * f);
        oneMeButton.setLayoutParams(layoutParams);
        this.J0 = oneMeButton;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        Drawable drawableB = gq3.b(context, e8a.a);
        ArrayList arrayList = tge.a;
        appCompatTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableB, (Drawable) null, (Drawable) null, (Drawable) null);
        s59 s59Var = km4.y0;
        appCompatTextView.setCompoundDrawableTintList(ColorStateList.valueOf(s59Var.r(linearLayout).getIcon().c));
        float f2 = 20;
        appCompatTextView.setCompoundDrawablePadding(a24.X(dh4.c().getDisplayMetrics().density * f2));
        nte.d.b(appCompatTextView, yq4.b);
        appCompatTextView.setTextColor(s59Var.r(linearLayout).getText().b);
        appCompatTextView.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(10 * dh4.c().getDisplayMetrics().density));
        this.K0 = appCompatTextView;
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setBackground(null);
        linearLayout.addView(appCompatTextView);
        linearLayout.addView(oneMeButton);
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        this.K0.setText(((mv1) pg7Var).a.a(this.a.getContext()));
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        AppCompatTextView appCompatTextView = this.K0;
        s59 s59Var = km4.y0;
        View view = this.a;
        appCompatTextView.setTextColor(s59Var.r(view).getText().b);
        yn6 icon = s59Var.r(view).getIcon();
        ArrayList arrayList = tge.a;
        appCompatTextView.setCompoundDrawableTintList(ColorStateList.valueOf(icon.c));
    }
}
