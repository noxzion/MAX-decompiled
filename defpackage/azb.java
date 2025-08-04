package defpackage;

import android.view.View;
import one.me.rlottie.RLottieDrawable;
import one.me.rlottie.RLottieImageView;

/* loaded from: classes2.dex */
public final class azb implements View.OnAttachStateChangeListener {
    public final /* synthetic */ czb X;
    public final /* synthetic */ View a;
    public final /* synthetic */ dzb b;
    public final /* synthetic */ RLottieDrawable c;
    public final /* synthetic */ bzb o;

    public azb(RLottieImageView rLottieImageView, dzb dzbVar, RLottieDrawable rLottieDrawable, bzb bzbVar, czb czbVar) {
        this.a = rLottieImageView;
        this.b = dzbVar;
        this.c = rLottieDrawable;
        this.o = bzbVar;
        this.X = czbVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.a.removeOnAttachStateChangeListener(this);
        udd.q(this.b.a, "onDetach");
        RLottieDrawable rLottieDrawable = this.c;
        rLottieDrawable.removeDrawableLoadListener(this.o);
        rLottieDrawable.removeOnAllFramesRenderedListener(this.X);
    }
}
