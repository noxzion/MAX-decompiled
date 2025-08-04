package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* loaded from: classes2.dex */
public final class avd extends LinearLayout {
    public final ImageView a;
    public final TextView b;
    public final TextView c;

    public avd(Context context) {
        super(context, null);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setOrientation(1);
        setGravity(17);
        int iX = a24.X(21 * dh4.c().getDisplayMetrics().density);
        ImageView imageView = new ImageView(context);
        int iX2 = a24.X(188 * dh4.c().getDisplayMetrics().density);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(iX2, iX2));
        addView(imageView);
        this.a = imageView;
        TextView textView = new TextView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = a24.X(16 * dh4.c().getDisplayMetrics().density);
        layoutParams.leftMargin = iX;
        layoutParams.rightMargin = iX;
        textView.setLayoutParams(layoutParams);
        textView.setGravity(17);
        nte.d.b(textView, yq4.b);
        urd.B(new ir5(3, null, 1), textView);
        addView(textView);
        this.b = textView;
        TextView textView2 = new TextView(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = a24.X(2 * dh4.c().getDisplayMetrics().density);
        layoutParams2.leftMargin = iX;
        layoutParams2.rightMargin = iX;
        textView2.setLayoutParams(layoutParams2);
        textView2.setGravity(17);
        nte.m.b(textView2, yq4.b);
        urd.B(new ir5(3, null, 2), textView2);
        addView(textView2);
        this.c = textView2;
    }

    public final void setIcon(int i) {
        this.a.setImageResource(i);
    }

    public final void setSubtitle(Integer num) {
        TextView textView = this.c;
        if (num == null) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(num.intValue());
        }
    }

    public final void setTitle(int i) {
        this.b.setText(i);
    }
}
