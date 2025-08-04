package defpackage;

import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import java.util.Arrays;
import java.util.Collection;
import java.util.MissingFormatArgumentException;
import one.me.sdk.contextmenu.popup.ContextMenuPopupWindow;
import org.json.JSONArray;
import org.json.JSONException;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes2.dex */
public final class wq3 implements mq3 {
    public final Bundle a;

    public wq3(Bundle bundle) {
        this.a = new Bundle(bundle);
    }

    public static boolean q(Bundle bundle) {
        return "1".equals(bundle.getString("gcm.n.e")) || "1".equals(bundle.getString("gcm.n.e".replace("gcm.n.", "gcm.notification.")));
    }

    public static void s(String str) {
        if (str.startsWith("gcm.n.")) {
            str.substring(6);
        }
    }

    @Override // defpackage.mq3
    public mq3 a() {
        Rect rect = bg6.b;
        Rect rect2 = bg6.b;
        Bundle bundle = this.a;
        bundle.putParcelable("highlight_padding", rect2);
        bundle.remove("highlight_radius");
        return this;
    }

    @Override // defpackage.mq3
    public mq3 b() {
        Bundle bundle = this.a;
        bundle.remove("highlight_padding");
        bundle.remove("highlight_radius");
        return this;
    }

    @Override // defpackage.mq3
    public nq3 build() {
        return new ContextMenuPopupWindow(new Bundle(this.a));
    }

    @Override // defpackage.mq3
    public mq3 c(Rect rect, float f) {
        Bundle bundle = this.a;
        bundle.putParcelable("highlight_padding", rect);
        bundle.putFloat("highlight_radius", f);
        return this;
    }

    @Override // defpackage.mq3
    public mq3 d() {
        this.a.putBoolean("dark_theme", true);
        return this;
    }

    @Override // defpackage.mq3
    public mq3 e(Collection collection) {
        this.a.putBundle("actions", kjd.e(collection));
        return this;
    }

    @Override // defpackage.mq3
    public mq3 f(float f, float f2) {
        if (f < 0.0f || f2 < 0.0f) {
            throw new IllegalStateException("Check failed.".toString());
        }
        Bundle bundle = this.a;
        bundle.putFloat("x", f);
        bundle.putFloat("y", f2);
        return this;
    }

    @Override // defpackage.mq3
    public mq3 g(float f) {
        Rect rect = bg6.b;
        Bundle bundle = this.a;
        bundle.putParcelable("highlight_padding", rect);
        bundle.putFloat("highlight_radius", f);
        return this;
    }

    @Override // defpackage.mq3
    public mq3 h(Bundle bundle) {
        this.a.putBundle(ApiProtocol.PARAM_PAYLOAD, bundle);
        return this;
    }

    @Override // defpackage.mq3
    public mq3 i(lge lgeVar) {
        this.a.putParcelable("header", lgeVar);
        return this;
    }

    @Override // defpackage.mq3
    public mq3 j(View view) {
        if (view.getId() == -1) {
            throw new IllegalStateException("Check failed.".toString());
        }
        int id = view.getId();
        Bundle bundle = this.a;
        bundle.putInt("anchor_id", id);
        bundle.putSerializable("anchor_class", view.getClass());
        return this;
    }

    @Override // defpackage.mq3
    public mq3 k() {
        this.a.putBoolean("dim", true);
        return this;
    }

    public boolean l(String str) {
        String strP = p(str);
        return "1".equals(strP) || Boolean.parseBoolean(strP);
    }

    public Integer m(String str) {
        String strP = p(str);
        if (TextUtils.isEmpty(strP)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(strP));
        } catch (NumberFormatException unused) {
            s(str);
            return null;
        }
    }

    public JSONArray n(String str) {
        String strP = p(str);
        if (TextUtils.isEmpty(strP)) {
            return null;
        }
        try {
            return new JSONArray(strP);
        } catch (JSONException unused) {
            s(str);
            return null;
        }
    }

    public String o(Resources resources, String str, String str2) {
        String[] strArr;
        String strP = p(str2);
        if (!TextUtils.isEmpty(strP)) {
            return strP;
        }
        String strP2 = p(str2.concat("_loc_key"));
        if (TextUtils.isEmpty(strP2)) {
            return null;
        }
        int identifier = resources.getIdentifier(strP2, "string", str);
        if (identifier == 0) {
            s(str2.concat("_loc_key"));
            return null;
        }
        JSONArray jSONArrayN = n(str2.concat("_loc_args"));
        if (jSONArrayN == null) {
            strArr = null;
        } else {
            int length = jSONArrayN.length();
            strArr = new String[length];
            for (int i = 0; i < length; i++) {
                strArr[i] = jSONArrayN.optString(i);
            }
        }
        if (strArr == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, strArr);
        } catch (MissingFormatArgumentException unused) {
            s(str2);
            Arrays.toString(strArr);
            return null;
        }
    }

    public String p(String str) {
        Bundle bundle = this.a;
        if (!bundle.containsKey(str) && str.startsWith("gcm.n.")) {
            String strReplace = !str.startsWith("gcm.n.") ? str : str.replace("gcm.n.", "gcm.notification.");
            if (bundle.containsKey(strReplace)) {
                str = strReplace;
            }
        }
        return bundle.getString(str);
    }

    public Bundle r() {
        Bundle bundle = this.a;
        Bundle bundle2 = new Bundle(bundle);
        for (String str : bundle.keySet()) {
            if (!str.startsWith("google.c.a.") && !str.equals("from")) {
                bundle2.remove(str);
            }
        }
        return bundle2;
    }

    public wq3() {
        this.a = new Bundle();
    }
}
