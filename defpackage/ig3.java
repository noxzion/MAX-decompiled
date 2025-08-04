package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.profile.screens.avatars.ContactAvatarsScreen;

/* loaded from: classes2.dex */
public final class ig3 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ContactAvatarsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ig3(Continuation continuation, ContactAvatarsScreen contactAvatarsScreen) {
        super(2, continuation);
        this.Y = contactAvatarsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ig3 ig3Var = (ig3) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ig3Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ig3 ig3Var = new ig3(continuation, this.Y);
        ig3Var.X = obj;
        return ig3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ug3 ug3Var = (ug3) this.X;
        boolean zF = hhd.f(ug3Var, tg3.a);
        ContactAvatarsScreen contactAvatarsScreen = this.Y;
        if (zF) {
            k77[] k77VarArr = ContactAvatarsScreen.D0;
            contactAvatarsScreen.u0(true);
        } else if (hhd.f(ug3Var, pg3.a)) {
            k77[] k77VarArr2 = ContactAvatarsScreen.D0;
            contactAvatarsScreen.u0(false);
        } else if (hhd.f(ug3Var, og3.a)) {
            k77[] k77VarArr3 = ContactAvatarsScreen.D0;
            contactAvatarsScreen.getRouter().C();
        } else if (ug3Var instanceof rg3) {
            k77[] k77VarArr4 = ContactAvatarsScreen.D0;
            contactAvatarsScreen.getClass();
            String str = oyb.g;
            oyb.Q(contactAvatarsScreen.getContext(), ((rg3) ug3Var).a, "image/*");
        } else if (ug3Var instanceof qg3) {
            qg3 qg3Var = (qg3) ug3Var;
            k77[] k77VarArr5 = ContactAvatarsScreen.D0;
            contactAvatarsScreen.getClass();
            CharSequence charSequenceA = qg3Var.a.a(contactAvatarsScreen.getContext());
            if (charSequenceA != null) {
                int i = qg3Var.b ? phc.J : phc.n;
                hba hbaVar = new hba(contactAvatarsScreen);
                hbaVar.f(new vba(i));
                hbaVar.i(charSequenceA);
                hbaVar.j();
            }
        } else {
            if (!(ug3Var instanceof sg3)) {
                throw new NoWhenBranchMatchedException();
            }
            sg3 sg3Var = (sg3) ug3Var;
            int size = contactAvatarsScreen.A0.A0.size();
            int i2 = sg3Var.a;
            if (i2 >= 0 && i2 < size) {
                contactAvatarsScreen.z0().e(sg3Var.a, true);
            }
        }
        return jue.a;
    }
}
