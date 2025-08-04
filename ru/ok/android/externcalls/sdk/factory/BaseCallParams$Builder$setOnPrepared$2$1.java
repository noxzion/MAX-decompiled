package ru.ok.android.externcalls.sdk.factory;

import defpackage.jue;
import defpackage.pf3;
import defpackage.u16;
import defpackage.x26;
import kotlin.Metadata;
import ru.ok.android.externcalls.sdk.Conversation;

@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes2.dex */
public /* synthetic */ class BaseCallParams$Builder$setOnPrepared$2$1 extends x26 implements u16 {
    public BaseCallParams$Builder$setOnPrepared$2$1(Object obj) {
        super(1, 0, pf3.class, obj, "accept", "accept(Ljava/lang/Object;)V");
    }

    @Override // defpackage.u16
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Conversation) obj);
        return jue.a;
    }

    public final void invoke(Conversation conversation) {
        ((pf3) this.receiver).accept(conversation);
    }
}
