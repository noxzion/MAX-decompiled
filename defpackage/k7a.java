package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes2.dex */
public final /* synthetic */ class k7a implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ m7a c;

    public /* synthetic */ k7a(m7a m7aVar, Context context) {
        this.a = 4;
        this.c = m7aVar;
        this.b = context;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                TextView textView = new TextView(this.b);
                textView.setId(qhc.b0);
                re3 re3Var = new re3(0, -2);
                re3Var.t = 0;
                re3Var.i = 0;
                m7a m7aVar = this.c;
                t97 t97Var = m7aVar.P0;
                re3Var.u = t97Var.a() ? ((ImageView) t97Var.getValue()).getId() : 0;
                t97 t97Var2 = m7aVar.O0;
                re3Var.k = t97Var2.a() ? ((TextView) t97Var2.getValue()).getId() : 0;
                int i = m7aVar.M0;
                re3Var.setMarginStart(i);
                ((ViewGroup.MarginLayoutParams) re3Var).topMargin = a24.X(26 * dh4.c().getDisplayMetrics().density);
                re3Var.setMarginEnd(i);
                textView.setLayoutParams(re3Var);
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                km4.y0.r(textView);
                textView.setTextColor(-1);
                nte.y.b(textView, yq4.b);
                return textView;
            case 1:
                TextView textView2 = new TextView(this.b);
                textView2.setId(qhc.a0);
                re3 re3Var2 = new re3(0, -2);
                re3Var2.t = 0;
                m7a m7aVar2 = this.c;
                t97 t97Var3 = m7aVar2.N0;
                re3Var2.j = t97Var3.a() ? ((TextView) t97Var3.getValue()).getId() : 0;
                t97 t97Var4 = m7aVar2.P0;
                re3Var2.u = t97Var4.a() ? ((ImageView) t97Var4.getValue()).getId() : 0;
                re3Var2.l = 0;
                int i2 = m7aVar2.M0;
                re3Var2.setMarginStart(i2);
                ((ViewGroup.MarginLayoutParams) re3Var2).topMargin = m7aVar2.K0;
                re3Var2.setMarginEnd(i2);
                ((ViewGroup.MarginLayoutParams) re3Var2).bottomMargin = a24.X(26 * dh4.c().getDisplayMetrics().density);
                textView2.setLayoutParams(re3Var2);
                textView2.setMaxLines(2);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                km4.y0.r(textView2);
                textView2.setTextColor(r1g.G(-1, 0.7f));
                nte.o.b(textView2, yq4.b);
                return textView2;
            case 2:
                return m7a.w(this.c, this.b);
            case 3:
                FrameLayout frameLayout = new FrameLayout(this.b);
                frameLayout.setId(qhc.Z);
                float f = 60;
                re3 re3Var3 = new re3(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                re3Var3.i = 0;
                re3Var3.v = 0;
                re3Var3.l = 0;
                re3Var3.setMarginEnd(a24.X(24 * dh4.c().getDisplayMetrics().density));
                frameLayout.setLayoutParams(re3Var3);
                frameLayout.setBackground(this.c.R0);
                return frameLayout;
            default:
                Drawable drawableB = gq3.b(this.c.getContext(), l9a.r);
                drawableB.setTint(rf0.d(km4.y0, this.b).f);
                return drawableB;
        }
    }

    public /* synthetic */ k7a(Context context, m7a m7aVar, int i) {
        this.a = i;
        this.b = context;
        this.c = m7aVar;
    }
}
