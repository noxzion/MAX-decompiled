package ru.ok.messages.video.widgets;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.annotation.Keep;
import defpackage.dh4;
import defpackage.ek8;
import defpackage.i03;
import defpackage.mf;
import defpackage.nj5;
import defpackage.o2a;
import defpackage.oc4;
import defpackage.tg;
import defpackage.udd;
import defpackage.vl;
import defpackage.zg4;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class FloatingVideoView extends FrameLayout {
    public static final /* synthetic */ int I0 = 0;
    public int A0;
    public float B0;
    public float C0;
    public AnimatorSet D0;
    public nj5 E0;
    public final WindowManager.LayoutParams F0;
    public final tg G0;
    public VelocityTracker H0;
    public final int a;
    public final int b;
    public final int c;
    public int o;
    public int w0;
    public final int x0;
    public final WindowManager y0;
    public int z0;

    public FloatingVideoView(Context context) {
        super(context);
        this.x0 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.y0 = ek8.F(getContext());
        getContext();
        zg4 zg4VarB = zg4.b();
        this.G0 = ((o2a) vl.b()).c();
        this.a = dh4.b((int) 140.0f);
        int i = zg4VarB.h;
        this.b = i;
        this.c = i;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(0, 0, 0, 0, 2038, 16779016, -3);
        this.F0 = layoutParams;
        layoutParams.gravity = 51;
        setLayoutParams(layoutParams);
    }

    public final void a() {
        AnimatorSet animatorSet = this.D0;
        if (animatorSet != null && animatorSet.isStarted()) {
            udd.q("ru.ok.messages.video.widgets.FloatingVideoView", "Frontier animation is already started");
            return;
        }
        AnimatorSet animatorSet2 = this.D0;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
            this.D0.removeAllListeners();
            this.D0 = null;
        }
        ArrayList arrayList = new ArrayList();
        WindowManager.LayoutParams layoutParams = this.F0;
        int i = (layoutParams.width / 2) + layoutParams.x;
        int i2 = this.o;
        arrayList.add(ObjectAnimator.ofInt(this, "x", this.F0.x, i < i2 / 2 ? getLeftMargin() : (i2 - getRightMargin()) - this.F0.width));
        if (arrayList.isEmpty()) {
            i03 i03Var = vl.o.a().a;
            WindowManager.LayoutParams layoutParams2 = this.F0;
            int i3 = layoutParams2.x;
            int i4 = layoutParams2.y;
            i03Var.j(i3, "app.video.pip.pos.x");
            i03Var.j(i4, "app.video.pip.pos.y");
            return;
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.D0 = animatorSet3;
        animatorSet3.setInterpolator(this.G0.a.n());
        this.D0.setDuration(120L);
        this.D0.playTogether(arrayList);
        this.D0.addListener(new mf(3, this));
        this.D0.start();
    }

    public final void b(boolean z) {
        int leftMargin = getLeftMargin();
        int rightMargin = getRightMargin();
        WindowManager.LayoutParams layoutParams = this.F0;
        int i = layoutParams.x;
        if (i < leftMargin) {
            layoutParams.x = leftMargin;
        } else {
            int i2 = layoutParams.width;
            int i3 = i + i2;
            int i4 = this.o - rightMargin;
            if (i3 > i4) {
                layoutParams.x = i4 - i2;
            }
        }
        int topMargin = getTopMargin();
        WindowManager.LayoutParams layoutParams2 = this.F0;
        if (layoutParams2.y < topMargin) {
            layoutParams2.y = topMargin;
        }
        if (z) {
            int i5 = layoutParams2.y;
            int i6 = layoutParams2.height;
            int i7 = i5 + i6;
            int i8 = this.w0 - topMargin;
            if (i7 > i8) {
                layoutParams2.y = i8 - i6;
            }
        }
    }

    public final void c(int i, int i2) {
        int i3;
        int iMin = (int) (Math.min(this.o, this.w0) * 0.62d);
        if (i <= 0) {
            i = this.a;
        }
        if (i2 <= 0) {
            i2 = this.a;
        }
        if (i > i2) {
            i3 = (i2 * iMin) / i;
        } else {
            int i4 = (i * iMin) / i2;
            i3 = iMin;
            iMin = i4;
        }
        int i5 = this.a;
        if (iMin < i5) {
            i3 = (i3 * i5) / iMin;
            iMin = i5;
        }
        WindowManager.LayoutParams layoutParams = this.F0;
        layoutParams.width = iMin;
        layoutParams.height = i3;
        post(new oc4(20, this));
    }

    public int getLeftMargin() {
        return this.b;
    }

    public int getRightMargin() {
        return this.b;
    }

    public int getTopMargin() {
        return ((o2a) vl.b()).f().j() + this.c;
    }

    public int getWindowHeight() {
        return this.F0.height;
    }

    public WindowManager.LayoutParams getWindowManagerLayoutParams() {
        return this.F0;
    }

    public int getWindowWidth() {
        return this.F0.width;
    }

    public int getXPos() {
        return this.F0.x;
    }

    public int getYPos() {
        return this.F0.y;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimatorSet animatorSet = this.D0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.D0.removeAllListeners();
            this.D0 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0111  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.messages.video.widgets.FloatingVideoView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x011c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.messages.video.widgets.FloatingVideoView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setListener(nj5 nj5Var) {
        this.E0 = nj5Var;
    }

    @Keep
    public void setX(int i) {
        WindowManager.LayoutParams layoutParams = this.F0;
        layoutParams.x = i;
        this.y0.updateViewLayout(this, layoutParams);
    }

    @Keep
    public void setY(int i) {
        WindowManager.LayoutParams layoutParams = this.F0;
        layoutParams.y = i;
        this.y0.updateViewLayout(this, layoutParams);
    }
}
