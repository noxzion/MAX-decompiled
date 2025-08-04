package defpackage;

import android.animation.Animator;
import one.me.profile.screens.avatars.ContactAvatarsScreen;

/* loaded from: classes2.dex */
public final class gg3 implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ ContactAvatarsScreen b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ gg3(ContactAvatarsScreen contactAvatarsScreen, boolean z, int i) {
        this.a = i;
        this.b = contactAvatarsScreen;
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

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        boolean z = this.c;
        ContactAvatarsScreen contactAvatarsScreen = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = ContactAvatarsScreen.D0;
                contactAvatarsScreen.x0().setVisibility(z ? 0 : 8);
                break;
            default:
                k77[] k77VarArr2 = ContactAvatarsScreen.D0;
                contactAvatarsScreen.y0().setVisibility(z ? 0 : 8);
                if (!z) {
                    contactAvatarsScreen.v0(false);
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
        ContactAvatarsScreen contactAvatarsScreen = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = ContactAvatarsScreen.D0;
                contactAvatarsScreen.x0().setVisibility(0);
                break;
            default:
                k77[] k77VarArr2 = ContactAvatarsScreen.D0;
                contactAvatarsScreen.y0().setVisibility(0);
                if (this.c) {
                    contactAvatarsScreen.v0(true);
                    break;
                }
                break;
        }
    }
}
