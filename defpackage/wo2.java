package defpackage;

import one.me.startconversation.chattitleicon.ChatTitleIconScreen;

/* loaded from: classes2.dex */
public final class wo2 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ sg9 b;

    public /* synthetic */ wo2(ChatTitleIconScreen chatTitleIconScreen, sg9 sg9Var, int i) {
        this.a = i;
        this.b = sg9Var;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                mpd mpdVar = (mpd) obj;
                mpdVar.a2();
                mpdVar.R1(mpdVar.Z1(((no2) this.b).b));
                break;
            case 1:
                mpd mpdVar2 = (mpd) obj;
                mpdVar2.a2();
                mpdVar2.P1().b(us8.j(((mo2) this.b).b, ":profile/edit/link?id=", "&type=local_chat&flow=create"), null);
                break;
            default:
                mpd mpdVar3 = (mpd) obj;
                mpdVar3.a2();
                mpdVar3.P1().b(us8.i(((lo2) this.b).b, ":start-conversation/add-subscribers?id="), null);
                break;
        }
        return jue.a;
    }
}
