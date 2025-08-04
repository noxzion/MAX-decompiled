package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* loaded from: classes2.dex */
public final class bp0 extends ih0 {
    public final mz9 a;
    public final TextView b;
    public final TextView c;

    public bp0(Context context) {
        super(context, null, 0);
        float f = 24;
        setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(20 * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        mz9 mz9Var = new mz9(context);
        float f2 = 72;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        layoutParams.gravity = 1;
        mz9Var.setLayoutParams(layoutParams);
        this.a = mz9Var;
        TextView textView = new TextView(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        layoutParams2.topMargin = a24.X(12 * dh4.c().getDisplayMetrics().density);
        textView.setLayoutParams(layoutParams2);
        textView.setTextAlignment(4);
        nte.j.b(textView, yq4.b);
        this.b = textView;
        TextView textView2 = new TextView(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 1;
        layoutParams3.topMargin = a24.X(8 * dh4.c().getDisplayMetrics().density);
        textView2.setLayoutParams(layoutParams3);
        textView2.setGravity(1);
        nte.r.b(textView2, yq4.b);
        this.c = textView2;
        addView(mz9Var);
        addView(textView);
        addView(textView2);
        onThemeChanged(km4.y0.n(context).g());
    }

    @Override // defpackage.ih0, defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        super.onThemeChanged(pdaVar);
        this.b.setTextColor(pdaVar.getText().e);
        this.c.setTextColor(pdaVar.getText().g);
    }

    public final void setState(rw4 rw4Var) {
        String str = rw4Var.a;
        mz9 mz9Var = this.a;
        mz9Var.setAvatarUrl(str);
        CharSequence charSequence = rw4Var.b;
        if (charSequence == null) {
            charSequence = "";
        }
        mz9Var.g(new ub0(charSequence, rw4Var.c), true);
        this.b.setText(rw4Var.d.c(this));
        this.c.setText(rw4Var.e.c(this));
    }
}
