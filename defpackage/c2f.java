package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class c2f extends View {
    public static final /* synthetic */ k77[] H0 = {new hc9(c2f.class, "isBackgroundEnabled", "isBackgroundEnabled()Z"), c3d.g(m7c.a, c2f.class, "isDrawableEnabled", "isDrawableEnabled()Z"), new hc9(c2f.class, "text", "getText()Ljava/lang/CharSequence;")};
    public static final TextPaint I0 = new TextPaint();
    public final int A0;
    public final b2f B0;
    public final b2f C0;
    public Drawable D0;
    public Layout E0;
    public final t97 F0;
    public final b2f G0;
    public final p97 a;
    public final float b;
    public final int c;
    public final int o;
    public final int w0;
    public final int x0;
    public final float y0;
    public final t97 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2f(Context context) {
        super(context);
        p97 p97Var = (p97) xv8.a.getAccessor().c(p97.class);
        this.a = p97Var;
        this.b = dh4.c().getDisplayMetrics().density * 4.0f;
        int iX = a24.X(12 * dh4.c().getDisplayMetrics().density);
        this.c = iX;
        this.o = getBackgroundColor();
        this.w0 = a24.X(6 * dh4.c().getDisplayMetrics().density);
        this.x0 = a24.X(3 * dh4.c().getDisplayMetrics().density);
        this.y0 = dh4.c().getDisplayMetrics().density * 10.0f;
        this.z0 = ez3.O(3, new opd(26));
        this.A0 = km4.y0.r(this).a().o().b.a;
        this.B0 = new b2f(this, 1);
        b2f b2fVar = new b2f(this, 2);
        this.C0 = b2fVar;
        this.F0 = ez3.O(3, new opd(27));
        this.G0 = new b2f(this, 0);
        setId(a7a.P);
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        setTranslationZ(Float.MAX_VALUE);
        TextPaint textPaint = I0;
        textPaint.setAntiAlias(true);
        nge ngeVar = jp2.c;
        textPaint.setTextSize(ah4.c(ngeVar.g(yq4.b), context));
        textPaint.setLetterSpacing(ah4.c(ngeVar.e, context));
        textPaint.setTypeface(Typeface.create(Typeface.create(ngeVar.f, 0), me4.b(ngeVar.g)));
        setWillNotDraw(false);
        k77 k77Var = H0[1];
        if (((Boolean) b2fVar.b).booleanValue()) {
            Drawable drawableB = gq3.b(getContext(), phc.k2);
            drawableB.setBounds(0, 0, iX, iX);
            drawableB.setTint(getDrawableColor());
            this.D0 = drawableB;
        }
    }

    private final int getBackgroundColor() {
        return km4.y0.r(this).a().o().a.e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getDrawableColor() {
        km4.y0.r(this).a().o().c.getClass();
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BoringLayout.Metrics getMetrics() {
        return (BoringLayout.Metrics) this.F0.getValue();
    }

    private final CharSequence getText() {
        k77 k77Var = H0[2];
        return (CharSequence) this.G0.b;
    }

    private final void setText(CharSequence charSequence) {
        this.G0.o1(this, H0[2], charSequence);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iSave;
        Layout layout = this.E0;
        if (layout == null) {
            return;
        }
        layout.getPaint().setColor(this.A0);
        float height = (getHeight() - layout.getHeight()) * 0.5f;
        k77 k77Var = H0[0];
        float fWidth = 0.0f;
        if (((Boolean) this.B0.b).booleanValue()) {
            fWidth = 0.0f + this.w0;
            t97 t97Var = this.z0;
            ((Paint) t97Var.getValue()).setColor(this.o);
            float width = getWidth();
            float height2 = getHeight();
            Paint paint = (Paint) t97Var.getValue();
            float f = this.y0;
            canvas.drawRoundRect(0.0f, 0.0f, width, height2, f, f, paint);
        }
        boolean zW = xy6.w(this);
        float f2 = this.b;
        if (!zW) {
            Drawable drawable = this.D0;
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
            Drawable drawable2 = this.D0;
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
        int iMax;
        int iWidth;
        Layout layout = this.E0;
        if (layout != null) {
            iWidth = layout.getWidth();
            iMax = layout.getHeight();
        } else {
            iMax = 0;
            iWidth = 0;
        }
        Drawable drawable = this.D0;
        if (drawable != null) {
            iWidth += drawable.getBounds().width() + a24.X(this.b);
            iMax = Math.max(iMax, drawable.getBounds().height());
        }
        k77 k77Var = H0[0];
        if (((Boolean) this.B0.b).booleanValue()) {
            iWidth += this.w0 * 2;
            iMax += this.x0 * 2;
        }
        setMeasuredDimension(iWidth, iMax);
    }

    public final void setBackgroundEnabled(boolean z) {
        this.B0.o1(this, H0[0], Boolean.valueOf(z));
    }

    public final void setContent(CharSequence charSequence) {
        setText(charSequence);
    }

    public final void setDrawableEnabled(boolean z) {
        this.C0.o1(this, H0[1], Boolean.valueOf(z));
    }
}
