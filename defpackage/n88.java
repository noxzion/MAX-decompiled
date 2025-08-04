package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class n88 {
    public static JSONObject a(Set set, ge1 ge1Var, w2d w2dVar) throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("participantId", ge1Var != null ? ge1Var.c() : null);
        JSONArray jSONArray = new JSONArray();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int i = m88.$EnumSwitchMapping$0[((j88) it.next()).ordinal()];
            if (i == 1) {
                str = "AUDIO";
            } else if (i == 2) {
                str = "VIDEO";
            } else if (i == 3) {
                str = "SCREEN_SHARING";
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "MOVIE_SHARING";
            }
            jSONArray.put(str);
        }
        jSONObject.put("requestedMedia", jSONArray);
        jSONObject.put("command", "mute-participant");
        if (w2dVar instanceof v2d) {
            jSONObject.put("roomId", ((v2d) w2dVar).a);
        }
        return jSONObject;
    }

    public static JSONObject b(Map map, ge1 ge1Var, w2d w2dVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("participantId", ge1Var != null ? ge1Var.c() : null);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("AUDIO", x87.O((k88) map.get(j88.a)));
        jSONObject2.put("VIDEO", x87.O((k88) map.get(j88.b)));
        jSONObject2.put("SCREEN_SHARING", x87.O((k88) map.get(j88.c)));
        jSONObject2.put("MOVIE_SHARING", x87.O((k88) map.get(j88.o)));
        jSONObject.put("muteStates", jSONObject2);
        jSONObject.put("command", "mute-participant");
        if (w2dVar instanceof v2d) {
            jSONObject.put("roomId", ((v2d) w2dVar).a);
        }
        return jSONObject;
    }
}
