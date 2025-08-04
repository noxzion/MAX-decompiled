package defpackage;

import kotlin.coroutines.Continuation;
import one.me.rlottie.RLottieDrawable;
import one.me.rlottie.RLottieDrawableUtils;

/* loaded from: classes2.dex */
public final class xj extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ zj Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xj(zj zjVar, Continuation continuation) {
        super(2, continuation);
        this.Y = zjVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        xj xjVar = (xj) n((ese) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        xjVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        xj xjVar = new xj(this.Y, continuation);
        xjVar.X = obj;
        return xjVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ese eseVar = (ese) this.X;
        long jLongValue = ((Number) eseVar.a).longValue();
        String str = (String) eseVar.b;
        String str2 = (String) eseVar.c;
        zj zjVar = this.Y;
        String str3 = zjVar.w0;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str3, wn6.l(m4b.j("handleAnimoji #", jLongValue, ", ", str), ", ", str2), null);
        }
        if (str != null && str.length() != 0) {
            String str4 = zjVar.w0;
            fn6 fn6Var2 = udd.e;
            if (fn6Var2 != null && fn6Var2.c()) {
                fn6Var2.d(tn7.X, str4, wn6.l(m4b.j("handleLottie #", jLongValue, ", ", str), ", ", str2), null);
            }
            fi fiVar = zjVar.o;
            int i = zjVar.a;
            fiVar.getClass();
            ei eiVar = new ei(jLongValue, i);
            RLottieDrawable rLottieDrawable = (RLottieDrawable) fiVar.a.computeIfAbsent(eiVar, new di(0, new q8(i, 1, str)));
            rLottieDrawable.scaleByCanvas = true;
            if (rLottieDrawable.isLoadingFailed()) {
                RLottieDrawableUtils.restartDownloadFromUrl(rLottieDrawable, true);
            }
            rLottieDrawable.addDrawableLoadListener(new wj(zjVar, str2));
        } else if (str2 != null && str2.length() != 0) {
            zjVar.c(str2);
        }
        return jue.a;
    }
}
