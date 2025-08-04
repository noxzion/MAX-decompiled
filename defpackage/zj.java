package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import one.me.rlottie.RLottieDrawable;

/* loaded from: classes2.dex */
public final class zj extends Drawable implements Animatable {
    public static final lu7 D0;
    public static final /* synthetic */ k77[] E0;
    public static final ThreadLocal F0;
    public static final t97 G0;
    public final r7e A0;
    public RLottieDrawable B0;
    public ContextScope C0;
    public final boolean X;
    public final zr7 Y;
    public final yj Z;
    public final int a;
    public final pj5 b;
    public final mi c;
    public final fi o;
    public final String w0;
    public final pf x0;
    public final t97 y0;
    public final Drawable z0;

    static {
        hc9 hc9Var = new hc9(zj.class, "state", "getState()Lone/me/sdk/animoji/AnimojiStateDrawable$State;");
        m7c.a.getClass();
        E0 = new k77[]{hc9Var};
        D0 = new lu7();
        F0 = ThreadLocal.withInitial(new tj(0));
        G0 = ez3.O(3, new m(6));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zj(Context context, int i, grd grdVar, mi miVar, fi fiVar) {
        this(context, i, grdVar, miVar, fiVar, true, MainDispatcherLoader.dispatcher);
        ha4 ha4Var = oi4.a;
    }

    public final void a(Canvas canvas, float f, float f2, float f3, Paint paint) {
        Canvas canvasBeginRecording;
        Drawable drawableB = b();
        canvas.save();
        float f4 = f3 - f2;
        canvas.translate(f, f4 > ((float) drawableB.getBounds().height()) ? (f4 / 2) - (drawableB.getBounds().height() / 2) : f3 - drawableB.getBounds().height());
        if (this.X && paint.getAlpha() != 255) {
            paint.setAlpha(255);
        }
        RLottieDrawable rLottieDrawable = this.B0;
        if (drawableB == rLottieDrawable) {
            Picture picture = (Picture) F0.get();
            if (picture != null) {
                try {
                    canvasBeginRecording = picture.beginRecording(((RLottieDrawable) drawableB).getBounds().width(), ((RLottieDrawable) drawableB).getBounds().height());
                } catch (IllegalStateException unused) {
                    picture.endRecording();
                    RLottieDrawable rLottieDrawable2 = (RLottieDrawable) drawableB;
                    canvasBeginRecording = picture.beginRecording(rLottieDrawable2.getBounds().width(), rLottieDrawable2.getBounds().height());
                }
            } else {
                canvasBeginRecording = null;
            }
            try {
                ((RLottieDrawable) drawableB).draw(canvasBeginRecording, paint);
            } catch (IllegalStateException e) {
                udd.s(zj.class.getName(), "fail to draw drawable", e);
                if (h0e.R(e.toString(), "Underflow in restore", false) && isRunning()) {
                    d();
                }
            }
            if (picture != null) {
                picture.endRecording();
            }
        } else {
            drawableB.setAlpha(paint.getAlpha());
            drawableB.draw(canvas);
        }
        canvas.restore();
        if (rLottieDrawable == null || drawableB != rLottieDrawable) {
            return;
        }
        Bitmap renderingBitmap = rLottieDrawable.getRenderingBitmap();
        if (renderingBitmap != null) {
            canvas.save();
            canvas.translate(f, f3 - rLottieDrawable.getBounds().height());
            canvas.scale(rLottieDrawable.getBounds().width() / rLottieDrawable.getIntrinsicWidth(), rLottieDrawable.getBounds().height() / rLottieDrawable.getIntrinsicHeight());
            canvas.drawBitmap(renderingBitmap, 0.0f, 0.0f, paint);
            canvas.restore();
            return;
        }
        String name = zj.class.getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.Z, name, rf0.h("Can't draw lottie because bitmap is null. Draw static, url:", rLottieDrawable.getCurrentUrl()), null);
        }
        r7e r7eVar = this.A0;
        (r7eVar.a() ? (Drawable) r7eVar.getValue() : this.z0).draw(canvas);
        d();
    }

    public final Drawable b() {
        k77 k77Var = E0[0];
        int iOrdinal = ((uj) this.Z.b).ordinal();
        Drawable drawable = this.z0;
        if (iOrdinal == 0) {
            return drawable;
        }
        if (iOrdinal == 1) {
            return (Drawable) this.A0.getValue();
        }
        if (iOrdinal != 2) {
            throw new NoWhenBranchMatchedException();
        }
        RLottieDrawable rLottieDrawable = this.B0;
        if (rLottieDrawable == null) {
            return drawable;
        }
        if (!(!rLottieDrawable.isLoadingFailed())) {
            rLottieDrawable = null;
        }
        return rLottieDrawable != null ? rLottieDrawable : drawable;
    }

    public final void c(String str) {
        gye gyeVar = (gye) this.A0.getValue();
        gyeVar.c(null, str);
        ln4 ln4Var = gyeVar.a.o;
        ln4Var.getClass();
        ((y66) ln4Var).i(this.z0, 1);
        gyeVar.invalidateSelf();
        gyeVar.c = new ka(this, 1, gyeVar);
        e(uj.b);
    }

    public final void d() {
        Drawable drawableB = b();
        RLottieDrawable rLottieDrawable = this.B0;
        if (drawableB != rLottieDrawable) {
            b().invalidateSelf();
        } else if (rLottieDrawable != null) {
            rLottieDrawable.invalidateInternal();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float fHeight = getBounds().height();
        D0.getClass();
        a(canvas, 0.0f, 0.0f, fHeight, (Paint) G0.getValue());
    }

    public final void e(uj ujVar) {
        this.Z.o1(this, E0[0], ujVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zj) {
            return hhd.f(this.b, ((zj) obj).b);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return b().getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return b().getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return b().getOpacity();
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + zj.class.hashCode();
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        d();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawableB = b();
        RLottieDrawable rLottieDrawable = this.B0;
        return drawableB == rLottieDrawable && rLottieDrawable != null && rLottieDrawable.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        b().setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        r7e r7eVar = this.A0;
        if (r7eVar.a()) {
            ((gye) r7eVar.getValue()).setBounds(i, i2, i3, i4);
        }
        this.z0.setBounds(i, i2, i3, i4);
        RLottieDrawable rLottieDrawable = this.B0;
        if (rLottieDrawable != null) {
            rLottieDrawable.setBounds(i, i2, i3, i4);
        }
        super.setBounds(i, i2, i3, i4);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        b().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        udd.q(zj.class.getName(), "start");
        if (!n1g.A(this.C0)) {
            this.C0 = n1g.a(x87.c().plus(this.Y));
            ez3.N(new ck5(new ik5(this.b, 2), new xj(this, null), 5), this.C0);
        }
        Drawable drawable = this.z0;
        pf pfVar = this.x0;
        drawable.setCallback(pfVar);
        RLottieDrawable rLottieDrawable = this.B0;
        if (rLottieDrawable != null) {
            rLottieDrawable.setCallback(pfVar);
        }
        r7e r7eVar = this.A0;
        if (r7eVar.a()) {
            ((gye) r7eVar.getValue()).setCallback(pfVar);
        }
        RLottieDrawable rLottieDrawable2 = this.B0;
        if (rLottieDrawable2 != null) {
            rLottieDrawable2.invalidateInternal();
        }
        Drawable drawableB = b();
        RLottieDrawable rLottieDrawable3 = this.B0;
        if (drawableB != rLottieDrawable3 || rLottieDrawable3 == null) {
            return;
        }
        rLottieDrawable3.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        udd.q(zj.class.getName(), "stop");
        n1g.c(this.C0, null);
        this.z0.setCallback(null);
        RLottieDrawable rLottieDrawable = this.B0;
        if (rLottieDrawable != null) {
            rLottieDrawable.setCallback(null);
        }
        r7e r7eVar = this.A0;
        if (r7eVar.a()) {
            ((gye) r7eVar.getValue()).setCallback(null);
        }
        RLottieDrawable rLottieDrawable2 = this.B0;
        if (rLottieDrawable2 != null) {
            rLottieDrawable2.stop();
        }
    }

    public zj(Context context, int i, pj5 pj5Var, mi miVar, fi fiVar, boolean z, zr7 zr7Var) {
        Drawable drawable;
        this.a = i;
        this.b = pj5Var;
        this.c = miVar;
        this.o = fiVar;
        this.X = z;
        this.Y = zr7Var;
        this.Z = new yj(this);
        this.w0 = zj.class.getName();
        this.x0 = new pf(1, this);
        t97 t97VarO = ez3.O(3, new c6(6, this));
        this.y0 = t97VarO;
        if (miVar instanceof ki) {
            drawable = ((ki) miVar).a;
        } else if (miVar instanceof li) {
            drawable = (dw4) t97VarO.getValue();
        } else {
            throw new NoWhenBranchMatchedException();
        }
        this.z0 = drawable;
        this.A0 = new r7e(new x2(context, 1, this));
        this.C0 = n1g.a(x87.c().plus(zr7Var));
        ez3.N(new ck5(new ik5(pj5Var, 2), new xj(this, null), 5), this.C0);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(Rect rect) {
        r7e r7eVar = this.A0;
        if (r7eVar.a()) {
            ((gye) r7eVar.getValue()).setBounds(rect);
        }
        this.z0.setBounds(rect);
        RLottieDrawable rLottieDrawable = this.B0;
        if (rLottieDrawable != null) {
            rLottieDrawable.setBounds(rect);
        }
        super.setBounds(b().getBounds());
    }
}
