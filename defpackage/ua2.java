package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class ua2 extends ConstraintLayout implements mhe {
    public final TextView K0;
    public final TextView L0;
    public final GradientDrawable M0;
    public final AppCompatImageView N0;
    public q40 O0;
    public g37 P0;
    public Long Q0;

    public ua2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TextView textView = new TextView(context);
        re3 re3Var = new re3(-1, -2);
        float f = 4;
        ((ViewGroup.MarginLayoutParams) re3Var).bottomMargin = a24.X(dh4.c().getDisplayMetrics().density * f);
        textView.setLayoutParams(re3Var);
        nte.i.b(textView, yq4.b);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        this.K0 = textView;
        TextView textView2 = new TextView(context);
        re3 re3Var2 = new re3(-1, -2);
        ((ViewGroup.MarginLayoutParams) re3Var2).bottomMargin = a24.X(f * dh4.c().getDisplayMetrics().density);
        textView2.setLayoutParams(re3Var2);
        nte.m.b(textView2, yq4.b);
        textView2.setMaxLines(2);
        textView2.setEllipsize(truncateAt);
        textView2.setVisibility(8);
        this.L0 = textView2;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setCornerRadius(dh4.c().getDisplayMetrics().density * 48.0f);
        s59 s59Var = km4.y0;
        s59Var.r(this);
        gradientDrawable.setColor(ColorStateList.valueOf(-16745729));
        this.M0 = gradientDrawable;
        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        appCompatImageView.setId(j8a.i0);
        float f2 = 40;
        appCompatImageView.setLayoutParams(new re3(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
        appCompatImageView.setBackground(gradientDrawable);
        s59Var.r(appCompatImageView);
        appCompatImageView.setImageTintList(ColorStateList.valueOf(-1));
        appCompatImageView.setScaleType(ImageView.ScaleType.CENTER);
        this.N0 = appCompatImageView;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setId(j8a.h0);
        linearLayout.setLayoutParams(new re3(0, -2));
        linearLayout.setOrientation(1);
        linearLayout.addView(textView);
        linearLayout.addView(textView2);
        setLayoutParams(new re3(-1, -2));
        float f3 = 12;
        int iX = a24.X(dh4.c().getDisplayMetrics().density * f3);
        setPadding(iX, iX, iX, iX);
        setBackground(new RippleDrawable(ColorStateList.valueOf(s59Var.r(this).c().a.f), null, new ColorDrawable(-1)));
        addView(appCompatImageView);
        addView(linearLayout);
        bf3 bf3VarP = a06.p(this);
        int id = appCompatImageView.getId();
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 3, 0, 3);
        bf3VarP.d(id, 4, 0, 4);
        int id2 = linearLayout.getId();
        bf3VarP.d(id2, 3, 0, 3);
        bf3VarP.d(id2, 4, 0, 4);
        bf3VarP.d(id2, 7, 0, 7);
        bf3VarP.d(id2, 6, appCompatImageView.getId(), 7);
        new hw9(bf3VarP, 6, id2, 4).e(a24.X(f3 * dh4.c().getDisplayMetrics().density));
        bf3VarP.a(this);
        onThemeChanged(s59Var.r(this));
    }

    private final void setButtonState(o20 o20Var) {
        boolean zF = hhd.f(o20Var, om3.a);
        AppCompatImageView appCompatImageView = this.N0;
        if (zF) {
            appCompatImageView.setImageDrawable(gq3.b(getContext(), phc.c2));
        } else {
            if (!hhd.f(o20Var, zl3.a) && !hhd.f(o20Var, m54.b) && !hhd.f(o20Var, qr4.b)) {
                throw new NoWhenBranchMatchedException();
            }
            appCompatImageView.setImageDrawable(gq3.b(getContext(), phc.H1));
        }
    }

    private final void setState(zqd zqdVar) {
        q40 q40Var;
        this.O0 = new q40(this, 1, zqdVar);
        if (isAttachedToWindow() && (q40Var = this.O0) != null) {
            q40Var.onViewAttachedToWindow(this);
        }
        addOnAttachStateChangeListener(this.O0);
    }

    private final void setSubtitle(CharSequence charSequence) {
        TextView textView = this.L0;
        textView.setVisibility(true ^ (charSequence == null || charSequence.length() == 0) ? 0 : 8);
        textView.setText(charSequence);
    }

    private final void setTitle(CharSequence charSequence) {
        this.K0.setText(charSequence);
    }

    public static final void w(ua2 ua2Var, x40 x40Var) {
        ua2Var.getClass();
        o20 o20Var = x40Var != null ? x40Var.c : null;
        if (o20Var == null || !hhd.f(x40Var.a, ua2Var.Q0)) {
            ua2Var.setButtonState(m54.b);
        } else {
            ua2Var.setButtonState(o20Var);
        }
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.K0.setTextColor(pdaVar.getText().e);
        this.L0.setTextColor(pdaVar.getText().f);
        this.M0.setColor(ColorStateList.valueOf(-16745729));
        this.N0.setImageTintList(ColorStateList.valueOf(-1));
    }

    public final void setupAudio(jh8 jh8Var) {
        this.Q0 = Long.valueOf(jh8Var.b);
        setTitle(jh8Var.Y);
        setSubtitle(jh8Var.Z);
        setState(jh8Var.x0);
    }
}
