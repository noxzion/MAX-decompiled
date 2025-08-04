package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes2.dex */
public final class d12 extends ConstraintLayout implements mhe {
    public final AppCompatTextView K0;
    public final AppCompatTextView L0;
    public final AppCompatImageView M0;

    public d12(Context context) {
        super(context);
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        appCompatTextView.setId(j8a.u);
        appCompatTextView.setLayoutParams(new ViewGroup.LayoutParams(0, -2));
        appCompatTextView.setTextAlignment(2);
        appCompatTextView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        appCompatTextView.setEllipsize(truncateAt);
        appCompatTextView.setText(context.getText(l8a.C));
        s59 s59Var = km4.y0;
        appCompatTextView.setTextColor(s59Var.r(appCompatTextView).getText().f);
        nge ngeVar = jp2.a;
        nte.f.b(appCompatTextView, yq4.b);
        this.K0 = appCompatTextView;
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
        appCompatTextView2.setId(j8a.v);
        appCompatTextView2.setLayoutParams(new ViewGroup.LayoutParams(0, -2));
        appCompatTextView2.setTextAlignment(2);
        appCompatTextView2.setSingleLine(true);
        appCompatTextView2.setEllipsize(truncateAt);
        s59Var.r(appCompatTextView2);
        appCompatTextView2.setTextColor(-16745729);
        nte.g.b(appCompatTextView2, yq4.b);
        this.L0 = appCompatTextView2;
        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        appCompatImageView.setId(j8a.w);
        float f = 24;
        appCompatImageView.setLayoutParams(new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
        appCompatImageView.setImageResource(phc.j0);
        float f2 = 2;
        appCompatImageView.setPadding(a24.W(dh4.c().getDisplayMetrics().density * 3.5d), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.W(dh4.c().getDisplayMetrics().density * 3.5d), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        s59Var.r(appCompatImageView);
        appCompatImageView.setImageTintList(ColorStateList.valueOf(-16745729));
        this.M0 = appCompatImageView;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        float f3 = 12;
        float f4 = 8;
        setPadding(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f4), a24.X(f3 * dh4.c().getDisplayMetrics().density), a24.X(f4 * dh4.c().getDisplayMetrics().density));
        addView(appCompatTextView);
        addView(appCompatTextView2);
        addView(appCompatImageView);
        bf3 bf3VarP = a06.p(this);
        int id = appCompatTextView.getId();
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 3, 0, 3);
        bf3VarP.d(id, 4, appCompatTextView2.getId(), 3);
        float f5 = 1;
        new hw9(bf3VarP, 4, id, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f5));
        bf3VarP.d(id, 7, appCompatImageView.getId(), 6);
        hw9 hw9Var = new hw9(bf3VarP, 7, id, 4);
        float f6 = 16;
        hw9Var.e(a24.X(dh4.c().getDisplayMetrics().density * f6));
        int id2 = appCompatTextView2.getId();
        bf3VarP.d(id2, 6, 0, 6);
        bf3VarP.d(id2, 3, appCompatTextView.getId(), 4);
        hr1.q(f5, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id2, 4));
        bf3VarP.d(id2, 4, 0, 4);
        bf3VarP.d(id2, 7, appCompatImageView.getId(), 6);
        new hw9(bf3VarP, 7, id2, 4).e(a24.X(f6 * dh4.c().getDisplayMetrics().density));
        int id3 = appCompatImageView.getId();
        bf3VarP.d(id3, 3, 0, 3);
        bf3VarP.d(id3, 4, 0, 4);
        bf3VarP.d(id3, 7, 0, 7);
        bf3VarP.a(this);
        onThemeChanged(s59Var.r(this));
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        s59 s59Var = km4.y0;
        this.K0.setTextColor(s59Var.r(this).getText().f);
        s59Var.r(this);
        this.L0.setTextColor(-16745729);
        pdaVar.getIcon();
        this.M0.setImageTintList(ColorStateList.valueOf(-16745729));
    }

    public final void setLink(CharSequence charSequence) {
        this.L0.setText(charSequence);
    }

    public final void setOnShareLinkClickListener(u16 u16Var) {
        a24.Z(this.M0, 300L, new ub(this, u16Var, 8));
    }
}
