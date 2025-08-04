package defpackage;

import kotlin.coroutines.Continuation;
import one.me.profileedit.screens.adminpermissions.ProfileEditAdminPermissionsWidget;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public final class w7b extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ProfileEditAdminPermissionsWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7b(Continuation continuation, ProfileEditAdminPermissionsWidget profileEditAdminPermissionsWidget) {
        super(2, continuation);
        this.Y = profileEditAdminPermissionsWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        w7b w7bVar = (w7b) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        w7bVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        w7b w7bVar = new w7b(continuation, this.Y);
        w7bVar.X = obj;
        return w7bVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        f7b f7bVar = (f7b) this.X;
        ProfileEditAdminPermissionsWidget profileEditAdminPermissionsWidget = this.Y;
        ebc ebcVar = profileEditAdminPermissionsWidget.y0;
        if (ebcVar.a()) {
            ((OneMeButton) ebcVar.getValue()).setVisibility(f7bVar.b ? 0 : 8);
            profileEditAdminPermissionsWidget.o0();
        }
        profileEditAdminPermissionsWidget.Z.E(f7bVar.a);
        return jue.a;
    }
}
