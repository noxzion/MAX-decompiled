package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class mg8 extends LinearLayout implements mhe {
    public boolean a;
    public dh8 b;
    public final AppCompatImageView c;
    public final AppCompatTextView o;

    public mg8(Context context) {
        super(context, null, 0);
        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        float f = 4;
        int iX = a24.X(dh4.c().getDisplayMetrics().density * f);
        appCompatImageView.setPadding(iX, iX, iX, iX);
        appCompatImageView.setLayoutParams(layoutParams);
        this.c = appCompatImageView;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        appCompatTextView.setMaxWidth(a24.X(72 * dh4.c().getDisplayMetrics().density));
        nte.r.b(appCompatTextView, yq4.b);
        this.o = appCompatTextView;
        setId(j2a.x);
        setOrientation(1);
        setGravity(1);
        setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        float f2 = 6;
        setPadding(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density), getPaddingBottom());
        addView(appCompatImageView);
        addView(appCompatTextView);
        a();
    }

    public final void a() {
        boolean z = this.a;
        AppCompatImageView appCompatImageView = this.c;
        s59 s59Var = km4.y0;
        AppCompatTextView appCompatTextView = this.o;
        if (z) {
            appCompatTextView.setTextColor(s59Var.r(this).getText().e);
            appCompatImageView.setColorFilter(s59Var.r(this).getIcon().f);
        } else {
            appCompatTextView.setTextColor(s59Var.r(this).getText().f);
            appCompatImageView.setColorFilter(s59Var.r(this).getIcon().i);
        }
    }

    public final dh8 getState() {
        return this.b;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        a();
    }

    public final void setIsSelected(boolean z) {
        this.a = z;
        a();
    }

    public final void setState(dh8 dh8Var) {
        int i;
        int i2;
        this.b = dh8Var;
        AppCompatTextView appCompatTextView = this.o;
        ah8 ah8Var = ah8.a;
        boolean zF = hhd.f(dh8Var, ah8Var);
        zg8 zg8Var = zg8.a;
        yg8 yg8Var = yg8.a;
        bh8 bh8Var = bh8.a;
        ch8 ch8Var = ch8.a;
        if (zF) {
            i = k2a.I;
        } else if (hhd.f(dh8Var, ch8Var)) {
            i = k2a.K;
        } else if (hhd.f(dh8Var, bh8Var)) {
            i = k2a.T;
        } else if (hhd.f(dh8Var, yg8Var)) {
            i = k2a.C;
        } else {
            if (!hhd.f(dh8Var, zg8Var)) {
                throw new NoWhenBranchMatchedException();
            }
            i = k2a.D;
        }
        appCompatTextView.setText(i);
        AppCompatImageView appCompatImageView = this.c;
        if (hhd.f(dh8Var, ah8Var)) {
            i2 = i2a.m;
        } else if (hhd.f(dh8Var, ch8Var)) {
            i2 = i2a.o;
        } else if (hhd.f(dh8Var, bh8Var)) {
            i2 = i2a.b;
        } else if (hhd.f(dh8Var, yg8Var)) {
            i2 = i2a.n;
        } else {
            if (!hhd.f(dh8Var, zg8Var)) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = i2a.a;
        }
        appCompatImageView.setImageResource(i2);
    }
}
