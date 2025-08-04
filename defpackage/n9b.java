package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.profileedit.ProfileEditScreen;

/* loaded from: classes2.dex */
public final class n9b extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ProfileEditScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n9b(ProfileEditScreen profileEditScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = profileEditScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        n9b n9bVar = (n9b) n((List) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        n9bVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        n9b n9bVar = new n9b(this.Y, continuation);
        n9bVar.X = obj;
        return n9bVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.Y.X.E((List) this.X);
        return jue.a;
    }
}
