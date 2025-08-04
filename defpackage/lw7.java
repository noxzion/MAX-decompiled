package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import java.util.BitSet;
import java.util.Objects;

/* loaded from: classes.dex */
public class lw7 extends Drawable implements pad {
    public static final Paint M0;
    public final Region A0;
    public ead B0;
    public final Paint C0;
    public final Paint D0;
    public final cad E0;
    public final lv1 F0;
    public final pf8 G0;
    public PorterDuffColorFilter H0;
    public PorterDuffColorFilter I0;
    public int J0;
    public final RectF K0;
    public final boolean L0;
    public boolean X;
    public final Matrix Y;
    public final Path Z;
    public kw7 a;
    public final mad[] b;
    public final mad[] c;
    public final BitSet o;
    public final Path w0;
    public final RectF x0;
    public final RectF y0;
    public final Region z0;

    static {
        Paint paint = new Paint(1);
        M0 = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public lw7() {
        this(new ead());
    }

    public void a() {
        invalidateSelf();
    }

    public final void b(RectF rectF, Path path) {
        kw7 kw7Var = this.a;
        this.G0.d(kw7Var.a, kw7Var.j, rectF, this.F0, path);
        if (this.a.i != 1.0f) {
            Matrix matrix = this.Y;
            matrix.reset();
            float f = this.a.i;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.K0, true);
    }

    public final PorterDuffColorFilter c(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z) {
        if (colorStateList != null && mode != null) {
            int colorForState = colorStateList.getColorForState(getState(), 0);
            if (z) {
                colorForState = d(colorForState);
            }
            this.J0 = colorForState;
            return new PorterDuffColorFilter(colorForState, mode);
        }
        if (z) {
            int color = paint.getColor();
            int iD = d(color);
            this.J0 = iD;
            if (iD != color) {
                return new PorterDuffColorFilter(iD, PorterDuff.Mode.SRC_IN);
            }
        }
        return null;
    }

    public final int d(int i) {
        kw7 kw7Var = this.a;
        float f = kw7Var.n + kw7Var.o + kw7Var.m;
        zs4 zs4Var = kw7Var.b;
        return zs4Var != null ? zs4Var.a(i, f) : i;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint = this.C0;
        paint.setColorFilter(this.H0);
        int alpha = paint.getAlpha();
        int i = this.a.l;
        paint.setAlpha(((i + (i >>> 7)) * alpha) >>> 8);
        Paint paint2 = this.D0;
        paint2.setColorFilter(this.I0);
        paint2.setStrokeWidth(this.a.k);
        int alpha2 = paint2.getAlpha();
        int i2 = this.a.l;
        paint2.setAlpha(((i2 + (i2 >>> 7)) * alpha2) >>> 8);
        boolean z = this.X;
        Path path = this.Z;
        if (z) {
            float f = -(i() ? paint2.getStrokeWidth() / 2.0f : 0.0f);
            ead eadVar = this.a.a;
            buf bufVarE = eadVar.e();
            du3 daVar = eadVar.e;
            if (!(daVar instanceof m8c)) {
                daVar = new da(f, daVar);
            }
            bufVarE.e = daVar;
            du3 daVar2 = eadVar.f;
            if (!(daVar2 instanceof m8c)) {
                daVar2 = new da(f, daVar2);
            }
            bufVarE.f = daVar2;
            du3 daVar3 = eadVar.h;
            if (!(daVar3 instanceof m8c)) {
                daVar3 = new da(f, daVar3);
            }
            bufVarE.h = daVar3;
            du3 daVar4 = eadVar.g;
            if (!(daVar4 instanceof m8c)) {
                daVar4 = new da(f, daVar4);
            }
            bufVarE.g = daVar4;
            ead eadVarC = bufVarE.c();
            this.B0 = eadVarC;
            float f2 = this.a.j;
            RectF rectF = this.y0;
            rectF.set(h());
            float strokeWidth = i() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth, strokeWidth);
            this.G0.d(eadVarC, f2, rectF, null, this.w0);
            b(h(), path);
            this.X = false;
        }
        kw7 kw7Var = this.a;
        int i3 = kw7Var.p;
        if (i3 != 1 && kw7Var.q > 0) {
            if (i3 == 2) {
                canvas.save();
                kw7 kw7Var2 = this.a;
                int iSin = (int) (Math.sin(Math.toRadians(kw7Var2.s)) * kw7Var2.r);
                kw7 kw7Var3 = this.a;
                canvas.translate(iSin, (int) (Math.cos(Math.toRadians(kw7Var3.s)) * kw7Var3.r));
                if (this.L0) {
                    RectF rectF2 = this.K0;
                    int iWidth = (int) (rectF2.width() - getBounds().width());
                    int iHeight = (int) (rectF2.height() - getBounds().height());
                    if (iWidth < 0 || iHeight < 0) {
                        throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.a.q * 2) + ((int) rectF2.width()) + iWidth, (this.a.q * 2) + ((int) rectF2.height()) + iHeight, Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                    float f3 = (getBounds().left - this.a.q) - iWidth;
                    float f4 = (getBounds().top - this.a.q) - iHeight;
                    canvas2.translate(-f3, -f4);
                    e(canvas2);
                    canvas.drawBitmap(bitmapCreateBitmap, f3, f4, (Paint) null);
                    bitmapCreateBitmap.recycle();
                    canvas.restore();
                } else {
                    e(canvas);
                    canvas.restore();
                }
            } else if (!kw7Var.a.d(h())) {
                path.isConvex();
            }
        }
        kw7 kw7Var4 = this.a;
        Paint.Style style = kw7Var4.u;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            f(canvas, paint, path, kw7Var4.a, h());
        }
        if (i()) {
            g(canvas);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public final void e(Canvas canvas) {
        this.o.cardinality();
        int i = this.a.r;
        Path path = this.Z;
        cad cadVar = this.E0;
        if (i != 0) {
            canvas.drawPath(path, cadVar.a);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            mad madVar = this.b[i2];
            int i3 = this.a.q;
            Matrix matrix = mad.b;
            madVar.a(matrix, cadVar, i3, canvas);
            this.c[i2].a(matrix, cadVar, this.a.q, canvas);
        }
        if (this.L0) {
            kw7 kw7Var = this.a;
            int iSin = (int) (Math.sin(Math.toRadians(kw7Var.s)) * kw7Var.r);
            kw7 kw7Var2 = this.a;
            int iCos = (int) (Math.cos(Math.toRadians(kw7Var2.s)) * kw7Var2.r);
            canvas.translate(-iSin, -iCos);
            canvas.drawPath(path, M0);
            canvas.translate(iSin, iCos);
        }
    }

    public final void f(Canvas canvas, Paint paint, Path path, ead eadVar, RectF rectF) {
        if (!eadVar.d(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = eadVar.f.a(rectF) * this.a.j;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    public void g(Canvas canvas) {
        Paint paint = this.D0;
        Path path = this.w0;
        ead eadVar = this.B0;
        RectF rectF = this.y0;
        rectF.set(h());
        float strokeWidth = i() ? paint.getStrokeWidth() / 2.0f : 0.0f;
        rectF.inset(strokeWidth, strokeWidth);
        f(canvas, paint, path, eadVar, rectF);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.a.l;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        kw7 kw7Var = this.a;
        if (kw7Var.p == 2) {
            return;
        }
        if (kw7Var.a.d(h())) {
            outline.setRoundRect(getBounds(), this.a.a.e.a(h()) * this.a.j);
            return;
        }
        RectF rectFH = h();
        Path path = this.Z;
        b(rectFH, path);
        if (Build.VERSION.SDK_INT >= 30) {
            an4.a(outline, path);
        } else {
            try {
                zm4.a(outline, path);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.a.h;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.z0;
        region.set(bounds);
        RectF rectFH = h();
        Path path = this.Z;
        b(rectFH, path);
        Region region2 = this.A0;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final RectF h() {
        RectF rectF = this.x0;
        rectF.set(getBounds());
        return rectF;
    }

    public final boolean i() {
        Paint.Style style = this.a.u;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.D0.getStrokeWidth() > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.X = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.a.f) != null && colorStateList.isStateful()) || (((colorStateList2 = this.a.e) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.a.d) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.a.c) != null && colorStateList4.isStateful())));
    }

    public final void j(Context context) {
        this.a.b = new zs4(context);
        q();
    }

    public final void k(float f) {
        kw7 kw7Var = this.a;
        if (kw7Var.n != f) {
            kw7Var.n = f;
            q();
        }
    }

    public final void l(ColorStateList colorStateList) {
        kw7 kw7Var = this.a;
        if (kw7Var.c != colorStateList) {
            kw7Var.c = colorStateList;
            onStateChange(getState());
        }
    }

    public final void m() {
        kw7 kw7Var = this.a;
        if (kw7Var.p != 2) {
            kw7Var.p = 2;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.a = new kw7(this.a);
        return this;
    }

    public final void n(ColorStateList colorStateList) {
        kw7 kw7Var = this.a;
        if (kw7Var.d != colorStateList) {
            kw7Var.d = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean o(int[] iArr) {
        boolean z;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.a.c == null || color2 == (colorForState2 = this.a.c.getColorForState(iArr, (color2 = (paint2 = this.C0).getColor())))) {
            z = false;
        } else {
            paint2.setColor(colorForState2);
            z = true;
        }
        if (this.a.d == null || color == (colorForState = this.a.d.getColorForState(iArr, (color = (paint = this.D0).getColor())))) {
            return z;
        }
        paint.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.X = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, defpackage.hfe
    public boolean onStateChange(int[] iArr) {
        boolean z = o(iArr) || p();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    public final boolean p() {
        PorterDuffColorFilter porterDuffColorFilter = this.H0;
        PorterDuffColorFilter porterDuffColorFilter2 = this.I0;
        kw7 kw7Var = this.a;
        this.H0 = c(kw7Var.f, kw7Var.g, this.C0, true);
        kw7 kw7Var2 = this.a;
        this.I0 = c(kw7Var2.e, kw7Var2.g, this.D0, false);
        kw7 kw7Var3 = this.a;
        if (kw7Var3.t) {
            int colorForState = kw7Var3.f.getColorForState(getState(), 0);
            cad cadVar = this.E0;
            cadVar.getClass();
            cadVar.d = j33.h(colorForState, 68);
            cadVar.e = j33.h(colorForState, 20);
            cadVar.f = j33.h(colorForState, 0);
            cadVar.a.setColor(cadVar.d);
        }
        return (Objects.equals(porterDuffColorFilter, this.H0) && Objects.equals(porterDuffColorFilter2, this.I0)) ? false : true;
    }

    public final void q() {
        kw7 kw7Var = this.a;
        float f = kw7Var.n + kw7Var.o;
        kw7Var.q = (int) Math.ceil(0.75f * f);
        this.a.r = (int) Math.ceil(f * 0.25f);
        p();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        kw7 kw7Var = this.a;
        if (kw7Var.l != i) {
            kw7Var.l = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.a.getClass();
        super.invalidateSelf();
    }

    @Override // defpackage.pad
    public final void setShapeAppearanceModel(ead eadVar) {
        this.a.a = eadVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.a.f = colorStateList;
        p();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        kw7 kw7Var = this.a;
        if (kw7Var.g != mode) {
            kw7Var.g = mode;
            p();
            super.invalidateSelf();
        }
    }

    public lw7(Context context, AttributeSet attributeSet, int i, int i2) {
        this(ead.b(context, attributeSet, i, i2).c());
    }

    public lw7(ead eadVar) {
        this(new kw7(eadVar));
    }

    public lw7(kw7 kw7Var) {
        pf8 pf8Var;
        this.b = new mad[4];
        this.c = new mad[4];
        this.o = new BitSet(8);
        this.Y = new Matrix();
        this.Z = new Path();
        this.w0 = new Path();
        this.x0 = new RectF();
        this.y0 = new RectF();
        this.z0 = new Region();
        this.A0 = new Region();
        Paint paint = new Paint(1);
        this.C0 = paint;
        Paint paint2 = new Paint(1);
        this.D0 = paint2;
        this.E0 = new cad();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            pf8Var = fad.a;
        } else {
            pf8Var = new pf8();
        }
        this.G0 = pf8Var;
        this.K0 = new RectF();
        this.L0 = true;
        this.a = kw7Var;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        p();
        o(getState());
        this.F0 = new lv1(21, this);
    }
}
