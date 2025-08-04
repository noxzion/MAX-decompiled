package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes2.dex */
public abstract class f3 {
    public final String e;
    public final Context f;
    public final x97 g;

    public f3(Context context, String str, we5 we5Var) {
        this.f = context;
        this.e = "Prefs/" + str.replace(".prefs", "");
        this.g = new x97(context, new ve5(str), we5Var, new e3(this));
    }

    public static void h(SharedPreferences.Editor editor, String str, Object obj) {
        if (obj instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Float) {
            editor.putFloat(str, ((Float) obj).floatValue());
            return;
        }
        if (obj instanceof Double) {
            editor.putFloat(str, ((Double) obj).floatValue());
            return;
        }
        if (obj instanceof Integer) {
            editor.putInt(str, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            editor.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            editor.putString(str, (String) obj);
            return;
        }
        if (obj instanceof Set) {
            editor.putStringSet(str, (Set) obj);
        } else if (obj instanceof Map) {
            editor.putString(str, h2g.F((Map) obj).toString());
        } else if (obj instanceof List) {
            editor.putString(str, h2g.E((List) obj).toString());
        }
    }

    public void b() {
        udd.p(this.e, "clear: %s", getClass().getSimpleName());
        te5 te5Var = (te5) this.g.edit();
        te5Var.clear();
        te5Var.commit();
    }

    public boolean c(String str, boolean z) {
        return this.g.getBoolean(str, z);
    }

    public final int d(String str, int i) {
        return this.g.getInt(str, i);
    }

    public final long e(String str, long j) {
        return this.g.getLong(str, j);
    }

    public final String f(String str, String str2) {
        return this.g.getString(str, str2);
    }

    public final List g(String str, List list) {
        JSONArray jSONArray = null;
        String strF = f(str, null);
        if (strF != null) {
            try {
                jSONArray = new JSONArray(strF);
            } catch (JSONException unused) {
            }
        }
        if (jSONArray == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                arrayList.add(jSONArray.getString(i));
            } catch (JSONException unused2) {
            }
        }
        return arrayList;
    }

    public final void i(String str, boolean z) {
        te5 te5Var = (te5) this.g.edit();
        te5Var.putBoolean(str, z);
        te5Var.apply();
    }

    public final void j(int i, String str) {
        te5 te5Var = (te5) this.g.edit();
        te5Var.putInt(str, i);
        te5Var.apply();
    }

    public final void k(String str, Long l) {
        te5 te5Var = (te5) this.g.edit();
        te5Var.putLong(str, l.longValue());
        te5Var.apply();
    }

    public final void l(String str, String str2) {
        te5 te5Var = (te5) this.g.edit();
        te5Var.putString(str, str2);
        te5Var.apply();
    }
}
