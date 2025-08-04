package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class cw6 extends ViewGroup implements lya {
    public final t97 A0;
    public final t97 B0;
    public final ImageView C0;
    public final t97 D0;
    public final t97 E0;
    public final hcd F0;
    public final s0c G0;
    public final int a;
    public final int b;
    public final int c;
    public final int o;
    public final int w0;
    public final int x0;
    public final TextView y0;
    public final TextView z0;

    public cw6(final Context context) {
        super(context);
        this.a = a24.X(9 * dh4.c().getDisplayMetrics().density);
        this.b = a24.X(2 * dh4.c().getDisplayMetrics().density);
        this.c = a24.X(4 * dh4.c().getDisplayMetrics().density);
        this.o = a24.X(40 * dh4.c().getDisplayMetrics().density);
        float f = 8;
        this.w0 = a24.X(dh4.c().getDisplayMetrics().density * f);
        this.x0 = a24.X(1 * dh4.c().getDisplayMetrics().density);
        TextView textView = new TextView(context);
        textView.setId(a2a.a);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
        textView.setGravity(1);
        textView.setLayoutParams(layoutParams);
        nte.p.b(textView, yq4.b);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-855638017);
        this.y0 = textView;
        TextView textView2 = new TextView(context);
        textView2.setId(a2a.b);
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
        textView2.setGravity(1);
        textView2.setLayoutParams(layoutParams2);
        nte.D.b(textView2, yq4.b);
        textView2.setTextColor(-855638017);
        this.z0 = textView2;
        final int i = 0;
        this.A0 = ez3.O(3, new s16() { // from class: aw6
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        mya myaVar = new mya(context);
                        myaVar.setListener(this);
                        return myaVar;
                    default:
                        ImageView imageView = new ImageView(context);
                        Drawable drawableB = gq3.b(imageView.getContext(), phc.b2);
                        js.D(drawableB, -855638017);
                        imageView.setImageDrawable(drawableB);
                        imageView.setBackground(new RippleDrawable(ColorStateList.valueOf(qda.f.a.f), null, null));
                        int iX = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        imageView.setPadding(iX, iX, iX, iX);
                        a24.Z(imageView, 300L, new bw6(this, 1));
                        return imageView;
                }
            }
        });
        final int i2 = 1;
        this.B0 = ez3.O(3, new s16() { // from class: aw6
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        mya myaVar = new mya(context);
                        myaVar.setListener(this);
                        return myaVar;
                    default:
                        ImageView imageView = new ImageView(context);
                        Drawable drawableB = gq3.b(imageView.getContext(), phc.b2);
                        js.D(drawableB, -855638017);
                        imageView.setImageDrawable(drawableB);
                        imageView.setBackground(new RippleDrawable(ColorStateList.valueOf(qda.f.a.f), null, null));
                        int iX = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        imageView.setPadding(iX, iX, iX, iX);
                        a24.Z(imageView, 300L, new bw6(this, 1));
                        return imageView;
                }
            }
        });
        ImageView imageView = new ImageView(context);
        Drawable drawableB = gq3.b(imageView.getContext(), l9a.i);
        js.D(drawableB, -855638017);
        imageView.setImageDrawable(drawableB);
        imageView.setBackground(new RippleDrawable(ColorStateList.valueOf(qda.f.a.f), null, null));
        int iX = a24.X(f * dh4.c().getDisplayMetrics().density);
        imageView.setPadding(iX, iX, iX, iX);
        a24.Z(imageView, 300L, new bw6(this, 0));
        this.C0 = imageView;
        this.D0 = ez3.O(3, new cc3(context, 11));
        this.E0 = ez3.O(3, new cc3(context, 12));
        hcd hcdVarB = icd.b(0, Integer.MAX_VALUE, 0, 5);
        this.F0 = hcdVarB;
        this.G0 = new s0c(hcdVarB);
        addView(textView);
        addView(textView2);
        addView(imageView);
    }

    public final void a(yf2 yf2Var) {
        t97 t97Var = this.A0;
        ek8.d(this, (View) t97Var.getValue(), -1);
        ((View) t97Var.getValue()).setVisibility(0);
        t97 t97Var2 = this.B0;
        ek8.d(this, (View) t97Var2.getValue(), -1);
        ((View) t97Var2.getValue()).setVisibility(0);
        ((mya) t97Var.getValue()).a(yf2Var.d);
    }

    public final void b(boolean z) {
        Drawable drawableB;
        t97 t97Var = this.B0;
        if (t97Var.a()) {
            ImageView imageView = (ImageView) t97Var.getValue();
            if (z) {
                drawableB = gq3.b(imageView.getContext(), phc.a2);
                js.D(drawableB, -855638017);
            } else {
                drawableB = gq3.b(imageView.getContext(), phc.b2);
                js.D(drawableB, -855638017);
            }
            imageView.setImageDrawable(drawableB);
        }
    }

    public final void c(long j, long j2, long j3) {
        mya myaVar = (mya) this.A0.getValue();
        myaVar.o.setText(d8.a(j3));
        myaVar.c.setText(d8.a(j));
        mza mzaVar = myaVar.w0;
        mzaVar.setMax((int) j3);
        mzaVar.setSecondaryProgress((int) j2);
        mzaVar.setProgress((int) j);
    }

    public final dcd getEvents() {
        return this.G0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingTop = getPaddingTop();
        t97 t97Var = this.D0;
        boolean zL = ek8.L(t97Var);
        int i5 = this.w0;
        if (zL) {
            n1g.D((View) t97Var.getValue(), 0, paddingTop, 0, 12);
            int measuredHeight = ((TextView) t97Var.getValue()).getMeasuredHeight() + i5 + paddingTop;
            t97 t97Var2 = this.E0;
            n1g.D((View) t97Var2.getValue(), 0, ((TextView) t97Var.getValue()).getBottom() + i5, 0, 12);
            paddingTop = ((View) t97Var2.getValue()).getMeasuredHeight() + measuredHeight;
        }
        t97 t97Var3 = this.A0;
        if (ek8.L(t97Var3) && ((mya) t97Var3.getValue()).getParent() != null) {
            if (!ek8.L(t97Var)) {
                i5 = 0;
            }
            int i6 = paddingTop + i5;
            n1g.D((View) t97Var3.getValue(), 0, i6, 0, 12);
            paddingTop = i6 + ((mya) t97Var3.getValue()).getMeasuredHeight();
        }
        int measuredWidth = getMeasuredWidth() / 2;
        TextView textView = this.y0;
        int measuredWidth2 = measuredWidth - (textView.getMeasuredWidth() / 2);
        int i7 = paddingTop + this.a;
        n1g.D(textView, measuredWidth2, i7, 0, 12);
        int measuredWidth3 = getMeasuredWidth() / 2;
        TextView textView2 = this.z0;
        n1g.D(textView2, measuredWidth3 - (textView2.getMeasuredWidth() / 2), textView.getMeasuredHeight() + this.b + i7, 0, 12);
        t97 t97Var4 = this.B0;
        boolean zL2 = ek8.L(t97Var4);
        ImageView imageView = this.C0;
        int i8 = this.c;
        if (zL2) {
            n1g.D((View) t97Var4.getValue(), i8, ((textView2.getBottom() + textView.getTop()) / 2) - (imageView.getMeasuredHeight() / 2), 0, 12);
        }
        if (imageView.getVisibility() == 0) {
            n1g.D(imageView, (getMeasuredWidth() - i8) - imageView.getMeasuredWidth(), ((textView2.getBottom() + textView.getTop()) / 2) - (imageView.getMeasuredHeight() / 2), 0, 12);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        int measuredWidth;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE);
        t97 t97Var = this.D0;
        boolean zL = ek8.L(t97Var);
        int i3 = this.w0;
        if (zL) {
            ((TextView) t97Var.getValue()).measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            t97 t97Var2 = this.E0;
            ((View) t97Var2.getValue()).measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(this.x0, 1073741824));
            measuredHeight = ((View) t97Var2.getValue()).getMeasuredHeight() + ((TextView) t97Var.getValue()).getMeasuredHeight() + i3;
        } else {
            measuredHeight = 0;
        }
        t97 t97Var3 = this.A0;
        if (ek8.L(t97Var3) && ((mya) t97Var3.getValue()).getParent() != null) {
            ((mya) t97Var3.getValue()).measure(i, i2);
            int measuredHeight2 = ((mya) t97Var3.getValue()).getMeasuredHeight();
            if (!ek8.L(t97Var)) {
                i3 = 0;
            }
            measuredHeight += measuredHeight2 + i3;
        }
        int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(this.o, 1073741824);
        t97 t97Var4 = this.B0;
        boolean zL2 = ek8.L(t97Var4);
        int i4 = this.c;
        if (zL2) {
            ((ImageView) t97Var4.getValue()).measure(iMakeMeasureSpec3, iMakeMeasureSpec3);
            measuredWidth = size - (((ImageView) t97Var4.getValue()).getMeasuredWidth() + i4);
        } else {
            measuredWidth = size;
        }
        ImageView imageView = this.C0;
        if (imageView.getVisibility() == 0) {
            imageView.measure(iMakeMeasureSpec3, iMakeMeasureSpec3);
            measuredWidth -= imageView.getMeasuredWidth() + i4;
        }
        TextView textView = this.y0;
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), iMakeMeasureSpec2);
        int measuredHeight3 = textView.getMeasuredHeight() + this.a + measuredHeight;
        TextView textView2 = this.z0;
        textView2.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        setMeasuredDimension(size, getPaddingBottom() + getPaddingTop() + textView2.getMeasuredHeight() + this.b + measuredHeight3);
    }
}
