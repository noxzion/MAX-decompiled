package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class g11 extends LinearLayout {
    public final int a;
    public final int b;
    public final int c;
    public final int o;
    public final int w0;
    public final int x0;
    public final TextView y0;
    public final h11 z0;

    public g11(Context context) {
        super(context, null);
        int iX = a24.X(16 * dh4.c().getDisplayMetrics().density);
        this.a = iX;
        int iX2 = a24.X(28 * dh4.c().getDisplayMetrics().density);
        this.b = iX2;
        int iX3 = a24.X(4 * dh4.c().getDisplayMetrics().density);
        this.c = iX3;
        this.o = a24.X(44 * dh4.c().getDisplayMetrics().density);
        this.w0 = a24.X(72 * dh4.c().getDisplayMetrics().density);
        this.x0 = a24.X(8 * dh4.c().getDisplayMetrics().density);
        TextView textView = new TextView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = a24.X(6 * dh4.c().getDisplayMetrics().density);
        textView.setLayoutParams(layoutParams);
        textView.setText(d8.u(context, ftb.call_change_mode_text_hint));
        textView.setGravity(17);
        textView.setTextColor(1895825407);
        nte.p.b(textView, yq4.b);
        this.y0 = textView;
        h11 h11Var = new h11(context);
        h11Var.setLayoutParams(new LinearLayout.LayoutParams(iX, iX2));
        h11Var.setPadding(iX3, iX3, iX3, iX3);
        this.z0 = h11Var;
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        setOrientation(1);
        setGravity(17);
        addView(textView);
        addView(h11Var);
    }
}
