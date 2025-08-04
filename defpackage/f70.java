package defpackage;

import android.accounts.Account;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class f70 extends f3 {
    @Override // defpackage.f3
    public final void b() {
        LinkedHashMap linkedHashMapM = m();
        super.b();
        o(linkedHashMapM);
    }

    public final LinkedHashMap m() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strF = f("auth.token.external.cache", null);
        if (strF != null) {
            linkedHashMap = new LinkedHashMap();
            try {
                JSONObject jSONObject = new JSONObject(strF);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    linkedHashMap.put(next, jSONObject.getString(next));
                }
            } catch (JSONException e) {
                udd.s(this.e, "getStringMap: failed", e);
            }
        }
        return linkedHashMap;
    }

    public final void n(Account account, String str, boolean z) {
        if (account != null) {
            l("auth.account.name", account.name);
        }
        l("auth.token", str);
        i("auth.account.external", z);
        if (z) {
            String strF = f("auth.account.name", null);
            if (strF == null || strF.length() == 0 || str.length() == 0) {
                udd.s(this.e, "cacheExternalToken: rejected", null);
                return;
            }
            LinkedHashMap linkedHashMapM = m();
            linkedHashMapM.put(strF, str);
            o(linkedHashMapM);
        }
    }

    public final void o(LinkedHashMap linkedHashMap) {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            l("auth.token.external.cache", jSONObject.toString());
        } catch (JSONException e) {
            udd.s(this.e, "putStringMap: failed", e);
        }
    }
}
