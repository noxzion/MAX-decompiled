package defpackage;

import android.view.View;
import kotlin.coroutines.Continuation;
import one.me.profile.ProfileScreen;
import one.me.profile.screens.members.compact.ChatMembersCompactWidget;

/* loaded from: classes2.dex */
public final class heb extends l5e implements i26 {
    public final /* synthetic */ ProfileScreen X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public heb(Continuation continuation, ProfileScreen profileScreen) {
        super(2, continuation);
        this.X = profileScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((heb) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new heb(continuation, this.X);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ProfileScreen profileScreen = this.X;
        View view = profileScreen.getView();
        jue jueVar = jue.a;
        if (view != null && !profileScreen.q0().T0.r() && !profileScreen.q0().T0.p()) {
            ax2 ax2Var = (ax2) profileScreen.D0.T0(profileScreen, ProfileScreen.H0[11]);
            if (!hhd.f(ax2Var.b(), "profile_members_list_widget")) {
                vgc vgcVar = new vgc(new ChatMembersCompactWidget(profileScreen.getArgs().getLong("profile:id")), null, null, null, false, -1);
                vgcVar.d("profile_members_list_widget");
                ax2Var.a.R(vgcVar);
            }
        }
        return jueVar;
    }
}
