package defpackage;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class x66 implements pfd {
    public final JSONObject a;

    public x66(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    @Override // defpackage.pfd
    public final JSONObject a() {
        return this.a;
    }

    public final void b(int i, String str) {
        this.a.put(str, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x66) && hhd.f(this.a, ((x66) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "GenericCommand(params=" + this.a + ")";
    }
}
