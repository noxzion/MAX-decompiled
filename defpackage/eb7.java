package defpackage;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;

/* loaded from: classes2.dex */
public final class eb7 extends myd implements mhe {
    public final TextView o;

    public eb7(AppCompatTextView appCompatTextView) {
        super(appCompatTextView);
        this.o = appCompatTextView;
        n6c n6cVar = new n6c(-1, a24.X(28 * dh4.c().getDisplayMetrics().density));
        ((ViewGroup.MarginLayoutParams) n6cVar).topMargin = (int) (dh4.c().getDisplayMetrics().density * 20.5f);
        appCompatTextView.setLayoutParams(n6cVar);
        appCompatTextView.setGravity(16);
        float f = 12;
        appCompatTextView.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), 0, a24.X(f * dh4.c().getDisplayMetrics().density), 0);
        onThemeChanged(km4.y0.r(appCompatTextView));
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        nge ngeVar = nte.n;
        TextView textView = this.o;
        ngeVar.b(textView, yq4.b);
        textView.setTextColor(pdaVar.getText().h);
        textView.setBackgroundColor(pdaVar.b().i);
    }
}
