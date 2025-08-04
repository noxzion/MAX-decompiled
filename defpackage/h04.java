package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import one.me.sdk.richvector.EnhancedVectorDrawable;

/* loaded from: classes2.dex */
public final class h04 extends View {
    public static final /* synthetic */ k77[] H0 = {new hc9(h04.class, "isBackgroundEnabled", "isBackgroundEnabled$message_list_release()Z"), c3d.g(m7c.a, h04.class, "text", "getText()Ljava/lang/CharSequence;")};
    public static final TextPaint I0 = new TextPaint();
    public final g04 A0;
    public dcf B0;
    public Drawable C0;
    public Layout D0;
    public final t97 E0;
    public final g04 F0;
    public final tb9 G0;
    public final float a;
    public final int b;
    public int c;
    public final int o;
    public final int w0;
    public final float x0;
    public final t97 y0;
    public int z0;

    public h04(Context context) {
        super(context);
        this.a = dh4.c().getDisplayMetrics().density * 4.0f;
        this.b = a24.X(16 * dh4.c().getDisplayMetrics().density);
        this.o = a24.X(6 * dh4.c().getDisplayMetrics().density);
        this.w0 = a24.X(3 * dh4.c().getDisplayMetrics().density);
        this.x0 = dh4.c().getDisplayMetrics().density * 10.0f;
        this.y0 = ez3.O(3, new xd3(11));
        this.z0 = -1;
        this.A0 = new g04(this, 1);
        this.B0 = dcf.b;
        this.E0 = ez3.O(3, new xd3(12));
        this.F0 = new g04(this, 0);
        setId(a7a.K);
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        setTranslationZ(Float.MAX_VALUE);
        TextPaint textPaint = I0;
        textPaint.setAntiAlias(true);
        nge ngeVar = jp2.c;
        textPaint.setTextSize(ah4.c(ngeVar.g(yq4.b), context));
        textPaint.setLetterSpacing(ah4.c(ngeVar.e, context));
        textPaint.setTypeface(Typeface.create(Typeface.create(ngeVar.f, 0), me4.b(ngeVar.g)));
        setWillNotDraw(false);
        this.G0 = new tb9(dcf.w0.getSize());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BoringLayout.Metrics getMetrics() {
        return (BoringLayout.Metrics) this.E0.getValue();
    }

    private final CharSequence getText() {
        k77 k77Var = H0[1];
        return (CharSequence) this.F0.b;
    }

    private final int getViewStatusTintColor() {
        int i = f04.$EnumSwitchMapping$0[this.B0.ordinal()];
        s59 s59Var = km4.y0;
        if (i != 1) {
            return b() ? s59Var.r(this).a().f().c.b : s59Var.r(this).a().f().c.a;
        }
        s59Var.r(this).a().f().c.getClass();
        return -1685946;
    }

    private final void setText(CharSequence charSequence) {
        this.F0.o1(this, H0[1], charSequence);
    }

    public final boolean b() {
        k77 k77Var = H0[0];
        return ((Boolean) this.A0.b).booleanValue();
    }

    public final void c(CharSequence charSequence, boolean z) {
        if (z) {
            charSequence = new SpannableStringBuilder(getContext().getString(c7a.N0)).append((CharSequence) " · ").append(charSequence);
        }
        setText(charSequence);
    }

    public final void d(dcf dcfVar) {
        Drawable drawable = this.C0;
        if (drawable != null) {
            if (dcfVar != dcf.Y) {
                drawable.setTint(getViewStatusTintColor());
                return;
            }
            EnhancedVectorDrawable enhancedVectorDrawable = drawable instanceof EnhancedVectorDrawable ? (EnhancedVectorDrawable) drawable : null;
            if (enhancedVectorDrawable != null) {
                xs7.P(enhancedVectorDrawable, "error", getViewStatusTintColor());
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iSave;
        Layout layout = this.D0;
        if (layout == null) {
            return;
        }
        layout.getPaint().setColor(this.z0);
        float height = (getHeight() - layout.getHeight()) * 0.5f;
        float fWidth = 0.0f;
        if (b()) {
            fWidth = 0.0f + this.o;
            t97 t97Var = this.y0;
            ((Paint) t97Var.getValue()).setColor(this.c);
            float width = getWidth();
            float height2 = getHeight();
            Paint paint = (Paint) t97Var.getValue();
            float f = this.x0;
            canvas.drawRoundRect(0.0f, 0.0f, width, height2, f, f, paint);
        }
        boolean zW = xy6.w(this);
        float f2 = this.a;
        if (zW) {
            Drawable drawable = this.C0;
            if (drawable != null) {
                iSave = canvas.save();
                canvas.translate(fWidth, (getHeight() - drawable.getBounds().height()) * 0.5f);
                try {
                    drawable.draw(canvas);
                    canvas.restoreToCount(iSave);
                    fWidth += drawable.getBounds().width() + f2;
                } finally {
                }
            }
            iSave = canvas.save();
            canvas.translate(fWidth, height);
            try {
                layout.draw(canvas);
                return;
            } finally {
            }
        }
        iSave = canvas.save();
        canvas.translate(fWidth, height);
        try {
            layout.draw(canvas);
            canvas.restoreToCount(iSave);
            Drawable drawable2 = this.C0;
            if (drawable2 == null) {
                return;
            }
            iSave = canvas.save();
            canvas.translate(fWidth + layout.getWidth() + f2, (getHeight() - drawable2.getBounds().height()) * 0.5f);
            try {
                drawable2.draw(canvas);
            } finally {
            }
        } finally {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iWidth;
        int iMax;
        Layout layout = this.D0;
        if (layout != null) {
            iWidth = layout.getWidth();
            iMax = layout.getHeight();
        } else {
            iWidth = 0;
            iMax = 0;
        }
        Drawable drawable = this.C0;
        if (drawable != null) {
            iWidth += drawable.getBounds().width() + a24.X(this.a);
            iMax = Math.max(iMax, drawable.getBounds().height());
        }
        if (b()) {
            iWidth += this.o * 2;
            iMax += this.w0 * 2;
        }
        setMeasuredDimension(iWidth, iMax);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (this.c == i) {
            return;
        }
        this.c = i;
        invalidate();
    }

    public final void setBackgroundEnabled$message_list_release(boolean z) {
        this.A0.o1(this, H0[0], Boolean.valueOf(z));
    }

    public final void setStatus$message_list_release(dcf dcfVar) {
        Drawable drawable;
        this.B0 = dcfVar;
        Integer num = dcfVar.a;
        if (num == null) {
            drawable = null;
        } else {
            int iIntValue = num.intValue();
            tb9 tb9Var = this.G0;
            Object objC = tb9Var.c(iIntValue);
            if (objC == null) {
                if (this.B0 == dcf.Y) {
                    objC = new EnhancedVectorDrawable(getContext(), num.intValue());
                } else {
                    objC = gq3.b(getContext(), num.intValue());
                }
                int iA = tb9Var.a(iIntValue);
                tb9Var.b[iA] = iIntValue;
                tb9Var.c[iA] = objC;
            }
            drawable = (Drawable) objC;
        }
        boolean z = !hhd.f(this.C0, drawable);
        if (drawable != null) {
            int i = this.b;
            drawable.setBounds(0, 0, i, i);
        }
        this.C0 = drawable;
        d(dcfVar);
        invalidate();
        if (z) {
            requestLayout();
        }
    }

    public final void setTextColor$message_list_release(int i) {
        if (this.z0 == i) {
            return;
        }
        this.z0 = i;
        I0.setColor(i);
        d(this.B0);
        invalidate();
    }
}
