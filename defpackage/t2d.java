package defpackage;

import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.sessionroom.internal.command.SessionRoomCommandExecutorImpl;

/* loaded from: classes2.dex */
public final /* synthetic */ class t2d implements lfd {
    public final /* synthetic */ int a;
    public final /* synthetic */ SessionRoomCommandExecutorImpl b;
    public final /* synthetic */ u16 c;

    public /* synthetic */ t2d(SessionRoomCommandExecutorImpl sessionRoomCommandExecutorImpl, u16 u16Var, int i) {
        this.a = i;
        this.b = sessionRoomCommandExecutorImpl;
        this.c = u16Var;
    }

    @Override // defpackage.lfd
    public final void k(JSONObject jSONObject) {
        switch (this.a) {
            case 0:
                this.b.parseErrorResponse("joinRoom", jSONObject, this.c);
                break;
            case 1:
                this.b.parseErrorResponse("leaveRoom", jSONObject, this.c);
                break;
            default:
                this.b.parseErrorResponse("requestAttention", jSONObject, this.c);
                break;
        }
    }
}
