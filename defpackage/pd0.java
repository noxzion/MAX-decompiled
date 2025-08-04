package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.coroutines.Continuation;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class pd0 {
    public final t97 a;

    public pd0(t97 t97Var) {
        this.a = t97Var;
    }

    public static final p6e a(pd0 pd0Var, byte[] bArr, d0f d0fVar) {
        pd0Var.getClass();
        p6e p6eVar = new p6e(new String(bArr, e22.a), d0fVar.b, d0fVar.c);
        p6eVar.setAlpha(gwf.j((int) (d0fVar.d * 255), 0, 255));
        p6eVar.a.g.setXfermode(new PorterDuffXfermode(d0fVar.e ? PorterDuff.Mode.OVERLAY : PorterDuff.Mode.SRC_OVER));
        Object objA = do0.a(co0.a);
        p6eVar.setColorFilter(objA != null ? bo0.a(d0fVar.f, objA) : null);
        return p6eVar;
    }

    public static LinkedHashMap b(Context context, ud0 ud0Var) throws IOException {
        c0f c0fVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            InputStream inputStreamOpen = context.getAssets().open("themes.json");
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            inputStreamOpen.close();
            try {
                JSONArray jSONArray = new JSONArray(new String(bArr, e22.a));
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    ud0 ud0Var2 = new ud0(jSONObject.getString("name"));
                    if (ud0Var == null || ud0Var.equals(ud0Var2)) {
                        JSONObject jSONObject2 = jSONObject.has("pattern") ? jSONObject.getJSONObject("pattern") : null;
                        JSONObject jSONObject3 = jSONObject.has("gradient") ? jSONObject.getJSONObject("gradient") : null;
                        d0f d0fVar = jSONObject2 != null ? new d0f(jSONObject2.getString("image"), a24.X(jSONObject2.getInt("width") * dh4.c().getDisplayMetrics().density), a24.X(jSONObject2.getInt("height") * dh4.c().getDisplayMetrics().density), (float) jSONObject2.getDouble("opacity"), jSONObject2.getBoolean("is_overlay"), Color.parseColor(jSONObject2.getString("color"))) : null;
                        if (jSONObject3 != null) {
                            JSONArray jSONArray2 = jSONObject3.getJSONArray("colors");
                            ArrayList arrayList = new ArrayList();
                            int length2 = jSONArray2.length();
                            for (int i2 = 0; i2 < length2; i2++) {
                                arrayList.add(Integer.valueOf(Color.parseColor(jSONArray2.getString(i2))));
                            }
                            if (arrayList.size() <= 1) {
                                throw new IllegalArgumentException("Failed requirement.".toString());
                            }
                            c0fVar = new c0f(o23.r0(arrayList), (float) jSONObject3.getDouble("angle"));
                        } else {
                            c0fVar = null;
                        }
                        linkedHashMap.put(ud0Var2, new e0f(d0fVar, c0fVar));
                    }
                }
            } catch (JSONException e) {
                udd.q("BackgroundDataLoader", "parse theme json failed: " + e);
            }
        } catch (IOException e2) {
            udd.q("BackgroundDataLoader", "load assets failed: " + e2);
        }
        return linkedHashMap;
    }

    public final Object c(Context context, d0f d0fVar, Continuation continuation) {
        return xs7.U(((n3a) ((pae) this.a.getValue())).b(), new od0(this, context, d0fVar, null), continuation);
    }
}
