package defpackage;

import android.net.Uri;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.mediabar.MediaBarWidget;

/* loaded from: classes.dex */
public final class u08 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MediaBarWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u08(Continuation continuation, MediaBarWidget mediaBarWidget) {
        super(2, continuation);
        this.Y = mediaBarWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        u08 u08Var = (u08) n((ug8) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        u08Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        u08 u08Var = new u08(continuation, this.Y);
        u08Var.X = obj;
        return u08Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        int i;
        wx3.H(obj);
        ug8 ug8Var = (ug8) this.X;
        boolean zF = hhd.f(ug8Var, qg8.a);
        MediaBarWidget mediaBarWidget = this.Y;
        if (zF) {
            k77[] k77VarArr = MediaBarWidget.h1;
            mediaBarWidget.w0().j(true);
            i08 i08VarA0 = mediaBarWidget.A0();
            taf.o(i08VarA0.A0, sz7.a);
        } else if (hhd.f(ug8Var, rg8.a)) {
            k77[] k77VarArr2 = MediaBarWidget.h1;
            i08 i08VarA02 = mediaBarWidget.A0();
            int iOrdinal = ((qz) i08VarA02.w0.getValue()).ordinal();
            if (iOrdinal == 0) {
                i08VarA02.w0.m(null, qz.b);
                pwc pwcVarR = i08VarA02.r();
                int i2 = pz.$EnumSwitchMapping$0[1];
                if (i2 != 1) {
                    i = 2;
                    if (i2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    i = 3;
                }
                pwcVarR.p(i);
            } else {
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                i08VarA02.x0.n(az7.a);
            }
        } else if (ug8Var instanceof sg8) {
            k77[] k77VarArr3 = MediaBarWidget.h1;
            i08 i08VarA03 = mediaBarWidget.A0();
            Uri uri = ((sg8) ug8Var).a;
            i08VarA03.getClass();
            taf.o(i08VarA03.A0, new tz7(uri));
        } else {
            if (!(ug8Var instanceof tg8)) {
                throw new NoWhenBranchMatchedException();
            }
            k77[] k77VarArr4 = MediaBarWidget.h1;
            i08 i08VarA04 = mediaBarWidget.A0();
            tg8 tg8Var = (tg8) ug8Var;
            dm7 dm7Var = tg8Var.a;
            i08VarA04.getClass();
            taf.o(i08VarA04.A0, new uz7(dm7Var, tg8Var.b, tg8Var.c));
        }
        return jue.a;
    }
}
