package defpackage;

import android.animation.ValueAnimator;
import android.text.Layout;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import one.me.login.inputphone.InputPhoneScreen;

/* loaded from: classes2.dex */
public final class ay6 extends ClickableSpan {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ay6(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Layout layout;
        Layout layout2;
        switch (this.a) {
            case 0:
                InputPhoneScreen inputPhoneScreen = (InputPhoneScreen) this.b;
                ((bd) inputPhoneScreen.Z.getValue()).g("MESSAGE_LINK_OPEN", "text");
                InputPhoneScreen.l0(inputPhoneScreen, d8.u(inputPhoneScreen.getContext(), cic.J1));
                break;
            case 1:
                InputPhoneScreen inputPhoneScreen2 = (InputPhoneScreen) this.b;
                ((bd) inputPhoneScreen2.Z.getValue()).g("MESSAGE_LINK_OPEN", "text");
                InputPhoneScreen.l0(inputPhoneScreen2, d8.u(inputPhoneScreen2.getContext(), cic.K1));
                break;
            default:
                i55 i55Var = (i55) this.b;
                if (!i55Var.C0) {
                    i55Var.D0 = true;
                    i55Var.y0 = i55Var.A0;
                    i55Var.requestLayout();
                    break;
                } else if (!i55Var.D0 && (layout = i55Var.A0) != null && (layout2 = i55Var.z0) != null) {
                    i55Var.D0 = true;
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(layout2.getHeight(), layout.getHeight());
                    valueAnimatorOfInt.setInterpolator(new p85());
                    valueAnimatorOfInt.setDuration(200L);
                    valueAnimatorOfInt.addUpdateListener(new c00(8, i55Var));
                    valueAnimatorOfInt.addListener(new lf(i55Var, 1, layout));
                    valueAnimatorOfInt.addListener(new mf(2, i55Var));
                    valueAnimatorOfInt.start();
                    break;
                }
                break;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 1:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            default:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                km4.y0.r((i55) this.b);
                textPaint.setColor(-16745729);
                break;
        }
    }
}
