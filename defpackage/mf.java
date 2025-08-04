package defpackage;

import android.animation.Animator;
import android.view.WindowManager;
import one.me.sdk.uikit.common.button.OneMeButton;
import ru.ok.messages.video.widgets.FloatingVideoView;

/* loaded from: classes2.dex */
public final class mf implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mf(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    private final void d(Animator animator) {
    }

    private final void e(Animator animator) {
    }

    private final void f(Animator animator) {
    }

    private final void g(Animator animator) {
    }

    private final void h(Animator animator) {
    }

    private final void i(Animator animator) {
    }

    private final void j(Animator animator) {
    }

    private final void k(Animator animator) {
    }

    private final void l(Animator animator) {
    }

    private final void m(Animator animator) {
    }

    private final void n(Animator animator) {
    }

    private final void o(Animator animator) {
    }

    private final void p(Animator animator) {
    }

    private final void q(Animator animator) {
    }

    private final void r(Animator animator) {
    }

    private final void s(Animator animator) {
    }

    private final void t(Animator animator) {
    }

    private final void u(Animator animator) {
    }

    private final void v(Animator animator) {
    }

    private final void w(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                ((e50) this.b).D0 = false;
                break;
            case 2:
                i55 i55Var = (i55) this.b;
                i55Var.E0 = null;
                i55Var.requestLayout();
                break;
            case 3:
                break;
            case 4:
                ao8 ao8Var = (ao8) this.b;
                ao8Var.U0 = null;
                ao8Var.M0.setForeground(null);
                ao8Var.K().setAlpha(150);
                break;
            case 5:
                owa owaVar = (owa) this.b;
                owaVar.b.x(owaVar.a.getX(), owaVar.a.getY());
                owaVar.c();
                break;
            case 6:
                vyb vybVar = (vyb) this.b;
                vybVar.a = false;
                vybVar.b = null;
                break;
            case 7:
            case 8:
                break;
            default:
                ((r6f) this.b).I0 = null;
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Object obj = this.b;
        switch (this.a) {
            case 0:
                break;
            case 1:
                e50 e50Var = (e50) obj;
                e50Var.D0 = false;
                e50Var.C0 = null;
                break;
            case 2:
                i55 i55Var = (i55) obj;
                i55Var.E0 = null;
                i55Var.requestLayout();
                break;
            case 3:
                int i = FloatingVideoView.I0;
                FloatingVideoView floatingVideoView = (FloatingVideoView) obj;
                floatingVideoView.getClass();
                i03 i03Var = vl.o.a().a;
                WindowManager.LayoutParams layoutParams = floatingVideoView.F0;
                int i2 = layoutParams.x;
                int i3 = layoutParams.y;
                i03Var.j(i2, "app.video.pip.pos.x");
                i03Var.j(i3, "app.video.pip.pos.y");
                break;
            case 4:
                ao8 ao8Var = (ao8) obj;
                ao8Var.U0 = null;
                ao8Var.M0.setForeground(null);
                ao8Var.K().setAlpha(150);
                break;
            case 5:
                owa owaVar = (owa) obj;
                owaVar.b.x(owaVar.a.getX(), owaVar.a.getY());
                owaVar.c();
                break;
            case 6:
                vyb vybVar = (vyb) obj;
                vybVar.a = false;
                vybVar.b = null;
                break;
            case 7:
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 8:
                ((s16) obj).invoke();
                break;
            default:
                ((r6f) obj).I0 = null;
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i = this.a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ((OneMeButton) this.b).setClickable(false);
                break;
            case 1:
                ((e50) this.b).setVisibility(0);
                break;
        }
    }
}
