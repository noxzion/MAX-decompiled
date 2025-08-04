package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.messages.secret.widgets.TimerView;
import ru.ok.messages.settings.view.BrightnessSeekBar;
import ru.ok.messages.views.widgets.SlideOutLayout;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class c00 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c00(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.b;
        switch (this.a) {
            case 0:
                d00 d00Var = (d00) obj;
                d00Var.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                d00Var.invalidateSelf();
                return;
            case 1:
                u10 u10Var = (u10) obj;
                u10Var.getClass();
                u10Var.b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                u10Var.invalidateSelf();
                return;
            case 2:
                ((af9) obj).G0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                int i = BrightnessSeekBar.y0;
                BrightnessSeekBar brightnessSeekBar = (BrightnessSeekBar) obj;
                brightnessSeekBar.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                brightnessSeekBar.w0 = fFloatValue;
                if (fFloatValue < 0.0f) {
                    brightnessSeekBar.w0 = 0.0f;
                }
                brightnessSeekBar.invalidate();
                return;
            case 4:
                ((f81) obj).invalidateSelf();
                return;
            case 5:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv3 cv3Var = (cv3) obj;
                sy2 sy2Var = cv3Var.A0;
                sy2Var.b = fFloatValue2;
                sy2Var.invalidateSelf();
                cv3Var.setText(String.valueOf((((int) ((cv3Var.y0 * ((100 * fFloatValue2) / 360.0f)) / 100.0f)) / 1000) + 1));
                return;
            case 6:
                kw3 kw3Var = (kw3) obj;
                kw3Var.getClass();
                float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (fFloatValue3 == 0.0f) {
                    return;
                }
                Matrix matrix = kw3Var.k;
                float fV = fFloatValue3 / e07.v(matrix, 0);
                RectF rectF = kw3Var.g;
                matrix.postScale(fV, 1.0f, rectF.centerX(), rectF.centerY());
                kw3Var.j.set(matrix);
                awf awfVar = kw3Var.b;
                if (awfVar != null) {
                    awfVar.f(matrix);
                    return;
                }
                return;
            case 7:
                kp4 kp4Var = (kp4) obj;
                kp4Var.getClass();
                kp4Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 8:
                i55 i55Var = (i55) obj;
                i55Var.E0 = (Integer) valueAnimator.getAnimatedValue();
                ViewGroup.LayoutParams layoutParams = i55Var.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                i55Var.setLayoutParams(layoutParams);
                return;
            case 9:
                t96 t96Var = (t96) obj;
                t96Var.w0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t96Var.invalidate();
                return;
            case 10:
                float animatedFraction = valueAnimator.getAnimatedFraction();
                fb7 fb7Var = (fb7) obj;
                if (animatedFraction <= 0.1f && fb7Var.a) {
                    fb7Var.a = false;
                    fb7Var.b.a();
                    return;
                } else {
                    if (animatedFraction > 0.1f) {
                        fb7Var.a = true;
                        return;
                    }
                    return;
                }
            case 11:
                ((oj7) obj).invalidateSelf();
                return;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                ((ao8) obj).M0.getForeground().setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 13:
                t3a t3aVar = (t3a) obj;
                t3aVar.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t3aVar.invalidate();
                return;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                vyb vybVar = (vyb) obj;
                vybVar.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vybVar.invalidate();
                return;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                vnc vncVar = (vnc) obj;
                vncVar.getClass();
                ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vncVar.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                ((zcd) obj).invalidateSelf();
                return;
            case LangUtils.HASH_SEED /* 17 */:
                jfd jfdVar = (jfd) obj;
                jfdVar.getClass();
                if (valueAnimator.isRunning()) {
                    jfdVar.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    jfdVar.invalidate();
                    return;
                }
                return;
            case 18:
                int i2 = SlideOutLayout.G0;
                ((SlideOutLayout) obj).e();
                return;
            case 19:
                ((TextView) obj).setWidth(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 20:
                int i3 = TimerView.C0;
                TimerView timerView = (TimerView) obj;
                timerView.getClass();
                timerView.w0 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * 360.0f;
                timerView.invalidate();
                return;
            case 21:
                a6f a6fVar = (a6f) obj;
                a6fVar.N0 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                a6fVar.requestLayout();
                return;
            case 22:
                float fFloatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r6f r6fVar = (r6f) obj;
                r6fVar.H0 = fFloatValue4;
                qb7 qb7Var = r6fVar.A0;
                ecc eccVar = qb7Var != null ? qb7Var.c.F0 : null;
                if (eccVar != null) {
                    eccVar.d(fFloatValue4);
                    return;
                }
                return;
            default:
                ((View) ((trf) ((mv4) obj).b).i.getParent()).invalidate();
                return;
        }
    }

    public /* synthetic */ c00(mv4 mv4Var, View view) {
        this.a = 23;
        this.b = mv4Var;
    }
}
