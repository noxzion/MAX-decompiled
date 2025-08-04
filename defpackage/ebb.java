package defpackage;

import android.content.Intent;
import kotlin.coroutines.Continuation;
import one.me.profile.screens.invite.ProfileInviteScreen;
import org.apache.http.protocol.HTTP;

/* loaded from: classes2.dex */
public final class ebb extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ProfileInviteScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ebb(ProfileInviteScreen profileInviteScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = profileInviteScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ebb ebbVar = (ebb) n((sg9) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ebbVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ebb ebbVar = new ebb(this.Y, continuation);
        ebbVar.X = obj;
        return ebbVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        boolean z = sg9Var instanceof bbb;
        ProfileInviteScreen profileInviteScreen = this.Y;
        if (z) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.TEXT", ((bbb) sg9Var).b);
            intent.setType(HTTP.PLAIN_TEXT_TYPE);
            vgc vgcVar = (vgc) o23.f0(profileInviteScreen.getRouter().e());
            kdb.c.P1().b(":chats/share", jjd.j(new wia("ru.ok.tamtam.extra.DATA", intent), new wia("tag", vgcVar != null ? vgcVar.b : null)));
        } else if (sg9Var instanceof cbb) {
            swb.O(profileInviteScreen.getContext(), ((cbb) sg9Var).b);
        } else if (sg9Var instanceof a34) {
            kdb.c.R1((a34) sg9Var);
        } else if (sg9Var instanceof v03) {
            profileInviteScreen.getRouter().B(profileInviteScreen);
        }
        return jue.a;
    }
}
