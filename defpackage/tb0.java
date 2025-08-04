package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Spanned;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class tb0 extends Drawable implements mhe {
    public static final /* synthetic */ k77[] y0;
    public static final int[][] z0;
    public final Rect X = new Rect();
    public final char[] Y;
    public final t97 Z;
    public final gz9 a;
    public final int[] b;
    public final t97 c;
    public final t97 o;
    public final Drawable w0;
    public final sb0 x0;

    static {
        hc9 hc9Var = new hc9(tb0.class, "isGradientEnabled", "isGradientEnabled$common_release()Z");
        m7c.a.getClass();
        y0 = new k77[]{hc9Var};
        z0 = oyb.b;
    }

    public tb0(gz9 gz9Var, ub0 ub0Var, final pda pdaVar) {
        yld yldVar;
        Spanned spanned;
        this.a = gz9Var;
        this.b = z0[(int) Math.abs(ub0Var.a % r7.length)];
        final int i = 0;
        this.c = ez3.O(3, new s16() { // from class: rb0
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        Paint paint = new Paint();
                        paint.setAntiAlias(true);
                        paint.setColor(pdaVar.b().j);
                        return paint;
                    default:
                        Paint paint2 = new Paint();
                        pdaVar.getText();
                        paint2.setColor(-1);
                        paint2.setAntiAlias(true);
                        paint2.setDither(true);
                        paint2.setSubpixelText(true);
                        paint2.setLinearText(true);
                        paint2.setTypeface(Typeface.create(Typeface.SANS_SERIF, 600, false));
                        return paint2;
                }
            }
        });
        final int i2 = 1;
        this.o = ez3.O(3, new s16() { // from class: rb0
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        Paint paint = new Paint();
                        paint.setAntiAlias(true);
                        paint.setColor(pdaVar.b().j);
                        return paint;
                    default:
                        Paint paint2 = new Paint();
                        pdaVar.getText();
                        paint2.setColor(-1);
                        paint2.setAntiAlias(true);
                        paint2.setDither(true);
                        paint2.setSubpixelText(true);
                        paint2.setLinearText(true);
                        paint2.setTypeface(Typeface.create(Typeface.SANS_SERIF, 600, false));
                        return paint2;
                }
            }
        });
        char[] cArr = {0, 0};
        CharSequence charSequence = ub0Var.b;
        Drawable drawableB = null;
        if (charSequence.length() != 0) {
            Character chW = h0e.W(0, charSequence);
            Character chValueOf = chW != null ? Character.valueOf(Character.toUpperCase(chW.charValue())) : null;
            Character chW2 = h0e.W(1, charSequence);
            char upperCase = chW2 != null ? Character.toUpperCase(chW2.charValue()) : (char) 0;
            if (chValueOf != null) {
                cArr[0] = chValueOf.charValue();
                cArr[1] = upperCase;
            }
        }
        this.Y = cArr;
        this.Z = ez3.O(3, new m(14));
        this.x0 = new sb0(this, pdaVar);
        int length = charSequence.length();
        try {
            spanned = charSequence instanceof Spanned ? (Spanned) charSequence : null;
        } catch (Throwable unused) {
        }
        Object[] spans = spanned != null ? spanned.getSpans(0, length, yld.class) : null;
        yld[] yldVarArr = (yld[]) spans;
        if (yldVarArr != null && (yldVar = (yld) cs.Y(yldVarArr)) != null) {
            drawableB = yldVar.b();
        }
        this.w0 = drawableB;
        if (this.a instanceof fz9) {
            oad.a((Path) this.Z.getValue(), getBounds());
        }
        c();
    }

    public final Paint a() {
        return (Paint) this.c.getValue();
    }

    public final Paint b() {
        return (Paint) this.o.getValue();
    }

    public final void c() {
        LinearGradient linearGradient;
        Paint paintA = a();
        k77 k77Var = y0[0];
        if (((Boolean) this.x0.b).booleanValue()) {
            linearGradient = new LinearGradient(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom, this.b, (float[]) null, Shader.TileMode.CLAMP);
        } else {
            linearGradient = null;
        }
        paintA.setShader(linearGradient);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        gz9 gz9Var = this.a;
        if (gz9Var instanceof dz9) {
            canvas.drawCircle(getBounds().exactCenterX(), getBounds().exactCenterY(), getBounds().width() / 2.0f, a());
        } else if (gz9Var instanceof fz9) {
            canvas.drawPath((Path) this.Z.getValue(), a());
        } else if (!hhd.f(gz9Var, ez9.a)) {
            throw new NoWhenBranchMatchedException();
        }
        b().setTextSize(getBounds().height() * 0.33f);
        Paint paintB = b();
        char[] cArr = this.Y;
        int length = cArr.length;
        Rect rect = this.X;
        paintB.getTextBounds(cArr, 0, length, rect);
        float fExactCenterX = getBounds().exactCenterX() - rect.exactCenterX();
        float fExactCenterY = getBounds().exactCenterY() - rect.exactCenterY();
        Drawable drawable = this.w0;
        if (drawable == null) {
            canvas.drawText(cArr, 0, cArr.length, fExactCenterX, fExactCenterY, b());
            return;
        }
        int i = b().getFontMetricsInt().descent - b().getFontMetricsInt().ascent;
        drawable.setBounds(0, 0, i, i);
        float fExactCenterX2 = getBounds().exactCenterX() - (drawable.getBounds().width() / 2);
        float fExactCenterY2 = getBounds().exactCenterY() - (drawable.getBounds().height() / 2);
        int iSave = canvas.save();
        canvas.translate(fExactCenterX2, fExactCenterY2);
        try {
            drawable.draw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        if (this.a instanceof fz9) {
            oad.a((Path) this.Z.getValue(), rect);
        }
        c();
        invalidateSelf();
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        k77 k77Var = y0[0];
        if (((Boolean) this.x0.b).booleanValue()) {
            return;
        }
        b().setColor(pdaVar.getText().e);
        a().setColor(pdaVar.b().j);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        a().setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        a().setColorFilter(colorFilter);
        invalidateSelf();
    }
}
