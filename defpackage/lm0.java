package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.facebook.animated.gif.GifImage;

/* loaded from: classes.dex */
public final class lm0 implements vf {
    public int A0;
    public final boolean X;
    public final sm0 Y;
    public final j54 Z;
    public final mxa a;
    public final rm0 b;
    public final gg c;
    public final te o;
    public final Bitmap.Config w0 = Bitmap.Config.ARGB_8888;
    public final Paint x0 = new Paint(6);
    public Rect y0;
    public int z0;

    public lm0(mxa mxaVar, rm0 rm0Var, za6 za6Var, te teVar, boolean z, sm0 sm0Var, j54 j54Var) {
        this.a = mxaVar;
        this.b = rm0Var;
        this.c = za6Var;
        this.o = teVar;
        this.X = z;
        this.Y = sm0Var;
        this.Z = j54Var;
        new Path();
        new Matrix();
        e();
    }

    @Override // defpackage.vf
    public final void B(Rect rect) {
        this.y0 = rect;
        te teVar = this.o;
        ue ueVar = (ue) teVar.c;
        if (!ue.a((GifImage) ueVar.e, rect).equals((Rect) ueVar.f)) {
            ueVar = new ue((qr4) ueVar.c, (stf) ueVar.d, rect, ueVar.b);
        }
        if (ueVar != ((ue) teVar.c)) {
            teVar.c = ueVar;
            teVar.o = new e06(ueVar, teVar.a, (e3) teVar.X);
        }
        e();
    }

    @Override // defpackage.vf
    public final int F() {
        return this.z0;
    }

    @Override // defpackage.vf
    public final void G(hs1 hs1Var) {
    }

    @Override // defpackage.vf
    public final boolean H(Drawable drawable, Canvas canvas, int i) throws Throwable {
        j54 j54Var;
        sm0 sm0Var;
        boolean zD = d(canvas, i, 0);
        if (!this.X && (j54Var = this.Z) != null && (sm0Var = this.Y) != null) {
            sm0Var.o(j54Var, this.b, this, i, null);
        }
        return zD;
    }

    @Override // defpackage.gg
    public final int I() {
        return this.c.I();
    }

    @Override // defpackage.vf
    public final void a(int i) {
        this.x0.setAlpha(i);
    }

    public final boolean b(int i, e13 e13Var, Canvas canvas, int i2) {
        if (e13Var == null || !e13.n0(e13Var)) {
            return false;
        }
        Bitmap bitmap = (Bitmap) e13Var.e0();
        Rect rect = this.y0;
        Paint paint = this.x0;
        if (rect == null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        } else {
            rect.width();
            rect.height();
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
        }
        if (i2 == 3 || this.X) {
            return true;
        }
        this.b.r(i, e13Var);
        return true;
    }

    @Override // defpackage.gg
    public final int c() {
        return this.c.c();
    }

    @Override // defpackage.vf
    public final void clear() {
        if (!this.X) {
            this.b.clear();
            return;
        }
        sm0 sm0Var = this.Y;
        if (sm0Var != null) {
            sm0Var.q();
        }
    }

    public final boolean d(Canvas canvas, int i, int i2) throws Throwable {
        e13 e13VarV;
        boolean zB;
        boolean zD;
        boolean zD2;
        e13 e13Var = null;
        try {
            boolean z = false;
            int i3 = 1;
            if (this.X) {
                sm0 sm0Var = this.Y;
                e13 e13VarP = sm0Var != null ? sm0Var.p(i, canvas.getWidth(), canvas.getHeight()) : null;
                if (e13VarP != null) {
                    try {
                        if (e13VarP.m0()) {
                            Bitmap bitmap = (Bitmap) e13VarP.e0();
                            Rect rect = this.y0;
                            Paint paint = this.x0;
                            if (rect == null) {
                                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                            } else {
                                rect.width();
                                rect.height();
                                canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
                            }
                            e13.S(e13VarP);
                            return true;
                        }
                    } catch (Throwable th) {
                        th = th;
                        e13Var = e13VarP;
                        e13.S(e13Var);
                        throw th;
                    }
                }
                if (sm0Var != null) {
                    sm0Var.r(canvas.getWidth(), canvas.getHeight());
                }
                e13.S(e13VarP);
                return false;
            }
            rm0 rm0Var = this.b;
            if (i2 != 0) {
                te teVar = this.o;
                if (i2 == 1) {
                    e13VarV = rm0Var.u();
                    if (e13VarV == null || !e13VarV.m0()) {
                        zD = false;
                    } else {
                        zD = teVar.d((Bitmap) e13VarV.e0(), i);
                        if (!zD) {
                            e13.S(e13VarV);
                        }
                    }
                    if (zD && b(i, e13VarV, canvas, 1)) {
                        z = true;
                    }
                    zB = z;
                    i3 = 2;
                } else if (i2 == 2) {
                    try {
                        e13VarV = this.a.c(this.z0, this.A0, this.w0);
                        if (e13VarV == null || !e13VarV.m0()) {
                            zD2 = false;
                        } else {
                            zD2 = teVar.d((Bitmap) e13VarV.e0(), i);
                            if (!zD2) {
                                e13.S(e13VarV);
                            }
                        }
                        if (zD2 && b(i, e13VarV, canvas, 2)) {
                            z = true;
                        }
                        zB = z;
                        i3 = 3;
                    } catch (RuntimeException e) {
                        m75.i(lm0.class, "Failed to create frame bitmap", e);
                        return false;
                    }
                } else {
                    if (i2 != 3) {
                        return false;
                    }
                    e13VarV = rm0Var.q();
                    zB = b(i, e13VarV, canvas, 3);
                    i3 = -1;
                }
            } else {
                e13VarV = rm0Var.v(i);
                zB = b(i, e13VarV, canvas, 0);
            }
            e13.S(e13VarV);
            return (zB || i3 == -1) ? zB : d(canvas, i, i3);
        } catch (Throwable th2) {
            th = th2;
            e13.S(e13Var);
            throw th;
        }
    }

    public final void e() {
        te teVar = this.o;
        int iK = ((GifImage) ((ue) teVar.c).e).k();
        this.z0 = iK;
        if (iK == -1) {
            Rect rect = this.y0;
            this.z0 = rect != null ? rect.width() : -1;
        }
        int iH = ((GifImage) ((ue) teVar.c).e).h();
        this.A0 = iH;
        if (iH == -1) {
            Rect rect2 = this.y0;
            this.A0 = rect2 != null ? rect2.height() : -1;
        }
    }

    @Override // defpackage.vf
    public final void h(ColorFilter colorFilter) {
        this.x0.setColorFilter(colorFilter);
    }

    @Override // defpackage.gg
    public final int i() {
        return this.c.i();
    }

    @Override // defpackage.gg
    public final int o(int i) {
        return this.c.o(i);
    }

    @Override // defpackage.vf
    public final int s() {
        return this.A0;
    }
}
