package ru.ok.messages.media.attaches;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import defpackage.a20;
import defpackage.a24;
import defpackage.b20;
import defpackage.bm3;
import defpackage.c20;
import defpackage.c6;
import defpackage.cic;
import defpackage.d20;
import defpackage.d50;
import defpackage.db4;
import defpackage.dh4;
import defpackage.dr0;
import defpackage.e20;
import defpackage.e50;
import defpackage.fja;
import defpackage.gr0;
import defpackage.h30;
import defpackage.jp2;
import defpackage.m;
import defpackage.myc;
import defpackage.n1g;
import defpackage.nge;
import defpackage.nte;
import defpackage.o8;
import defpackage.pfa;
import defpackage.r60;
import defpackage.r7e;
import defpackage.swb;
import defpackage.vx3;
import defpackage.wce;
import defpackage.xhe;
import defpackage.xq0;
import defpackage.yq4;
import defpackage.yqb;
import defpackage.zhc;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import ru.ok.messages.views.widgets.audiowave.AudioWaveView;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0004:\u0002\u0012\u0016J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lru/ok/messages/media/attaches/AudioAttachView;", "Landroid/widget/RelativeLayout;", "Lr60;", "Lxhe;", "", "", "Landroid/view/View;", "getClickableChildren", "()Ljava/util/List;", "La20;", "listener", "Ljue;", "setListener", "(La20;)V", "", "currentPosition", "setCurrentPosition", "(J)V", "Le20;", "isActionModeDelegate", "setDelegate", "(Le20;)V", "Ld20;", "audioTranscriptionStateChangeListener", "setAudioTranscriptionStateChangeListener", "(Ld20;)V", "Lh30;", "y0", "Lt97;", "getAudioController", "()Lh30;", "audioController", "tamtam-app_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class AudioAttachView extends RelativeLayout implements r60, xhe {
    public static final /* synthetic */ int A0 = 0;
    public final AppCompatImageView a;
    public final AudioWaveView b;
    public final AppCompatTextView c;
    public final e50 o;
    public final AppCompatTextView w0;
    public Long x0;
    public final r7e y0;
    public final HashMap z0;

    public AudioAttachView(Context context, AttributeSet attributeSet) {
        wce wceVarE;
        super(context, attributeSet, 0);
        if (isInEditMode()) {
            wceVarE = db4.e0;
        } else {
            Context context2 = getContext();
            r7e r7eVar = wce.a0;
            wceVarE = fja.E(context2);
        }
        dr0 dr0Var = wceVarE.g;
        this.y0 = new r7e(new m(11));
        int iX = a24.X(32 * dh4.c().getDisplayMetrics().density);
        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        appCompatImageView.setImageResource(zhc.U);
        appCompatImageView.setId(yqb.view_audio_attach__btn_play);
        appCompatImageView.setScaleType(ImageView.ScaleType.CENTER);
        this.a = appCompatImageView;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iX, iX);
        layoutParams.addRule(20);
        layoutParams.addRule(10);
        addView(appCompatImageView, layoutParams);
        a24.Z(appCompatImageView, 300L, new b20(0));
        AudioWaveView audioWaveView = new AudioWaveView(context, null, 6);
        audioWaveView.setId(yqb.view_audio_attach__wave);
        audioWaveView.setListener(this);
        a24.Z(audioWaveView, 300L, new b20(0));
        audioWaveView.setOnLongClickListener(new c20(0));
        this.b = audioWaveView;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, a24.X(16 * dh4.c().getDisplayMetrics().density));
        layoutParams2.addRule(10);
        layoutParams2.addRule(17, appCompatImageView.getId());
        layoutParams2.addRule(21, -1);
        float f = 8;
        layoutParams2.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f));
        addView(audioWaveView, layoutParams2);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
        nge ngeVar = nte.a;
        jp2.d.b(appCompatTextView, yq4.b);
        appCompatTextView.setId(yqb.view_audio_attach__duration);
        this.c = appCompatTextView;
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f));
        layoutParams3.topMargin = a24.X(4 * dh4.c().getDisplayMetrics().density);
        layoutParams3.addRule(17, yqb.view_audio_attach__btn_play);
        layoutParams3.addRule(3, yqb.view_audio_attach__wave);
        addView(appCompatTextView, layoutParams3);
        e50 e50Var = new e50(context, attributeSet, 0);
        e50Var.setId(yqb.view_audio_attach__seek);
        e50Var.setVisibility(8);
        this.o = e50Var;
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(2, yqb.view_audio_attach__btn_play);
        layoutParams4.bottomMargin = a24.W(dh4.c().getDisplayMetrics().density * 5.2d);
        addView(e50Var, layoutParams4);
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
        appCompatTextView2.setId(yqb.view_audio_attach__transcription_status);
        appCompatTextView2.setTextSize(12.0f);
        appCompatTextView2.setVisibility(8);
        appCompatTextView2.setGravity(17);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, a24.X(18 * dh4.c().getDisplayMetrics().density));
        layoutParams5.addRule(17, yqb.view_audio_attach__duration);
        layoutParams5.addRule(3, yqb.view_audio_attach__wave);
        layoutParams5.setMarginStart(a24.X(f * dh4.c().getDisplayMetrics().density));
        appCompatTextView2.setLayoutParams(layoutParams5);
        appCompatTextView2.setText(context.getString(cic.P));
        appCompatTextView2.setSingleLine(true);
        appCompatTextView2.setMaxLines(1);
        appCompatTextView2.setEllipsize(TextUtils.TruncateAt.END);
        this.w0 = appCompatTextView2;
        addView(appCompatTextView2);
        c();
        this.z0 = new HashMap();
    }

    private final h30 getAudioController() {
        return (h30) this.y0.getValue();
    }

    @Override // defpackage.r60
    public final void a(float f) {
        this.o.setLayoutPosition(this.b.getX() + f);
    }

    @Override // defpackage.r60
    public final void b() {
        f();
        this.x0 = Long.valueOf(SystemClock.elapsedRealtime());
    }

    @Override // defpackage.xhe
    public final void c() {
        Object objE;
        wce wceVarE;
        if (isInEditMode()) {
            objE = db4.e0;
        } else {
            Context context = getContext();
            r7e r7eVar = wce.a0;
            objE = fja.E(context);
        }
        if (isInEditMode()) {
            wceVarE = db4.e0;
        } else {
            Context context2 = getContext();
            r7e r7eVar2 = wce.a0;
            wceVarE = fja.E(context2);
        }
        dr0 dr0Var = wceVarE.g;
        int i = dr0Var.c.c;
        AppCompatImageView appCompatImageView = this.a;
        appCompatImageView.setColorFilter(i);
        xq0 xq0Var = dr0Var.a;
        GradientDrawable gradientDrawableH = swb.H(Integer.valueOf(xq0Var.e), null, null);
        objE.getClass();
        appCompatImageView.setBackground(swb.Q(gradientDrawableH, swb.H(Integer.valueOf(n1g.c0(xq0Var.e, 0.8f)), null, null), null));
        AppCompatTextView appCompatTextView = this.c;
        gr0 gr0Var = dr0Var.b;
        appCompatTextView.setTextColor(gr0Var.c);
        this.w0.setTextColor(gr0Var.c);
    }

    @Override // defpackage.r60
    public final void d(float f) {
        if (getAudioController().c.p(0L)) {
            this.o.setCurrentAudioPosition(0L);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0019, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.r60
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(float r5) {
        /*
            r4 = this;
            r5 = 0
            r4.setClipChildren(r5)
            r4.setClipToPadding(r5)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            android.view.ViewParent r1 = r4.getParent()
            boolean r2 = r1 instanceof android.view.ViewGroup
            r3 = 0
            if (r2 == 0) goto L18
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            goto L19
        L18:
            r1 = r3
        L19:
            if (r1 == 0) goto L29
            r0.add(r1)
            android.view.ViewParent r1 = r1.getParent()
            boolean r2 = r1 instanceof android.view.ViewGroup
            if (r2 == 0) goto L18
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            goto L19
        L29:
            java.util.Iterator r0 = r0.iterator()
        L2d:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L58
            java.lang.Object r1 = r0.next()
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            boolean r2 = r1.getClipToPadding()
            boolean r3 = r1.getClipChildren()
            if (r3 == 0) goto L45
            r2 = r2 | 2
        L45:
            r1.setClipChildren(r5)
            r1.setClipToPadding(r5)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.util.HashMap r3 = r4.z0
            r3.put(r1, r2)
            boolean r1 = r1 instanceof androidx.recyclerview.widget.RecyclerView
            if (r1 == 0) goto L2d
        L58:
            e50 r4 = r4.o
            r0 = 0
            r4.setCurrentAudioPosition(r0)
            tg r0 = defpackage.bm3.j(r4)
            boolean r0 = r0.h()
            r1 = 1
            r0 = r0 ^ r1
            if (r0 == 0) goto L6f
            r4.setVisibility(r5)
            goto Lb6
        L6f:
            boolean r5 = r4.D0
            if (r5 == 0) goto L7e
            android.animation.Animator r5 = r4.C0
            if (r5 == 0) goto L7e
            boolean r5 = r5.isRunning()
            if (r5 != r1) goto L7e
            goto Lb6
        L7e:
            r4.D0 = r1
            android.animation.Animator r5 = r4.C0
            if (r5 == 0) goto L87
            defpackage.vx3.f(r5)
        L87:
            r5 = 0
            r0 = 1065353216(0x3f800000, float:1.0)
            android.animation.ObjectAnimator r5 = r4.j(r5, r0)
            tg r0 = defpackage.bm3.j(r4)
            lg r0 = r0.a
            long r0 = r0.i()
            r5.setDuration(r0)
            tg r0 = defpackage.bm3.j(r4)
            lg r0 = r0.a
            android.view.animation.Interpolator r0 = r0.d()
            r5.setInterpolator(r0)
            mf r0 = new mf
            r1 = 1
            r0.<init>(r1, r4)
            r5.addListener(r0)
            r4.C0 = r5
            r5.start()
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.messages.media.attaches.AudioAttachView.e(float):void");
    }

    public final void f() {
        Animator animator;
        c6 c6Var = new c6(11, this);
        e50 e50Var = this.o;
        if (e50Var.getVisibility() == 8) {
            return;
        }
        if (!bm3.j(e50Var).h()) {
            e50Var.setVisibility(8);
            c6Var.invoke();
            return;
        }
        if (e50Var.E0 && (animator = e50Var.C0) != null && animator.isRunning()) {
            return;
        }
        e50Var.E0 = true;
        Animator animator2 = e50Var.C0;
        if (animator2 != null) {
            vx3.f(animator2);
        }
        ObjectAnimator objectAnimatorJ = e50Var.j(1.0f, 0.0f);
        objectAnimatorJ.setDuration(bm3.j(e50Var).a.i());
        objectAnimatorJ.setInterpolator(bm3.j(e50Var).a.n());
        objectAnimatorJ.addListener(new d50(e50Var, c6Var, c6Var, 0));
        e50Var.C0 = objectAnimatorJ;
        objectAnimatorJ.start();
    }

    public List<View> getClickableChildren() {
        return myc.U(myc.L(pfa.o(this), new o8(13)));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        f();
        super.onDetachedFromWindow();
    }

    public final void setAudioTranscriptionStateChangeListener(d20 audioTranscriptionStateChangeListener) {
    }

    public void setCurrentPosition(long currentPosition) {
        if (this.b.G0) {
            return;
        }
        Long l = this.x0;
        if (l == null || SystemClock.elapsedRealtime() - l.longValue() >= 34) {
            this.x0 = null;
            getAudioController().c.p(0L);
            this.o.setCurrentAudioPosition(currentPosition);
        }
    }

    public final void setDelegate(e20 isActionModeDelegate) {
    }

    public final void setListener(a20 listener) {
    }
}
