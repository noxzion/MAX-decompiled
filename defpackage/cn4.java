package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class cn4 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ dn4 b;

    public /* synthetic */ cn4(dn4 dn4Var, int i) {
        this.a = i;
        this.b = dn4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 1:
                super.onAnimationEnd(animator);
                dn4 dn4Var = this.b;
                super/*android.graphics.drawable.Drawable*/.setVisible(false, false);
                ArrayList arrayList = dn4Var.Y;
                if (arrayList != null && !dn4Var.Z) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((ne) it.next()).a(dn4Var);
                    }
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                super.onAnimationStart(animator);
                dn4 dn4Var = this.b;
                ArrayList arrayList = dn4Var.Y;
                if (arrayList != null && !dn4Var.Z) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((ne) it.next()).b(dn4Var);
                    }
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
