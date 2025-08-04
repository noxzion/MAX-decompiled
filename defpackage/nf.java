package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public final class nf extends FrameLayout {
    public OneMeButton a;
    public OneMeButton b;
    public boolean c;
    public ValueAnimator o;
    public fnd w0;

    public static final void a(nf nfVar, OneMeButton oneMeButton) {
        nfVar.getClass();
        fnd fndVar = new fnd(oneMeButton.findViewById(qhc.j), (bm3) fnd.q, 0.0f);
        gnd gndVar = new gnd(0.0f);
        gndVar.b(200.0f);
        gndVar.a(0.5f);
        fndVar.m = gndVar;
        fndVar.a = 500.0f;
        kf kfVar = new kf(nfVar, oneMeButton);
        ArrayList arrayList = fndVar.k;
        if (!arrayList.contains(kfVar)) {
            arrayList.add(kfVar);
        }
        fndVar.g();
        nfVar.w0 = fndVar;
    }

    private final void setupViewsPosition(boolean z) {
        if (z) {
            OneMeButton oneMeButton = this.a;
            if (oneMeButton != null) {
                oneMeButton.setTranslationY(0.0f);
            }
            OneMeButton oneMeButton2 = this.b;
            if (oneMeButton2 != null) {
                oneMeButton2.setTranslationY(getMeasuredHeight());
                return;
            }
            return;
        }
        OneMeButton oneMeButton3 = this.a;
        if (oneMeButton3 != null) {
            oneMeButton3.setTranslationY(-getMeasuredHeight());
        }
        OneMeButton oneMeButton4 = this.b;
        if (oneMeButton4 != null) {
            oneMeButton4.setTranslationY(0.0f);
        }
    }

    public final void b() {
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.o = null;
        fnd fndVar = this.w0;
        if (fndVar != null) {
            fndVar.b();
        }
        this.w0 = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        measureChildren(i, i2);
        OneMeButton oneMeButton = this.b;
        int measuredHeight = oneMeButton != null ? oneMeButton.getMeasuredHeight() : 0;
        OneMeButton oneMeButton2 = this.a;
        super.onMeasure(i, Math.max(measuredHeight, oneMeButton2 != null ? oneMeButton2.getMeasuredHeight() : 0));
        OneMeButton oneMeButton3 = this.a;
        if (oneMeButton3 != null) {
            oneMeButton3.setVisibility(0);
        }
        OneMeButton oneMeButton4 = this.b;
        if (oneMeButton4 != null) {
            oneMeButton4.setVisibility(0);
        }
        setupViewsPosition(isEnabled());
    }

    public final void setActiveButtonClickListener(s16 s16Var) {
        OneMeButton oneMeButton = this.a;
        if (oneMeButton != null) {
            a24.Z(oneMeButton, 300L, new q6(1, s16Var));
        }
    }

    public final void setActiveButtonLoaderState(boolean z) {
        OneMeButton oneMeButton = this.a;
        if (oneMeButton != null) {
            oneMeButton.setProgressEnabled(z);
            oneMeButton.setClickable(!z);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        OneMeButton oneMeButton;
        fnd fndVar;
        int i = 0;
        if (isEnabled() == z) {
            return;
        }
        if (z && this.c) {
            OneMeButton oneMeButton2 = this.a;
            if (oneMeButton2 != null && (oneMeButton = this.b) != null) {
                ValueAnimator valueAnimator = this.o;
                if ((valueAnimator != null && valueAnimator.isRunning()) || ((fndVar = this.w0) != null && fndVar.f)) {
                    b();
                }
                float height = getHeight();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, height);
                valueAnimatorOfFloat.setDuration(200L);
                valueAnimatorOfFloat.addUpdateListener(new jf(oneMeButton, oneMeButton2, height, i));
                valueAnimatorOfFloat.addListener(new mf(0, oneMeButton2));
                valueAnimatorOfFloat.addListener(new lf(this, i, oneMeButton2));
                valueAnimatorOfFloat.start();
                this.o = valueAnimatorOfFloat;
            }
        } else {
            b();
            setupViewsPosition(z);
        }
        super.setEnabled(z);
    }

    public final void setupActiveButton(u16 u16Var) {
        OneMeButton oneMeButton = new OneMeButton(getContext(), null);
        u16Var.invoke(oneMeButton);
        oneMeButton.setOutlineProvider(null);
        oneMeButton.setVisibility(oneMeButton.isEnabled() ? 0 : 8);
        this.a = oneMeButton;
        addView(oneMeButton);
    }

    public final void setupDisabledButton(u16 u16Var) {
        OneMeButton oneMeButton = new OneMeButton(getContext(), null);
        u16Var.invoke(oneMeButton);
        setOutlineProvider(oneMeButton.getOutlineProvider());
        oneMeButton.setOutlineProvider(null);
        oneMeButton.setVisibility(oneMeButton.isEnabled() ^ true ? 0 : 8);
        this.b = oneMeButton;
        addView(oneMeButton);
    }
}
