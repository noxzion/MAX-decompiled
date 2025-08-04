package defpackage;

import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.events.ConversationEventsListener;
import ru.ok.android.externcalls.sdk.factory.StartCallParams;

/* loaded from: classes.dex */
public final class l21 {
    public final kp1 a;
    public final t97 b;
    public final t97 c;

    public l21(kp1 kp1Var, t97 t97Var, t97 t97Var2) {
        this.a = kp1Var;
        this.b = t97Var;
        this.c = t97Var2;
    }

    public final k21 a(final vk1 vk1Var, final gpd gpdVar, final to1 to1Var, final f fVar) {
        final long jC = c();
        final JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_video", gpdVar.b);
        return new k21(kp1.a(this.a).call(new u16() { // from class: i21
            @Override // defpackage.u16
            public final Object invoke(Object obj) {
                return ((StartCallParams.Builder) obj).setOpponentId(xja.c(vk1Var.c)).setPayload(jSONObject.toString()).setWatchTogetherEnabledForAll(false).setMyId(xja.c(jC)).setStartWithVideo(gpdVar.b).setEventListener((ConversationEventsListener) this.b.getValue()).setOnPrepared(to1Var).setOnError(fVar).build();
            }
        }), vk1Var, true, false);
    }

    public final k21 b(tk1 tk1Var, gpd gpdVar, to1 to1Var, f fVar) {
        long jC = c();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("chat_id", tk1Var.c);
        jSONObject.put("is_video", gpdVar.b);
        return new k21(kp1.a(this.a).createConfRoom(new h21(jSONObject, jC, gpdVar, this, to1Var, fVar, 0)), tk1Var, true, false);
    }

    public final long c() {
        return ((lqc) ((f03) ((km1) this.c.getValue()).a.getValue())).s();
    }

    public final k21 d(String str, boolean z, gpd gpdVar, to1 to1Var, f fVar) {
        return new k21(kp1.a(this.a).joinByLink(new h21(str, c(), gpdVar, this, to1Var, fVar, 1)), new uk1(str, z), !z, false);
    }
}
