package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class q2e {
    public final p2e a;
    public final List b;

    public q2e(p2e p2eVar, ArrayList arrayList) {
        this.a = p2eVar;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q2e)) {
            return false;
        }
        q2e q2eVar = (q2e) obj;
        return this.a == q2eVar.a && hhd.f(this.b, q2eVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SuggestionSearchResult(state=");
        sb.append(this.a);
        sb.append(", mentions=");
        return hr1.i(sb, this.b, ")");
    }
}
