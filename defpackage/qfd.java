package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class qfd implements pfd {
    public final kp0 a;

    public qfd(kp0 kp0Var) {
        this.a = kp0Var;
    }

    @Override // defpackage.pfd
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("command", "update-media-modifiers");
        kp0 kp0Var = this.a;
        kp0Var.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("denoise", kp0Var.a);
            jSONObject.put("denoiseAnn", kp0Var.b);
        } catch (Exception unused) {
        }
        return jSONObjectPut.put("mediaModifiers", jSONObject);
    }
}
