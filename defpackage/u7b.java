package defpackage;

import kotlin.coroutines.Continuation;
import one.me.profileedit.screens.adminpermissions.ProfileEditAdminPermissionsWidget;

/* loaded from: classes2.dex */
public final class u7b extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ProfileEditAdminPermissionsWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u7b(Continuation continuation, ProfileEditAdminPermissionsWidget profileEditAdminPermissionsWidget) {
        super(2, continuation);
        this.Y = profileEditAdminPermissionsWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        u7b u7bVar = (u7b) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        u7bVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        u7b u7bVar = new u7b(continuation, this.Y);
        u7bVar.X = obj;
        return u7bVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        if (sg9Var instanceof a7b) {
            s8b.c.P1().b(us8.j(((a7b) sg9Var).b, ":chats?id=", "&type=local"), null);
        } else if (sg9Var instanceof v03) {
            rr3 rr3Var = this.Y;
            bm3.p(rr3Var);
            rr3Var.getRouter().B(rr3Var);
        } else if (sg9Var instanceof a34) {
            s8b.c.R1((a34) sg9Var);
        }
        return jue.a;
    }
}
