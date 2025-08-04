package defpackage;

import one.me.chats.list.ChatsListWidget;
import one.me.contactlist.ContactListWidget;

/* loaded from: classes.dex */
public final /* synthetic */ class hu2 implements iba {
    public final /* synthetic */ int a;
    public final /* synthetic */ bed b;

    public /* synthetic */ hu2(bed bedVar, int i) {
        this.a = i;
        this.b = bedVar;
    }

    @Override // defpackage.iba
    public final void J(jba jbaVar) {
        bed bedVar = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = ChatsListWidget.O0;
                bedVar.b.invoke(jbaVar);
                break;
            default:
                k77[] k77VarArr2 = ContactListWidget.S0;
                bedVar.b.invoke(jbaVar);
                break;
        }
    }
}
