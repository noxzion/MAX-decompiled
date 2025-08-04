package defpackage;

import android.animation.Animator;
import android.text.Editable;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;

/* loaded from: classes2.dex */
public final class qaa implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ raa b;

    public /* synthetic */ qaa(raa raaVar, int i) {
        this.a = i;
        this.b = raaVar;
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

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                bm3.H((View) this.b.G0.getValue());
                break;
            default:
                raa raaVar = this.b;
                ((AppCompatEditText) raaVar.G0.getValue()).setHint(raaVar.w0);
                raaVar.E0 = paa.c;
                oaa oaaVar = raaVar.y0;
                if (oaaVar != null) {
                    oaaVar.n();
                    break;
                }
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
                break;
            default:
                raa raaVar = this.b;
                t97 t97Var = raaVar.I0;
                if (t97Var.a()) {
                    ((ImageView) t97Var.getValue()).setVisibility(8);
                }
                t97 t97Var2 = raaVar.H0;
                if (t97Var2.a()) {
                    ((AppCompatImageView) t97Var2.getValue()).setVisibility(8);
                }
                ((View) raaVar.F0.getValue()).setVisibility(0);
                View view = (View) raaVar.J0.getValue();
                t97 t97Var3 = raaVar.G0;
                Editable text = ((AppCompatEditText) t97Var3.getValue()).getText();
                view.setVisibility((text == null || text.length() == 0) ^ true ? 0 : 8);
                ((View) t97Var3.getValue()).setVisibility(0);
                raaVar.E0 = paa.o;
                break;
        }
    }
}
