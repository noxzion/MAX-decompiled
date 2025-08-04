package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes2.dex */
public final class gfd extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ jfd b;

    public /* synthetic */ gfd(jfd jfdVar, int i) {
        this.a = i;
        this.b = jfdVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                jfd jfdVar = this.b;
                jfdVar.m1 = false;
                jfdVar.invalidate();
                break;
            default:
                jfd jfdVar2 = this.b;
                jfdVar2.o = (((jfdVar2.j1 - jfdVar2.p1) * jfdVar2.h1) / jfdVar2.k1) + jfdVar2.b;
                jfdVar2.m1 = false;
                jfdVar2.t1 = true;
                jfdVar2.invalidate();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                jfd jfdVar = this.b;
                jfdVar.m1 = false;
                jfdVar.invalidate();
                jfdVar.getClass();
                break;
            default:
                jfd jfdVar2 = this.b;
                jfdVar2.o = (((jfdVar2.j1 - jfdVar2.p1) * jfdVar2.h1) / jfdVar2.k1) + jfdVar2.b;
                jfdVar2.m1 = false;
                jfdVar2.t1 = true;
                jfdVar2.invalidate();
                jfdVar2.getClass();
                break;
        }
    }
}
