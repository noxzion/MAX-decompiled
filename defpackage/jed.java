package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class jed implements zw8 {
    public final long a;
    public final String b;
    public final eu0 c;
    public final yt0 d;
    public final mge e;
    public final mge f;
    public final List g;

    public jed(long j, String str, eu0 eu0Var, yt0 yt0Var, hge hgeVar, hge hgeVar2, List list) {
        this.a = j;
        this.b = str;
        this.c = eu0Var;
        this.d = yt0Var;
        this.e = hgeVar;
        this.f = hgeVar2;
        this.g = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jed)) {
            return false;
        }
        jed jedVar = (jed) obj;
        return this.a == jedVar.a && hhd.f(this.b, jedVar.b) && hhd.f(this.c, jedVar.c) && hhd.f(this.d, jedVar.d) && hhd.f(this.e, jedVar.e) && hhd.f(this.f, jedVar.f) && hhd.f(this.g, jedVar.g);
    }

    public final int hashCode() {
        int iE = c3d.e((this.d.hashCode() + ((this.c.hashCode() + me4.d(Long.hashCode(this.a) * 31, 31, this.b)) * 31)) * 31, 31, this.e);
        mge mgeVar = this.f;
        return this.g.hashCode() + ((iE + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShowShareContactForBotConfirmation(messageId=");
        sb.append(this.a);
        sb.append(", keyboardId=");
        sb.append(this.b);
        sb.append(", buttonPosition=");
        sb.append(this.c);
        sb.append(", button=");
        sb.append(this.d);
        sb.append(", title=");
        sb.append(this.e);
        sb.append(", description=");
        sb.append(this.f);
        sb.append(", buttons=");
        return hr1.i(sb, this.g, ")");
    }
}
