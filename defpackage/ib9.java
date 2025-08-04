package defpackage;

import android.os.Bundle;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ib9 extends l5e implements i26 {
    public final /* synthetic */ nb9 X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ m68 w0;
    public final /* synthetic */ String x0;
    public final /* synthetic */ String y0;
    public final /* synthetic */ Bundle z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib9(nb9 nb9Var, String str, String str2, m68 m68Var, String str3, String str4, Bundle bundle, Continuation continuation) {
        super(2, continuation);
        this.X = nb9Var;
        this.Y = str;
        this.Z = str2;
        this.w0 = m68Var;
        this.x0 = str3;
        this.y0 = str4;
        this.z0 = bundle;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ib9 ib9Var = (ib9) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ib9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ib9(this.X, this.Y, this.Z, this.w0, this.x0, this.y0, this.z0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        int i = nb9.K;
        nb9 nb9Var = this.X;
        nb9Var.getClass();
        l68 l68VarJ = nb9.j(this.Y, this.Z, this.w0, this.x0, this.y0, this.z0);
        r38 r38Var = nb9Var.m;
        if (r38Var != null) {
            r38Var.K();
            q38 q38Var = r38Var.c;
            if (q38Var.isConnected()) {
                q38Var.U0(l68VarJ);
            } else {
                ez3.j0("The controller is not connected. Ignoring setMediaItem().");
            }
        }
        nb9Var.r();
        return jue.a;
    }
}
