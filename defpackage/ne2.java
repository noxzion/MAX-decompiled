package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ne2 extends l5e implements i26 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ rh8 Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ long w0;
    public final /* synthetic */ gf2 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ne2(Object obj, Continuation continuation, rh8 rh8Var, long j, long j2, gf2 gf2Var) {
        super(2, continuation);
        this.X = obj;
        this.Y = rh8Var;
        this.Z = j;
        this.w0 = j2;
        this.x0 = gf2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ne2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ne2(this.X, continuation, this.Y, this.Z, this.w0, this.x0);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        o10 o10Var = (o10) this.X;
        j10 j10Var = o10Var.a;
        int i = j10Var == null ? -1 : me2.$EnumSwitchMapping$0[j10Var.ordinal()];
        rh8 rh8Var = this.Y;
        if (i == 1) {
            a10 a10Var = o10Var.b;
            if (a10Var != null) {
                if (a10Var.w0 == rh8Var.h()) {
                    return null;
                }
            }
            return mk9.g(o10Var, this.Z, this.w0, false, 24);
        }
        if (i == 2) {
            n10 n10Var = o10Var.d;
            if (n10Var != null) {
                if (n10Var.a == rh8Var.h()) {
                    return null;
                }
            }
            return mk9.g(o10Var, this.Z, this.w0, this.x0.D0.u(), 8);
        }
        if (i == 3) {
            f10 f10Var = o10Var.g;
            if (f10Var != null) {
                if (f10Var.a == rh8Var.h()) {
                    return null;
                }
            }
            return mk9.g(o10Var, this.Z, this.w0, false, 24);
        }
        if (i != 4) {
            return mk9.g(o10Var, this.Z, this.w0, false, 24);
        }
        v00 v00Var = o10Var.j;
        if (v00Var != null) {
            if (v00Var.a == rh8Var.h()) {
                return null;
            }
        }
        return mk9.g(o10Var, this.Z, this.w0, false, 24);
    }
}
