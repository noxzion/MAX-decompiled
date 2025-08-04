package defpackage;

import kotlin.coroutines.Continuation;
import one.me.appearancesettings.AppearanceSettingsScreen;

/* loaded from: classes.dex */
public final class oq extends l5e implements i26 {
    public c32 X;
    public int Y;
    public final /* synthetic */ c32 Z;
    public final /* synthetic */ AppearanceSettingsScreen w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oq(c32 c32Var, AppearanceSettingsScreen appearanceSettingsScreen, Continuation continuation) {
        super(2, continuation);
        this.Z = c32Var;
        this.w0 = appearanceSettingsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((oq) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new oq(this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        c32 c32Var;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        if (i == 0) {
            wx3.H(obj);
            k77[] k77VarArr = AppearanceSettingsScreen.Z;
            dr drVarL0 = this.w0.l0();
            c32 c32Var2 = this.Z;
            this.X = c32Var2;
            this.Y = 1;
            obj = drVarL0.r(this);
            if (obj == pu3Var) {
                return pu3Var;
            }
            c32Var = c32Var2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c32Var = this.X;
            wx3.H(obj);
        }
        c32Var.a((sj2) obj);
        return jue.a;
    }
}
