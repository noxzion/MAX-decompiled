package defpackage;

import android.animation.Animator;
import android.view.View;
import java.util.EnumMap;

/* loaded from: classes2.dex */
public final class d50 implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ d50(View view, Object obj, Object obj2, int i) {
        this.a = i;
        this.b = view;
        this.c = obj;
        this.d = obj2;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                ((e50) this.b).E0 = false;
                s16 s16Var = (s16) this.d;
                if (s16Var != null) {
                    s16Var.invoke();
                    break;
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                e50 e50Var = (e50) this.b;
                e50Var.E0 = false;
                e50Var.setVisibility(8);
                e50Var.C0 = null;
                s16 s16Var = (s16) this.c;
                if (s16Var != null) {
                    s16Var.invoke();
                    break;
                }
                break;
            default:
                ((zoc) this.b).y0.put((EnumMap) this.c, (toc) null);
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
                ((e50) this.b).setVisibility(0);
                break;
            default:
                View view = (View) this.d;
                view.setVisibility(0);
                if (view.getTranslationY() == 0.0f) {
                    view.setTranslationY(dh4.c().getDisplayMetrics().density * 4.0f);
                    break;
                }
                break;
        }
    }
}
