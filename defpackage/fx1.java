package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class fx1 extends chd {
    public final s16 J0;
    public final FrameLayout K0;
    public final AppCompatTextView L0;
    public final r7e M0;

    public fx1(Context context, s16 s16Var) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        frameLayout.setMinimumHeight(a24.X(30 * dh4.c().getDisplayMetrics().density));
        super(frameLayout);
        this.J0 = s16Var;
        this.K0 = frameLayout;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        appCompatTextView.setId(x5a.m);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388627;
        appCompatTextView.setLayoutParams(layoutParams);
        nte.n.b(appCompatTextView, yq4.b);
        urd.B(new pf0(3, (Continuation) null, 2), appCompatTextView);
        this.L0 = appCompatTextView;
        this.M0 = new r7e(new b5(context, 26));
        frameLayout.addView(appCompatTextView);
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        if (pg7Var instanceof jx1) {
            AppCompatTextView appCompatTextView = this.L0;
            jx1 jx1Var = (jx1) pg7Var;
            appCompatTextView.setText(jx1Var.getName().a(appCompatTextView.getContext()));
            boolean zR = jx1Var.r();
            r7e r7eVar = this.M0;
            if (zR) {
                jjd.f(this.K0, (View) r7eVar.getValue(), -1);
                ((View) r7eVar.getValue()).setVisibility(0);
                a24.Z((View) r7eVar.getValue(), 300L, new d5(15, this));
            } else if (r7eVar.a()) {
                AppCompatImageView appCompatImageView = (AppCompatImageView) r7eVar.getValue();
                appCompatImageView.setVisibility(8);
                appCompatImageView.setOnClickListener(null);
            }
        }
    }
}
