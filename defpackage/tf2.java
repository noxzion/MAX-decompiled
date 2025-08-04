package defpackage;

import android.animation.Animator;
import android.app.Activity;
import android.view.Window;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;

/* loaded from: classes.dex */
public final class tf2 implements Animator.AnimatorListener {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ float d;

    public tf2(float f, ChatMediaViewerScreen chatMediaViewerScreen, boolean z) {
        this.d = f;
        this.b = chatMediaViewerScreen;
        this.c = z;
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

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Window window;
        sf8 sf8Var;
        switch (this.a) {
            case 0:
                if (this.d == 0.0f) {
                    k77[] k77VarArr = ChatMediaViewerScreen.O0;
                    ChatMediaViewerScreen chatMediaViewerScreen = (ChatMediaViewerScreen) this.b;
                    chatMediaViewerScreen.A0().setVisibility(8);
                    chatMediaViewerScreen.y0().setVisibility(8);
                    if (this.c && (sf8Var = chatMediaViewerScreen.E0) != null) {
                        sf8Var.c(false);
                    }
                    Activity activity = chatMediaViewerScreen.getActivity();
                    if (activity != null && (window = activity.getWindow()) != null) {
                        window.setNavigationBarColor(0);
                    }
                    chatMediaViewerScreen.v0(false);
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
        Window window;
        sf8 sf8Var;
        boolean z = this.c;
        Object obj = this.b;
        float f = this.d;
        switch (this.a) {
            case 0:
                break;
            case 1:
                k77[] k77VarArr = ChatMediaViewerScreen.O0;
                ChatMediaViewerScreen chatMediaViewerScreen = (ChatMediaViewerScreen) obj;
                if (chatMediaViewerScreen.A0().getVisibility() != 0) {
                    chatMediaViewerScreen.A0().setVisibility(0);
                }
                if (chatMediaViewerScreen.y0().getVisibility() != 0) {
                    chatMediaViewerScreen.y0().setVisibility(0);
                }
                if (z && (sf8Var = chatMediaViewerScreen.E0) != null) {
                    sf8Var.c(true);
                }
                if (f == 1.0f) {
                    Activity activity = chatMediaViewerScreen.getActivity();
                    if (activity != null && (window = activity.getWindow()) != null) {
                        window.setNavigationBarColor(-15263716);
                    }
                    chatMediaViewerScreen.v0(true);
                    break;
                }
                break;
            default:
                pea peaVar = (pea) obj;
                peaVar.setAlpha(f);
                peaVar.setVisibility(z ? 0 : 8);
                break;
        }
    }

    public tf2(pea peaVar, float f, boolean z) {
        this.b = peaVar;
        this.d = f;
        this.c = z;
    }

    public tf2(ChatMediaViewerScreen chatMediaViewerScreen, boolean z, float f) {
        this.b = chatMediaViewerScreen;
        this.c = z;
        this.d = f;
    }
}
