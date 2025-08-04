package ru.ok.tamtam.login;

import defpackage.hcd;
import defpackage.i26;
import defpackage.jue;
import defpackage.l5e;
import defpackage.ou3;
import defpackage.pu3;
import defpackage.to7;
import defpackage.wx3;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class a extends l5e implements i26 {
    public int X;
    public final /* synthetic */ LoginEventsByBus Y;
    public final /* synthetic */ to7 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(LoginEventsByBus loginEventsByBus, to7 to7Var, Continuation continuation) {
        super(2, continuation);
        this.Y = loginEventsByBus;
        this.Z = to7Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((a) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new a(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            hcd hcdVar = this.Y.a;
            this.X = 1;
            if (hcdVar.a(this.Z, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
