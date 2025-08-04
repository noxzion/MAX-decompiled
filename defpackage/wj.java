package defpackage;

import one.me.rlottie.RLottieDrawable;

/* loaded from: classes2.dex */
public final class wj implements RLottieDrawable.DrawableLoadListener {
    public final /* synthetic */ zj a;
    public final /* synthetic */ String b;

    public wj(zj zjVar, String str) {
        this.a = zjVar;
        this.b = str;
    }

    @Override // one.me.rlottie.RLottieDrawable.DrawableLoadListener
    public final void onError(Throwable th) {
        zj zjVar = this.a;
        udd.s(zjVar.w0, "Animoji lottie download. Fail", th);
        String str = this.b;
        if (str == null || str.length() == 0) {
            zjVar.e(uj.a);
        } else {
            zjVar.c(str);
        }
        RLottieDrawable rLottieDrawable = zjVar.B0;
        if (rLottieDrawable != null) {
            rLottieDrawable.setCallback(null);
        }
        zjVar.B0 = null;
    }

    @Override // one.me.rlottie.RLottieDrawable.DrawableLoadListener
    public final void onLoaded(RLottieDrawable rLottieDrawable) throws InterruptedException {
        String str = this.a.w0;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "Animoji lottie download. Success, url:" + rLottieDrawable.getCurrentUrl() + ", class: " + rLottieDrawable, null);
        }
        rLottieDrawable.setCallback(this.a.x0);
        zj zjVar = this.a;
        zjVar.B0 = rLottieDrawable;
        zjVar.e(uj.c);
        if (!rLottieDrawable.isRunning() && n1g.A(this.a.C0)) {
            rLottieDrawable.start();
        }
        if (rLottieDrawable.getBounds().isEmpty() && !this.a.getBounds().isEmpty()) {
            rLottieDrawable.setBounds(this.a.getBounds());
        }
        rLottieDrawable.invalidateInternal();
        rLottieDrawable.removeDrawableLoadListener(this);
    }
}
