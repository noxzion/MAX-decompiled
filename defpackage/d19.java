package defpackage;

import one.me.messages.list.ui.MessagesListWidget;

/* loaded from: classes2.dex */
public final class d19 extends o27 implements mhe {
    public final /* synthetic */ MessagesListWidget R0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d19(MessagesListWidget messagesListWidget, c7e c7eVar) {
        super(c7eVar);
        this.R0 = messagesListWidget;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        c7e c7eVar = this.R0.C0;
        if (c7eVar == null) {
            c7eVar = null;
        }
        c7eVar.onThemeChanged(pdaVar);
    }
}
