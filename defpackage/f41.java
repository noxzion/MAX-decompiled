package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.widget.FrameLayout;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class f41 extends FrameLayout {
    public final TextView a;
    public final t97 b;

    public f41(Context context) {
        super(context, null);
        this.b = ez3.O(3, new a01(7));
        setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        TextView textView = new TextView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, a24.X(28 * dh4.c().getDisplayMetrics().density));
        layoutParams.gravity = 17;
        textView.setLayoutParams(layoutParams);
        textView.setId(uob.call_event_icon);
        textView.setBackground(getBackgroundView());
        textView.setMaxLines(1);
        nte.o.b(textView, yq4.b);
        textView.setTextColor(-855638017);
        textView.setGravity(17);
        float f = 8;
        textView.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), textView.getPaddingTop(), a24.X(f * dh4.c().getDisplayMetrics().density), textView.getPaddingBottom());
        fja.d(textView);
        this.a = textView;
        addView(textView);
    }

    private final Drawable getBackgroundView() {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(getBgRadius(), null, null));
        shapeDrawable.getPaint().setColor(Color.parseColor("#CC393A40"));
        return shapeDrawable;
    }

    private final float[] getBgRadius() {
        return (float[]) this.b.getValue();
    }

    public final void setLabel(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
