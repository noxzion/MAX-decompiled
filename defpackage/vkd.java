package defpackage;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;

/* loaded from: classes2.dex */
public final class vkd {
    public static final /* synthetic */ k77[] e = {new hc9(vkd.class, "infiniteAnimationJob", "getInfiniteAnimationJob()Lkotlinx/coroutines/Job;"), c3d.g(m7c.a, vkd.class, "stateAnimationJob", "getStateAnimationJob()Lkotlinx/coroutines/Job;")};
    public final ou3 a;
    public final t97 b = ez3.O(3, new vfc(26));
    public final e3 c = hwf.t();
    public final e3 d = hwf.t();

    public vkd(ac7 ac7Var) {
        this.a = ac7Var;
    }

    public static void a(hx6 hx6Var, int i) {
        if (hx6Var == null) {
            return;
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(((jkd) hx6Var).L0.getCurrentTextColor()), Integer.valueOf(i));
        valueAnimatorOfObject.setDuration(200L);
        valueAnimatorOfObject.addUpdateListener(new pkd(hx6Var, 1));
        valueAnimatorOfObject.start();
    }

    public final void b() {
        k77[] k77VarArr = e;
        k77 k77Var = k77VarArr[0];
        e3 e3Var = this.c;
        g37 g37Var = (g37) e3Var.T0(this, k77Var);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        e3Var.o1(this, k77VarArr[0], null);
    }
}
