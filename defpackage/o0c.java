package defpackage;

import android.widget.FrameLayout;
import android.widget.TextView;

/* loaded from: classes2.dex */
public final class o0c extends myd implements mhe {
    public final TextView o;

    public o0c(FrameLayout frameLayout) {
        super(frameLayout);
        TextView textView = (TextView) frameLayout.getChildAt(0);
        this.o = textView;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int iX = a24.X(4 * dh4.c().getDisplayMetrics().density);
        layoutParams.topMargin = iX;
        layoutParams.bottomMargin = iX;
        textView.setLayoutParams(layoutParams);
        textView.setTextAlignment(4);
        nte.n.b(textView, yq4.b);
        int iX2 = a24.X(2 * dh4.c().getDisplayMetrics().density);
        int iX3 = a24.X(12 * dh4.c().getDisplayMetrics().density);
        textView.setPadding(iX3, iX2, iX3, iX2);
        onThemeChanged(km4.y0.r(textView));
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.o.setTextColor(pdaVar.getText().h);
        this.a.setBackgroundColor(pdaVar.b().f);
    }
}
