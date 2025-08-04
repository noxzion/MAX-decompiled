package defpackage;

import android.os.Bundle;
import one.me.keyboardmedia.stickers.KeyboardStickersWidget;

/* loaded from: classes2.dex */
public final class k87 {
    public final /* synthetic */ KeyboardStickersWidget a;
    public final /* synthetic */ Bundle b;

    public k87(KeyboardStickersWidget keyboardStickersWidget, Bundle bundle) {
        this.a = keyboardStickersWidget;
        this.b = bundle;
    }

    public final void a(ktd ktdVar) {
        taf.o(((u68) this.a.b.getValue()).X, q68.a);
        b87 b87Var = b87.c;
        long j = this.b.getLong("arg_key_chat_id");
        b87Var.P1().b(":stickers/preview?sticker_id=" + ktdVar.a + "&chat_id=" + j, null);
    }
}
