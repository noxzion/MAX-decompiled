package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.security.KeyStore;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class kpf implements qpf {
    public final long a;
    public final long b;
    public final Context c;
    public final wjf d;
    public final int e;
    public final String f;

    public kpf(long j, long j2, Context context, xzc xzcVar) {
        StringBuilder sbK = hr1.k(j2, "webapp_s_key_", "_");
        sbK.append(j);
        wjf wjfVar = new wjf(sbK.toString(), false);
        this.a = j;
        this.b = j2;
        this.c = context;
        this.d = wjfVar;
        this.e = (int) ((vqc) xzcVar).o(PmsKey.f124webappsskeyscount, 10);
        this.f = kpf.class.getName();
    }

    @Override // defpackage.qpf
    public final Boolean a(String str, String str2) {
        Object kccVar;
        SharedPreferences sharedPreferencesC = c();
        try {
            kccVar = this.d.b(str2);
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        if (kccVar instanceof kcc) {
            udd.S(this.f, "Can't encrypt value", mcc.a(kccVar));
            return Boolean.FALSE;
        }
        wx3.H(kccVar);
        String str3 = (String) kccVar;
        if (!sharedPreferencesC.contains(str) && sharedPreferencesC.getAll().size() == this.e) {
            return Boolean.FALSE;
        }
        sharedPreferencesC.edit().putString(str, str3).apply();
        return Boolean.TRUE;
    }

    @Override // defpackage.qpf
    public final String b(String str) {
        Object kccVar;
        String string = c().getString(str, null);
        if (string == null) {
            return null;
        }
        try {
            kccVar = wjf.a(this.d, string);
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        return (String) (kccVar instanceof kcc ? null : kccVar);
    }

    public final SharedPreferences c() {
        return this.c.getApplicationContext().getSharedPreferences("webapp_ss_" + this.b + "_" + this.a, 0);
    }

    @Override // defpackage.qpf
    public final Boolean clear() {
        Object kccVar;
        SharedPreferences sharedPreferencesC = c();
        if (sharedPreferencesC.getAll().isEmpty()) {
            return Boolean.FALSE;
        }
        wjf wjfVar = this.d;
        wjfVar.getClass();
        try {
            ((KeyStore) ((r7e) wjfVar.o).getValue()).deleteEntry((String) wjfVar.a);
            kccVar = jue.a;
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        if (mcc.a(kccVar) != null) {
            udd.T((String) wjfVar.c, "Can't remove secret key", new Object[0]);
        }
        sharedPreferencesC.edit().clear().apply();
        return Boolean.TRUE;
    }

    @Override // defpackage.qpf
    public final Boolean remove(String str) {
        SharedPreferences sharedPreferencesC = c();
        if (!sharedPreferencesC.contains(str)) {
            return Boolean.FALSE;
        }
        sharedPreferencesC.edit().remove(str).apply();
        return Boolean.TRUE;
    }
}
