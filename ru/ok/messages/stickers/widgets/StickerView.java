package ru.ok.messages.stickers.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.drawee.view.SimpleDraweeView;
import defpackage.bm6;
import defpackage.c14;
import defpackage.cm6;
import defpackage.dh4;
import defpackage.dm6;
import defpackage.dr7;
import defpackage.ee9;
import defpackage.fja;
import defpackage.hb2;
import defpackage.nqc;
import defpackage.o2a;
import defpackage.oae;
import defpackage.osd;
import defpackage.q77;
import defpackage.q98;
import defpackage.r7e;
import defpackage.sic;
import defpackage.udd;
import defpackage.uud;
import defpackage.vl;
import defpackage.vp6;
import defpackage.vud;
import defpackage.wce;
import defpackage.wfc;
import defpackage.xhe;
import defpackage.xsd;
import defpackage.y66;
import java.io.File;
import java.util.Collections;
import java.util.Locale;
import java.util.WeakHashMap;
import ru.ok.tamtam.stickers.lottie.KeyboardLottieAnimationView;

/* loaded from: classes2.dex */
public class StickerView extends FrameLayout implements bm6, ee9, q77, xhe {
    public static final /* synthetic */ int B0 = 0;
    public final vp6 A0;
    public final cm6 a;
    public final dm6 b;
    public final int c;
    public final SimpleDraweeView o;
    public boolean w0;
    public boolean x0;
    public uud y0;
    public int z0;

    public StickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        ((o2a) vl.b()).h();
        this.a = (cm6) ((o2a) vl.b()).getAccessor().c(cm6.class);
        this.b = (dm6) ((o2a) vl.b()).getAccessor().c(dm6.class);
        this.w0 = true;
        this.x0 = false;
        this.A0 = new vp6(29, this);
        Collections.newSetFromMap(new WeakHashMap());
        setClipToPadding(false);
        dh4.b(128);
        this.c = dh4.b(144);
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(getContext());
        this.o = simpleDraweeView;
        removeCallbacks(this.A0);
        if (((y66) simpleDraweeView.getHierarchy()).e.a(1) == null) {
            vp6 vp6Var = new vp6(29, (StickerView) this.A0.b);
            this.A0 = vp6Var;
            postDelayed(vp6Var, 100L);
        }
        addView(simpleDraweeView, new FrameLayout.LayoutParams(-1, -1));
        KeyboardLottieAnimationView keyboardLottieAnimationView = new KeyboardLottieAnimationView(getContext(), null);
        addView(keyboardLottieAnimationView, new FrameLayout.LayoutParams(-1, -1));
        keyboardLottieAnimationView.setAutoRepeat(true);
        keyboardLottieAnimationView.setOnFirstFrameListener(new sic(16, this));
        keyboardLottieAnimationView.setFailureListener(new xsd(26));
        keyboardLottieAnimationView.setVisibility(8);
        dh4.b(8);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dh4.b(28), dh4.b(28));
        layoutParams.setMarginEnd(dh4.b(2));
        layoutParams.bottomMargin = dh4.b(2);
        layoutParams.gravity = 8388693;
        setOnClickListener(new c14(new wfc(6, this), 0));
        simpleDraweeView.setOnClickListener(new c14(new wfc(6, this), 0));
        c();
    }

    private File getStickerFile() {
        throw null;
    }

    @Override // defpackage.q77
    public final boolean B0(int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // defpackage.ee9
    public final void T() {
    }

    @Override // defpackage.ee9
    public final void X() {
        udd.n("ru.ok.messages.stickers.widgets.StickerView", "onVideoEnd");
        if (this.x0 && !this.w0) {
            throw null;
        }
    }

    @Override // defpackage.ee9
    public final void Y(Throwable th) {
        udd.n("ru.ok.messages.stickers.widgets.StickerView", "videoPlayerError");
        this.o.setClickable(true);
    }

    @Override // defpackage.bm6
    public final void a() {
        f();
    }

    @Override // defpackage.bm6
    public final void b() {
    }

    @Override // defpackage.xhe
    public final void c() {
        Context context = getContext();
        r7e r7eVar = wce.a0;
        fja.E(context);
    }

    @Override // defpackage.bm6
    public final void d() {
    }

    @Override // defpackage.bm6
    public final void e(File file) {
        super.clearAnimation();
        post(new uud(this, 2));
        ((o2a) vl.b()).p().getClass();
        if (((hb2) ((nqc) oae.b()).getAccessor().c(hb2.class)).e(true)) {
            return;
        }
        ((o2a) vl.b()).r();
        throw null;
    }

    public final void f() {
        int i = this.z0 + 1;
        this.z0 = i;
        if (i > 6) {
            post(new uud(this, 0));
            return;
        }
        uud uudVar = new uud(this, 1);
        this.y0 = uudVar;
        postDelayed(uudVar, ((i * i) * 1000) / 2);
    }

    @Override // defpackage.bm6
    public String getDownloadContext() {
        Locale locale = Locale.ENGLISH;
        throw null;
    }

    public int getMaxHeight() {
        return this.c;
    }

    public osd getSticker() {
        return null;
    }

    @Override // defpackage.bm6
    public final void j() {
        f();
    }

    @Override // defpackage.bm6
    public final void k(float f, long j) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.A0);
        SimpleDraweeView simpleDraweeView = this.o;
        simpleDraweeView.setClickable(true);
        this.a.c(this);
        this.b.c(this);
        this.w0 = true;
        this.x0 = false;
        this.z0 = 0;
        uud uudVar = this.y0;
        if (uudVar != null) {
            removeCallbacks(uudVar);
        }
        simpleDraweeView.setVisibility(0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        this.o.setClickable(z);
    }

    public void setListener(vud vudVar) {
    }

    public void setLottieLayer(dr7 dr7Var) {
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        super.setOnLongClickListener(onLongClickListener);
        this.o.setOnLongClickListener(onLongClickListener);
    }

    public void setStickerMediaPlayerController(q98 q98Var) {
    }

    public void setUseMaxHeight(boolean z) {
    }
}
