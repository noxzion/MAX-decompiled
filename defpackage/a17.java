package defpackage;

import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;

/* loaded from: classes.dex */
public final class a17 extends myd implements mhe {
    public final TextView o;

    public a17(AppCompatTextView appCompatTextView) {
        super(appCompatTextView);
        this.o = appCompatTextView;
        appCompatTextView.setLayoutParams(new n6c(-1, -2));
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
