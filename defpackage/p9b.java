package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.profileedit.ProfileEditScreen;

/* loaded from: classes2.dex */
public final class p9b extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ProfileEditScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p9b(ProfileEditScreen profileEditScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = profileEditScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((p9b) n((v9b) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        p9b p9bVar = new p9b(this.Y, continuation);
        p9bVar.X = obj;
        return p9bVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        v9b v9bVar = (v9b) this.X;
        if (!(v9bVar instanceof v9b)) {
            throw new NoWhenBranchMatchedException();
        }
        mge mgeVar = v9bVar.a;
        ProfileEditScreen profileEditScreen = this.Y;
        CharSequence charSequenceA = mgeVar.a(profileEditScreen.getContext());
        jue jueVar = jue.a;
        if (charSequenceA == null) {
            return jueVar;
        }
        hba hbaVar = new hba(profileEditScreen);
        hbaVar.f(yba.a);
        hbaVar.i(charSequenceA);
        hbaVar.g(aca.a);
        hbaVar.c(new pba(0, v9bVar.b, 3));
        hbaVar.d(v9bVar.c);
        hbaVar.j();
        return jueVar;
    }
}
