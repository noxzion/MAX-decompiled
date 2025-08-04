package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import java.util.List;
import one.me.sdk.uikit.common.views.OneMeDraweeView;

/* loaded from: classes.dex */
public final class uwc extends ig7 {
    public final i08 X;
    public i26 Y;

    public uwc(i08 i08Var) {
        super(w04.n);
        this.X = i08Var;
        this.Y = new vg0(25);
    }

    @Override // defpackage.ig7
    public final void D(List list, List list2) {
        this.Y.invoke(list, list2);
    }

    @Override // defpackage.f6c
    public final void r(b7c b7cVar, int i) throws NumberFormatException {
        twc twcVar = (twc) b7cVar;
        qwc qwcVar = (qwc) C(i);
        twcVar.M0 = qwcVar;
        Uri uri = twcVar.N0;
        Uri uri2 = qwcVar.o;
        boolean zF = hhd.f(uri, uri2);
        Uri uri3 = qwcVar.w0;
        if (!zF || !hhd.f(twcVar.O0, uri3)) {
            twcVar.N0 = uri2;
            twcVar.O0 = uri3;
            ur6 ur6VarD = ur6.d(uri2);
            ur6VarD.i = true;
            OneMeDraweeView oneMeDraweeView = twcVar.K0;
            if (uri3 != null) {
                ur6VarD.l = new qha(oneMeDraweeView.getContext(), uri3);
            }
            tr6 tr6VarA = ur6VarD.a();
            int i2 = OneMeDraweeView.F0;
            oneMeDraweeView.o(tr6VarA, null);
        }
        twcVar.L0.setVisibility(qwcVar.a.A0 == 4 ? 0 : 8);
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        int i2 = twc.P0;
        Context context = viewGroup.getContext();
        OneMeDraweeView oneMeDraweeView = new OneMeDraweeView(context);
        oneMeDraweeView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        Drawable drawableB = gq3.b(context, i2a.g);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dh4.c().getDisplayMetrics().density * 10.0f);
        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        float f = 20;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density), 8388613);
        float f2 = 4;
        int iX = a24.X(dh4.c().getDisplayMetrics().density * f2);
        layoutParams.setMargins(iX, iX, iX, iX);
        appCompatImageView.setLayoutParams(layoutParams);
        int iX2 = a24.X(dh4.c().getDisplayMetrics().density * f2);
        appCompatImageView.setPadding(iX2, iX2, iX2, iX2);
        appCompatImageView.setImageDrawable(drawableB);
        appCompatImageView.setBackground(gradientDrawable);
        Drawable drawableB2 = gq3.b(context, i2a.l);
        AppCompatImageView appCompatImageView2 = new AppCompatImageView(context, null);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2, 8388693);
        int iX3 = a24.X(f2 * dh4.c().getDisplayMetrics().density);
        layoutParams2.setMargins(iX3, iX3, iX3, iX3);
        appCompatImageView2.setLayoutParams(layoutParams2);
        appCompatImageView2.setImageDrawable(drawableB2);
        FrameLayout frameLayout = new FrameLayout(context);
        float f3 = 64;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density));
        float f4 = 2;
        layoutParams3.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f4), ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin, a24.X(f4 * dh4.c().getDisplayMetrics().density), ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin);
        frameLayout.setLayoutParams(layoutParams3);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(dh4.c().getDisplayMetrics().density * 12.0f);
        frameLayout.setBackground(gradientDrawable2);
        frameLayout.setClipToOutline(true);
        frameLayout.addView(oneMeDraweeView);
        frameLayout.addView(appCompatImageView);
        frameLayout.addView(appCompatImageView2);
        urd.B(new od1(drawableB, drawableB2, gradientDrawable, null, 7), frameLayout);
        return new twc(this.X, oneMeDraweeView, appCompatImageView, appCompatImageView2, frameLayout);
    }
}
