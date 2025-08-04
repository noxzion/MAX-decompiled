package defpackage;

import android.content.Context;
import android.widget.ImageView;
import android.widget.LinearLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fb7 extends LinearLayout {
    public boolean a;
    public final t96 b;
    public final ImageView c;

    public fb7(Context context) {
        super(context, null);
        this.a = true;
        t96 t96Var = new t96(context);
        t96Var.setAnimConfig(new s96(0, 0L, 1500L, 0.0f, 16));
        this.b = t96Var;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        setOrientation(0);
        t96Var.setImageResource(hnb.max_image_logo);
        float f = 32;
        t96Var.setLayoutParams(new LinearLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f)));
        imageView.setImageResource(hnb.max_text_logo);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a24.X(58 * dh4.c().getDisplayMetrics().density), a24.X(f * dh4.c().getDisplayMetrics().density));
        layoutParams.setMarginStart(a24.X(10 * dh4.c().getDisplayMetrics().density));
        imageView.setLayoutParams(layoutParams);
        addView(t96Var);
        addView(imageView);
        setGravity(17);
        post(new eq6(3, this));
        urd.B(new z9(3, (Continuation) null, 18), this);
    }
}
