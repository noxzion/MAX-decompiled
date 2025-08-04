package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import one.me.sdk.uikit.common.views.OneMeDraweeView;

/* loaded from: classes2.dex */
public final class flb extends ViewGroup implements mhe {
    public final int A0;
    public final int B0;
    public final TextView a;
    public final dw9 b;
    public final OneMeDraweeView c;
    public final t97 o;
    public final t97 w0;
    public final Paint x0;
    public final t97 y0;
    public final t97 z0;

    public flb(Context context) {
        super(context);
        TextView textView = new TextView(context);
        nte.s.b(textView, yq4.b);
        s59 s59Var = km4.y0;
        textView.setTextColor(s59Var.r(textView).getText().f);
        textView.setSingleLine();
        textView.setFallbackLineSpacing(false);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setFocusable(0);
        this.a = textView;
        dw9 dw9Var = new dw9(context);
        nte.l.b(dw9Var, yq4.b);
        dw9Var.setTextColor(s59Var.r(dw9Var).getText().g);
        dw9Var.setSingleLine();
        dw9Var.setFallbackLineSpacing(false);
        dw9Var.setEllipsize(truncateAt);
        dw9Var.setFocusable(0);
        fja.d(dw9Var);
        dw9Var.setVisibility(8);
        this.b = dw9Var;
        OneMeDraweeView oneMeDraweeView = new OneMeDraweeView(context);
        oneMeDraweeView.setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 4.0f));
        oneMeDraweeView.setVisibility(8);
        this.c = oneMeDraweeView;
        this.o = ez3.O(3, new u5b(3, this));
        this.w0 = ez3.O(3, new t2a(context, 16));
        Paint paint = new Paint();
        paint.setStrokeCap(Paint.Cap.ROUND);
        s59Var.r(this);
        paint.setColor(-16745729);
        this.x0 = paint;
        this.y0 = ez3.O(3, new t2a(context, 17));
        this.z0 = ez3.O(3, new t2a(context, 18));
        this.A0 = a24.X(8 * dh4.c().getDisplayMetrics().density);
        float f = 4;
        this.B0 = a24.X(dh4.c().getDisplayMetrics().density * f);
        float f2 = 6;
        setPadding(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f2 * dh4.c().getDisplayMetrics().density), a24.X(f * dh4.c().getDisplayMetrics().density));
        addView(textView);
        addView(dw9Var);
        addView(oneMeDraweeView);
        onThemeChanged(s59Var.r(this));
    }

    private final void setCounter(int i) {
        t97 t97Var = this.w0;
        t3a t3aVar = (t3a) t97Var.getValue();
        t3aVar.setVisibility(0);
        t3aVar.g(i, false);
        ek8.d(this, (View) t97Var.getValue(), null);
        requestLayout();
        invalidate();
    }

    public final void a(String str, Integer num) {
        OneMeDraweeView oneMeDraweeView = this.c;
        oneMeDraweeView.setVisibility((str != null && !h0e.c0(str)) || num != null ? 0 : 8);
        oneMeDraweeView.o(str != null ? tr6.b(str) : null, null);
        if ((str != null && !h0e.c0(str)) || num == null) {
            ((y66) oneMeDraweeView.getHierarchy()).i(null, 1);
            oneMeDraweeView.setPadding(0, 0, 0, 0);
            return;
        }
        y66 y66Var = (y66) oneMeDraweeView.getHierarchy();
        Context context = oneMeDraweeView.getContext();
        int iIntValue = num.intValue();
        s59 s59Var = km4.y0;
        y66Var.i(js.q(iIntValue, s59Var.r(oneMeDraweeView).getIcon().h, context), 1);
        int iX = a24.X(8 * dh4.c().getDisplayMetrics().density);
        oneMeDraweeView.setPadding(iX, iX, iX, iX);
        oneMeDraweeView.setBackgroundColor(s59Var.r(oneMeDraweeView).b().a.g);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float strokeWidth;
        float f;
        float measuredWidth;
        float strokeWidth2;
        float f2;
        boolean zW = xy6.w(this);
        t97 t97Var = this.y0;
        Paint paint = this.x0;
        if (zW) {
            if (ek8.L(t97Var)) {
                f2 = 2;
                measuredWidth = me4.p(f2, dh4.c().getDisplayMetrics().density, (getMeasuredWidth() - getPaddingEnd()) - ek8.D(t97Var));
                strokeWidth2 = paint.getStrokeWidth();
            } else {
                measuredWidth = getMeasuredWidth() - getPaddingEnd();
                strokeWidth2 = paint.getStrokeWidth();
                f2 = 2;
            }
            f = measuredWidth - (strokeWidth2 / f2);
        } else {
            if (ek8.L(t97Var)) {
                int iD = ek8.D(t97Var) + getPaddingStart();
                strokeWidth = (paint.getStrokeWidth() / 2) + me4.c(r0, dh4.c().getDisplayMetrics().density, iD);
            } else {
                strokeWidth = (paint.getStrokeWidth() / 2) + getPaddingStart();
            }
            f = strokeWidth;
        }
        canvas.drawLine(f, getPaddingTop(), f, getMeasuredHeight() - getPaddingBottom(), paint);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        t97 t97Var = this.w0;
        if (t97Var.a() && view == t97Var.getValue() && this.c.getVisibility() != 0) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final TextView getTitleView() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingStart = getPaddingStart();
        t97 t97Var = this.y0;
        if (ek8.L(t97Var)) {
            ImageView imageView = (ImageView) t97Var.getValue();
            n1g.C(imageView, paddingStart, (getMeasuredHeight() / 2) - (imageView.getMeasuredHeight() / 2), imageView.getMeasuredWidth() + paddingStart, (imageView.getMeasuredHeight() / 2) + (getMeasuredHeight() / 2));
            paddingStart = rf0.b(2, dh4.c().getDisplayMetrics().density, imageView.getMeasuredWidth(), paddingStart);
        }
        int iX = a24.X(this.x0.getStrokeWidth());
        int i5 = this.A0;
        int measuredWidth = iX + i5 + paddingStart;
        OneMeDraweeView oneMeDraweeView = this.c;
        if (oneMeDraweeView.getVisibility() == 0) {
            n1g.C(oneMeDraweeView, measuredWidth, (getMeasuredHeight() / 2) - (oneMeDraweeView.getMeasuredHeight() / 2), oneMeDraweeView.getMeasuredWidth() + measuredWidth, (oneMeDraweeView.getMeasuredHeight() / 2) + (getMeasuredHeight() / 2));
            measuredWidth += oneMeDraweeView.getMeasuredWidth() + i5;
            t97 t97Var2 = this.w0;
            if (t97Var2.a()) {
                t3a t3aVar = (t3a) t97Var2.getValue();
                float f = 2;
                n1g.C(t3aVar, me4.p(f, dh4.c().getDisplayMetrics().density, oneMeDraweeView.getLeft()), me4.c(f, dh4.c().getDisplayMetrics().density, oneMeDraweeView.getBottom()) - t3aVar.getMeasuredHeight(), t3aVar.getMeasuredWidth() + me4.p(f, dh4.c().getDisplayMetrics().density, oneMeDraweeView.getLeft()), me4.c(f, dh4.c().getDisplayMetrics().density, oneMeDraweeView.getBottom()));
            }
        }
        dw9 dw9Var = this.b;
        int visibility = dw9Var.getVisibility();
        TextView textView = this.a;
        if (visibility == 0) {
            float f2 = 4;
            n1g.D(textView, measuredWidth, me4.c(f2, dh4.c().getDisplayMetrics().density, getPaddingTop()), 0, 12);
            int iP = me4.p(f2, dh4.c().getDisplayMetrics().density, getMeasuredHeight() - getPaddingBottom());
            n1g.C(dw9Var, measuredWidth, iP - dw9Var.getMeasuredHeight(), dw9Var.getMeasuredWidth() + measuredWidth, iP);
        } else {
            n1g.C(textView, measuredWidth, (getMeasuredHeight() / 2) - (textView.getMeasuredHeight() / 2), textView.getMeasuredWidth() + measuredWidth, (textView.getMeasuredHeight() / 2) + (getMeasuredHeight() / 2));
        }
        t97 t97Var3 = this.z0;
        if (ek8.L(t97Var3)) {
            ImageView imageView2 = (ImageView) t97Var3.getValue();
            int iP2 = me4.p(36, dh4.c().getDisplayMetrics().density, getMeasuredWidth() - getPaddingEnd());
            n1g.C(imageView2, iP2, (getMeasuredHeight() / 2) - (imageView2.getMeasuredHeight() / 2), imageView2.getMeasuredWidth() + iP2, (imageView2.getMeasuredHeight() / 2) + (getMeasuredHeight() / 2));
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        Paint paint = this.x0;
        paint.setStrokeWidth(dh4.c().getDisplayMetrics().density * 2.0f);
        int size = View.MeasureSpec.getMode(i) == 0 ? getContext().getResources().getDisplayMetrics().widthPixels : View.MeasureSpec.getSize(i);
        int iX = a24.X(paint.getStrokeWidth()) + getPaddingStart();
        int i3 = this.A0;
        int paddingEnd = getPaddingEnd() + iX + i3;
        t97 t97Var = this.y0;
        if (ek8.L(t97Var)) {
            int iX2 = a24.X(40 * dh4.c().getDisplayMetrics().density);
            ((ImageView) t97Var.getValue()).measure(View.MeasureSpec.makeMeasureSpec(iX2, 1073741824), View.MeasureSpec.makeMeasureSpec(iX2, 1073741824));
            paddingEnd = rf0.b(2, dh4.c().getDisplayMetrics().density, ((ImageView) t97Var.getValue()).getMeasuredWidth(), paddingEnd);
        }
        OneMeDraweeView oneMeDraweeView = this.c;
        if (oneMeDraweeView.getVisibility() == 0) {
            int iX3 = a24.X(40 * dh4.c().getDisplayMetrics().density);
            oneMeDraweeView.measure(View.MeasureSpec.makeMeasureSpec(iX3, 1073741824), View.MeasureSpec.makeMeasureSpec(iX3, 1073741824));
            paddingEnd += oneMeDraweeView.getMeasuredWidth() + i3;
            t97 t97Var2 = this.w0;
            if (t97Var2.a()) {
                ((t3a) t97Var2.getValue()).measure(0, 0);
            }
        }
        t97 t97Var3 = this.z0;
        if (ek8.L(t97Var3)) {
            int iX4 = a24.X(36 * dh4.c().getDisplayMetrics().density);
            ((ImageView) t97Var3.getValue()).measure(View.MeasureSpec.makeMeasureSpec(iX4, 1073741824), View.MeasureSpec.makeMeasureSpec(iX4, 1073741824));
            paddingEnd = rf0.b(6, dh4.c().getDisplayMetrics().density, ((ImageView) t97Var3.getValue()).getMeasuredWidth(), paddingEnd);
        }
        int i4 = size - paddingEnd;
        if (i4 < 0) {
            i4 = 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE);
        TextView textView = this.a;
        textView.measure(iMakeMeasureSpec, 0);
        int measuredHeight = textView.getMeasuredHeight() + getPaddingTop() + getPaddingBottom();
        int i5 = this.B0;
        int measuredHeight2 = (i5 * 2) + measuredHeight;
        dw9 dw9Var = this.b;
        if (dw9Var.getVisibility() == 0) {
            dw9Var.measure(iMakeMeasureSpec, 0);
            measuredHeight2 += dw9Var.getMeasuredHeight() + i5;
        }
        if (oneMeDraweeView.getVisibility() == 0) {
            setMeasuredDimension(size, getPaddingBottom() + getPaddingTop() + (a24.X(2 * dh4.c().getDisplayMetrics().density) * 2) + oneMeDraweeView.getMeasuredHeight());
        } else {
            setMeasuredDimension(size, measuredHeight2);
        }
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.a.setTextColor(pdaVar.getText().f);
        this.b.setTextColor(pdaVar.getText().g);
        this.x0.setColor(-16745729);
        t97 t97Var = this.w0;
        if (t97Var.a()) {
            ((t3a) t97Var.getValue()).f(pdaVar);
        }
        t97 t97Var2 = this.y0;
        if (t97Var2.a()) {
            ((ImageView) t97Var2.getValue()).setImageTintList(ColorStateList.valueOf(-16745729));
        }
        t97 t97Var3 = this.z0;
        if (t97Var3.a()) {
            ((ImageView) t97Var3.getValue()).setImageTintList(ColorStateList.valueOf(pdaVar.getIcon().h));
        }
        OneMeDraweeView oneMeDraweeView = this.c;
        boolean z = ((y66) oneMeDraweeView.getHierarchy()).e.a(1) != null;
        s59 s59Var = km4.y0;
        if (z) {
            oneMeDraweeView.setBackgroundColor(s59Var.r(this).b().a.g);
        }
        t97 t97Var4 = this.o;
        if (!t97Var4.a() || ((LayerDrawable) t97Var4.getValue()).getNumberOfLayers() <= 1) {
            return;
        }
        LayerDrawable layerDrawable = (LayerDrawable) t97Var4.getValue();
        nd0 nd0VarB = s59Var.r(this).b();
        Drawable drawable = layerDrawable.getDrawable(0);
        js.D(drawable, nd0VarB.d);
        layerDrawable.setDrawable(0, drawable);
        LayerDrawable layerDrawable2 = (LayerDrawable) t97Var4.getValue();
        yn6 icon = s59Var.r(this).getIcon();
        Drawable drawable2 = layerDrawable2.getDrawable(1);
        js.D(drawable2, icon.b);
        layerDrawable2.setDrawable(1, drawable2);
    }

    public final void setBody(CharSequence charSequence) {
        dw9 dw9Var = this.b;
        if (charSequence == null || h0e.c0(charSequence)) {
            dw9Var.setVisibility(8);
            return;
        }
        dw9Var.setVisibility(0);
        dw9Var.setText(charSequence);
        requestLayout();
        invalidate();
    }

    public final void setDrawOverlay(boolean z) {
        OneMeDraweeView oneMeDraweeView = this.c;
        if (z) {
            ((y66) oneMeDraweeView.getHierarchy()).k((Drawable) this.o.getValue());
        } else {
            ((y66) oneMeDraweeView.getHierarchy()).k(null);
        }
    }

    public final void setEndIconClickListener(View.OnClickListener onClickListener) {
        t97 t97Var = this.z0;
        if (t97Var.a()) {
            a24.Z((ImageView) t97Var.getValue(), 300L, onClickListener);
        }
    }

    public final void setEndIconDrawable(Drawable drawable) {
        t97 t97Var = this.z0;
        if (drawable != null) {
            ImageView imageView = (ImageView) t97Var.getValue();
            imageView.setImageDrawable(drawable);
            imageView.setVisibility(0);
            ek8.d(this, (View) t97Var.getValue(), -1);
        } else if (t97Var.a()) {
            ImageView imageView2 = (ImageView) t97Var.getValue();
            imageView2.setImageDrawable(null);
            imageView2.setVisibility(8);
        }
        requestLayout();
        invalidate();
    }

    public final void setImageClickListener(View.OnClickListener onClickListener) {
        a24.Z(this.c, 300L, onClickListener);
    }

    public final void setStartIconClickListener(View.OnClickListener onClickListener) {
        t97 t97Var = this.y0;
        if (t97Var.a()) {
            a24.Z((ImageView) t97Var.getValue(), 300L, onClickListener);
        }
    }

    public final void setStartIconDrawable(Drawable drawable) {
        t97 t97Var = this.y0;
        if (drawable != null) {
            ImageView imageView = (ImageView) t97Var.getValue();
            imageView.setImageDrawable(drawable);
            imageView.setVisibility(0);
            ek8.d(this, (View) t97Var.getValue(), -1);
        } else if (t97Var.a()) {
            ImageView imageView2 = (ImageView) t97Var.getValue();
            imageView2.setImageDrawable(null);
            imageView2.setVisibility(8);
        }
        requestLayout();
        invalidate();
    }

    public final void setTitle(CharSequence charSequence) {
        this.a.setText(charSequence);
        requestLayout();
        invalidate();
    }

    public final void setCounter(Integer num) {
        if (num == null) {
            t97 t97Var = this.w0;
            if (t97Var.a()) {
                ((t3a) t97Var.getValue()).setVisibility(8);
                return;
            }
            return;
        }
        setCounter(num.intValue());
    }
}
