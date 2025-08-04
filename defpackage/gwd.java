package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public final class gwd extends ViewGroup implements mhe {
    public final TextView a;
    public final TextView b;
    public final OneMeButton c;
    public final int o;

    public gwd(Context context) {
        super(context, null);
        TextView textView = new TextView(context);
        textView.setId(gaa.e);
        nte.j.b(textView, yq4.b);
        s59 s59Var = km4.y0;
        textView.setTextColor(s59Var.r(textView).getText().e);
        this.a = textView;
        TextView textView2 = new TextView(context);
        textView2.setId(gaa.d);
        nte.o.b(textView2, yq4.b);
        textView2.setTextColor(s59Var.r(textView2).getText().h);
        this.b = textView2;
        OneMeButton oneMeButton = new OneMeButton(context, null);
        oneMeButton.setId(gaa.c);
        oneMeButton.setSize(v0a.a);
        oneMeButton.setMode(u0a.a);
        oneMeButton.setAppearance(s0a.c);
        oneMeButton.setVisibility(4);
        this.c = oneMeButton;
        this.o = a24.X(10 * dh4.c().getDisplayMetrics().density);
        addView(textView);
        addView(textView2);
        addView(oneMeButton);
    }

    public final OneMeButton getHeaderButton() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingStart = getPaddingStart();
        TextView textView = this.a;
        xy6.z(paddingStart, getPaddingTop(), textView.getMeasuredWidth() + paddingStart, textView.getMeasuredHeight() + getPaddingTop(), textView, this);
        TextView textView2 = this.b;
        xy6.z(paddingStart, textView.getBottom(), textView2.getMeasuredWidth() + paddingStart, textView2.getMeasuredHeight() + textView.getBottom(), textView2, this);
        int bottom = textView2.getBottom() / 2;
        OneMeButton oneMeButton = this.c;
        int measuredHeight = bottom - (oneMeButton.getMeasuredHeight() / 2);
        xy6.z(getMeasuredWidth() - (oneMeButton.getMeasuredWidth() + getPaddingEnd()), measuredHeight, getMeasuredWidth() - getPaddingEnd(), oneMeButton.getMeasuredHeight() + measuredHeight, this.c, this);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
        OneMeButton oneMeButton = this.c;
        oneMeButton.measure(iMakeMeasureSpec, i2);
        int measuredWidth = size - (oneMeButton.getMeasuredWidth() + this.o);
        TextView textView = this.a;
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), i2);
        TextView textView2 = this.b;
        textView2.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), i2);
        setMeasuredDimension(size, textView2.getMeasuredHeight() + textView.getMeasuredHeight());
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        TextView textView = this.a;
        s59 s59Var = km4.y0;
        textView.setTextColor(s59Var.r(this).getText().e);
        this.b.setTextColor(s59Var.r(this).getText().h);
        this.c.e();
    }
}
