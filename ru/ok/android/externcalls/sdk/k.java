package ru.ok.android.externcalls.sdk;

import defpackage.lfd;
import defpackage.pf3;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final /* synthetic */ class k implements lfd {
    public final /* synthetic */ int a;
    public final /* synthetic */ pf3 b;

    public /* synthetic */ k(pf3 pf3Var, int i) {
        this.a = i;
        this.b = pf3Var;
    }

    @Override // defpackage.lfd
    public final void k(JSONObject jSONObject) throws JSONException {
        int i = this.a;
        pf3 pf3Var = this.b;
        switch (i) {
            case 0:
                ConversationImpl.lambda$addParticipant$25(pf3Var, jSONObject);
                break;
            case 1:
                ConversationImpl.lambda$setCallOptionEnabled$24(pf3Var, jSONObject);
                break;
            default:
                ConversationImpl.lambda$addParticipant$27(pf3Var, jSONObject);
                break;
        }
    }
}
