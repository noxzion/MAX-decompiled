package defpackage;

import java.util.Map;

/* loaded from: classes2.dex */
public final class w89 extends lbe {
    public final Map c;

    public w89(yr yrVar) {
        this.c = yrVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w89) && hhd.f(this.c, ((w89) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.eae
    public final String toString() {
        return "Response(messagesReactions=" + this.c + ")";
    }
}
