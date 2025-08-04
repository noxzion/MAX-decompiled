package ru.ok.messages.media.audio;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import defpackage.a24;
import defpackage.a93;
import defpackage.avf;
import defpackage.b20;
import defpackage.c20;
import defpackage.db4;
import defpackage.dh4;
import defpackage.ez3;
import defpackage.fja;
import defpackage.g40;
import defpackage.js;
import defpackage.km4;
import defpackage.m;
import defpackage.me4;
import defpackage.mhe;
import defpackage.n1g;
import defpackage.nge;
import defpackage.nte;
import defpackage.pda;
import defpackage.r60;
import defpackage.r7e;
import defpackage.s16;
import defpackage.s59;
import defpackage.t97;
import defpackage.wce;
import defpackage.yq4;
import defpackage.yqb;
import defpackage.zhc;
import defpackage.zrb;
import kotlin.Metadata;
import ru.ok.messages.media.audio.AudioListenView;
import ru.ok.messages.views.widgets.audiowave.AudioWaveView;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u000bJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0017\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001f\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001e\u0010\u0013R\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0011\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lru/ok/messages/media/audio/AudioListenView;", "Landroid/widget/LinearLayout;", "Lmhe;", "Lr60;", "", "isScheduledSend", "Ljue;", "setScheduledSend", "(Z)V", "playing", "setPlayButtonState", "Lg40;", "listener", "setListener", "(Lg40;)V", "Landroid/graphics/drawable/Drawable;", "y0", "Lt97;", "getPlayDrawable", "()Landroid/graphics/drawable/Drawable;", "playDrawable", "z0", "getPauseDrawable", "pauseDrawable", "Landroid/graphics/drawable/GradientDrawable;", "B0", "getInputBackgroundDrawable", "()Landroid/graphics/drawable/GradientDrawable;", "inputBackgroundDrawable", "D0", "getArrowDrawable", "arrowDrawable", "Landroid/graphics/drawable/LayerDrawable;", "E0", "getSendIcon", "()Landroid/graphics/drawable/LayerDrawable;", "sendIcon", "tamtam-app_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class AudioListenView extends LinearLayout implements mhe, r60 {
    public static final /* synthetic */ int F0 = 0;
    public final LayerDrawable A0;

    /* renamed from: B0, reason: from kotlin metadata */
    public final t97 inputBackgroundDrawable;
    public final GradientDrawable C0;

    /* renamed from: D0, reason: from kotlin metadata */
    public final t97 arrowDrawable;

    /* renamed from: E0, reason: from kotlin metadata */
    public final t97 sendIcon;
    public final TextView a;
    public final ImageView b;
    public final ImageView c;
    public final ImageView o;
    public final ProgressBar w0;
    public final GradientDrawable x0;

    /* renamed from: y0, reason: from kotlin metadata */
    public final t97 playDrawable;

    /* renamed from: z0, reason: from kotlin metadata */
    public final t97 pauseDrawable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioListenView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        final int i = 2;
        final int i2 = 3;
        final int i3 = 0;
        final int i4 = 1;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(100.0f);
        this.x0 = gradientDrawable;
        this.playDrawable = ez3.O(3, new s16(this) { // from class: f40
            public final /* synthetic */ AudioListenView b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                AudioListenView audioListenView = this.b;
                switch (i3) {
                    case 0:
                        int i5 = AudioListenView.F0;
                        return gq3.b(audioListenView.getContext(), phc.H1);
                    case 1:
                        int i6 = AudioListenView.F0;
                        return gq3.b(audioListenView.getContext(), phc.w1);
                    case 2:
                        int i7 = AudioListenView.F0;
                        return gq3.b(audioListenView.getContext(), phc.T0);
                    default:
                        return AudioListenView.c(audioListenView);
                }
            }
        });
        this.pauseDrawable = ez3.O(3, new s16(this) { // from class: f40
            public final /* synthetic */ AudioListenView b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                AudioListenView audioListenView = this.b;
                switch (i4) {
                    case 0:
                        int i5 = AudioListenView.F0;
                        return gq3.b(audioListenView.getContext(), phc.H1);
                    case 1:
                        int i6 = AudioListenView.F0;
                        return gq3.b(audioListenView.getContext(), phc.w1);
                    case 2:
                        int i7 = AudioListenView.F0;
                        return gq3.b(audioListenView.getContext(), phc.T0);
                    default:
                        return AudioListenView.c(audioListenView);
                }
            }
        });
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, getPlayDrawable()});
        float f = 4;
        layerDrawable.setLayerInset(1, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        this.A0 = layerDrawable;
        this.inputBackgroundDrawable = ez3.O(3, new m(12));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(100.0f);
        this.C0 = gradientDrawable2;
        this.arrowDrawable = ez3.O(3, new s16(this) { // from class: f40
            public final /* synthetic */ AudioListenView b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                AudioListenView audioListenView = this.b;
                switch (i) {
                    case 0:
                        int i5 = AudioListenView.F0;
                        return gq3.b(audioListenView.getContext(), phc.H1);
                    case 1:
                        int i6 = AudioListenView.F0;
                        return gq3.b(audioListenView.getContext(), phc.w1);
                    case 2:
                        int i7 = AudioListenView.F0;
                        return gq3.b(audioListenView.getContext(), phc.T0);
                    default:
                        return AudioListenView.c(audioListenView);
                }
            }
        });
        this.sendIcon = ez3.O(3, new s16(this) { // from class: f40
            public final /* synthetic */ AudioListenView b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                AudioListenView audioListenView = this.b;
                switch (i2) {
                    case 0:
                        int i5 = AudioListenView.F0;
                        return gq3.b(audioListenView.getContext(), phc.H1);
                    case 1:
                        int i6 = AudioListenView.F0;
                        return gq3.b(audioListenView.getContext(), phc.w1);
                    case 2:
                        int i7 = AudioListenView.F0;
                        return gq3.b(audioListenView.getContext(), phc.T0);
                    default:
                        return AudioListenView.c(audioListenView);
                }
            }
        });
        View.inflate(context, zrb.view_audio_listen, this);
        int iX = a24.X(6 * dh4.c().getDisplayMetrics().density);
        setPadding(iX, iX, iX, iX);
        setOrientation(0);
        setMinimumHeight(a24.X(36 * dh4.c().getDisplayMetrics().density));
        View viewFindViewById = findViewById(yqb.view_audio_listen__container);
        AudioWaveView audioWaveView = (AudioWaveView) findViewById(yqb.view_audio_listen__wave);
        this.a = (TextView) findViewById(yqb.view_audio_listen__tv_duration);
        ImageView imageView = (ImageView) findViewById(yqb.view_audio_listen__btn_play);
        this.b = imageView;
        ImageView imageView2 = (ImageView) findViewById(yqb.view_audio_listen__btn_close);
        this.c = imageView2;
        ImageView imageView3 = (ImageView) findViewById(yqb.view_audio_listen__btn_send);
        this.o = imageView3;
        ProgressBar progressBar = (ProgressBar) findViewById(yqb.view_audio_listen__progress);
        this.w0 = progressBar;
        progressBar.setBackground(gradientDrawable);
        viewFindViewById.setBackground(getInputBackgroundDrawable());
        imageView.setImageDrawable(layerDrawable);
        int iX2 = a24.X(10 * getContext().getResources().getDisplayMetrics().density);
        post(new a93(imageView, iX2, iX2, iX2, iX2, this, 1));
        audioWaveView.setListener(this);
        a24.Z(imageView2, 300L, new b20(1));
        a24.Z(imageView, 300L, new b20(1));
        a24.Z(imageView3, 300L, new b20(1));
        imageView3.setOnLongClickListener(new c20(1));
        onThemeChanged(km4.y0.r(this));
    }

    public static LayerDrawable c(AudioListenView audioListenView) {
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{audioListenView.C0, audioListenView.getArrowDrawable()});
        float f = 4;
        layerDrawable.setLayerInset(1, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        return layerDrawable;
    }

    private final Drawable getArrowDrawable() {
        return (Drawable) this.arrowDrawable.getValue();
    }

    private final GradientDrawable getInputBackgroundDrawable() {
        return (GradientDrawable) this.inputBackgroundDrawable.getValue();
    }

    private final Drawable getPauseDrawable() {
        return (Drawable) this.pauseDrawable.getValue();
    }

    private final Drawable getPlayDrawable() {
        return (Drawable) this.playDrawable.getValue();
    }

    private final LayerDrawable getSendIcon() {
        return (LayerDrawable) this.sendIcon.getValue();
    }

    @Override // defpackage.r60
    public final void b() {
    }

    @Override // defpackage.r60
    public final void d(float f) {
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        s59 s59Var = km4.y0;
        avf avfVarD = s59Var.r(this).a().d();
        setBackgroundColor(avfVarD.a.a);
        this.c.setColorFilter(pdaVar.getIcon().c);
        this.x0.setColor(pdaVar.b().a.g);
        getInputBackgroundDrawable().setColor(pdaVar.b().i);
        getInputBackgroundDrawable().setStroke(4, n1g.c0(avfVarD.d.b, 0.06f));
        nge ngeVar = nte.o;
        TextView textView = this.a;
        ngeVar.b(textView, yq4.b);
        textView.setTextColor(s59Var.r(this).getText().f);
        js.D(getArrowDrawable(), -1);
        pdaVar.b().a.getClass();
        this.C0.setColor(-16745729);
        js.E(this.w0, pdaVar.getIcon().f);
        js.D(getPlayDrawable(), pdaVar.getIcon().f);
        js.D(getPauseDrawable(), pdaVar.getIcon().f);
        this.b.invalidate();
    }

    public final void setListener(g40 listener) {
    }

    public final void setPlayButtonState(boolean playing) {
        int i;
        this.A0.setDrawable(1, playing ? getPauseDrawable() : getPlayDrawable());
        this.b.invalidate();
        s59 s59Var = km4.y0;
        if (playing) {
            s59Var.r(this);
            i = -16745729;
        } else {
            i = s59Var.r(this).getText().f;
        }
        this.a.setTextColor(i);
    }

    public final void setScheduledSend(boolean isScheduledSend) {
        wce wceVarE;
        ImageView imageView = this.o;
        if (!isScheduledSend) {
            imageView.setImageDrawable(getSendIcon());
            imageView.setPadding(0, 0, 0, 0);
            return;
        }
        imageView.setImageResource(zhc.V);
        if (isInEditMode()) {
            wceVarE = db4.e0;
        } else {
            Context context = getContext();
            r7e r7eVar = wce.a0;
            wceVarE = fja.E(context);
        }
        imageView.setColorFilter(wceVarE.k);
        me4.o(4, dh4.c().getDisplayMetrics().density, imageView);
    }
}
