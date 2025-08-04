package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class rfd implements pfd {
    public final yfd a;
    public final boolean b;
    public final boolean c;

    public rfd(yfd yfdVar, boolean z, boolean z2) {
        this.a = yfdVar;
        this.b = z;
        this.c = z2;
    }

    @Override // defpackage.pfd
    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("command", "change-media-settings");
        jSONObject.put("mediaSettings", x87.s(this.a, this.b, this.c));
        return jSONObject;
    }
}
