package defpackage;

import one.me.rlottie.RLottieDrawable;
import one.me.rlottie.RLottieImageView;

/* loaded from: classes2.dex */
public final class czb implements RLottieDrawable.OnAllFramesRenderedListener {
    public boolean a;
    public final /* synthetic */ dzb b;
    public final /* synthetic */ RLottieImageView c;

    public czb(dzb dzbVar, RLottieImageView rLottieImageView) {
        this.b = dzbVar;
        this.c = rLottieImageView;
    }

    @Override // one.me.rlottie.RLottieDrawable.OnAllFramesRenderedListener
    public final void onAllFramesRendered(RLottieDrawable rLottieDrawable, boolean z) {
        dzb dzbVar = this.b;
        udd.q(dzbVar.a, "Reaction effect. OnAllFramesRendered, called:" + this.a);
        if (this.a) {
            return;
        }
        dzbVar.post(new px4(this, dzbVar, this.c, 22));
    }
}
