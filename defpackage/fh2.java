package defpackage;

import java.util.function.Consumer;
import one.me.chats.list.ChatsListWidget;
import one.me.chats.search.ChatsListSearchScreen;
import one.me.contactlist.ContactListWidget;
import one.me.messages.list.ui.MessagesListWidget;
import one.me.profile.screens.members.compact.ChatMembersCompactWidget;
import one.me.stickerssettings.StickersSettingsScreen;
import one.me.stickerssettings.stickersscreen.StickersScreen;
import one.me.webapp.rootscreen.WebAppRootScreen;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class fh2 implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ u16 b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fh2(z8 z8Var, int i) {
        this.a = i;
        this.b = (u16) z8Var;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        u16 u16Var = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = ChatMembersCompactWidget.Z;
                u16Var.invoke(obj);
                break;
            case 1:
                k77[] k77VarArr2 = ChatsListSearchScreen.N0;
                u16Var.invoke(obj);
                break;
            case 2:
                k77[] k77VarArr3 = ChatsListWidget.O0;
                u16Var.invoke(obj);
                break;
            case 3:
                k77[] k77VarArr4 = ChatsListWidget.O0;
                u16Var.invoke(obj);
                break;
            case 4:
                k77[] k77VarArr5 = ContactListWidget.S0;
                u16Var.invoke(obj);
                break;
            case 5:
                k77[] k77VarArr6 = MessagesListWidget.b1;
                u16Var.invoke(obj);
                break;
            case 6:
                k77[] k77VarArr7 = MessagesListWidget.b1;
                u16Var.invoke(obj);
                break;
            case 7:
                u16Var.invoke(obj);
                break;
            case 8:
                u16Var.invoke(obj);
                break;
            case 9:
                u16Var.invoke(obj);
                break;
            case 10:
                k77[] k77VarArr8 = StickersScreen.z0;
                u16Var.invoke(obj);
                break;
            case 11:
                k77[] k77VarArr9 = StickersSettingsScreen.Y;
                u16Var.invoke(obj);
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                k77[] k77VarArr10 = WebAppRootScreen.K0;
                u16Var.invoke(obj);
                break;
            default:
                k77[] k77VarArr11 = WebAppRootScreen.K0;
                u16Var.invoke(obj);
                break;
        }
    }
}
