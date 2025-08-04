package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes2.dex */
public final class hy1 extends ViewGroup implements mhe {
    public final mz9 a;
    public final TextView b;
    public final ImageView c;

    public hy1(Context context) {
        super(context);
        mz9 mz9Var = new mz9(context);
        this.a = mz9Var;
        TextView textView = new TextView(context);
        nte.k.b(textView, yq4.b);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        this.b = textView;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        addView(mz9Var);
        addView(textView);
        addView(imageView);
        mz9Var.setAvatarShape(dz9.a);
        float f = 12;
        setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), getPaddingTop(), a24.X(f * dh4.c().getDisplayMetrics().density), getPaddingBottom());
        onThemeChanged(km4.y0.r(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft();
        int measuredHeight = getMeasuredHeight();
        mz9 mz9Var = this.a;
        n1g.D(mz9Var, paddingLeft, (measuredHeight - mz9Var.getMeasuredHeight()) / 2, 0, 12);
        TextView textView = this.b;
        n1g.D(textView, me4.c(12, dh4.c().getDisplayMetrics().density, mz9Var.getRight()), (getMeasuredHeight() - textView.getMeasuredHeight()) / 2, 0, 12);
        ImageView imageView = this.c;
        n1g.D(imageView, (getMeasuredWidth() - getPaddingRight()) - imageView.getMeasuredWidth(), (getMeasuredHeight() - imageView.getMeasuredHeight()) / 2, 0, 12);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView = this.b;
        if (tge.c(textView)) {
            setVerified(true);
        }
        float f = 40;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(a24.X(dh4.c().getDisplayMetrics().density * f), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(a24.X(f * dh4.c().getDisplayMetrics().density), 1073741824);
        mz9 mz9Var = this.a;
        mz9Var.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        int mode = View.MeasureSpec.getMode(i);
        int size = (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.getSize(i) : Integer.MAX_VALUE;
        ImageView imageView = this.c;
        float f2 = 20;
        imageView.measure(View.MeasureSpec.makeMeasureSpec(a24.X(dh4.c().getDisplayMetrics().density * f2), 1073741824), View.MeasureSpec.makeMeasureSpec(a24.X(f2 * dh4.c().getDisplayMetrics().density), 1073741824));
        int paddingLeft = (size - getPaddingLeft()) - mz9Var.getMeasuredWidth();
        float f3 = 12;
        int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec((me4.p(f3, dh4.c().getDisplayMetrics().density, me4.p(f3, dh4.c().getDisplayMetrics().density, paddingLeft)) - imageView.getMeasuredWidth()) - getPaddingRight(), Integer.MIN_VALUE);
        float f4 = 56;
        textView.measure(iMakeMeasureSpec3, View.MeasureSpec.makeMeasureSpec(a24.X(dh4.c().getDisplayMetrics().density * f4), Integer.MIN_VALUE));
        setMeasuredDimension(size, a24.X(f4 * dh4.c().getDisplayMetrics().density));
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.b.setTextColor(pdaVar.getText().e);
        this.c.setImageTintList(ColorStateList.valueOf(pdaVar.getIcon().h));
    }

    public final void setOnTrailClick(View.OnClickListener onClickListener) {
        a24.Z(this.c, 300L, new ub(onClickListener, 6, this));
    }

    public final void setTitle(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public final void setTrail(int i) {
        this.c.setImageResource(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setVerified(boolean r5) {
        /*
            r4 = this;
            android.widget.TextView r0 = r4.b
            float r1 = defpackage.tge.e(r0)
            int r1 = defpackage.xy6.C(r1)
            r2 = 0
            if (r5 == 0) goto L1a
            b1f r3 = defpackage.tge.a(r0)
            if (r3 == 0) goto L16
            int r3 = r3.a
            goto L17
        L16:
            r3 = r2
        L17:
            if (r3 != r1) goto L1a
            return
        L1a:
            if (r5 == 0) goto L36
            b1f r5 = defpackage.tge.a(r0)
            if (r5 == 0) goto L24
            int r2 = r5.a
        L24:
            if (r2 == r1) goto L36
            b1f r5 = new b1f
            android.content.Context r4 = r4.getContext()
            hd1 r2 = new hd1
            r3 = 3
            r2.<init>(r3)
            r5.<init>(r4, r1, r2)
            goto L37
        L36:
            r5 = 0
        L37:
            defpackage.tge.d(r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hy1.setVerified(boolean):void");
    }
}
