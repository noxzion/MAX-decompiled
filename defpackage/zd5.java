package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import java.util.EnumMap;

/* loaded from: classes2.dex */
public final class zd5 extends Drawable implements mhe {
    public final TextPaint X;
    public final t97 Y;
    public final BoringLayout.Metrics Z;
    public final Context a;
    public final yd5 b;
    public kc5 c;
    public final RectF o = new RectF();
    public BoringLayout w0;
    public final float x0;
    public float y0;

    public zd5(Context context, yd5 yd5Var) {
        this.a = context;
        this.b = yd5Var;
        TextPaint textPaint = new TextPaint();
        this.X = textPaint;
        this.Y = ez3.O(3, new xd3(27));
        this.Z = new BoringLayout.Metrics();
        this.x0 = 9.0f;
        long jB = ah4.b(1, 9.0f);
        long jB2 = ah4.b(1, 14.0f);
        long jB3 = ah4.b(0, 0.03f);
        String str = nte.r.f;
        EnumMap enumMap = new EnumMap(yq4.class);
        yq4 yq4Var = yq4.b;
        c3d.k(jB, enumMap, yq4Var, yq4.class).put((EnumMap) yq4Var, (yq4) new ah4(jB2));
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        textPaint.setTypeface(Typeface.create(Typeface.create(str, 0), 500, false));
        textPaint.setLetterSpacing(ah4.d(jB3, displayMetrics));
        ah4 ah4Var = (ah4) enumMap.get(yq4Var);
        textPaint.setTextSize(ah4.d((ah4Var == null ? (ah4) o23.U(enumMap.values()) : ah4Var).a, displayMetrics));
        textPaint.setLinearText(true);
        textPaint.setSubpixelText(true);
        textPaint.setAntiAlias(true);
        this.y0 = 1.0f;
    }

    public final boolean a(kc5 kc5Var) {
        if (this.c == kc5Var) {
            return false;
        }
        this.c = kc5Var;
        onThemeChanged(km4.y0.n(this.a).g());
        onBoundsChange(getBounds());
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f = dh4.c().getDisplayMetrics().density * 6.0f * this.y0;
        float f2 = dh4.c().getDisplayMetrics().density * 2.0f * this.y0;
        int iSave = canvas.save();
        canvas.translate(f, f2);
        try {
            this.b.draw(canvas);
            canvas.restoreToCount(iSave);
            float f3 = dh4.c().getDisplayMetrics().density * 4.0f * this.y0;
            RectF rectF = this.o;
            canvas.drawRoundRect(rectF, f3, f3, (Paint) this.Y.getValue());
            BoringLayout boringLayout = this.w0;
            if (boringLayout == null) {
                return;
            }
            float fG = us8.g(rectF.width(), boringLayout.getWidth(), 0.5f, rectF.left);
            float fG2 = us8.g(rectF.height(), boringLayout.getHeight(), 0.5f, rectF.top);
            iSave = canvas.save();
            canvas.translate(fG, fG2);
            try {
                boringLayout.draw(canvas);
            } finally {
            }
        } finally {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        yd5 yd5Var = this.b;
        if (yd5Var.getCallback() != getCallback()) {
            yd5Var.setCallback(getCallback());
        }
        yd5Var.invalidateSelf();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        int iWidth = rect.width();
        if (iWidth == 0) {
            return;
        }
        float f = iWidth;
        this.y0 = f / a24.X(40 * dh4.c().getDisplayMetrics().density);
        kc5 kc5Var = this.c;
        if (kc5Var == null) {
            return;
        }
        this.b.setBounds(0, 0, a24.X(a24.X(28 * dh4.c().getDisplayMetrics().density) * this.y0), a24.X(a24.X(36 * dh4.c().getDisplayMetrics().density) * this.y0));
        RectF rectF = this.o;
        rectF.set(dh4.c().getDisplayMetrics().density * 4.0f * this.y0, dh4.c().getDisplayMetrics().density * 18.0f * this.y0, f - ((dh4.c().getDisplayMetrics().density * 4.0f) * this.y0), f - ((dh4.c().getDisplayMetrics().density * 8.0f) * this.y0));
        TextPaint textPaint = this.X;
        try {
            textPaint.setTextSize(this.x0 * dh4.c().getDisplayMetrics().density * this.y0);
            BoringLayout.Metrics metrics = this.Z;
            textPaint.getFontMetricsInt(metrics);
            this.w0 = BoringLayout.make(kc5Var == kc5.c ? "file" : kc5Var.name(), textPaint, a24.X(rectF.width()), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, metrics, false);
        } catch (Throwable th) {
            this.w0 = null;
            udd.s(zd5.class.getName(), "fail to generate boring layout for " + (kc5Var != kc5.c ? kc5Var.name() : "file"), th);
        }
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        kc5 kc5Var = this.c;
        if (kc5Var == null) {
            return;
        }
        int i = pdaVar.a().o().a.b.d;
        ec5 ec5Var = kc5Var.a;
        this.b.a(i, pdaVar.i(ec5Var.b), pdaVar.i(ec5Var.c));
        ((Paint) this.Y.getValue()).setColor(pdaVar.i(ec5Var.a));
        this.X.setColor(pdaVar.i(ec5Var.o));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
