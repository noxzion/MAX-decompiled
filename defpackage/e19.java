package defpackage;

import android.view.View;
import kotlin.coroutines.Continuation;
import one.me.messages.list.loader.MessageModel;
import one.me.messages.list.ui.MessagesListWidget;

/* loaded from: classes2.dex */
public final class e19 extends l5e implements i26 {
    public MessageModel X;
    public boolean Y;
    public int Z;
    public final /* synthetic */ MessagesListWidget w0;
    public final /* synthetic */ long x0;
    public final /* synthetic */ View y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e19(MessagesListWidget messagesListWidget, long j, View view, Continuation continuation) {
        super(2, continuation);
        this.w0 = messagesListWidget;
        this.x0 = j;
        this.y0 = view;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((e19) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new e19(this.w0, this.x0, this.y0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e19.o(java.lang.Object):java.lang.Object");
    }
}
