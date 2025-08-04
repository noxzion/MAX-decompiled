package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public final class eq extends ConstraintLayout implements mhe {
    public final AppCompatTextView K0;
    public final AppCompatImageView L0;

    public eq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        appCompatTextView.setId(jy9.c);
        appCompatTextView.setGravity(8388611);
        nte.i.b(appCompatTextView, yq4.b);
        s59 s59Var = km4.y0;
        appCompatTextView.setTextColor(s59Var.r(appCompatTextView).getText().e);
        this.K0 = appCompatTextView;
        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        appCompatImageView.setId(jy9.b);
        float f = 24;
        appCompatImageView.setLayoutParams(new re3(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
        s59Var.r(appCompatImageView);
        appCompatImageView.setImageTintList(ColorStateList.valueOf(-16745729));
        appCompatImageView.setImageResource(phc.m);
        this.L0 = appCompatImageView;
        setId(jy9.a);
        setLayoutParams(new ViewGroup.LayoutParams(-1, a24.X(48 * dh4.c().getDisplayMetrics().density)));
        setBackgroundColor(s59Var.r(this).b().f);
        addView(appCompatTextView);
        addView(appCompatImageView);
        bf3 bf3VarP = a06.p(this);
        int id = appCompatImageView.getId();
        bf3VarP.d(id, 3, 0, 3);
        bf3VarP.d(id, 4, 0, 4);
        bf3VarP.d(id, 6, 0, 6);
        hw9 hw9Var = new hw9(bf3VarP, 6, id, 4);
        float f2 = 12;
        hw9Var.e(a24.X(dh4.c().getDisplayMetrics().density * f2));
        int id2 = appCompatTextView.getId();
        bf3VarP.d(id2, 3, 0, 3);
        bf3VarP.d(id2, 4, 0, 4);
        bf3VarP.d(id2, 6, appCompatImageView.getId(), 7);
        new hw9(bf3VarP, 6, id2, 4).e(a24.X(f2 * dh4.c().getDisplayMetrics().density));
        bf3VarP.a(this);
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        setBackgroundColor(pdaVar.b().f);
        this.L0.setImageTintList(ColorStateList.valueOf(-16745729));
        this.K0.setTextColor(pdaVar.getText().e);
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        this.L0.setVisibility(z ^ true ? 4 : 0);
    }

    public final void setTitle(CharSequence charSequence) {
        this.K0.setText(charSequence);
    }
}
