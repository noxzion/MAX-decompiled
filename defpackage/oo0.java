package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes2.dex */
public final class oo0 extends Drawable {
    public static final int[] n = new int[2];
    public static final int[] o = new int[2];
    public final int a;
    public final boolean b;
    public ko0 c;
    public final r7e d;
    public final mo0 e;
    public boolean f;
    public Bitmap g;
    public lo0 h;
    public s16 i;
    public s16 j;
    public final float k;
    public boolean l;
    public final no0 m;

    public oo0(Context context, int i, float f, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = (z2 || Build.VERSION.SDK_INT < 31) ? new gce(context) : new n7a();
        this.d = new r7e(new b5(context, 5));
        this.e = new mo0(0, this);
        this.k = f;
        this.m = new no0(this, context, z2);
    }

    public final View a() {
        Object callback = getCallback();
        while (callback != null) {
            if (callback instanceof Drawable) {
                callback = ((Drawable) callback).getCallback();
            }
            if (callback instanceof View) {
                return (View) callback;
            }
        }
        return null;
    }

    public final void b(boolean z) {
        View rootView;
        View viewA = a();
        if (viewA == null || (rootView = viewA.getRootView()) == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = viewA.getViewTreeObserver();
        mo0 mo0Var = this.e;
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnPreDrawListener(mo0Var);
        }
        ViewTreeObserver viewTreeObserver2 = rootView.getViewTreeObserver();
        if (viewTreeObserver2 != null) {
            viewTreeObserver2.removeOnPreDrawListener(mo0Var);
        }
        if (z) {
            rootView.getViewTreeObserver().addOnPreDrawListener(mo0Var);
            if (hhd.f(rootView.getWindowId(), viewA.getWindowId())) {
                return;
            }
            viewA.getViewTreeObserver().addOnPreDrawListener(mo0Var);
        }
    }

    public final void c() {
        Bitmap bitmap;
        View viewA;
        ko0 ko0Var;
        lo0 lo0Var = this.h;
        if (lo0Var == null || (bitmap = this.g) == null || (viewA = a()) == null || (ko0Var = this.c) == null) {
            return;
        }
        View rootView = viewA.getRootView();
        bitmap.eraseColor(0);
        lo0Var.save();
        s16 s16Var = this.i;
        if (s16Var != null) {
            s16Var.invoke();
        }
        int[] iArr = n;
        rootView.getLocationOnScreen(iArr);
        int[] iArr2 = o;
        viewA.getLocationOnScreen(iArr2);
        int i = iArr2[0] - iArr[0];
        int i2 = iArr2[1] - iArr[1];
        float height = viewA.getHeight() / bitmap.getHeight();
        float width = viewA.getWidth() / bitmap.getWidth();
        lo0Var.translate((-i) / width, (-i2) / height);
        float f = 1;
        lo0Var.scale(f / width, f / height);
        try {
            rootView.draw(lo0Var);
        } catch (Throwable th) {
            udd.S(oo0.class.getName(), "fail to draw blur", th);
        }
        lo0Var.restore();
        if (!bitmap.isRecycled()) {
            ko0Var.d(bitmap, this.k);
            this.f = true;
        }
        s16 s16Var2 = this.j;
        if (s16Var2 != null) {
            s16Var2.invoke();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        if (!this.f || (canvas instanceof lo0) || (bitmap = this.g) == null || bitmap.isRecycled()) {
            return;
        }
        int iSave = canvas.save();
        canvas.scale(getBounds().width() / bitmap.getWidth(), getBounds().height() / bitmap.getHeight(), 0.0f, 0.0f);
        try {
            if (canvas.isHardwareAccelerated()) {
                ko0 ko0Var = this.c;
                if (ko0Var != null) {
                    ko0Var.c(canvas, bitmap);
                }
            } else {
                ((gce) this.d.getValue()).c(canvas, bitmap);
            }
            canvas.restoreToCount(iSave);
            int i = this.a;
            if (i != 0) {
                canvas.drawColor(i);
            }
        } catch (Throwable th) {
            canvas.restoreToCount(iSave);
            throw th;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        c();
        if (this.l) {
            return;
        }
        View viewA = a();
        if (viewA != null) {
            viewA.addOnAttachStateChangeListener(this.m);
        }
        this.l = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        b(this.b);
        int iWidth = rect.width();
        int iHeight = rect.height();
        if (((int) Math.ceil(iWidth / 6.0f)) == 0 || ((int) Math.ceil(iHeight / 6.0f)) == 0) {
            return;
        }
        this.f = false;
        int iCeil = (int) Math.ceil(rect.width() / 6.0f);
        int i = iCeil % 64;
        if (i != 0) {
            iCeil = (iCeil - i) + 64;
        }
        int iCeil2 = (int) Math.ceil(rect.height() / (rect.width() / iCeil));
        Bitmap bitmapCreateBitmap = this.g;
        if (bitmapCreateBitmap == null || bitmapCreateBitmap.isRecycled() || iCeil >= bitmapCreateBitmap.getWidth() || iCeil2 >= bitmapCreateBitmap.getHeight()) {
            bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
            Bitmap bitmap = this.g;
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.g = bitmapCreateBitmap;
        } else {
            bitmapCreateBitmap.reconfigure(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
        }
        this.h = new lo0(bitmapCreateBitmap);
        c();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        ko0 ko0Var = this.c;
        if (ko0Var != null) {
            ko0Var.a(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
