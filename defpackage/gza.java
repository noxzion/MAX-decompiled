package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class gza {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;

    public gza(xzc xzcVar) {
        JSONObject jSONObject;
        String name = gza.class.getName();
        String strV = ((vqc) xzcVar).v(PmsKey.f91playerloadcontrol, null);
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, rf0.h("Server player control params=", strV), null);
        }
        if (strV != null) {
            try {
                jSONObject = new JSONObject(strV);
            } catch (JSONException e) {
                udd.s(name, "Failed to parse player control params", e);
            }
        } else {
            jSONObject = null;
        }
        if (jSONObject != null) {
            this.a = jSONObject.optBoolean("mp_autoplay_enabled", false);
            this.c = jSONObject.optBoolean("time_over_size", false);
            this.d = jSONObject.optInt("buffer_after_rebuffer_ms", 3000);
            this.e = jSONObject.optInt("min_buffer_ms", 5000);
            this.f = jSONObject.optInt("max_buffer_ms", 13000);
            this.g = jSONObject.optInt("buffer_ms", 500);
            this.b = jSONObject.optBoolean("use_min_size_lc", true);
            this.h = jSONObject.optInt("min_size_lc_fmt_mis_sf", 4);
        } else {
            this.a = false;
            this.c = false;
            this.d = 3000;
            this.e = 5000;
            this.f = 13000;
            this.g = 500;
            this.b = true;
            this.h = 4;
        }
        fn6 fn6Var2 = udd.e;
        if (fn6Var2 != null && fn6Var2.c()) {
            fn6Var2.d(tn7.X, name, toString(), null);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayerControl(\n        isAutoPlayEnabledDuringMediaProcessing=");
        sb.append(this.a);
        sb.append("\n        isMinSizeLoadControlRequested=");
        sb.append(this.b);
        sb.append("\n        isPlaybackPrioritizeTimeOverSize=");
        sb.append(this.c);
        sb.append("\n        playbackMinBufferMs=");
        sb.append(this.e);
        sb.append("\n        playbackMaxBufferMs=");
        sb.append(this.f);
        sb.append("\n        playbackBufferMs=");
        sb.append(this.g);
        sb.append("\n        playbackBufferAfterRebufferMs=");
        sb.append(this.d);
        sb.append("\n        formatMaxInputSizeScaleUpFactor=");
        return wn6.j(sb, this.h, "\n        )\n        ");
    }
}
