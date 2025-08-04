package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import kotlin.coroutines.Continuation;
import one.me.android.media.service.OneMeMediaSessionService;

/* loaded from: classes2.dex */
public final class bb9 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ nb9 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb9(nb9 nb9Var, Continuation continuation) {
        super(2, continuation);
        this.Y = nb9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((bb9) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new bb9(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        mn mnVar;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            long j = nb9.I;
            this.X = 1;
            if (ek8.r(j, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        int i2 = nb9.K;
        nb9 nb9Var = this.Y;
        r38 r38Var = nb9Var.m;
        if (r38Var == null || !r38Var.c.isConnected()) {
            udd.q("nb9", "connect");
            nb9Var.k(true);
            Context context = nb9Var.a;
            m3d m3dVar = new m3d(context, new ComponentName(context, (Class<?>) OneMeMediaSessionService.class));
            Bundle bundle = Bundle.EMPTY;
            Looper looperW = oze.w();
            cb9 cb9Var = new cb9();
            z38 z38Var = new z38(looperW);
            Object obj2 = null;
            if (m3dVar.a.e()) {
                mnVar = new mn(4, new sz3(context));
            } else {
                mnVar = null;
            }
            oze.W(new Handler(looperW), new n38(z38Var, new r38(context, m3dVar, bundle, cb9Var, looperW, z38Var, mnVar), 0));
            z38Var.c(new px4(nb9Var, z38Var, obj2, 20), kq3.a(context));
        } else {
            udd.q("nb9", "connect request rejected, already connected");
            nb9.i(nb9Var);
            nb9Var.u();
        }
        return jue.a;
    }
}
