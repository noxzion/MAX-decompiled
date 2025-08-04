package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class mya extends ViewGroup {
    public lya A0;
    public final int a;
    public final int b;
    public final TextView c;
    public final TextView o;
    public final mza w0;
    public final f4f x0;
    public vy5 y0;
    public boolean z0;

    public mya(Context context) {
        super(context);
        float f = 12;
        this.a = a24.X(dh4.c().getDisplayMetrics().density * f);
        float f2 = 4;
        this.b = a24.X(dh4.c().getDisplayMetrics().density * f2);
        TextView textView = new TextView(context);
        textView.setTextColor(-855638017);
        nge ngeVar = nte.D;
        ngeVar.b(textView, yq4.b);
        this.c = textView;
        TextView textView2 = new TextView(context);
        textView2.setTextColor(-855638017);
        ngeVar.b(textView2, yq4.b);
        this.o = textView2;
        mza mzaVar = new mza(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(n1g.c0(-855638017, 0.8f));
        gradientDrawable.setSize(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f * dh4.c().getDisplayMetrics().density));
        gradientDrawable.setCornerRadius(dh4.c().getDisplayMetrics().density * 100.0f);
        mzaVar.setThumb(gradientDrawable);
        float f3 = 2;
        mzaVar.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f3), mzaVar.getPaddingTop(), a24.X(dh4.c().getDisplayMetrics().density * f3), mzaVar.getPaddingBottom());
        mzaVar.setProgressBackgroundTintList(ColorStateList.valueOf(1207959551));
        mzaVar.setProgressTintList(ColorStateList.valueOf(qda.c.a.f));
        mzaVar.setSecondaryProgressTintList(ColorStateList.valueOf(1895825407));
        this.w0 = mzaVar;
        f4f f4fVar = new f4f(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        f4fVar.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
        f4fVar.a = imageView;
        ProgressBar progressBar = new ProgressBar(context);
        progressBar.setIndeterminate(true);
        float f4 = 20;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f4), a24.X(f4 * dh4.c().getDisplayMetrics().density));
        layoutParams.gravity = 17;
        f4fVar.addView(progressBar, layoutParams);
        f4fVar.c = progressBar;
        TextView textView3 = new TextView(context);
        textView3.setTextColor(-855638017);
        nte.v.b(textView3, yq4.b);
        textView3.setGravity(17);
        float f5 = 6;
        textView3.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f5), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f5 * dh4.c().getDisplayMetrics().density), a24.X(f3 * dh4.c().getDisplayMetrics().density));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 81;
        layoutParams2.bottomMargin = a24.X(f2 * dh4.c().getDisplayMetrics().density);
        f4fVar.addView(textView3, layoutParams2);
        f4fVar.b = textView3;
        f4fVar.setElevation(dh4.c().getDisplayMetrics().density * 4.0f);
        float f6 = dh4.c().getDisplayMetrics().density * 14.0f;
        View view = new View(f4fVar.getContext());
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setStroke(a24.X(1 * dh4.c().getDisplayMetrics().density), -855638017);
        gradientDrawable2.setCornerRadius(f6);
        view.setBackground(gradientDrawable2);
        f4fVar.addView(view, new FrameLayout.LayoutParams(-1, -1));
        f4fVar.setOutlineProvider(new eu3(f6));
        this.x0 = f4fVar;
        setClipChildren(false);
        setClipToPadding(false);
        addView(textView);
        addView(textView2);
        addView(mzaVar);
        addView(f4fVar);
        mzaVar.setOnSeekBarChangeListener(new ib8(this, 1));
    }

    public final void a(xf2 xf2Var) {
        Bitmap bitmap;
        f4f f4fVar = this.x0;
        boolean z = xf2Var.c;
        boolean z2 = xf2Var.b;
        vy5 vy5Var = xf2Var.a;
        if ((vy5Var == null && !z2) || !z) {
            f4fVar.setVisibility(8);
            this.z0 = z;
            return;
        }
        this.y0 = vy5Var;
        this.z0 = true;
        f4fVar.c.setVisibility(z2 ? 0 : 8);
        vy5 vy5Var2 = this.y0;
        if (vy5Var2 != null && (bitmap = vy5Var2.a) != null && !bitmap.isRecycled()) {
            vy5 vy5Var3 = this.y0;
            f4fVar.a.setImageBitmap(vy5Var3 != null ? vy5Var3.a : null);
        }
        f4fVar.setVisibility(0);
    }

    public final lya getListener() {
        return this.A0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        f4f f4fVar = this.x0;
        int visibility = f4fVar.getVisibility();
        int i5 = this.b;
        int i6 = this.a;
        if (visibility == 0) {
            n1g.D(f4fVar, i6, i5 - f4fVar.getMeasuredHeight(), i5, 4);
        }
        TextView textView = this.c;
        n1g.D(textView, i6, i5, 0, 12);
        TextView textView2 = this.o;
        n1g.D(textView2, (getMeasuredWidth() - i6) - textView2.getMeasuredWidth(), i5, 0, 12);
        int measuredHeight = textView.getMeasuredHeight();
        n1g.D(this.w0, i6, measuredHeight + i5 + i5, 0, 12);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        TextView textView = this.c;
        textView.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        this.o.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - (this.a * 2), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE);
        mza mzaVar = this.w0;
        mzaVar.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        int measuredHeight = mzaVar.getMeasuredHeight() + textView.getMeasuredHeight() + (this.b * 2);
        vy5 vy5Var = this.y0;
        int i3 = vy5Var != null ? vy5Var.b : 0;
        int i4 = vy5Var != null ? vy5Var.c : 0;
        if (i3 != 0 && i4 != 0) {
            f4f f4fVar = this.x0;
            if (f4fVar.getVisibility() == 0) {
                f4fVar.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
            }
        }
        setMeasuredDimension(size, measuredHeight);
    }

    public final void setListener(lya lyaVar) {
        this.A0 = lyaVar;
    }
}
