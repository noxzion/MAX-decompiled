package defpackage;

import android.net.Uri;
import android.os.ConditionVariable;
import java.util.LinkedHashMap;
import java.util.List;
import me.leolin.shortcutbadger.impl.NewHtcHomeBadger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class j3d {
    public volatile ConditionVariable a;

    public final void a(c9e c9eVar, List list, i3d i3dVar) throws JSONException {
        nne nneVar = nne.a;
        String strA = nne.a();
        if (strA == null) {
            return;
        }
        List<fp4> listD = nne.b().d();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("buildUuid", c9eVar.e);
        jSONObject.put("deviceId", c9eVar.h);
        jSONObject.put("sessions", js.F(list));
        if (!listD.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            for (fp4 fp4Var : listD) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("event", fp4Var.a);
                jSONObject2.put("reason", fp4Var.b);
                jSONObject2.put(NewHtcHomeBadger.COUNT, fp4Var.c);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("drops", jSONArray);
        }
        nne nneVar2 = nne.a;
        Object obj = nne.c().get(xie.a);
        if ((obj instanceof cu3 ? (cu3) obj : null) == null) {
            ju7.W(new LinkedHashMap());
        }
        jg8 jg8Var = new jg8(Uri.parse("https://sdk-api.apptracer.ru").buildUpon().appendEncodedPath("api/crash/trackSession").appendQueryParameter("crashToken", strA).toString(), mk9.h("application/json; charset=utf-8", jSONObject.toString()));
        ConditionVariable conditionVariable = new ConditionVariable();
        this.a = conditionVariable;
        koe.b(new wc3(jg8Var, this, listD, conditionVariable, i3dVar));
    }
}
