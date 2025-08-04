package defpackage;

import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.sessionroom.internal.command.SessionRoomAdminCommandExecutorImpl;

/* loaded from: classes2.dex */
public final /* synthetic */ class r2d implements lfd {
    public final /* synthetic */ int a;
    public final /* synthetic */ SessionRoomAdminCommandExecutorImpl b;
    public final /* synthetic */ u16 c;

    public /* synthetic */ r2d(SessionRoomAdminCommandExecutorImpl sessionRoomAdminCommandExecutorImpl, u16 u16Var, int i) {
        this.a = i;
        this.b = sessionRoomAdminCommandExecutorImpl;
        this.c = u16Var;
    }

    @Override // defpackage.lfd
    public final void k(JSONObject jSONObject) {
        switch (this.a) {
            case 0:
                this.b.parseErrorResponse("switchRoom", jSONObject, this.c);
                break;
            default:
                this.b.parseErrorResponse("updateRooms", jSONObject, this.c);
                break;
        }
    }
}
