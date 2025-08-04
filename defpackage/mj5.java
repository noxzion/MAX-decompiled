package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.net.Uri;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.facebook.drawee.view.SimpleDraweeView;

/* loaded from: classes2.dex */
public final class mj5 extends FrameLayout {
    public int a;
    public int b;
    public float c;
    public float o;
    public final WindowManager.LayoutParams w0;
    public final SimpleDraweeView x0;
    public lj5 y0;
    public ValueAnimator z0;

    public mj5(Context context) {
        super(context);
        this.w0 = new WindowManager.LayoutParams(-1, -1, 0, 0, 2038, 16779016, -3);
        if (getContext().getResources().getConfiguration().orientation == 1) {
            this.w0.layoutInDisplayCutoutMode = 1;
        }
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(getContext());
        this.x0 = simpleDraweeView;
        addView(simpleDraweeView, new FrameLayout.LayoutParams(0, 0));
    }

    public final void a(final int i, final int i2, final int i3, final int i4) {
        ValueAnimator valueAnimator = this.z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.z0 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(300L);
        this.z0.setInterpolator(((o2a) vl.b()).c().a.p());
        this.z0.setStartDelay(0);
        this.z0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kj5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                mj5 mj5Var = this.a;
                mj5Var.getClass();
                float fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                int i5 = mj5Var.a + ((int) ((i3 - r1) * fFloatValue));
                int i6 = mj5Var.b + ((int) ((i4 - r2) * fFloatValue));
                float f = mj5Var.c;
                int iG = (int) us8.g(i, f, fFloatValue, f);
                float f2 = mj5Var.o;
                int iG2 = (int) us8.g(i2, f2, fFloatValue, f2);
                mj5Var.x0.setLayoutParams(new FrameLayout.LayoutParams(i5, i6));
                mj5Var.x0.setTranslationX(iG);
                mj5Var.x0.setTranslationY(iG2);
                mj5Var.invalidate();
            }
        });
        this.z0.addListener(new l6(5, this));
        this.z0.start();
    }

    public final void b(Uri uri, int i, int i2, int i3, int i4) {
        ywa ywaVar = a06.a.get();
        ywaVar.e = tr6.a(uri);
        ywaVar.l = this.x0.getController();
        this.x0.setController(ywaVar.a());
        float f = i;
        this.c = f;
        float f2 = i2;
        this.o = f2;
        this.a = i3;
        this.b = i4;
        this.x0.setLayoutParams(new FrameLayout.LayoutParams(this.a, this.b));
        this.x0.setTranslationX(f);
        this.x0.setTranslationY(f2);
        invalidate();
    }

    public WindowManager.LayoutParams getWindowLayoutParams() {
        return this.w0;
    }

    public void setListener(lj5 lj5Var) {
        this.y0 = lj5Var;
    }
}
