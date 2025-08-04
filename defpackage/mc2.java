package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class mc2 extends ConstraintLayout implements mhe {
    public boolean K0;
    public final TextView L0;
    public final TextView M0;
    public final Drawable N0;
    public final t97 O0;
    public final mz9 P0;
    public final LinearLayout Q0;
    public final ImageView R0;

    public mc2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TextView textView = new TextView(context);
        re3 re3Var = new re3(-1, -2);
        ((ViewGroup.MarginLayoutParams) re3Var).bottomMargin = a24.X(4 * dh4.c().getDisplayMetrics().density);
        textView.setLayoutParams(re3Var);
        nte.i.b(textView, yq4.b);
        textView.setSingleLine(true);
        textView.setMaxLines(1);
        textView.setLetterSpacing(0.0f);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        this.L0 = textView;
        TextView textView2 = new TextView(context);
        textView2.setLayoutParams(new re3(-1, -2));
        nte.m.b(textView2, yq4.b);
        textView2.setMaxLines(1);
        this.M0 = textView2;
        int iX = a24.X(48 * dh4.c().getDisplayMetrics().density);
        Drawable drawableB = gq3.b(getContext(), phc.M);
        this.N0 = drawableB;
        this.O0 = ez3.O(3, new b5(context, 27));
        mz9 mz9Var = new mz9(context);
        mz9Var.setId(j8a.g0);
        re3 re3Var2 = new re3(iX, iX);
        re3Var2.setMarginStart(a24.X(12 * dh4.c().getDisplayMetrics().density));
        mz9Var.setLayoutParams(re3Var2);
        mz9Var.setAvatarShape(fz9.a);
        mz9.h(mz9Var, drawableB, null, 30);
        this.P0 = mz9Var;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setId(j8a.e0);
        linearLayout.setLayoutParams(new re3(0, -2));
        linearLayout.setOrientation(1);
        linearLayout.addView(textView);
        linearLayout.addView(textView2);
        this.Q0 = linearLayout;
        ImageView imageView = new ImageView(context);
        imageView.setId(j8a.f0);
        float f = 24;
        imageView.setLayoutParams(new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
        imageView.setVisibility(4);
        this.R0 = imageView;
        setLayoutParams(new re3(-1, -2));
        s59 s59Var = km4.y0;
        setBackground(new RippleDrawable(ColorStateList.valueOf(s59Var.r(this).c().a.f), null, new ColorDrawable(-1)));
        setMinimumHeight(a24.X(72 * dh4.c().getDisplayMetrics().density));
        float f2 = 15;
        setPaddingRelative(0, a24.X(dh4.c().getDisplayMetrics().density * f2), 0, a24.X(f2 * dh4.c().getDisplayMetrics().density));
        addView(mz9Var);
        addView(linearLayout);
        addView(imageView);
        w();
        onThemeChanged(s59Var.r(this));
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.L0.setTextColor(pdaVar.getText().e);
        this.M0.setTextColor(pdaVar.getText().f);
        this.P0.onThemeChanged(pdaVar);
        this.R0.setImageTintList(ColorStateList.valueOf(pdaVar.getIcon().f));
        t97 t97Var = this.O0;
        if (t97Var.a()) {
            ((zd5) t97Var.getValue()).onThemeChanged(pdaVar);
        }
    }

    public final void setFileDescription(CharSequence charSequence) {
        this.M0.setText(charSequence);
    }

    public final void setFileDownloadStatus(nh8 nh8Var) {
        boolean z = nh8Var instanceof kh8;
        ImageView imageView = this.R0;
        if (z) {
            if (this.K0) {
                return;
            }
            imageView.setImageDrawable(null);
            imageView.setVisibility(4);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            return;
        }
        if (!(nh8Var instanceof lh8)) {
            if (!(nh8Var instanceof mh8)) {
                throw new NoWhenBranchMatchedException();
            }
            imageView.setImageDrawable(gq3.b(getContext(), l9a.f));
            imageView.setVisibility(0);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            return;
        }
        if (!(imageView.getDrawable() instanceof d00)) {
            d00 d00Var = new d00();
            int i = l9a.b;
            s59 s59Var = km4.y0;
            yn6 icon = s59Var.r(imageView).getIcon();
            Drawable drawableB = gq3.b(imageView.getContext(), i);
            js.D(drawableB, icon.f);
            d00Var.a = drawableB;
            d00Var.invalidateSelf();
            d00Var.c = a24.X(36 * dh4.c().getDisplayMetrics().density);
            d00Var.b = true;
            d00Var.invalidateSelf();
            d00Var.b(s59Var.r(imageView).getIcon().f);
            d00Var.e = true;
            d00Var.invalidateSelf();
            imageView.setImageDrawable(d00Var);
            imageView.setAdjustViewBounds(false);
        }
        imageView.getDrawable().setLevel((int) (((lh8) nh8Var).b * 100));
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setVisibility(0);
    }

    public final void setTitle(CharSequence charSequence) {
        this.L0.setText(charSequence);
    }

    public final void w() {
        bf3 bf3VarP = a06.p(this);
        mz9 mz9Var = this.P0;
        og0 og0Var = new og0(mz9Var.getId(), 4, bf3VarP);
        og0Var.D(0);
        og0Var.G(0);
        og0Var.e(0);
        og0 og0Var2 = new og0(this.Q0.getId(), 4, bf3VarP);
        og0Var2.G(0);
        og0Var2.e(0);
        float f = 12;
        hr1.q(f, dh4.c().getDisplayMetrics().density, og0Var2.C(mz9Var.getId()));
        ImageView imageView = this.R0;
        og0Var2.q(imageView.getId()).e(a24.X(dh4.c().getDisplayMetrics().density * f));
        og0 og0Var3 = new og0(imageView.getId(), 4, bf3VarP);
        og0Var3.G(0);
        og0Var3.e(0);
        og0Var3.p(0).e(a24.X(f * dh4.c().getDisplayMetrics().density));
        bf3VarP.a(this);
    }
}
