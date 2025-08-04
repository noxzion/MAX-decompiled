package ru.ok.android.externcalls.sdk.participant;

import defpackage.lfd;
import defpackage.pf3;
import defpackage.u16;
import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.participant.AddParticipantsCommands;

/* loaded from: classes2.dex */
public final /* synthetic */ class b implements lfd {
    public final /* synthetic */ int a;
    public final /* synthetic */ AddParticipantsCommands b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b(Object obj, AddParticipantsCommands addParticipantsCommands, int i) {
        this.a = i;
        this.c = obj;
        this.b = addParticipantsCommands;
    }

    @Override // defpackage.lfd
    public final void k(JSONObject jSONObject) {
        switch (this.a) {
            case 0:
                AddParticipantsCommands.AnonymousClass2.invoke$lambda$1((pf3) this.c, this.b, jSONObject);
                break;
            default:
                AddParticipantsCommands.C00391.invoke$lambda$5((u16) this.c, this.b, jSONObject);
                break;
        }
    }
}
