package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class in1 extends LinearLayout {
    public final t97 a;

    public in1(Context context) {
        super(context, null);
        this.a = ez3.O(3, new b5(context, 25));
        kjd.J(this, dh4.c().getDisplayMetrics().density * 20.0f);
        setOrientation(1);
        setBackground(getAnimatedBackground());
        ImageView imageView = new ImageView(context);
        float f = 48;
        imageView.setLayoutParams(new LinearLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
        setGravity(17);
        imageView.setImageTintList(ColorStateList.valueOf(-1));
        imageView.setImageResource(n1a.x0);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        textView.setGravity(17);
        nte.c.b(textView, yq4.b);
        textView.setTextColor(-855638017);
        textView.setText(r1a.W);
        int iX = a24.X(12 * dh4.c().getDisplayMetrics().density);
        textView.setPadding(iX, iX, iX, iX);
        addView(imageView);
        addView(textView);
    }

    private final jdd getAnimatedBackground() {
        return (jdd) this.a.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jdd background = getBackground();
        if (background != null) {
            background.onThemeChanged(qda.a);
        }
        jdd background2 = getBackground();
        if (background2 != null) {
            background2.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jdd background = getBackground();
        if (background != null) {
            background.stop();
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        jdd background;
        super.onLayout(z, i, i2, i3, i4);
        if (z && (background = getBackground()) != null) {
            background.a((i3 - i) / 2);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable)) {
            return true;
        }
        jdd background = getBackground();
        return background != null && background.b(drawable);
    }

    @Override // android.view.View
    public jdd getBackground() {
        Drawable background = super.getBackground();
        if (background instanceof jdd) {
            return (jdd) background;
        }
        return null;
    }
}
