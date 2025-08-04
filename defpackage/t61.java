package defpackage;

import one.me.calllist.ui.page.CallHistoryPageScreen;
import one.me.chats.list.ChatsListWidget;
import one.me.chats.picker.PickerChatsListWidget;
import one.me.chats.picker.chats.PickerChatsListWidget2;
import one.me.chats.search.ChatsListSearchScreen;
import one.me.devmenu.logsviewer.LogsViewerScreen;
import one.me.members.list.MembersListWidget;
import one.me.profile.ProfileScreen;
import one.me.sdk.arch.Widget;
import one.me.sdk.gallery.MediaGalleryWidget;
import one.me.sdk.messagewrite.mention.SuggestionsWidget;
import one.me.stickerssearch.StickersSearchScreen;
import one.me.stickersshowcase.StickersShowcaseScreen;

/* loaded from: classes.dex */
public final class t61 implements ny4 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Widget b;

    public /* synthetic */ t61(Widget widget, int i) {
        this.a = i;
        this.b = widget;
    }

    @Override // defpackage.ny4
    public final void l() {
        String str;
        boolean z = true;
        Widget widget = this.b;
        switch (this.a) {
            case 0:
                kk9 kk9Var = CallHistoryPageScreen.y0;
                rp1 rp1Var = ((CallHistoryPageScreen) widget).o0().X;
                rp1Var.getClass();
                rp1Var.g(new t50(rp1Var, z, 5));
                break;
            case 1:
                k77[] k77VarArr = ChatsListSearchScreen.N0;
                bt2 bt2VarM0 = ((ChatsListSearchScreen) widget).m0();
                qod qodVar = bt2VarM0.R0;
                if (qodVar == null || !qodVar.isActive()) {
                    grd grdVar = bt2VarM0.I0;
                    grdVar.m(null, js2.a((js2) grdVar.getValue(), is2.b, null, null, false, 30));
                    bt2VarM0.R0 = xs7.E(bt2VarM0.a, bt2VarM0.P0, null, new os2(bt2VarM0, null), 2);
                    break;
                }
                break;
            case 2:
                k77[] k77VarArr2 = ChatsListWidget.O0;
                ((ChatsListWidget) widget).o0().X.e();
                break;
            case 3:
                k77[] k77VarArr3 = LogsViewerScreen.Y;
                ((LogsViewerScreen) widget).l0().q();
                break;
            case 4:
                k77[] k77VarArr4 = MediaGalleryWidget.Z;
                m66 m66VarN0 = ((MediaGalleryWidget) widget).n0();
                m66VarN0.getClass();
                udd.q("m66", "loadMoreItems()");
                qod qodVar2 = m66VarN0.M0;
                if ((qodVar2 != null && qodVar2.isActive()) || ((Boolean) m66VarN0.D0.getValue()).booleanValue()) {
                    udd.q("m66", "try to load more items when loading in process, ignore it");
                    break;
                } else {
                    try {
                        g37 g37Var = m66VarN0.L0;
                        if (g37Var != null) {
                            g37Var.cancel(null);
                        }
                    } catch (Throwable unused) {
                    }
                    m66VarN0.L0 = taf.n(m66VarN0, ((n3a) m66VarN0.s()).e().plus(m66VarN0.o), null, new b66(m66VarN0, null), 2);
                    break;
                }
            case 5:
                k77[] k77VarArr5 = MembersListWidget.H0;
                ((ck8) ((MembersListWidget) widget).o0().w0.getValue()).e();
                break;
            case 6:
                k77[] k77VarArr6 = PickerChatsListWidget.A0;
                ((PickerChatsListWidget) widget).o0().b.e();
                break;
            case 7:
                k77[] k77VarArr7 = PickerChatsListWidget2.G0;
                ((PickerChatsListWidget2) widget).p0().c.e();
                break;
            case 8:
                k77[] k77VarArr8 = ProfileScreen.H0;
                ((ProfileScreen) widget).q0().T0.s();
                break;
            case 9:
                k77[] k77VarArr9 = StickersSearchScreen.y0;
                cwd cwdVarM0 = ((StickersSearchScreen) widget).m0();
                xvd xvdVar = (xvd) cwdVarM0.A0.get();
                qod qodVar3 = cwdVarM0.C0;
                if ((qodVar3 == null || !qodVar3.isActive()) && (str = xvdVar.a) != null && str.length() != 0) {
                    cwdVarM0.C0 = taf.n(cwdVarM0, ((n3a) cwdVarM0.c).b(), null, new zvd(cwdVarM0, xvdVar, null), 2);
                    break;
                }
                break;
            case 10:
                k77[] k77VarArr10 = StickersShowcaseScreen.z0;
                sxd sxdVarM0 = ((StickersShowcaseScreen) widget).m0();
                qwd qwdVar = sxdVarM0.X;
                if (!qwdVar.a()) {
                    lwd lwdVar = sxdVarM0.c;
                    qod qodVar4 = lwdVar.g;
                    if (qodVar4 == null || !qodVar4.isActive()) {
                        lwdVar.g = xs7.E(lwdVar.c, null, null, new jwd(lwdVar, null), 3);
                        break;
                    }
                } else {
                    qod qodVar5 = qwdVar.h;
                    if (qodVar5 == null || !qodVar5.isActive()) {
                        qwdVar.h = xs7.E(qwdVar.c, null, null, new owd(qwdVar, null), 3);
                        break;
                    }
                }
                break;
            default:
                k77[] k77VarArr11 = SuggestionsWidget.F0;
                e3e e3eVarA0 = ((SuggestionsWidget) widget).A0();
                e3eVarA0.q(((Number) e3eVarA0.L0.getValue()).intValue(), (String) e3eVarA0.K0.getValue());
                break;
        }
    }

    @Override // defpackage.ny4
    public final boolean m() {
        Widget widget = this.b;
        switch (this.a) {
            case 0:
                kk9 kk9Var = CallHistoryPageScreen.y0;
                return ((CallHistoryPageScreen) widget).o0().r();
            case 1:
                k77[] k77VarArr = ChatsListSearchScreen.N0;
                ChatsListSearchScreen chatsListSearchScreen = (ChatsListSearchScreen) widget;
                if (((js2) chatsListSearchScreen.m0().J0.a.getValue()).a != is2.b && ((js2) chatsListSearchScreen.m0().J0.a.getValue()).b.length() > 0) {
                    vs7 vs7Var = chatsListSearchScreen.m0().o;
                    if ((!tic.c(vs7Var.k) || vs7Var.r != null) && chatsListSearchScreen.E0.j() > 0) {
                        return true;
                    }
                }
                return false;
            case 2:
                k77[] k77VarArr2 = ChatsListWidget.O0;
                return ((hq2) ((ChatsListWidget) widget).o0().J0.getValue()).b;
            case 3:
                return true;
            case 4:
                k77[] k77VarArr3 = MediaGalleryWidget.Z;
                m66 m66VarN0 = ((MediaGalleryWidget) widget).n0();
                o46 o46Var = (o46) m66VarN0.F0.getValue();
                if (o46Var == null) {
                    return false;
                }
                boolean zB = ((bv6) m66VarN0.X).b(o46Var);
                udd.q("m66", "canLoadMoreItems = " + zB);
                return zB;
            case 5:
                k77[] k77VarArr4 = MembersListWidget.H0;
                return ((ck8) ((MembersListWidget) widget).o0().w0.getValue()).c();
            case 6:
                k77[] k77VarArr5 = PickerChatsListWidget.A0;
                return ((hq2) ((PickerChatsListWidget) widget).o0().c.getValue()).b;
            case 7:
                return PickerChatsListWidget2.m0((PickerChatsListWidget2) widget);
            case 8:
                k77[] k77VarArr6 = ProfileScreen.H0;
                return ((ProfileScreen) widget).q0().T0.w();
            case 9:
                k77[] k77VarArr7 = StickersSearchScreen.y0;
                return ((StickersSearchScreen) widget).m0().r();
            case 10:
                k77[] k77VarArr8 = StickersShowcaseScreen.z0;
                return ((StickersShowcaseScreen) widget).m0().r();
            default:
                k77[] k77VarArr9 = SuggestionsWidget.F0;
                e3e e3eVarA0 = ((SuggestionsWidget) widget).A0();
                if (hhd.f(e3eVarA0.F0.a, String.valueOf((String) e3eVarA0.K0.getValue()))) {
                    return e3eVarA0.F0.f;
                }
                return false;
        }
    }
}
