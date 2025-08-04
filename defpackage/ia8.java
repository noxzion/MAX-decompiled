package defpackage;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.View;
import androidx.fragment.app.b;
import androidx.fragment.app.c;
import androidx.mediarouter.app.MediaRouteChooserDialogFragment;
import androidx.mediarouter.app.MediaRouteControllerDialogFragment;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class ia8 extends View {
    public static fa8 I0;
    public static final SparseArray J0 = new SparseArray(2);
    public static final int[] K0 = {R.attr.state_checked};
    public static final int[] L0 = {R.attr.state_checkable};
    public int A0;
    public int B0;
    public int C0;
    public final ColorStateList D0;
    public final int E0;
    public final int F0;
    public boolean G0;
    public boolean H0;
    public final yb8 a;
    public final ga8 b;
    public qb8 c;
    public ua8 o;
    public boolean w0;
    public int x0;
    public ha8 y0;
    public Drawable z0;

    public ia8(Context context) {
        Drawable.ConstantState constantState;
        int i = 0;
        int i2 = tlb.mediaRouteButtonStyle;
        int i3 = fc8.a;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, fc8.f(context));
        int iH = fc8.h(contextThemeWrapper, tlb.mediaRouteTheme);
        super(iH != 0 ? new ContextThemeWrapper(contextThemeWrapper, iH) : contextThemeWrapper, null, i2);
        this.c = qb8.c;
        this.o = ua8.a;
        this.x0 = 0;
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(null, mwb.MediaRouteButton, i2, 0);
        int[] iArr = mwb.MediaRouteButton;
        WeakHashMap weakHashMap = eaf.a;
        z9f.d(this, context2, iArr, null, typedArrayObtainStyledAttributes, i2, 0);
        if (isInEditMode()) {
            this.a = null;
            this.b = null;
            this.z0 = am7.n(context2, typedArrayObtainStyledAttributes.getResourceId(mwb.MediaRouteButton_externalRouteEnabledDrawableStatic, 0));
            return;
        }
        this.a = yb8.d(context2);
        this.b = new ga8(this, i);
        yb8.b();
        xb8 xb8VarF = yb8.c().f();
        int i4 = xb8VarF.d() ^ true ? xb8VarF.h : 0;
        this.C0 = i4;
        this.B0 = i4;
        if (I0 == null) {
            I0 = new fa8(context2.getApplicationContext());
        }
        this.D0 = typedArrayObtainStyledAttributes.getColorStateList(mwb.MediaRouteButton_mediaRouteButtonTint);
        this.E0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(mwb.MediaRouteButton_android_minWidth, 0);
        this.F0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(mwb.MediaRouteButton_android_minHeight, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(mwb.MediaRouteButton_externalRouteEnabledDrawableStatic, 0);
        this.A0 = typedArrayObtainStyledAttributes.getResourceId(mwb.MediaRouteButton_externalRouteEnabledDrawable, 0);
        typedArrayObtainStyledAttributes.recycle();
        int i5 = this.A0;
        SparseArray sparseArray = J0;
        if (i5 != 0 && (constantState = (Drawable.ConstantState) sparseArray.get(i5)) != null) {
            setRemoteIndicatorDrawable(constantState.newDrawable());
        }
        if (this.z0 == null) {
            if (resourceId != 0) {
                Drawable.ConstantState constantState2 = (Drawable.ConstantState) sparseArray.get(resourceId);
                if (constantState2 != null) {
                    setRemoteIndicatorDrawableInternal(constantState2.newDrawable());
                } else {
                    ha8 ha8Var = new ha8(this, resourceId, getContext());
                    this.y0 = ha8Var;
                    ha8Var.executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
                }
            } else {
                a();
            }
        }
        e();
        setClickable(true);
    }

    private Activity getActivity() {
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    private c getFragmentManager() {
        Activity activity = getActivity();
        if (activity instanceof b) {
            return ((b) activity).P();
        }
        return null;
    }

    public final void a() {
        if (this.A0 > 0) {
            ha8 ha8Var = this.y0;
            if (ha8Var != null) {
                ha8Var.cancel(false);
            }
            ha8 ha8Var2 = new ha8(this, this.A0, getContext());
            this.y0 = ha8Var2;
            this.A0 = 0;
            ha8Var2.executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
        }
    }

    public final void b() {
        this.a.getClass();
        yb8.b();
        xb8 xb8VarF = yb8.c().f();
        boolean z = true;
        boolean z2 = !xb8VarF.d();
        int i = z2 ? xb8VarF.h : 0;
        if (this.C0 != i) {
            this.C0 = i;
            e();
            refreshDrawableState();
        }
        if (i == 1) {
            a();
        }
        if (this.w0) {
            if (!this.G0 && !z2 && !yb8.e(this.c)) {
                z = false;
            }
            setEnabled(z);
        }
    }

    public final void c() {
        int i = this.x0;
        if (i == 0 && !this.G0 && !I0.b) {
            i = 4;
        }
        super.setVisibility(i);
        Drawable drawable = this.z0;
        if (drawable != null) {
            drawable.setVisible(getVisibility() == 0, false);
        }
    }

    public final boolean d() {
        if (!this.w0) {
            return false;
        }
        yb8 yb8Var = this.a;
        yb8Var.getClass();
        yb8.b();
        yb8.c();
        c fragmentManager = getFragmentManager();
        if (fragmentManager == null) {
            throw new IllegalStateException("The activity must be a subclass of FragmentActivity");
        }
        yb8Var.getClass();
        yb8.b();
        if (yb8.c().f().d()) {
            if (fragmentManager.E("android.support.v7.mediarouter:MediaRouteChooserDialogFragment") != null) {
                return false;
            }
            this.o.getClass();
            MediaRouteChooserDialogFragment mediaRouteChooserDialogFragment = new MediaRouteChooserDialogFragment();
            qb8 qb8Var = this.c;
            if (qb8Var == null) {
                throw new IllegalArgumentException("selector must not be null");
            }
            mediaRouteChooserDialogFragment.m1();
            if (!mediaRouteChooserDialogFragment.H1.equals(qb8Var)) {
                mediaRouteChooserDialogFragment.H1 = qb8Var;
                Bundle bundle = mediaRouteChooserDialogFragment.Z;
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putBundle("selector", qb8Var.a);
                mediaRouteChooserDialogFragment.Y0(bundle);
                fn fnVar = mediaRouteChooserDialogFragment.G1;
                if (fnVar != null) {
                    if (mediaRouteChooserDialogFragment.F1) {
                        ((ab8) fnVar).h(qb8Var);
                    } else {
                        ((ka8) fnVar).h(qb8Var);
                    }
                }
            }
            hd0 hd0Var = new hd0(fragmentManager);
            hd0Var.f(0, mediaRouteChooserDialogFragment, "android.support.v7.mediarouter:MediaRouteChooserDialogFragment", 1);
            hd0Var.d(true);
        } else {
            if (fragmentManager.E("android.support.v7.mediarouter:MediaRouteControllerDialogFragment") != null) {
                return false;
            }
            this.o.getClass();
            MediaRouteControllerDialogFragment mediaRouteControllerDialogFragment = new MediaRouteControllerDialogFragment();
            qb8 qb8Var2 = this.c;
            if (qb8Var2 == null) {
                throw new IllegalArgumentException("selector must not be null");
            }
            if (mediaRouteControllerDialogFragment.H1 == null) {
                Bundle bundle2 = mediaRouteControllerDialogFragment.Z;
                if (bundle2 != null) {
                    Bundle bundle3 = bundle2.getBundle("selector");
                    qb8 qb8Var3 = null;
                    if (bundle3 != null) {
                        qb8Var3 = new qb8(null, bundle3);
                    } else {
                        qb8 qb8Var4 = qb8.c;
                    }
                    mediaRouteControllerDialogFragment.H1 = qb8Var3;
                }
                if (mediaRouteControllerDialogFragment.H1 == null) {
                    mediaRouteControllerDialogFragment.H1 = qb8.c;
                }
            }
            if (!mediaRouteControllerDialogFragment.H1.equals(qb8Var2)) {
                mediaRouteControllerDialogFragment.H1 = qb8Var2;
                Bundle bundle4 = mediaRouteControllerDialogFragment.Z;
                if (bundle4 == null) {
                    bundle4 = new Bundle();
                }
                bundle4.putBundle("selector", qb8Var2.a);
                mediaRouteControllerDialogFragment.Y0(bundle4);
                fn fnVar2 = mediaRouteControllerDialogFragment.G1;
                if (fnVar2 != null && mediaRouteControllerDialogFragment.F1) {
                    ((jb8) fnVar2).j(qb8Var2);
                }
            }
            hd0 hd0Var2 = new hd0(fragmentManager);
            hd0Var2.f(0, mediaRouteControllerDialogFragment, "android.support.v7.mediarouter:MediaRouteControllerDialogFragment", 1);
            hd0Var2.d(true);
        }
        return true;
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.z0 != null) {
            this.z0.setState(getDrawableState());
            if (this.z0.getCurrent() instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) this.z0.getCurrent();
                int i = this.C0;
                if (i == 1 || this.B0 != i) {
                    if (!animationDrawable.isRunning()) {
                        animationDrawable.start();
                    }
                } else if (i == 2 && !animationDrawable.isRunning()) {
                    animationDrawable.selectDrawable(animationDrawable.getNumberOfFrames() - 1);
                }
            }
            invalidate();
        }
        this.B0 = this.C0;
    }

    public final void e() {
        int i = this.C0;
        String string = getContext().getString(i != 1 ? i != 2 ? nub.mr_cast_button_disconnected : nub.mr_cast_button_connected : nub.mr_cast_button_connecting);
        setContentDescription(string);
        if (!this.H0 || TextUtils.isEmpty(string)) {
            string = null;
        }
        dme.a(this, string);
    }

    public ua8 getDialogFactory() {
        return this.o;
    }

    public qb8 getRouteSelector() {
        return this.c;
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.z0;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode()) {
            return;
        }
        this.w0 = true;
        if (!this.c.c()) {
            this.a.a(this.c, this.b, 0);
        }
        b();
        fa8 fa8Var = I0;
        ArrayList arrayList = fa8Var.c;
        if (arrayList.size() == 0) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            fa8Var.a.registerReceiver(fa8Var, intentFilter);
        }
        arrayList.add(this);
    }

    @Override // android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (this.a == null) {
            return iArrOnCreateDrawableState;
        }
        int i2 = this.C0;
        if (i2 == 1) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, L0);
        } else if (i2 == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, K0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        if (!isInEditMode()) {
            this.w0 = false;
            if (!this.c.c()) {
                this.a.f(this.b);
            }
            fa8 fa8Var = I0;
            ArrayList arrayList = fa8Var.c;
            arrayList.remove(this);
            if (arrayList.size() == 0) {
                fa8Var.a.unregisterReceiver(fa8Var);
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.z0 != null) {
            int paddingLeft = getPaddingLeft();
            int width = getWidth() - getPaddingRight();
            int paddingTop = getPaddingTop();
            int height = getHeight() - getPaddingBottom();
            int intrinsicWidth = this.z0.getIntrinsicWidth();
            int intrinsicHeight = this.z0.getIntrinsicHeight();
            int i = (((width - paddingLeft) - intrinsicWidth) / 2) + paddingLeft;
            int i2 = (((height - paddingTop) - intrinsicHeight) / 2) + paddingTop;
            this.z0.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
            this.z0.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int paddingRight;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        Drawable drawable = this.z0;
        int paddingBottom = 0;
        if (drawable != null) {
            paddingRight = getPaddingRight() + getPaddingLeft() + drawable.getIntrinsicWidth();
        } else {
            paddingRight = 0;
        }
        int iMax = Math.max(this.E0, paddingRight);
        Drawable drawable2 = this.z0;
        if (drawable2 != null) {
            paddingBottom = getPaddingBottom() + getPaddingTop() + drawable2.getIntrinsicHeight();
        }
        int iMax2 = Math.max(this.F0, paddingBottom);
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(size, iMax);
        } else if (mode != 1073741824) {
            size = iMax;
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(size2, iMax2);
        } else if (mode2 != 1073741824) {
            size2 = iMax2;
        }
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean performClick() {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ia8.performClick():boolean");
    }

    public void setAlwaysVisible(boolean z) {
        if (z != this.G0) {
            this.G0 = z;
            c();
            b();
        }
    }

    public void setCheatSheetEnabled(boolean z) {
        if (z != this.H0) {
            this.H0 = z;
            e();
        }
    }

    public void setDialogFactory(ua8 ua8Var) {
        if (ua8Var == null) {
            throw new IllegalArgumentException("factory must not be null");
        }
        this.o = ua8Var;
    }

    public void setRemoteIndicatorDrawable(Drawable drawable) {
        this.A0 = 0;
        setRemoteIndicatorDrawableInternal(drawable);
    }

    public void setRemoteIndicatorDrawableInternal(Drawable drawable) {
        ha8 ha8Var = this.y0;
        if (ha8Var != null) {
            ha8Var.cancel(false);
        }
        Drawable drawable2 = this.z0;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.z0);
        }
        if (drawable != null) {
            ColorStateList colorStateList = this.D0;
            if (colorStateList != null) {
                drawable = drawable.mutate();
                um4.h(drawable, colorStateList);
            }
            drawable.setCallback(this);
            drawable.setState(getDrawableState());
            drawable.setVisible(getVisibility() == 0, false);
        }
        this.z0 = drawable;
        refreshDrawableState();
    }

    public void setRouteSelector(qb8 qb8Var) {
        if (qb8Var == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.c.equals(qb8Var)) {
            return;
        }
        if (this.w0) {
            boolean zC = this.c.c();
            ga8 ga8Var = this.b;
            yb8 yb8Var = this.a;
            if (!zC) {
                yb8Var.f(ga8Var);
            }
            if (!qb8Var.c()) {
                yb8Var.a(qb8Var, ga8Var, 0);
            }
        }
        this.c = qb8Var;
        b();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        this.x0 = i;
        c();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.z0;
    }
}
