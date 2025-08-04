package defpackage;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class uae extends eae implements Serializable {
    public final dae X;
    public final String b;
    public final String c;
    public final String o;

    public uae(String str, String str2, String str3) {
        this.b = str;
        this.c = str2;
        this.o = str3;
        this.X = new dae(me4.i(str, " ", str2), str3);
    }

    @Override // defpackage.eae
    public String toString() {
        StringBuilder sbN = me4.n(getClass().getSimpleName(), "{error='");
        sbN.append(this.b);
        sbN.append("', message='");
        sbN.append(this.c);
        sbN.append("', localizedMessage='");
        return wn6.l(sbN, this.o, "'}");
    }
}
