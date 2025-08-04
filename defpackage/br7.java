package defpackage;

import java.io.IOException;
import one.me.rlottie.RLottieDrawable;
import one.me.rlottie.RLottieFactory;
import one.me.rlottie.RLottieImageView;
import one.me.rlottie.RLottieImageViewUtils;

/* loaded from: classes2.dex */
public final class br7 extends RLottieImageView implements RLottieDrawable.OnNextFrameRenderedListener, RLottieDrawable.DrawableLoadListener, cr7 {
    public String B0;
    public boolean C0;
    public ar7 D0;
    public zq7 E0;

    @Override // defpackage.cr7
    public final void c() throws InterruptedException, IOException {
        RLottieImageViewUtils.release(this);
        this.B0 = null;
    }

    public final boolean f(int i, int i2, String str) throws InterruptedException, IOException {
        if (str == null || str.length() == 0) {
            c();
            return true;
        }
        String str2 = this.B0;
        if (str2 != null && hhd.f(str2, str)) {
            return false;
        }
        this.C0 = true;
        this.B0 = str;
        RLottieDrawable rLottieDrawableCreate = RLottieFactory.create(new RLottieFactory.Config.Builder().setAutoStart(true).setAutoRepeat(true).setWay(new RLottieFactory.Way.Url.Builder().setUrl(str).setSize(i, i2).setNetworkFetchEnabled(true).build()).build());
        rLottieDrawableCreate.addDrawableLoadListener(this);
        rLottieDrawableCreate.addOnNextFrameRenderedListener(this);
        RLottieImageViewUtils.setLottieDrawable(this, rLottieDrawableCreate);
        return true;
    }

    @Override // one.me.rlottie.RLottieDrawable.DrawableLoadListener
    public final void onError(Throwable th) {
        if (this.E0 != null) {
            udd.s(gr7.class.getName(), "lottie set animation failed: ", th);
        }
    }

    @Override // one.me.rlottie.RLottieDrawable.DrawableLoadListener
    public final void onLoaded(RLottieDrawable rLottieDrawable) {
        udd.p(br7.class.getName(), "onLoaded %s", rLottieDrawable);
    }

    @Override // one.me.rlottie.RLottieDrawable.OnNextFrameRenderedListener
    public final void onNextFrameRendered(RLottieDrawable rLottieDrawable, int i) {
        if (this.C0) {
            ar7 ar7Var = this.D0;
            if (ar7Var != null) {
                ar7Var.e();
            }
            this.C0 = false;
        }
    }

    public final void setFailureListener(zq7 zq7Var) {
        this.E0 = zq7Var;
    }

    public final void setOnFirstFrameListener(ar7 ar7Var) {
        this.D0 = ar7Var;
        this.C0 = true;
    }
}
