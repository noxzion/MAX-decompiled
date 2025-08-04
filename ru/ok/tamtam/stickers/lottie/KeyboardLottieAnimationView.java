package ru.ok.tamtam.stickers.lottie;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.drawee.view.SimpleDraweeView;
import defpackage.a87;
import defpackage.sic;
import defpackage.udd;
import defpackage.xsd;
import defpackage.y66;
import defpackage.z77;
import one.me.rlottie.RLottieDrawable;
import one.me.rlottie.RLottieImageView;
import ru.ok.messages.stickers.widgets.StickerView;

@Deprecated
/* loaded from: classes2.dex */
public class KeyboardLottieAnimationView extends RLottieImageView implements RLottieDrawable.OnNextFrameRenderedListener, RLottieDrawable.DrawableLoadListener {
    public boolean B0;
    public a87 C0;
    public z77 D0;

    public KeyboardLottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // one.me.rlottie.RLottieDrawable.DrawableLoadListener
    public final void onError(Throwable th) {
        z77 z77Var = this.D0;
        if (z77Var != null) {
            ((xsd) z77Var).getClass();
            int i = StickerView.B0;
            udd.s("ru.ok.messages.stickers.widgets.StickerView", "lottie set animation failed: ", th);
        }
    }

    @Override // one.me.rlottie.RLottieDrawable.DrawableLoadListener
    public final void onLoaded(RLottieDrawable rLottieDrawable) {
        udd.p("ru.ok.tamtam.stickers.lottie.KeyboardLottieAnimationView", "onLoaded %s", rLottieDrawable);
    }

    @Override // one.me.rlottie.RLottieDrawable.OnNextFrameRenderedListener
    public final void onNextFrameRendered(RLottieDrawable rLottieDrawable, int i) {
        if (this.B0) {
            a87 a87Var = this.C0;
            if (a87Var != null) {
                int i2 = StickerView.B0;
                StickerView stickerView = (StickerView) ((sic) a87Var).b;
                stickerView.removeCallbacks(stickerView.A0);
                SimpleDraweeView simpleDraweeView = stickerView.o;
                if (((y66) simpleDraweeView.getHierarchy()).e.a(1) != null) {
                    ((y66) simpleDraweeView.getHierarchy()).i(null, 1);
                }
                simpleDraweeView.setController(null);
            }
            this.B0 = false;
        }
    }

    public void setFailureListener(z77 z77Var) {
        this.D0 = z77Var;
    }

    public void setOnFirstFrameListener(a87 a87Var) {
        this.C0 = a87Var;
        this.B0 = true;
    }
}
