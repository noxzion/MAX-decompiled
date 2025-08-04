package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;

/* loaded from: classes.dex */
public final class fme extends lw7 implements hfe {
    public CharSequence N0;
    public final Context O0;
    public final Paint.FontMetrics P0;
    public final ife Q0;
    public final mp0 R0;
    public final Rect S0;
    public int T0;
    public int U0;
    public int V0;
    public int W0;
    public boolean X0;
    public int Y0;
    public int Z0;
    public float a1;
    public float b1;
    public float c1;
    public float d1;

    public fme(Context context, int i) {
        super(context, null, 0, i);
        this.P0 = new Paint.FontMetrics();
        ife ifeVar = new ife(this);
        this.Q0 = ifeVar;
        this.R0 = new mp0(14, this);
        this.S0 = new Rect();
        this.a1 = 1.0f;
        this.b1 = 1.0f;
        this.c1 = 0.5f;
        this.d1 = 1.0f;
        this.O0 = context;
        TextPaint textPaint = ifeVar.a;
        textPaint.density = context.getResources().getDisplayMetrics().density;
        textPaint.setTextAlign(Paint.Align.CENTER);
    }

    @Override // defpackage.lw7, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.save();
        float fR = r();
        float f = (float) (-((Math.sqrt(2.0d) * this.Y0) - this.Y0));
        canvas.scale(this.a1, this.b1, (getBounds().width() * 0.5f) + getBounds().left, (getBounds().height() * this.c1) + getBounds().top);
        canvas.translate(fR, f);
        super.draw(canvas);
        if (this.N0 != null) {
            float fCenterY = getBounds().centerY();
            ife ifeVar = this.Q0;
            TextPaint textPaint = ifeVar.a;
            Paint.FontMetrics fontMetrics = this.P0;
            textPaint.getFontMetrics(fontMetrics);
            int i = (int) (fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f));
            afe afeVar = ifeVar.g;
            TextPaint textPaint2 = ifeVar.a;
            if (afeVar != null) {
                textPaint2.drawableState = getState();
                ifeVar.g.e(this.O0, textPaint2, ifeVar.b);
                textPaint2.setAlpha((int) (this.d1 * 255.0f));
            }
            CharSequence charSequence = this.N0;
            canvas.drawText(charSequence, 0, charSequence.length(), r0.centerX(), i, textPaint2);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) Math.max(this.Q0.a.getTextSize(), this.V0);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float f = this.T0 * 2;
        CharSequence charSequence = this.N0;
        return (int) Math.max(f + (charSequence == null ? 0.0f : this.Q0.a(charSequence.toString())), this.U0);
    }

    @Override // defpackage.lw7, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.X0) {
            buf bufVarE = this.a.a.e();
            bufVarE.k = s();
            setShapeAppearanceModel(bufVarE.c());
        }
    }

    public final float r() {
        int i;
        Rect rect = this.S0;
        if (((rect.right - getBounds().right) - this.Z0) - this.W0 < 0) {
            i = ((rect.right - getBounds().right) - this.Z0) - this.W0;
        } else {
            if (((rect.left - getBounds().left) - this.Z0) + this.W0 <= 0) {
                return 0.0f;
            }
            i = ((rect.left - getBounds().left) - this.Z0) + this.W0;
        }
        return i;
    }

    public final ew9 s() {
        float f = -r();
        float fWidth = ((float) (getBounds().width() - (Math.sqrt(2.0d) * this.Y0))) / 2.0f;
        return new ew9(new bv7(this.Y0), Math.min(Math.max(f, -fWidth), fWidth));
    }
}
