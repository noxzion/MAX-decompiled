package defpackage;

import java.util.Map;
import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.participant.state.internal.ParticipantStatesManagerImpl;
import ru.ok.android.externcalls.sdk.stereo.internal.command.StereoRoomCommandExecutorImpl;

/* loaded from: classes2.dex */
public final /* synthetic */ class yw0 implements lfd {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ yw0(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.o = obj3;
    }

    @Override // defpackage.lfd
    public final void k(JSONObject jSONObject) {
        switch (this.a) {
            case 0:
                kn1 kn1VarP = ((gx0) this.b).R1.p(jSONObject);
                if (kn1VarP == null) {
                    ((Runnable) this.o).run();
                    break;
                } else {
                    ((pf3) this.c).accept(kn1VarP);
                    break;
                }
            case 1:
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rooms");
                dgd dgdVarC = jSONObjectOptJSONObject != null ? ((ul7) ((otf) this.b).a).C(jSONObjectOptJSONObject) : null;
                if (dgdVarC != null) {
                    ((u16) this.o).invoke(dgdVarC);
                    break;
                } else {
                    ((u16) this.c).invoke(new RuntimeException("Can't parse rooms from " + jSONObject));
                    break;
                }
            case 2:
                ParticipantStatesManagerImpl.updateOwnStateInternal$lambda$19((lfd) this.b, (ParticipantStatesManagerImpl) this.c, (Map) this.o, jSONObject);
                break;
            default:
                StereoRoomCommandExecutorImpl.getHandsQueue$lambda$8((StereoRoomCommandExecutorImpl) this.b, (u16) this.c, (k26) this.o, jSONObject);
                break;
        }
    }
}
