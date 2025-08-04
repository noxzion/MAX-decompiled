package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.BitSet;

/* loaded from: classes2.dex */
public final class c8a extends ViewGroup implements mhe {
    public final BitSet a;
    public final BitSet b;
    public final int c;
    public final int o;
    public final TextView w0;
    public final TextView x0;
    public final ImageView y0;

    public c8a(Context context) {
        super(context, null);
        BitSet bitSet = new BitSet(4);
        this.a = bitSet;
        BitSet bitSet2 = new BitSet(3);
        this.b = bitSet2;
        this.c = 1;
        this.o = 2;
        TextView textView = new TextView(context);
        textView.setText(d8.u(textView.getContext(), rhc.t0));
        nte.n.b(textView, yq4.b);
        s59 s59Var = km4.y0;
        s59Var.r(textView);
        textView.setTextColor(-16745729);
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        this.w0 = textView;
        TextView textView2 = new TextView(context);
        nte.l.b(textView2, yq4.b);
        textView2.setTextColor(s59Var.r(textView2).getText().e);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        fja.d(textView2);
        this.x0 = textView2;
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(gq3.b(imageView.getContext(), phc.w));
        imageView.setImageTintList(ColorStateList.valueOf(s59Var.r(imageView).getIcon().i));
        int iX = a24.X(6 * dh4.c().getDisplayMetrics().density);
        float f = 12;
        int iX2 = a24.X(dh4.c().getDisplayMetrics().density * f);
        int iX3 = a24.X(16 * dh4.c().getDisplayMetrics().density);
        int iX4 = a24.X(10 * dh4.c().getDisplayMetrics().density);
        imageView.setPadding(iX, iX4, iX2, iX4);
        imageView.setLayoutParams(new ViewGroup.MarginLayoutParams(iX2 + iX3 + iX, (iX4 * 2) + iX3));
        this.y0 = imageView;
        addView(textView);
        addView(textView2);
        addView(imageView);
        float f2 = 5;
        setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        bitSet.set(0, bitSet.size(), true);
        bitSet2.set(0, true);
        bitSet2.set(2, false);
        bitSet2.set(1, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingStart = getPaddingStart();
        TextView textView = this.w0;
        xy6.z(paddingStart, getPaddingTop(), textView.getMeasuredWidth() + paddingStart, textView.getMeasuredHeight() + getPaddingTop(), textView, this);
        if (this.b.get(this.c)) {
            int iC = me4.c(2, dh4.c().getDisplayMetrics().density, textView.getBottom());
            TextView textView2 = this.x0;
            xy6.z(paddingStart, iC, textView2.getMeasuredWidth() + paddingStart, textView2.getMeasuredHeight() + iC, textView2, this);
        }
        int measuredWidth = getMeasuredWidth();
        ImageView imageView = this.y0;
        int measuredWidth2 = measuredWidth - imageView.getMeasuredWidth();
        int measuredHeight = (getMeasuredHeight() / 2) - (imageView.getMeasuredHeight() / 2);
        xy6.z(measuredWidth2, measuredHeight, measuredWidth, imageView.getMeasuredHeight() + measuredHeight, imageView, this);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView = this.w0;
        BitSet bitSet = this.b;
        textView.setVisibility(bitSet.get(0) ? 0 : 8);
        TextView textView2 = this.x0;
        int i3 = this.c;
        textView2.setVisibility(bitSet.get(i3) ? 0 : 8);
        ImageView imageView = this.y0;
        int i4 = this.o;
        imageView.setVisibility(bitSet.get(i4) ? 0 : 8);
        int size = View.MeasureSpec.getSize(i);
        int iX = a24.X(52 * dh4.c().getDisplayMetrics().density);
        int iP = me4.p(12, dh4.c().getDisplayMetrics().density, me4.p(16, dh4.c().getDisplayMetrics().density, (size - getPaddingStart()) - getPaddingEnd()));
        if (bitSet.get(i4)) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(imageView.getLayoutParams().width, 1073741824), View.MeasureSpec.makeMeasureSpec(imageView.getLayoutParams().height, 1073741824));
        }
        if (bitSet.get(0)) {
            textView.measure(View.MeasureSpec.makeMeasureSpec(iP, Integer.MIN_VALUE), 0);
        }
        if (bitSet.get(i3)) {
            textView2.measure(View.MeasureSpec.makeMeasureSpec(iP, Integer.MIN_VALUE), 0);
        }
        BitSet bitSet2 = this.a;
        bitSet2.set(0, bitSet2.size(), false);
        setMeasuredDimension(size, iX);
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        TextView textView = this.w0;
        pdaVar.getText();
        textView.setTextColor(-16745729);
        this.x0.setTextColor(pdaVar.getText().e);
        this.y0.setImageTintList(ColorStateList.valueOf(pdaVar.getIcon().i));
        BitSet bitSet = this.a;
        bitSet.set(0, bitSet.size(), true);
        invalidate();
    }

    public final void setCloseBtnClickListener(View.OnClickListener onClickListener) {
        a24.Z(this.y0, 300L, onClickListener);
    }

    public final void setCloseButtonVisibility(boolean z) {
        BitSet bitSet = this.a;
        int i = this.o;
        bitSet.set(i, true);
        this.b.set(i, z);
        requestLayout();
    }

    public final void setOnPinnedMsgClickListener(View.OnClickListener onClickListener) {
        setOnClickListener(onClickListener);
    }

    public final void setSubtitle(CharSequence charSequence) {
        this.x0.setText(charSequence);
        BitSet bitSet = this.a;
        int i = this.c;
        bitSet.set(i, true);
        this.b.set(i, charSequence.length() > 0);
        requestLayout();
    }
}
