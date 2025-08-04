package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class rv3 extends chd {
    public static final int L0 = View.generateViewId();
    public static final int M0 = View.generateViewId();
    public final ImageView J0;
    public final TextView K0;

    public rv3(ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, a24.X(56 * dh4.c().getDisplayMetrics().density)));
        float f = 18;
        float f2 = 12;
        linearLayout.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        View imageView = new ImageView(context);
        int i = L0;
        imageView.setId(i);
        float f3 = 24;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density));
        layoutParams.setMarginEnd(a24.X(f * dh4.c().getDisplayMetrics().density));
        imageView.setLayoutParams(layoutParams);
        linearLayout.setGravity(16);
        linearLayout.addView(imageView);
        TextView textView = new TextView(context);
        int i2 = M0;
        textView.setId(i2);
        nte.i.b(textView, yq4.b);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.gravity = 19;
        textView.setLayoutParams(layoutParams2);
        linearLayout.addView(textView);
        urd.B(new od1(imageView, textView, (Continuation) null, 2), linearLayout);
        super(linearLayout);
        this.J0 = (ImageView) linearLayout.findViewById(i);
        this.K0 = (TextView) linearLayout.findViewById(i2);
    }

    @Override // defpackage.chd
    public final void D() {
        ((LinearLayout) this.a).setOnClickListener(null);
    }

    @Override // defpackage.chd
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void A(qv3 qv3Var) {
        this.J0.setImageResource(qv3Var.b);
        TextView textView = this.K0;
        textView.setText(qv3Var.c.a(textView.getContext()));
        ((LinearLayout) this.a).setOnClickListener(null);
    }
}
