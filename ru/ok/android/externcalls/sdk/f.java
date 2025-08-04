package ru.ok.android.externcalls.sdk;

import defpackage.pf3;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;
import ru.ok.android.externcalls.sdk.id.ParticipantId;

/* loaded from: classes2.dex */
public final /* synthetic */ class f implements pf3 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ pf3 b;
    public final /* synthetic */ Serializable c;

    public /* synthetic */ f(pf3 pf3Var, ArrayList arrayList) {
        this.b = pf3Var;
        this.c = arrayList;
    }

    @Override // defpackage.pf3
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ConversationImpl.lambda$withInternalIds$36(this.b, (ArrayList) this.c, (Map) obj);
                break;
            default:
                ConversationImpl.lambda$withInternalId$34((ParticipantId) this.c, this.b, (Map) obj);
                break;
        }
    }

    public /* synthetic */ f(ParticipantId participantId, pf3 pf3Var) {
        this.c = participantId;
        this.b = pf3Var;
    }
}
