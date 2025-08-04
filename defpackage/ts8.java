package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.Size;
import android.view.Display;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class ts8 extends View implements ps8, View.OnLongClickListener, of7, GestureDetector.OnDoubleTapListener, bu4 {
    public static final /* synthetic */ k77[] L0;
    public int A0;
    public float B0;
    public float C0;
    public float D0;
    public boolean E0;
    public qs8 F0;
    public Drawable G0;
    public int H0;
    public int I0;
    public final Rect J0;
    public final gi K0;
    public final yz2 a;
    public final t97 b;
    public View.OnLongClickListener c;
    public xz2 o;
    public final rf7 w0;
    public of7 x0;
    public final yj y0;
    public yz2 z0;

    static {
        hc9 hc9Var = new hc9(ts8.class, "onDoubleClickListener", "getOnDoubleClickListener()Lkotlin/jvm/functions/Function1;");
        m7c.a.getClass();
        L0 = new k77[]{hc9Var};
    }

    public ts8(Context context) {
        super(context, null, 0);
        yz2 yz2Var = new yz2(context, new ss8(0, this));
        this.a = yz2Var;
        this.b = ez3.O(3, new ib7(27));
        this.w0 = new rf7(null, new qk8(3, this), 7);
        this.y0 = new yj(15, this);
        this.z0 = yz2Var;
        this.A0 = 1;
        this.E0 = true;
        Display defaultDisplay = ek8.F(context).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        this.I0 = new Size(point.x, point.y).getHeight();
        this.J0 = new Rect();
        this.K0 = new gi(3, this);
        super.setOnLongClickListener(this);
    }

    public static void f(ts8 ts8Var) {
        ArrayList arrayList = ts8Var.getHighlightTextHelper().a;
        if (!arrayList.isEmpty()) {
            arrayList.clear();
        }
        CharSequence text = ts8Var.getText();
        Spannable spannable = text instanceof Spannable ? (Spannable) text : null;
        if (spannable != null) {
            for (Object obj : spannable.getSpans(0, spannable.length(), trc.class)) {
                trc trcVar = (trc) obj;
                ForegroundColorSpan foregroundColorSpan = trcVar.a;
                if (foregroundColorSpan != null) {
                    spannable.removeSpan(foregroundColorSpan);
                }
                BackgroundColorSpan backgroundColorSpan = trcVar.b;
                if (backgroundColorSpan != null) {
                    spannable.removeSpan(backgroundColorSpan);
                }
                spannable.removeSpan(trcVar);
            }
        }
        ts8Var.invalidate();
    }

    private final eg6 getHighlightTextHelper() {
        return (eg6) this.b.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setStartDrawable$lambda$6(Drawable drawable) {
        ((AnimationDrawable) drawable).start();
    }

    @Override // defpackage.of7
    public final void a(fp8 fp8Var) {
        of7 of7Var = this.x0;
        if (of7Var != null) {
            of7Var.a(fp8Var);
        }
    }

    @Override // defpackage.bu4
    public final void b() {
        invalidate();
    }

    @Override // defpackage.of7
    public final void c(String str, sf7 sf7Var, ClickableSpan clickableSpan) {
        of7 of7Var = this.x0;
        if (of7Var != null) {
            of7Var.c(str, sf7Var, clickableSpan);
        }
    }

    public final int e(int i) {
        Layout layout = getLayout();
        return layout == null ? i : layout.getLineCount() == 1 ? getMeasuredWidth() : layout.getLineCount() > 1 ? (int) layout.getLineRight(layout.getLineCount() - 1) : i;
    }

    public final void g(List list) {
        eg6 eg6Var;
        CharSequence charSequence;
        eg6 highlightTextHelper = getHighlightTextHelper();
        CharSequence text = getText();
        Layout layout = getLayout();
        ArrayList arrayList = highlightTextHelper.a;
        if (!arrayList.isEmpty()) {
            arrayList.clear();
        }
        if (list != null && !list.isEmpty() && text != null && !h0e.c0(text) && layout != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                fsc fscVar = (fsc) it.next();
                float height = layout.getHeight() / layout.getLineCount();
                int i = fscVar.a;
                while (true) {
                    int lineForOffset = layout.getLineForOffset(i);
                    int lineEnd = layout.getLineEnd(lineForOffset);
                    int i2 = fscVar.b;
                    boolean z = i2 <= lineEnd;
                    if (!z) {
                        i2 = lineEnd;
                    }
                    String string = text.subSequence(i, i2).toString();
                    eg6Var = highlightTextHelper;
                    charSequence = text;
                    highlightTextHelper.a.add(new dg6(lineForOffset, string, layout.getPrimaryHorizontal(i), layout.getLineTop(lineForOffset), layout.getLineBaseline(lineForOffset), layout.getPaint().measureText(string), height));
                    if (z) {
                        break;
                    }
                    i = lineEnd;
                    text = charSequence;
                    highlightTextHelper = eg6Var;
                }
                text = charSequence;
                highlightTextHelper = eg6Var;
            }
        }
        invalidate();
    }

    public final yz2 getDefaultMovementMethod() {
        return this.a;
    }

    public final Layout getLayout() {
        qs8 qs8Var = this.F0;
        if (qs8Var != null) {
            return qs8Var.a();
        }
        return null;
    }

    public final int getLineCount() {
        Layout layoutA;
        qs8 qs8Var = this.F0;
        if (qs8Var == null || (layoutA = qs8Var.a()) == null) {
            return 0;
        }
        return layoutA.getLineCount();
    }

    public final boolean getLinksClickable() {
        return this.E0;
    }

    public final int getMaxHeightForClip() {
        return this.I0;
    }

    public final yz2 getMovementMethod() {
        return this.z0;
    }

    public final u16 getOnDoubleClickListener() {
        k77 k77Var = L0[0];
        return (u16) this.y0.b;
    }

    public final CharSequence getText() {
        Layout layoutA;
        qs8 qs8Var = this.F0;
        if (qs8Var == null || (layoutA = qs8Var.a()) == null) {
            return null;
        }
        return layoutA.getText();
    }

    public final void h() {
        int iMax;
        qs8 qs8Var = this.F0;
        Layout layoutA = qs8Var != null ? qs8Var.a() : null;
        Drawable drawable = this.G0;
        int intrinsicWidth = drawable != null ? drawable.getIntrinsicWidth() + this.H0 : 0;
        this.C0 = intrinsicWidth;
        int paddingLeft = getPaddingLeft();
        if (layoutA == null) {
            iMax = 0;
        } else {
            int lineCount = layoutA.getLineCount();
            iMax = 0;
            for (int i = 0; i < lineCount; i++) {
                iMax = Math.max(iMax, a24.X(layoutA.getLineMax(i)));
            }
        }
        setMeasuredDimension(getPaddingRight() + paddingLeft + iMax + intrinsicWidth, layoutA != null ? layoutA.getHeight() : 0);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qs8 qs8Var = this.F0;
        if (qs8Var != null) {
            qs8Var.d.add(this);
        }
        CharSequence text = getText();
        Spannable spannable = text instanceof Spannable ? (Spannable) text : null;
        if (spannable != null) {
            this.w0.c(spannable);
        }
        qs8 qs8Var2 = this.F0;
        if (qs8Var2 != null) {
            a24.c0(this, qs8Var2.a(), this.K0);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        qs8 qs8Var = this.F0;
        if (qs8Var != null) {
            qs8Var.d.remove(this);
        }
        CharSequence text = getText();
        Spannable spannable = text instanceof Spannable ? (Spannable) text : null;
        if (spannable != null) {
            this.w0.getClass();
            rf7.a(spannable);
        }
        qs8 qs8Var2 = this.F0;
        if (qs8Var2 != null) {
            a24.d0(qs8Var2.a(), this.K0);
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        u16 onDoubleClickListener = getOnDoubleClickListener();
        return onDoubleClickListener != null && ((Boolean) onDoubleClickListener.invoke(this)).booleanValue();
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return onDoubleTap(motionEvent);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Layout layout = getLayout();
        if (layout == null) {
            return;
        }
        y76 y76Var = qh.a;
        Rect rect = this.J0;
        if (!rect.isEmpty()) {
            canvas.clipRect(rect);
        }
        Drawable drawable = this.G0;
        int iSave = canvas.save();
        if (drawable != null) {
            canvas.translate(this.B0, this.D0);
            drawable.draw(canvas);
        }
        canvas.translate(this.B0 + this.C0, 0.0f);
        layout.draw(canvas);
        eg6 highlightTextHelper = getHighlightTextHelper();
        pda pdaVarR = km4.y0.r(this);
        TextPaint textPaint = (TextPaint) highlightTextHelper.c.getValue();
        textPaint.set(layout.getPaint());
        textPaint.setColor(pdaVarR.getText().a);
        t97 t97Var = highlightTextHelper.b;
        ((Paint) t97Var.getValue()).setColor(-16745729);
        Iterator it = highlightTextHelper.a.iterator();
        while (it.hasNext()) {
            dg6 dg6Var = (dg6) it.next();
            float f = dg6Var.c;
            float f2 = f + dg6Var.f;
            float f3 = dg6Var.d;
            canvas.drawRect(f, f3, f2, f3 + dg6Var.g, (Paint) t97Var.getValue());
            canvas.drawText(dg6Var.b, dg6Var.c, dg6Var.e, textPaint);
        }
        canvas.restoreToCount(iSave);
        y76 y76Var2 = qh.a;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        View.OnLongClickListener onLongClickListener = this.c;
        if (onLongClickListener == null) {
            return true;
        }
        onLongClickListener.onLongClick(view);
        return true;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        h();
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return performClick();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.B0 = this.A0 == -1 ? getPaddingRight() : getPaddingLeft();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yz2 yz2Var = this.z0;
        if ((getText() instanceof Spannable) && this.E0 && yz2Var != null) {
            Layout layout = getLayout();
            SpannableString spannableString = new SpannableString(getText());
            if (motionEvent.getAction() == 0) {
                yz2Var.d = new afc(new WeakReference(this), layout);
                yz2Var.e = spannableString;
            }
            if (yz2Var.l.onTouchEvent(motionEvent)) {
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
    }

    public final void setLayout(qs8 qs8Var) {
        qs8 qs8Var2 = this.F0;
        if (qs8Var2 != null) {
            qs8Var2.d.remove(this);
        }
        this.F0 = qs8Var;
        qs8Var.d.add(this);
        this.A0 = qs8Var.a().getParagraphDirection(0);
        qs8Var.a().getLineRight(0);
        CharSequence text = getText();
        Spannable spannable = text instanceof Spannable ? (Spannable) text : null;
        if (spannable != null) {
            this.w0.c(spannable);
        }
        a24.c0(this, qs8Var.a(), this.K0);
        this.D0 = qs8Var.a().getTopPadding();
        requestLayout();
        invalidate();
        setContentDescription(getText());
    }

    public final void setLinkListener(of7 of7Var) {
        Layout layoutA;
        this.x0 = of7Var;
        rf7 rf7Var = this.w0;
        rf7Var.a = of7Var;
        qs8 qs8Var = this.F0;
        if (qs8Var == null || (layoutA = qs8Var.a()) == null) {
            return;
        }
        rf7Var.c(layoutA.getText());
    }

    public final void setLinkLongClickListener(xz2 xz2Var) {
        this.o = xz2Var;
    }

    public final void setLinksClickable(boolean z) {
        this.E0 = z;
    }

    public final void setMaxHeightForClip(int i) {
        this.I0 = i;
    }

    public final void setMovementMethod(yz2 yz2Var) {
        this.z0 = yz2Var;
    }

    public final void setOnDoubleClickListener(u16 u16Var) {
        this.y0.o1(this, L0[0], u16Var);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.c = onLongClickListener;
    }

    public final void setSingleClickAction(Runnable runnable) {
        if (runnable == null) {
            yz2 yz2Var = this.z0;
            if (yz2Var != null) {
                yz2Var.h = null;
                return;
            }
            return;
        }
        yz2 yz2Var2 = this.z0;
        if (yz2Var2 != null) {
            yz2Var2.h = new b25(runnable, 1);
        }
    }

    public final void setStartDrawable(Drawable drawable) {
        this.G0 = drawable;
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
        if (drawable instanceof AnimationDrawable) {
            post(new rs8(drawable, 0));
        }
        requestLayout();
    }

    public final void setStartDrawablePadding(int i) {
        if (this.H0 == i) {
            return;
        }
        this.H0 = i;
        requestLayout();
    }

    public final void setTextColors(dr0 dr0Var) {
        TextPaint paint;
        Layout layout = getLayout();
        gr0 gr0Var = dr0Var.b;
        if (layout != null && (paint = layout.getPaint()) != null) {
            paint.setColor(gr0Var.d);
        }
        CharSequence text = getText();
        Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
        if (spanned != null) {
            Object[] spans = spanned.getSpans(0, spanned.length(), Object.class);
            if (spans != null) {
                for (Object obj : spans) {
                    if (obj instanceof ip8) {
                        ((ip8) obj).b = gr0Var.b;
                    } else if (obj instanceof lf7) {
                        ((lf7) obj).a = gr0Var.b;
                    } else if (obj instanceof nf7) {
                        ((nf7) obj).b = gr0Var.b;
                    }
                }
            }
        }
        invalidate();
    }

    public final void setTryToSingleClickAction(Runnable runnable) {
        yz2 yz2Var = this.z0;
        if (yz2Var != null) {
            yz2Var.j = runnable;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return (drawable instanceof Animatable) || super.verifyDrawable(drawable);
    }
}
