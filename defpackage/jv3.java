package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* loaded from: classes2.dex */
public final class jv3 extends LinearLayout implements mhe {
    public final ImageView a;
    public final TextView b;
    public final TextView c;

    public jv3(Context context) {
        super(context, null);
        ImageView imageView = new ImageView(context);
        float f = 40;
        imageView.setLayoutParams(new LinearLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.a = imageView;
        TextView textView = new TextView(context);
        nte.i.b(textView, yq4.b);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, a24.X(12 * dh4.c().getDisplayMetrics().density), 0);
        layoutParams.weight = 1.0f;
        textView.setLayoutParams(layoutParams);
        this.b = textView;
        TextView textView2 = new TextView(context);
        nte.l.b(textView2, yq4.b);
        this.c = textView2;
        setMinimumHeight(a24.X(56 * dh4.c().getDisplayMetrics().density));
        setOrientation(0);
        setGravity(16);
        setOutlineProvider(new eu3(16.0f));
        setClipToOutline(true);
        addView(imageView);
        addView(textView);
        addView(textView2);
        onThemeChanged(km4.y0.r(this));
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.b.setTextColor(pdaVar.getText().e);
        this.c.setTextColor(pdaVar.getText().f);
    }

    public final void setCountryInfo(v3a v3aVar) {
        Integer num = v3aVar.o;
        if (num != null) {
            int iIntValue = num.intValue();
            ImageView imageView = this.a;
            imageView.setImageResource(iIntValue);
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(0, 0, a24.X(12 * dh4.c().getDisplayMetrics().density), 0);
            imageView.setLayoutParams(marginLayoutParams);
        }
        this.b.setText(getContext().getString(v3aVar.c));
        this.c.setText("+" + v3aVar.b);
    }
}
