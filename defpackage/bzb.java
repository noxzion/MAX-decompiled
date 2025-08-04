package defpackage;

import one.me.rlottie.RLottieDrawable;
import one.me.rlottie.RLottieImageView;

/* loaded from: classes2.dex */
public final class bzb implements RLottieDrawable.DrawableLoadListener {
    public boolean a;
    public final /* synthetic */ dzb b;
    public final /* synthetic */ RLottieImageView c;

    public bzb(dzb dzbVar, RLottieImageView rLottieImageView) {
        this.b = dzbVar;
        this.c = rLottieImageView;
    }

    @Override // one.me.rlottie.RLottieDrawable.DrawableLoadListener
    public final void onLoaded(RLottieDrawable rLottieDrawable) throws InterruptedException {
        udd.q(this.b.a, "Reaction effect. OnLoaded, called:" + this.a);
        if (this.a) {
            return;
        }
        this.a = true;
        this.c.playAnimation();
    }
}
