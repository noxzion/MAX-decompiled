package defpackage;

import java.net.URL;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class iu4 {
    public final URL a;
    public final JSONObject b;

    public iu4(JSONObject jSONObject, String str) {
        Object kccVar;
        this.a = new URL(str);
        this.b = jSONObject;
        jSONObject.optInt("width");
        jSONObject.optInt("height");
        String strOptString = jSONObject.optString("staticUrl");
        if (strOptString != null) {
            try {
                kccVar = new URL(strOptString);
            } catch (Throwable th) {
                kccVar = new kcc(th);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iu4)) {
            return false;
        }
        iu4 iu4Var = (iu4) obj;
        return hhd.f(this.a, iu4Var.a) && hhd.f(this.b, iu4Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        JSONObject jSONObject = this.b;
        return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public final String toString() {
        return "Animation(url=" + this.a + ", otherProperties=" + this.b + ")";
    }
}
