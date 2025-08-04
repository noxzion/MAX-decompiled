package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes2.dex */
public final class nc2 extends ConstraintLayout implements mhe {
    public final TextView K0;
    public final TextView L0;
    public final TextView M0;
    public final mz9 N0;
    public final LinearLayout O0;

    public nc2(Context context, AttributeSet attributeSet) {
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
        nge ngeVar = nte.m;
        ngeVar.b(textView2, yq4.b);
        textView2.setMaxLines(2);
        textView2.setEllipsize(truncateAt);
        textView2.setVisibility(8);
        this.L0 = textView2;
        TextView textView3 = new TextView(context);
        textView3.setLayoutParams(new re3(-1, -2));
        ngeVar.b(textView3, yq4.b);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        s59 s59Var = km4.y0;
        textView3.setBackground(new RippleDrawable(ColorStateList.valueOf(s59Var.r(textView3).c().a.f), null, new ColorDrawable(-1)));
        this.M0 = textView3;
        mz9 mz9Var = new mz9(context);
        mz9Var.setId(j8a.i0);
        float f2 = 48;
        mz9Var.setLayoutParams(new re3(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
        mz9Var.setAvatarShape(fz9.a);
        this.N0 = mz9Var;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setId(j8a.h0);
        linearLayout.setLayoutParams(new re3(0, -2));
        linearLayout.setOrientation(1);
        linearLayout.addView(textView);
        linearLayout.addView(textView2);
        linearLayout.addView(textView3);
        this.O0 = linearLayout;
        setLayoutParams(new re3(-1, -2));
        int iX = a24.X(12 * dh4.c().getDisplayMetrics().density);
        setPadding(iX, iX, iX, iX);
        setBackground(new RippleDrawable(ColorStateList.valueOf(s59Var.r(this).c().a.f), null, new ColorDrawable(-1)));
        addView(mz9Var);
        addView(linearLayout);
        onThemeChanged(s59Var.r(this));
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.K0.setTextColor(pdaVar.getText().e);
        this.L0.setTextColor(pdaVar.getText().f);
        this.M0.setTextColor(-16745729);
        this.N0.onThemeChanged(pdaVar);
    }

    public final void setLink(CharSequence charSequence) {
        this.M0.setText(charSequence);
    }

    public final void setLinkOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.M0.setOnLongClickListener(onLongClickListener);
    }

    public final void setLinkPhoto(String str) {
        ub0 ub0Var = new ub0(this.K0.getText(), 9223372036854775806L);
        mz9 mz9Var = this.N0;
        mz9Var.g(ub0Var, false);
        mz9Var.setAvatarUrl(str);
        bf3 bf3VarP = a06.p(this);
        og0 og0Var = new og0(mz9Var.getId(), 4, bf3VarP);
        og0Var.D(0);
        og0Var.G(0);
        og0Var.e(0);
        og0 og0Var2 = new og0(this.O0.getId(), 4, bf3VarP);
        og0Var2.G(0);
        og0Var2.e(0);
        og0Var2.p(0);
        og0Var2.C(mz9Var.getId()).e(a24.X(12 * dh4.c().getDisplayMetrics().density));
        bf3VarP.a(this);
    }

    public final void setOnLinkClickListener(View.OnClickListener onClickListener) {
        a24.Z(this.M0, 300L, onClickListener);
    }

    public final void setSubtitle(CharSequence charSequence) {
        TextView textView = this.L0;
        textView.setVisibility(true ^ (charSequence == null || charSequence.length() == 0) ? 0 : 8);
        textView.setText(charSequence);
    }

    public final void setTitle(CharSequence charSequence) {
        this.K0.setText(charSequence);
    }
}
