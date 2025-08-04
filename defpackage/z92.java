package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes2.dex */
public final class z92 extends ConstraintLayout implements mhe {
    public final t97 K0;
    public final t97 L0;
    public final mz9 M0;
    public final AppCompatTextView N0;
    public final AppCompatImageView O0;
    public final ImageView P0;

    public z92(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        final int i = 0;
        this.K0 = ez3.O(3, new s16() { // from class: y92
            @Override // defpackage.s16
            public final Object invoke() {
                z92 z92Var = this;
                Context context2 = context;
                switch (i) {
                    case 0:
                        AppCompatTextView appCompatTextView = new AppCompatTextView(context2, null);
                        appCompatTextView.setId(j8a.I);
                        appCompatTextView.setLayoutParams(new ViewGroup.LayoutParams(0, -2));
                        appCompatTextView.setTextAlignment(2);
                        appCompatTextView.setMaxLines(1);
                        appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                        appCompatTextView.setVisibility(8);
                        nge ngeVar = jp2.a;
                        nte.i.b(appCompatTextView, yq4.b);
                        km4.y0.r(appCompatTextView);
                        appCompatTextView.setTextColor(-16745729);
                        jjd.f(z92Var, appCompatTextView, -1);
                        return appCompatTextView;
                    default:
                        a9a a9aVar = new a9a(context2);
                        a9aVar.setId(qhc.h);
                        afa.a(a9aVar, new re(9, a9aVar, a9aVar));
                        a9aVar.setSize(w8a.a);
                        a9aVar.setVisibility(0);
                        z92Var.addView(a9aVar);
                        return a9aVar;
                }
            }
        });
        final int i2 = 1;
        t97 t97VarO = ez3.O(3, new s16() { // from class: y92
            @Override // defpackage.s16
            public final Object invoke() {
                z92 z92Var = this;
                Context context2 = context;
                switch (i2) {
                    case 0:
                        AppCompatTextView appCompatTextView = new AppCompatTextView(context2, null);
                        appCompatTextView.setId(j8a.I);
                        appCompatTextView.setLayoutParams(new ViewGroup.LayoutParams(0, -2));
                        appCompatTextView.setTextAlignment(2);
                        appCompatTextView.setMaxLines(1);
                        appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                        appCompatTextView.setVisibility(8);
                        nge ngeVar = jp2.a;
                        nte.i.b(appCompatTextView, yq4.b);
                        km4.y0.r(appCompatTextView);
                        appCompatTextView.setTextColor(-16745729);
                        jjd.f(z92Var, appCompatTextView, -1);
                        return appCompatTextView;
                    default:
                        a9a a9aVar = new a9a(context2);
                        a9aVar.setId(qhc.h);
                        afa.a(a9aVar, new re(9, a9aVar, a9aVar));
                        a9aVar.setSize(w8a.a);
                        a9aVar.setVisibility(0);
                        z92Var.addView(a9aVar);
                        return a9aVar;
                }
            }
        });
        this.L0 = t97VarO;
        mz9 mz9Var = new mz9(context);
        mz9Var.setId(j8a.F);
        float f = 40;
        mz9Var.setLayoutParams(new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
        mz9Var.setAvatarShape(dz9.a);
        addView(mz9Var);
        this.M0 = mz9Var;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        appCompatTextView.setId(j8a.L);
        appCompatTextView.setLayoutParams(new ViewGroup.LayoutParams(0, -2));
        appCompatTextView.setTextAlignment(2);
        appCompatTextView.setMaxLines(1);
        appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
        nge ngeVar = jp2.a;
        nte.m.b(appCompatTextView, yq4.b);
        addView(appCompatTextView);
        this.N0 = appCompatTextView;
        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        appCompatImageView.setId(j8a.H);
        float f2 = 24;
        appCompatImageView.setLayoutParams(new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f2)));
        appCompatImageView.setImageDrawable(gq3.b(appCompatImageView.getContext(), phc.u));
        addView(appCompatImageView);
        this.O0 = appCompatImageView;
        ImageView imageView = new ImageView(context);
        imageView.setId(j8a.J);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
        imageView.setImageDrawable(gq3.b(imageView.getContext(), phc.t0));
        addView(imageView);
        this.P0 = imageView;
        setLayoutParams(new ViewGroup.LayoutParams(-1, a24.X(48 * dh4.c().getDisplayMetrics().density)));
        w();
        if (t97VarO.a()) {
            a9a a9aVar = (a9a) t97VarO.getValue();
            int iX = a24.X(20 * dh4.c().getDisplayMetrics().density);
            ViewGroup.LayoutParams layoutParams = a9aVar.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.width = iX;
            layoutParams.height = iX;
            a9aVar.setLayoutParams(layoutParams);
        }
        requestLayout();
        onThemeChanged(km4.y0.r(this));
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        int i = pdaVar.c().a.c;
        setBackground(new RippleDrawable(ColorStateList.valueOf(i), null, new ColorDrawable(-65536)));
        t97 t97Var = this.K0;
        if (t97Var.a()) {
            ((AppCompatTextView) t97Var.getValue()).setTextColor(-16745729);
        }
        this.N0.setTextColor(pdaVar.getText().f);
        this.O0.setImageTintList(ColorStateList.valueOf(pdaVar.getIcon().f));
        this.P0.setImageTintList(ColorStateList.valueOf(pdaVar.getIcon().f));
    }

    public final void setChatTitle(String str) {
        this.N0.setText(str);
        w();
    }

    public final void setLink(String str) {
        AppCompatTextView appCompatTextView = (AppCompatTextView) this.K0.getValue();
        appCompatTextView.setText(str);
        appCompatTextView.setVisibility(0);
        t97 t97Var = this.L0;
        if (t97Var.a()) {
            ((a9a) t97Var.getValue()).setVisibility(8);
        }
        w();
    }

    public final void setLoading(boolean z) {
        t97 t97Var = this.L0;
        t97 t97Var2 = this.K0;
        if (z) {
            if (t97Var2.a()) {
                ((AppCompatTextView) t97Var2.getValue()).setVisibility(8);
            }
            ((a9a) t97Var.getValue()).setVisibility(0);
        } else {
            if (t97Var2.a()) {
                ((AppCompatTextView) t97Var2.getValue()).setVisibility(0);
            }
            ((a9a) t97Var.getValue()).setVisibility(8);
        }
        w();
    }

    public final void setOnMoreActionsClickListener(s16 s16Var) {
        a24.Z(this.P0, 300L, new q6(3, s16Var));
    }

    public final void w() {
        hw9 hw9Var;
        float f;
        bf3 bf3VarP = a06.p(this);
        mz9 mz9Var = this.M0;
        int id = mz9Var.getId();
        bf3VarP.d(id, 6, 0, 6);
        float f2 = 12;
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, id, 4));
        bf3VarP.d(id, 3, 0, 3);
        bf3VarP.d(id, 4, 0, 4);
        t97 t97Var = this.K0;
        boolean zA = t97Var.a();
        AppCompatImageView appCompatImageView = this.O0;
        if (zA) {
            int id2 = ((AppCompatTextView) t97Var.getValue()).getId();
            bf3VarP.d(id2, 6, mz9Var.getId(), 7);
            new hw9(bf3VarP, 6, id2, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f2));
            bf3VarP.d(id2, 3, mz9Var.getId(), 3);
            bf3VarP.d(id2, 7, appCompatImageView.getId(), 6);
            new hw9(bf3VarP, 7, id2, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f2));
            ((AppCompatTextView) t97Var.getValue()).getId();
        } else {
            t97 t97Var2 = this.L0;
            int id3 = ((a9a) t97Var2.getValue()).getId();
            bf3VarP.d(id3, 6, mz9Var.getId(), 7);
            hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, id3, 4));
            bf3VarP.d(id3, 3, 0, 3);
            new hw9(bf3VarP, 3, id3, 4).e(a24.X(6 * dh4.c().getDisplayMetrics().density));
            ((a9a) t97Var2.getValue()).getId();
        }
        int id4 = this.N0.getId();
        bf3VarP.d(id4, 6, mz9Var.getId(), 7);
        new hw9(bf3VarP, 6, id4, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f2));
        bf3VarP.d(id4, 4, mz9Var.getId(), 4);
        bf3VarP.d(id4, 7, appCompatImageView.getId(), 6);
        new hw9(bf3VarP, 7, id4, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f2));
        int id5 = appCompatImageView.getId();
        ImageView imageView = this.P0;
        if (imageView.getVisibility() == 0) {
            bf3VarP.d(id5, 7, imageView.getId(), 6);
            hw9Var = new hw9(bf3VarP, 7, id5, 4);
            f = dh4.c().getDisplayMetrics().density;
        } else {
            bf3VarP.d(id5, 7, 0, 7);
            hw9Var = new hw9(bf3VarP, 7, id5, 4);
            f = dh4.c().getDisplayMetrics().density;
        }
        hr1.q(f2, f, hw9Var);
        bf3VarP.d(id5, 3, 0, 3);
        bf3VarP.d(id5, 4, 0, 4);
        if (imageView.getVisibility() == 0) {
            int id6 = imageView.getId();
            bf3VarP.d(id6, 7, 0, 7);
            hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 7, id6, 4));
            bf3VarP.d(id6, 3, 0, 3);
            bf3VarP.d(id6, 4, 0, 4);
        }
        bf3VarP.a(this);
    }
}
