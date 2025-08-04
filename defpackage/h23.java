package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;

/* loaded from: classes2.dex */
public final class h23 extends vf8 implements p13 {
    public final v13 G0;

    public h23(Context context) {
        super(context);
        this.G0 = new v13(context, this);
        setTransitionGroup(true);
    }

    @Override // defpackage.f78
    public final int b(int i, int i2) {
        v13 v13Var = this.G0;
        int i3 = v13Var.c;
        v13Var.b(i, i2);
        return v13Var.d;
    }

    @Override // defpackage.ho8
    public final void d(MotionEvent motionEvent, int[] iArr) {
        this.G0.e(a24.X(motionEvent.getX()), a24.X(motionEvent.getY()), iArr);
    }

    @Override // defpackage.vfe, defpackage.ho8
    public final boolean h(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        if (Looper.getMainLooper().isCurrentThread()) {
            super.invalidateDrawable(drawable);
            return;
        }
        Handler handler = getHandler();
        if (handler != null) {
            handler.postAtFrontOfQueue(new d23(this, drawable, 0));
        } else {
            post(new e23(this, drawable, 0));
        }
    }

    @Override // defpackage.ho8
    public final q13 n(MotionEvent motionEvent) {
        return this.G0.a(a24.X(motionEvent.getX()), a24.X(motionEvent.getY()));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        float f = 2;
        float f2 = (measuredWidth - ((dh4.c().getDisplayMetrics().density * 1.0f) * f)) / measuredWidth;
        float f3 = (measuredHeight - ((1.0f * dh4.c().getDisplayMetrics().density) * f)) / measuredHeight;
        Matrix matrixA = b28.a();
        matrixA.reset();
        matrixA.setScale(f2, f3, measuredWidth / 2.0f, measuredHeight / 2.0f);
        Path pathB = b28.b();
        pathB.reset();
        pathB.set(((on8) getBackground()).a());
        pathB.transform(b28.a());
        Path pathB2 = b28.b();
        int iSave = canvas.save();
        canvas.clipPath(pathB2);
        try {
            dispatchDraw(canvas);
            v13 v13Var = this.G0;
            int length = v13Var.h.length;
            for (int i = 0; i < length; i++) {
                lfc lfcVarE = v13Var.e.c(i).e();
                if (lfcVarE != null) {
                    lfcVarE.draw(canvas);
                }
            }
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        this.G0.e.r();
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        this.G0.e.t();
    }

    @Override // defpackage.f78
    public final long s(int i, int i2, int i3, int i4) {
        v13 v13Var = this.G0;
        v13Var.c(i2);
        return az6.a(v13Var.c, v13Var.d);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        if (Looper.getMainLooper().isCurrentThread()) {
            super.scheduleDrawable(drawable, runnable, j);
            return;
        }
        Handler handler = getHandler();
        if (handler != null) {
            handler.postAtFrontOfQueue(new f23(this, drawable, runnable, j, 0));
        } else {
            post(new f23(this, drawable, runnable, j, 1));
        }
    }

    public void setOnFinalImageSetCallback(u16 u16Var) {
        this.G0.g = u16Var;
    }

    @Override // defpackage.f78
    public final void u(sy7 sy7Var) {
        w13 w13Var = (w13) sy7Var;
        float[] fArr = w13Var.a;
        v13 v13Var = this.G0;
        v13Var.h = fArr;
        v13Var.f.o1(v13Var, v13.k[0], w13Var.b);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (Looper.getMainLooper().isCurrentThread()) {
            super.unscheduleDrawable(drawable, runnable);
            return;
        }
        Handler handler = getHandler();
        if (handler != null) {
            handler.postAtFrontOfQueue(new g23(this, drawable, runnable, 0));
        } else {
            post(new g23(this, drawable, runnable, 1));
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.G0.g(drawable) || super.verifyDrawable(drawable);
    }

    @Override // android.view.View
    public final void unscheduleDrawable(Drawable drawable) {
        if (Looper.getMainLooper().isCurrentThread()) {
            super.unscheduleDrawable(drawable);
            return;
        }
        Handler handler = getHandler();
        if (handler != null) {
            handler.postAtFrontOfQueue(new d23(this, drawable, 1));
        } else {
            post(new e23(this, drawable, 1));
        }
    }
}
