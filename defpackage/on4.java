package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ImageView;

/* loaded from: classes.dex */
public abstract class on4 extends ImageView {
    public static boolean y0 = false;
    public final ms a;
    public float b;
    public mn4 c;
    public boolean o;
    public boolean w0;
    public Object x0;

    public on4(Context context) {
        super(context);
        this.a = new ms(0);
        this.b = 0.0f;
        this.o = false;
        this.w0 = false;
        this.x0 = null;
        g(context);
    }

    public static void setGlobalLegacyVisibilityHandlingEnabled(boolean z) {
        y0 = z;
    }

    public final void g(Context context) {
        try {
            n06.s();
            if (this.o) {
                n06.s();
                return;
            }
            boolean z = true;
            this.o = true;
            this.c = new mn4(null);
            ColorStateList imageTintList = getImageTintList();
            if (imageTintList == null) {
                n06.s();
                return;
            }
            setColorFilter(imageTintList.getDefaultColor());
            if (!y0 || context.getApplicationInfo().targetSdkVersion < 24) {
                z = false;
            }
            this.w0 = z;
            n06.s();
        } catch (Throwable th) {
            n06.s();
            throw th;
        }
    }

    public float getAspectRatio() {
        return this.b;
    }

    public gn4 getController() {
        return this.c.X;
    }

    public Object getExtraData() {
        return this.x0;
    }

    public ln4 getHierarchy() {
        ln4 ln4Var = this.c.o;
        ln4Var.getClass();
        return ln4Var;
    }

    public Drawable getTopLevelDrawable() {
        return this.c.e();
    }

    public final void h() {
        Drawable drawable;
        if (!this.w0 || (drawable = getDrawable()) == null) {
            return;
        }
        drawable.setVisible(getVisibility() == 0, false);
    }

    public void j() {
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        h();
        this.c.g();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
        this.c.h();
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        h();
        this.c.g();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        ms msVar = this.a;
        msVar.b = i;
        msVar.c = i2;
        float f = this.b;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (f > 0.0f && layoutParams != null) {
            int i3 = layoutParams.height;
            if (i3 == 0 || i3 == -2) {
                msVar.c = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(msVar.b) - paddingRight) / f) + paddingBottom), msVar.c), 1073741824);
            } else {
                int i4 = layoutParams.width;
                if (i4 == 0 || i4 == -2) {
                    msVar.b = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(msVar.c) - paddingBottom) * f) + paddingRight), msVar.b), 1073741824);
                }
            }
        }
        super.onMeasure(msVar.b, msVar.c);
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        h();
        this.c.h();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        f76 f76Var;
        mn4 mn4Var = this.c;
        if (mn4Var.f()) {
            k0 k0Var = (k0) mn4Var.X;
            k0Var.getClass();
            boolean zI = m75.a.i(2);
            Class cls = k0.x;
            if (zI) {
                m75.f(cls, "controller %x %s: onTouchEvent %s", Integer.valueOf(System.identityHashCode(k0Var)), k0Var.j, motionEvent);
            }
            g76 g76Var = k0Var.e;
            if (g76Var != null && (g76Var.c || k0Var.q())) {
                g76 g76Var2 = k0Var.e;
                g76Var2.getClass();
                int action = motionEvent.getAction();
                if (action != 0) {
                    float f = g76Var2.b;
                    if (action == 1) {
                        g76Var2.c = false;
                        if (Math.abs(motionEvent.getX() - g76Var2.f) > f || Math.abs(motionEvent.getY() - g76Var2.g) > f) {
                            g76Var2.d = false;
                        }
                        if (g76Var2.d && motionEvent.getEventTime() - g76Var2.e <= ViewConfiguration.getLongPressTimeout() && (f76Var = g76Var2.a) != null) {
                            k0 k0Var2 = (k0) f76Var;
                            if (m75.a.i(2)) {
                                m75.e(cls, "controller %x %s: onClick", Integer.valueOf(System.identityHashCode(k0Var2)), k0Var2.j);
                            }
                            if (k0Var2.q()) {
                                k0Var2.d.c++;
                                y66 y66Var = k0Var2.h;
                                y66Var.f.o(y66Var.a);
                                y66Var.g();
                                k0Var2.r();
                            }
                        }
                        g76Var2.d = false;
                    } else if (action != 2) {
                        if (action == 3) {
                            g76Var2.c = false;
                            g76Var2.d = false;
                        }
                    } else if (Math.abs(motionEvent.getX() - g76Var2.f) > f || Math.abs(motionEvent.getY() - g76Var2.g) > f) {
                        g76Var2.d = false;
                    }
                } else {
                    g76Var2.c = true;
                    g76Var2.d = true;
                    g76Var2.e = motionEvent.getEventTime();
                    g76Var2.f = motionEvent.getX();
                    g76Var2.g = motionEvent.getY();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        h();
    }

    public void setAspectRatio(float f) {
        if (f == this.b) {
            return;
        }
        this.b = f;
        requestLayout();
    }

    public void setController(gn4 gn4Var) {
        this.c.i(gn4Var);
        super.setImageDrawable(this.c.e());
    }

    public void setExtraData(Object obj) {
        this.x0 = obj;
    }

    public void setHierarchy(ln4 ln4Var) {
        this.c.j(ln4Var);
        super.setImageDrawable(this.c.e());
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageBitmap(Bitmap bitmap) {
        g(getContext());
        this.c.i(null);
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageDrawable(Drawable drawable) {
        g(getContext());
        this.c.i(null);
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageResource(int i) {
        g(getContext());
        this.c.i(null);
        super.setImageResource(i);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageURI(Uri uri) {
        g(getContext());
        this.c.i(null);
        super.setImageURI(uri);
    }

    public void setLegacyVisibilityHandlingEnabled(boolean z) {
        this.w0 = z;
    }

    @Override // android.view.View
    public final String toString() {
        jg8 jg8VarX = at7.X(this);
        mn4 mn4Var = this.c;
        jg8VarX.h(mn4Var != null ? mn4Var.toString() : "<no holder set>", "holder");
        return jg8VarX.toString();
    }

    public on4(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ms(0);
        this.b = 0.0f;
        this.o = false;
        this.w0 = false;
        this.x0 = null;
        g(context);
    }

    public on4(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new ms(0);
        this.b = 0.0f;
        this.o = false;
        this.w0 = false;
        this.x0 = null;
        g(context);
    }
}
